package io.github.addoncommunity.galactifun.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LocalizationTest {

    @Test
    void translatesBuiltInUniverseObjects() {
        assertEquals("银河系", Localization.objectName("Milky Way"));
        assertEquals("火星", Localization.objectName("Mars"));
    }

    @Test
    void preservesUnknownUniverseObjectsForAddons() {
        assertEquals("Custom Planet", Localization.objectName("Custom Planet"));
    }

    @Test
    void translatesExistingDefaultLaunchMessages() {
        assertEquals("校准行星轨道", Localization.launchMessage("Aligning planets"));
    }

    @Test
    void preservesCustomLaunchMessages() {
        assertEquals("My custom message", Localization.launchMessage("My custom message"));
    }
}
