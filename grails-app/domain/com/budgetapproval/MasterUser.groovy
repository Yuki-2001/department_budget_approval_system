package com.budgetapproval

import grails.gorm.annotation.Entity
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder

@Entity
class MasterUser {

    String id         
    String userName      
    String email
    String password
    String role
    String createdBy
    Date createdOn
    String updatedBy
    Date updatedOn
    String status

    static mapping = {
        table "master_user"
        id column: "user_pk", generator: "assigned"
        userName column: "user_name"
        email column: "email"
        password column: "password"
        role column: "role"
        createdBy column: "created_by"
        createdOn column: "created_on"
        updatedBy column: "updated_by"
        updatedOn column: "updated_on"
        status column: "status"
    }

    static constraints = {
        userName blank: false
        email blank: false, unique: true, email: true
        password blank: false
        role blank: false
        createdBy blank: false
        createdOn nullable: false
        updatedBy nullable: true
        updatedOn nullable: true
        status blank: false, inList: ["A","I"]  
    }

    def beforeInsert() {
        encodePassword()
        if (!id) {
            id = UUID.randomUUID().toString()
        }
    }

    def beforeUpdate() {
        if (isDirty('password')) {
            encodePassword()
        }
    }

    protected void encodePassword() {
        password = new BCryptPasswordEncoder().encode(password)
    }
}
