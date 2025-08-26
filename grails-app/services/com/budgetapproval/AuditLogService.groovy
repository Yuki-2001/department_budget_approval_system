package com.budgetapproval

import grails.gorm.transactions.Transactional

@Transactional
class AuditLogService {

    def listLogs(String entityType) {
       
        return Audit.findAllByEntityType(entityType, [sort: "changeOn", order: "desc"])
    }

}
