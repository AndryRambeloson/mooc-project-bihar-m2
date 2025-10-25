package mooc_project

class Illustration {

    String filename

    static belongsTo = [ad: Annonce]

    static constraints = {
        filename blank: false, nullable: false
    }
}
