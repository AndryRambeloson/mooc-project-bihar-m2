package mooc_project

import grails.converters.JSON
import grails.converters.XML

class ApiController {

    // Annonce singleton
    // /api/annonce/{id}
    def annonce(){
        switch (request.getMethod()){
            case "GET":
                // 1. vérifier si l'id est bien fourni
                if(!params.id)
                    return response.status = 400
                // 2. charger l'instance correspondante et vérifier qu'elle existe
                def annonceInstance = Annonce.get(params.id)
                if(!annonceInstance) {
                    return response.status = 404
                }
                // 3. Sérialiser l'instance récupérée à l'appelant
                response.withFormat {
                    xml { render annonceInstance as XML }
                    json { render annonceInstance as JSON }
                }
                break
            case "PUT":
                // 1. vérifier si l'id est bien fourni
                if(!params.id)
                    return response.status = 400

                // 2. charger l'instance correspondante et vérifier qu'elle existe
                def annonceInstance = Annonce.get(params.id)
                if(!annonceInstance) {
                    return response.status = 404
                }

                // 3. Mettre à jour l'annonce avec les données reçues
                try {
                    annonceInstance.properties = request.JSON
                    if(annonceInstance.save(flush: true)) {
                        response.withFormat {
                            xml { render annonceInstance as XML }
                            json { render annonceInstance as JSON }
                        }
                    } else {
                        return response.status = 422 // Unprocessable Entity
                    }
                } catch (Exception e) {
                    return response.status = 400
                }
                break
            case "PATCH":
                // 1. vérifier si l'id est bien fourni
                if(!params.id)
                    return response.status = 400

                // 2. charger l'instance correspondante et vérifier qu'elle existe
                def annonceInstance = Annonce.get(params.id)
                if(!annonceInstance) {
                    return response.status = 404
                }

                // 3. Mettre à jour partiellement l'annonce
                try {
                    def data = request.JSON
                    data.each { key, value ->
                        if(annonceInstance.hasProperty(key) && key != "id") {
                            annonceInstance."$key" = value
                        }
                    }

                    if(annonceInstance.save(flush: true)) {
                        response.withFormat {
                            xml { render annonceInstance as XML }
                            json { render annonceInstance as JSON }
                        }
                    } else {
                        return response.status = 422
                    }
                } catch (Exception e) {
                    return response.status = 400
                }
                break
            case "DELETE":
                // 1. vérifier si l'id est bien fourni
                if(!params.id)
                    return response.status = 400

                // 2. charger l'instance correspondante et vérifier qu'elle existe
                def annonceInstance = Annonce.get(params.id)
                if(!annonceInstance) {
                    return response.status = 404
                }

                // 3. Supprimer l'annonce
                try {
                    annonceInstance.delete(flush: true)
                    return response.status = 204 // No Content
                } catch (Exception e) {
                    return response.status = 500
                }
                break
            default:
                return response.status = 405
                break
        }
    }

    // Liste d'annonces
    def annonces() {
        switch (request.getMethod()) {
            case "GET":
                def annonceList = Annonce.list()
                response.withFormat {
                    xml { render annonceList as XML}
                    json { render annonceList as JSON}
                }
                break
            case "POST":
                // 1. Créer une nouvelle annonce
                try {
                    def annonceInstance = new Annonce(request.JSON)

                    if(annonceInstance.save(flush: true)) {
                        response.status = 201 // Created
                        response.withFormat {
                            xml { render annonceInstance as XML }
                            json { render annonceInstance as JSON }
                        }
                    } else {
                        return response.status = 422
                    }
                } catch (Exception e) {
                    return response.status = 400
                }
                break
            default:
                return response.status = 405
                break
        }
    }

    // Utilisateur singleton
    def user(){
        /*switch (request.getMethod()){
            case "GET":
                // 1. vérifier si l'id est bien fourni
                if(!params.id)
                    return response.status = 400
                // 2. charger l'instance correspondante et vérifier qu'elle existe
                def userInstance = User.get(params.id)
                if(!userInstance) {
                    return response.status = 404
                }
                // 3. Sérialiser l'instance récupérée à l'appelant
                response.withFormat {
                    xml { render userInstance as XML }
                    json { render userInstance as JSON }
                }
                break
            case "PUT":
                // 1. vérifier si l'id est bien fourni
                if(!params.id)
                    return response.status = 400

                // 2. charger l'instance correspondante et vérifier qu'elle existe
                def userInstance = User.get(params.id)
                if(!userInstance) {
                    return response.status = 404
                }

                // 3. Mettre à jour l'utilisateur avec les données reçues
                try {
                    userInstance.properties = request.JSON
                    if(userInstance.save(flush: true)) {
                        response.withFormat {
                            xml { render userInstance as XML }
                            json { render userInstance as JSON }
                        }
                    } else {
                        return response.status = 422
                    }
                } catch (Exception e) {
                    return response.status = 400
                }
                break
            case "PATCH":
                // 1. vérifier si l'id est bien fourni
                if(!params.id)
                    return response.status = 400

                // 2. charger l'instance correspondante et vérifier qu'elle existe
                def userInstance = User.get(params.id)
                if(!userInstance) {
                    return response.status = 404
                }

                // 3. Mettre à jour partiellement l'utilisateur
                try {
                    def data = request.JSON
                    data.each { key, value ->
                        if(userInstance.hasProperty(key) && key != "id") {
                            userInstance."$key" = value
                        }
                    }

                    if(userInstance.save(flush: true)) {
                        response.withFormat {
                            xml { render userInstance as XML }
                            json { render userInstance as JSON }
                        }
                    } else {
                        return response.status = 422
                    }
                } catch (Exception e) {
                    return response.status = 400
                }
                break
            case "DELETE":
                // 1. vérifier si l'id est bien fourni
                if(!params.id)
                    return response.status = 400

                // 2. charger l'instance correspondante et vérifier qu'elle existe
                def userInstance = User.get(params.id)
                if(!userInstance) {
                    return response.status = 404
                }

                // 3. Supprimer l'utilisateur
                try {
                    userInstance.delete(flush: true)
                    return response.status = 204 // No Content
                } catch (Exception e) {
                    return response.status = 500
                }
                break
            default:
                return response.status = 405
                break
        }*/
    }

    // Liste d'utilisateur
    def users() {
        /*switch (request.getMethod()) {
            case "GET":
                def userList = User.list()
                response.withFormat {
                    xml { render userList as XML }
                    json { render userList as JSON }
                }
                break
            case "POST":
                // 1. Créer un nouvel utilisateur
                try {
                    def userInstance = new User(request.JSON)

                    if(userInstance.save(flush: true)) {
                        response.status = 201 // Created
                        response.withFormat {
                            xml { render userInstance as XML }
                            json { render userInstance as JSON }
                        }
                    } else {
                        return response.status = 422
                    }
                } catch (Exception e) {
                    return response.status = 400
                }
                break
            default:
                return response.status = 405
                break
        }*/
    }
}