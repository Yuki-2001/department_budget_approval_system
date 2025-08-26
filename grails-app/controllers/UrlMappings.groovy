class UrlMappings {

    static mappings = {
        "/api/login"(controller: "auth", action: "login", method: "POST")
        "/api/test"(controller: "test", action: "test", method: "GET")
        "/api/budget-request"(controller: "budgetRequest", action: "raiseRequest", method: "POST")

        "500"(view: '/error')
        "404"(view: '/notFound')
    }
}
