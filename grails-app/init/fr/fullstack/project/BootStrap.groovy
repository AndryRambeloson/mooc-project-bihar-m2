package fr.fullstack.project

import java.time.LocalDate

class BootStrap {

    def init = { servletContext ->

        def adminRole = new Role(authority: "ROLE_ADMIN").save()
        def clientRole = new Role(authority: "ROLE_CLIENT").save()

        def admin = new User(username: "admin", password: "admin").save()

        UserRole.create(admin, adminRole)

        ["Greg", "Guillaume", "Bob"].each {
            def username ->
                def userInstance = new User(username: username, password: "password")
                (1..5).each {
                    def index ->
                        def annonceInstance = new Annonce(title: "title $username $index", testDate: LocalDate.now(), description: "Nice description", price: 5 * index, status: Boolean.TRUE)
                        (1..3).each {
                            def illustration ->
                                annonceInstance.addToIllustrations(new Illustration(filename: "$username-$index-$illustration-.png"))
                        }
                        userInstance.addToAnnonces(annonceInstance)
                        userInstance.save()
                }

                UserRole.create(userInstance, clientRole)

                UserRole.withSession {
                    it.flush()
                    it.clear()
                }
        }
    }
    def destroy = {
    }
}
