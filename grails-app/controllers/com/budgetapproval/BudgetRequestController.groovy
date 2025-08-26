package com.budgetapproval

import grails.converters.JSON

class BudgetRequestController {

    BudgetRequestService budgetRequestService

    def raiseRequest() {
        def user = request.getAttribute("loggedInUser")
        def payload = request.JSON

        try {
            def result = budgetRequestService.raiseBudgetRequest(
                user,
                payload.departmentPk,
                payload.requestBudget,
                payload.purpose
            )
            render([message: "Request raised successfully", requestId: result.id] as JSON)
        } catch (IllegalArgumentException e) {
            render(status: 400, [error: e.message] as JSON)
        } catch (Exception e) {
            render(status: 500, [error: "Internal server error - "+e.message] as JSON)
        }
    }
}
