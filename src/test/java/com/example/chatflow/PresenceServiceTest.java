package com.example.chatflow;
import static org.junit.jupiter.api.Assertions.*;

import com.example.chatflow.service.PresenceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class PresenceServiceTest {
    private PresenceService presenceService;

    @Test
    void firstConnectionShouldReturnTrue() {
        boolean result = presenceService.userConnected("ann", "session-1");
        assertTrue(result);
    }
    @Test
    void secondConnectionShouldReturnFalse() {
        presenceService.userConnected("ann", "session-1");
        boolean result = presenceService.userConnected("ann", "session-2");
        assertFalse(result);
    }

    @Test
    void closingOneOfTwoConnectionsShouldReturnFalse() {
        presenceService.userConnected("ann", "session-1");
        presenceService.userConnected("ann", "session-2");
        boolean result = presenceService.userDisconnected("ann", "session-2");
        assertFalse(result);
    }
    @Test
    void closingLastSessionShouldReturnTrue() {
        presenceService.userConnected("ann", "session-1");
        boolean result = presenceService.userDisconnected("ann", "session-1");
        assertTrue(result);
    }

    @Test
    void disconnectingUnknownUserShouldReturnFalse(){
        presenceService.userConnected("ann", "session-1");
        boolean result = presenceService.userDisconnected("anny", "session-1");
        assertFalse(result);
    }


    @BeforeEach
    void setUp() {
        presenceService = new PresenceService();

    }



}

