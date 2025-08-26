package com.budgetapproval

import grails.converters.JSON
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder

class AuthController {

    AuthService authService

    static responseFormats = ['json']
    static allowedMethods = [login: "POST"]

    def login() {
        def body = request.JSON
        def user = MasterUser.findByEmailAndStatus(body.email, "A")  

        if (!user) {
            render(status: 401, [error: 'User Not Found'] as JSON)
            return
        }

        def passwordEncoder = new BCryptPasswordEncoder()
        if (!passwordEncoder.matches(body.password, user.password)) {
            render(status: 401, [error: "Invalid Password"] as JSON)
            return
        }

        def token = authService.generateToken(user)
        render([token: token, role: user.role, userId: user.id, userName: user.userName] as JSON)
    }
}
