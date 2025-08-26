package com.budgetapproval

import grails.gorm.transactions.Transactional
import groovy.time.TimeCategory

@Transactional
class BudgetRequestService {

    def raiseBudgetRequest(user, String departmentPk, Integer requestBudget, String purpose) {
        // 1. Check department exists
        def dept = MasterDepartment.findByDepartmentPk(departmentPk)
        if (!dept) {
            throw new IllegalArgumentException('Department not found')
        }

        // // 2. Check current budget availability
        // if (requestBudget > dept.currentBudget) {
        //     throw new IllegalArgumentException('Requested budget exceeds available current budget')
        // }

        // // 3. Check yearly budget limit (not more than 10%)
        // def maxAllowed = (int) (dept.yearlyBudget * 0.1)
        // if (requestBudget > maxAllowed) {
        //     throw new IllegalArgumentException('Request exceeds 10% of yearly allocation')
        // }

        // // 4. Check purpose within 7 days for same department
        // def sevenDaysAgo
        // use(TimeCategory) {
        //     sevenDaysAgo = new Date() - 7.days
        // }
        // def existing = BaRequest.findAllByDepartmentAndPurposeAndRequestedByAndDateCreatedGreaterThan(
        //         dept, purpose, user, sevenDaysAgo
        // )
        // if (existing) {
        //     throw new IllegalArgumentException('Duplicate purpose within 7 days for same department')
        // }

        def curentDateTime
        use(TimeCategory) {
            curentDateTime = new Date()
        }

        // 5. Save request
        // def request = new BaRequest(
        //         id: UUID.randomUUID().toString(),
        //         department: dept,
        //         requestAmount: requestBudget,
        //         purpose: purpose,
        //         baStatus: BaRequest.BaStatus.PENDING,
        //         requestedBy: user.userId,
        //         requestedOn: curentDateTime
        // )
        // request.save(flush: true, failOnError: true)
        // if (!request.validate()) {
        //     throw new IllegalArgumentException("Validation failed: ${request.errors}")
        // }

        // dept.currentBudget = dept.currentBudget - requestBudget
        // dept.save(flush: true, failOnError: true)
        // return request

        def request = new BaRequest(
                id: "ddsf",
                department: dept,
                requestAmount: 1000,
                purpose: "purpose",
                baStatus: BaRequest.BaStatus.PENDING,
                requestedBy: user.userId,
                requestedOn: curentDateTime
        )
        request.save(flush: true, failOnError: true)
        return request
    }

}
