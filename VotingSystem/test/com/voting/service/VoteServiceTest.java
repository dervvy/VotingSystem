package com.voting.service;

import com.voting.dao.VoteDAO;
import com.voting.model.AppUser;
import com.voting.model.Vote;
import com.voting.security.SecurityContext;
import org.junit.jupiter.api.*;
import org.mockito.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VoteServiceTest {

    @Mock
    private VoteDAO voteDAO;

    @InjectMocks
    private VoteService voteService;

    private Vote testVote;
    private AppUser admin;
    private AppUser regularUser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        testVote = new Vote();
        testVote.setTitle("Test Vote");

        admin = new AppUser();
        admin.setRole("ADMIN");
        regularUser = new AppUser();
        regularUser.setRole("USER");
    }

    @AfterEach
    void tearDown() {
        SecurityContext.clear();
    }

    @Test
    void createVote_shouldSucceed_whenAdmin() {
        SecurityContext.setCurrentUser(admin);
        voteService.create(testVote);
        verify(voteDAO).save(testVote);
    }

    @Test
    void createVote_shouldThrow_whenNotAdmin() {
        SecurityContext.setCurrentUser(regularUser);
        assertThrows(SecurityException.class, () -> voteService.create(testVote));
        verify(voteDAO, never()).save(any());
    }

    @Test
    void getAll_shouldCallDAO() {
        voteService.getAll();
        verify(voteDAO).getAll();
    }
}