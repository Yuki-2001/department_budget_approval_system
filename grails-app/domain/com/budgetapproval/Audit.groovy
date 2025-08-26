package com.budgetapproval

import grails.gorm.annotation.Entity

@Entity
class Audit {

    String auditPk = UUID.randomUUID().toString()
    String changedBy
    Date changeOn
    Action action
    String departmentPk
    Integer oldValue
    Integer newValue
    String status

    static mapping = {
        table "ba_audit"
        id name: "auditPk", generator: "assigned"
        version false
        auditPk column: "audit_pk", sqlType: "varchar(36)"
        changedBy column: "changed_by"
        changeOn column: "change_on"
        action column: "action", enumType: "string"
        departmentPk column: "department_pk"
        oldValue column: "old_value"
        newValue column: "new_value"
        status column: "status"
    }

    static constraints = {
        changedBy nullable: false, maxSize: 36
        changeOn nullable: false
        action nullable: false
        departmentPk nullable: false, maxSize: 36
        oldValue nullable: false
        newValue nullable: false
        status nullable: false, maxSize: 5
    }

    enum Action {
        BUDGET_REQUEST, BUDGET_APPROVAL
    }
}
