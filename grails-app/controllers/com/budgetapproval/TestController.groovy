package com.budgetapproval

import grails.converters.JSON
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder

class TestController {

    AuthService authService

    static responseFormats = ['json']
    static allowedMethods = [test: "GET"]

    def test() {
        render([message:"Authenticated"])
    }
}
