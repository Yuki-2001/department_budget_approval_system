package com.budgetapproval

import grails.converters.JSON

class SecurityInterceptor {

    AuthService authService

    SecurityInterceptor() {
        match(uri: '/api/**')
    }

    boolean before() {
        // Skip Public API's
        if (request.forwardURI.contains('/api/login')) {
            return true
        }

        def authHeader = request.getHeader('Authorization')

        if (!authHeader || !authHeader.startsWith('Bearer ')) {
            render(status: 401, [error: 'Missing or invalid Authorization header'] as grails.converters.JSON)
            return false
        }

        def token = authHeader.substring(7)
        def user = authService.validateToken(token)

        if (!user) {
            render(status: 401, [error: 'Invalid or expired token'] as grails.converters.JSON)
            return false
        }

        def uri = request.forwardURI

        // List of protected endpoints
        def protectedEndpoints = [
            '/api/test',
            '/api/budget-request/pending',
            "/api/budget-request/${params.id}/approve",
            "/api/budget-request/${params.id}/reject"
        ]

        // Check if current request matches any protected endpoint
        if (protectedEndpoints.any { uri.contains(it) } && user.role != 'MANAGER') {
            render(status: 403, text: [error: 'Access denied: MANAGER only'] as JSON)
            return false
    }

        // if (request.forwardURI.contains("/api/test2") && user.role != "USER") {
        //     render(status: 403, [error: "Access denied: USER only"] as JSON)
        //     return false
        // }

        // Attach user info for controller usage
        request.setAttribute('loggedInUser', user)
        return true
}

}
