package com.voting.security;

import com.voting.model.AppUser;

public class SecurityContext {
    private static ThreadLocal<AppUser> currentUser = new ThreadLocal<>();

    public static void setCurrentUser(AppUser user) {
        currentUser.set(user);
    }

    public static AppUser getCurrentUser() {
        return currentUser.get();
    }

    public static void clear() {
        currentUser.remove();
    }

    public static boolean hasRole(String role) {
        AppUser user = getCurrentUser();
        return user != null && user.getRole().equals(role);
    }

    public static boolean isAuthenticated() {
        return getCurrentUser() != null;
    }
}