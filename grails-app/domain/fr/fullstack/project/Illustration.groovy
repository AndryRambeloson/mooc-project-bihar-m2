package fr.fullstack.project

class Illustration {

    String filename

    static belongsTo = [ad: Annonce]

    static constraints = {
        filename blank: false, nullable: false
    }
}
