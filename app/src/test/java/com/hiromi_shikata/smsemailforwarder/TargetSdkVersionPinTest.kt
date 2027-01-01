package com.hiromi_shikata.smsemailforwarder

import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File
import java.util.Properties

class TargetSdkVersionPinTest {

    @Test
    fun `targetSdkVersion stays pinned to 36`() {
        val properties = Properties()
        File("../gradle.properties").inputStream().use(properties::load)

        assertEquals(
            "targetSdkVersion must stay 36 because targetSdkVersion 37 makes one-time-code SMS withheld for three hours on Android 17 (the SMS broadcast is withheld and SMS provider queries are filtered), so forwarding of those codes stops.",
            "36",
            properties.getProperty("targetSdkVersion"),
        )
    }
}
