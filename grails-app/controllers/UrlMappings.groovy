class UrlMappings {

    static mappings = {
        "/api/login"(controller: "auth", action: "login", method: "POST")
        "/api/test"(controller: "test", action: "test", method: "GET")
        "/api/budget-request"(controller: "budgetRequest", action: "raiseRequest", method: "POST")
        "/api/budget-request/pending"(controller: "budgetRequest", action: "pending", method: "GET")
        "/api/budget-request/$id/approve"(controller: "budgetRequest", action: "approve", method: "PUT")
        "/api/budget-request/$id/reject"(controller: "budgetRequest", action: "reject", method: "PUT")
        "/api/audit-logs"(controller: "auditLog", action: "list", method: "GET")

        "500"(view: '/error')
        "404"(view: '/notFound')
    }
}
