package com.budgetapproval

import grails.gorm.annotation.Entity

@Entity
class BaRequest {

    String id = UUID.randomUUID().toString()
    MasterDepartment department
    Integer requestAmount
    String purpose
    BaStatus baStatus
    String requestedBy
    Date requestedOn
    String approvedBy
    Date approvedOn
    String status

    Date dateCreated   // auto-filled by GORM
    Date lastUpdated   // auto-filled by GORM

    static mapping = {
        table "ba_request"
        id column: "ba_request_pk", generator: "uuid"
        department column: "department_pk"
        requestAmount column: "request_amount"
        purpose column: "purpose"
        baStatus column: "ba_status", enumType: "string"
        requestedBy column: "requested_by"
        requestedOn column: "requested_on"
        approvedBy column: "approved_by"
        approvedOn column: "approved_on"
        status column: "status"
        dateCreated column: "created_on"
        lastUpdated column: "updated_on"
    }

    static constraints = {
        requestAmount nullable: false, min: 1
        purpose nullable: false, maxSize: 500
        baStatus nullable: false
        requestedBy nullable: false
        requestedOn nullable: false
        approvedBy nullable: true
        approvedOn nullable: true
        status nullable: true, maxSize: 5
    }

    enum BaStatus {
        PENDING, APPROVED, REJECTED
    }
}
