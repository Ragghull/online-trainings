package com.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

// Checks that the getter gives back the saved value
public class CloudAccountTest {

    @Test
    void providerIsSaved() {
        CloudAccount account = new CloudAccount(1, "AWS", "my-account");
        String result = account.getProvider();
        assertEquals("AWS", result);   // expected value first, then the real value
    }
}
