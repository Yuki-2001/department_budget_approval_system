package com.budgetapproval
import grails.gorm.annotation.Entity

@Entity
class MasterDepartment {

    String departmentPk = UUID.randomUUID().toString()
    String departmentName
    Integer yearlyBudget
    Integer currentBudget
    String createdBy
    Date createdOn = new Date()
    String updatedBy
    Date updatedOn
    String status

    static mapping = {
        table 'master_department'
        id name: 'departmentPk', generator: 'assigned'  // map id to departmentPk
        departmentName column: 'deparment_name'        // note typo in table → "deparment_name"
        yearlyBudget column: 'yearly_budget'
        currentBudget column: 'current_budget'
        createdBy column: 'created_by'
        createdOn column: 'created_on'
        updatedBy column: 'updated_by'
        updatedOn column: 'updated_on'
        status column: 'status'
    }

    static constraints = {
        departmentPk maxSize: 36, nullable: false
        departmentName maxSize: 100, blank: false
        yearlyBudget nullable: false, min: 0
        currentBudget nullable: false, min: 0
        createdBy maxSize: 36, blank: false
        createdOn nullable: false
        updatedBy maxSize: 36, nullable: true
        updatedOn nullable: true
        status maxSize: 5, blank: false
    }
}
