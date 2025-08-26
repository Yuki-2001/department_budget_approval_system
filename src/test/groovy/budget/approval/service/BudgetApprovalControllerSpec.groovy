package budget.approval.service

import grails.testing.web.controllers.ControllerUnitTest
import spock.lang.Specification

class BudgetApprovalControllerSpec extends Specification implements ControllerUnitTest<BudgetApprovalController> {

     void "test index action"() {
        when:
        controller.index()

        then:
        status == 200

     }
}
