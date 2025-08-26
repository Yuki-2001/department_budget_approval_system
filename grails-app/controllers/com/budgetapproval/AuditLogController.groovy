package com.budgetapproval

import grails.converters.JSON

class AuditLogController {

    AuditLogService auditLogService

    // GET /api/audit-logs?entityType=BudgetRequest
    def list() {
        def entityType = params.entityType
        if (!entityType) {
            render(status: 400, text: [error: 'entityType parameter is required'] as JSON)
            return
        }

        def logs = auditLogService.listLogs(entityType) ?: []
        render logs as JSON
    }

}
