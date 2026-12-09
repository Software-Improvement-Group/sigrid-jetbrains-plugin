package com.softwareimprovementgroup.plugins.sigrid.models

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class UserCapabilitiesResponseTest {
    @Test
    fun `only viewer cannot edit`() {
        assertFalse(UserCapabilitiesResponse("VIEWER", null).canEditFindings)
        assertTrue(UserCapabilitiesResponse("CONTRIBUTOR", null).canEditFindings)
        assertTrue(UserCapabilitiesResponse("OWNER", null).canEditFindings)
        assertTrue(UserCapabilitiesResponse(null, true).canEditFindings)
    }
}
