package com.softwareimprovementgroup.plugins.sigrid.models

// Mirrors the auth API's GET /rest/auth/api/user-capabilities/{customer}/{system}: admins get isAdmin, others a role.
data class UserCapabilitiesResponse(val role: String?, val isAdmin: Boolean?) {
    // Only an explicit Viewer is read-only; anything unknown stays editable since the backend enforces it anyway.
    val canEditFindings: Boolean get() = !role.equals("VIEWER", ignoreCase = true)
}
