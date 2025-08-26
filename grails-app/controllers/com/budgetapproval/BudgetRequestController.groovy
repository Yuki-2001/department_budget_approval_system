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

    def pending() {
        try {
            def pendingRequests = budgetRequestService.getPendingRequests()
            render pendingRequests as JSON
        } catch (Exception e) {
            render(status: 500, text: [error: "Internal server error: ${e.message}"] as JSON)
        }
    }

    def approve(String id) {
        try {
            def user = request.getAttribute("loggedInUser")
            def result = budgetRequestService.approveRequest(id, user)
            render(result as JSON)
        } catch (IllegalArgumentException e) {
            render(status: 400, text: [error: e.message] as JSON)
        } catch (Exception e) {
            render(status: 500, text: [error: "Internal server error: ${e.message}"] as JSON)
        }
    }

    def reject(String id) {
        try {
            def user = request.getAttribute("loggedInUser")
            def result = budgetRequestService.rejectRequest(id, user)
            render(result as JSON)
        } catch (IllegalArgumentException e) {
            render(status: 400, text: [error: e.message] as JSON)
        } catch (Exception e) {
            render(status: 500, text: [error: "Internal server error: ${e.message}"] as JSON)
        }
    }
}
