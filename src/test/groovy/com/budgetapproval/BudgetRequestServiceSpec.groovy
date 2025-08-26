package com.budgetapproval

import grails.testing.services.ServiceUnitTest
import spock.lang.Specification

class BudgetRequestServiceSpec extends Specification implements ServiceUnitTest<BudgetRequestService> {

    def setup() {
        // You can mock domain classes if needed
        mockDomain(MasterDepartment)
        mockDomain(BaRequest)
    }

    void "should not allow request exceeding 10% of yearly budget"() {
        given:
        def dept = new MasterDepartment(
            departmentPk: "dept1",
            departmentName: "IT",
            yearlyBudget: 10000,
            currentBudget: 5000,
            createdBy: "admin",
            createdOn: new Date(),
            status: "A"
        )
        dept.save(flush: true)

        def user = [userId: "user1"]

        when:
        service.raiseBudgetRequest(user, dept.departmentPk, 2000, "Team outing")

        then:
        def e = thrown(IllegalArgumentException)
        e.message == "Request exceeds 10% of yearly allocation"
    }

    void "should allow request within 10% limit"() {
        given:
        def dept = new MasterDepartment(
            departmentPk: "dept2",
            departmentName: "HR",
            yearlyBudget: 10000,
            currentBudget: 5000,
            createdBy: "admin",
            createdOn: new Date(),
            status: "A"
        )
        dept.save(flush: true)

        def user = [userId: "user2"]

        when:
        def request = service.raiseBudgetRequest(user, dept.departmentPk, 500, "Office Supplies")

        then:
        request.requestAmount == 500
        request.department.departmentPk == dept.departmentPk
    }
}
