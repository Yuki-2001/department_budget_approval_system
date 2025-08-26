package com.budgetapproval

import grails.gorm.annotation.Entity

@Entity
class Audit {

    String auditPk = UUID.randomUUID().toString()
    String changedBy
    Date changeOn
    EntityType entityType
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
        entityType column: "entity_type", enumType: "string"
        departmentPk column: "department_pk"
        oldValue column: "old_value"
        newValue column: "new_value"
        status column: "status"
    }

    static constraints = {
        changedBy nullable: false, maxSize: 36
        changeOn nullable: false
        entityType nullable: false
        departmentPk nullable: false, maxSize: 36
        oldValue nullable: false
        newValue nullable: false
        status nullable: false, maxSize: 5
    }

    enum EntityType {
        BUDGET_REQUEST, CAPEX, OPEX
    }
}
