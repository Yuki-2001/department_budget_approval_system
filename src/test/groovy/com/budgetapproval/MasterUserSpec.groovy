package com.budgetapproval

import grails.testing.gorm.DomainUnitTest
import spock.lang.Specification

class MasterUserSpec extends Specification implements DomainUnitTest<MasterUser> {

     void "test domain constraints"() {
        when:
        MasterUser domain = new MasterUser()
        //TODO: Set domain props here

        then:
        domain.validate()
     }
}
