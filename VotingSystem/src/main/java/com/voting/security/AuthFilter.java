package com.voting.security;

import com.voting.dao.AppUserDAO;
import com.voting.model.AppUser;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        // Публичные страницы: логин, стили, главная (index.jsp)
        if (uri.endsWith("/login") || uri.contains("/css/") || uri.equals(req.getContextPath() + "/") ||
                uri.endsWith("/index.jsp")) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        AppUser user = null;
        if (session != null) {
            user = (AppUser) session.getAttribute("user");
        }

        if (user == null) {
            // Не аутентифицирован - перенаправляем на страницу логина
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // Устанавливаем пользователя в SecurityContext
        SecurityContext.setCurrentUser(user);
        try {
            // Дополнительная проверка ролей для определённых путей (можно вынести в отдельный фильтр)
            if (uri.contains("/admin/") && !"ADMIN".equals(user.getRole())) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            chain.doFilter(request, response);
        } finally {
            SecurityContext.clear();
        }
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void destroy() {}
}