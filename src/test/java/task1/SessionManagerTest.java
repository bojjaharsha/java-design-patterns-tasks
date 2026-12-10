package task1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.*;

class SessionManagerTest {

    private SessionManager sessionManager;

    @BeforeEach
    void setUp() {
        sessionManager = new SessionManager();
    }

    @Test
    void adminCanAccessAdminPath() {
        User admin = new User("alice");
        Session session = sessionManager.createSession(admin, "/admin/dashboard");

        assertNotNull(session);
        assertEquals(admin, session.getUser());
        assertNotNull(session.getSessionId());
    }

    @Test
    void adminCanAccessUserPath() {
        User admin = new User("alice");
        Session session = sessionManager.createSession(admin, "/user/profile");

        assertNotNull(session);
        assertEquals(admin, session.getUser());
    }

    @Test
    void regularUserCanAccessUserPath() {
        User user = new User("bob");
        Session session = sessionManager.createSession(user, "/user/profile");

        assertNotNull(session);
        assertEquals(user, session.getUser());
    }

    @Test
    void regularUserCannotAccessAdminPath() {
        User user = new User("bob");

        assertThrows(
            InsufficientRightsException.class,
            () -> sessionManager.createSession(user, "/admin/dashboard")
        );
    }

    @Test
    void guestCanAccessPublicPath() {
        User guest = new User("charlie");
        Session session = sessionManager.createSession(guest, "/public/info");

        assertNotNull(session);
        assertEquals(guest, session.getUser());
    }

    @Test
    void unknownUserCannotAccessAnyPath() {
        User unknown = new User("stranger");

        assertThrows(
            InsufficientRightsException.class,
            () -> sessionManager.createSession(unknown, "/public/info")
        );
    }

    @Test
    void nullUserOrNullPathThrowsException() {
        User admin = new User("alice");

        assertThrows(
            InsufficientRightsException.class,
            () -> sessionManager.createSession(null, "/public/info")
        );
        assertThrows(
            InsufficientRightsException.class,
            () -> sessionManager.createSession(admin, null)
        );
    }

    @Test
    void singletonIsThreadSafe() throws Exception {
        int threads = 10;
        ExecutorService executor = Executors.newFixedThreadPool(threads);
        CountDownLatch startSignal = new CountDownLatch(1);
        List<Future<AccessChecker>> futures = new ArrayList<>();

        try {
            for (int i = 0; i < threads; i++) {
                futures.add(executor.submit(() -> {
                    startSignal.await();
                    return AccessChecker.getInstance();
                }));
            }
            startSignal.countDown(); 

            Set<AccessChecker> instances = new HashSet<>();
            for (Future<AccessChecker> future : futures) {
                instances.add(future.get());
            }

            assertEquals(1, instances.size());
        } finally {
            executor.shutdown();
        }
    }
}