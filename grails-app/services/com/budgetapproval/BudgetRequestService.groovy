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

        // 2. Check current budget availability
        if (requestBudget > dept.currentBudget) {
            throw new IllegalArgumentException('Requested budget exceeds available current budget')
        }

        // 3. Check yearly budget limit (not more than 10%)
        def maxAllowed = (int) (dept.yearlyBudget * 0.1)
        if (requestBudget > maxAllowed) {
            throw new IllegalArgumentException('Request exceeds 10% of yearly allocation')
        }

        // 4. Check purpose within 7 days for same department
        def sevenDaysAgo
        use(TimeCategory) {
            sevenDaysAgo = new Date() - 7.days
        }
        def existing = BaRequest.findAllByDepartmentAndPurposeAndRequestedByAndDateCreatedGreaterThan(
                dept, purpose, user, sevenDaysAgo
        )
        if (existing) {
            throw new IllegalArgumentException('Duplicate purpose within 7 days for same department')
        }

        def curentDateTime
        use(TimeCategory) {
            curentDateTime = new Date()
        }

        // 5. Save request
        def request = new BaRequest(
                id: UUID.randomUUID().toString(),
                department: dept,
                requestAmount: requestBudget,
                purpose: purpose,
                baStatus: BaRequest.BaStatus.PENDING,
                requestedBy: user.userId,
                requestedOn: curentDateTime,
                status: "A"
        )

        request.save(flush: true, failOnError: true)
        if (!request.validate()) {
            throw new IllegalArgumentException("Validation failed: ${request.errors}")
        }
    }

    def getPendingRequests() {
        // Fetch all requests with PENDING status
        return BaRequest.findAllByBaStatus(BaRequest.BaStatus.PENDING)
    }

    def approveRequest(String id, manager) {
        def request = BaRequest.get(id)
        if (!request) {
            throw new IllegalArgumentException("Budget request not found")
        }
        if (request.baStatus != BaRequest.BaStatus.PENDING) {
            throw new IllegalArgumentException("Only pending requests can be approved")
        }

        request.baStatus = BaRequest.BaStatus.APPROVED
        request.approvedBy = manager.userId
        request.approvedOn = new Date()
        request.save(flush: true, failOnError: true)

        def dept= request.department
       
        new Audit(
            auditPk: UUID.randomUUID().toString(),
            changedBy: manager.userId,
            changeOn: curentDateTime,
            entityType: Audit.Entity.BUDGET_REQUEST,
            departmentPk: departmentPk,
            oldValue: dept.currentBudget,
            newValue: dept.currentBudget - request.requestAmount,
            status: 'A'
        ).save(flush: true, failOnError: true)

        dept.currentBudget = dept.currentBudget - request.requestAmount
        dept.save(flush: true, failOnError: true)
        
        return request
    }

    def rejectRequest(String id, manager) {
        def request = BaRequest.get(id)
        if (!request) {
            throw new IllegalArgumentException("Budget request not found")
        }
        if (request.baStatus != BaRequest.BaStatus.PENDING) {
            throw new IllegalArgumentException("Only pending requests can be rejected")
        }

        request.baStatus = BaRequest.BaStatus.REJECTED
        request.approvedBy = manager.userId
        request.approvedOn = new Date()
        request.save(flush: true, failOnError: true)

        return request
    }

}
