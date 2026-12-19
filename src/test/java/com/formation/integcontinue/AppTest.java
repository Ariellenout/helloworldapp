package com.formation.integcontinue;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import org.junit.jupiter.api.Test;

class AppTest {

    @Test
    void leMessageMentionneDevOps() throws IOException {
        assertTrue(App.lireMessage().contains("Hello DevOps"));
    }
}
