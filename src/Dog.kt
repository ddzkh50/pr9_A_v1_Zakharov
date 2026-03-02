open class Dog(
    var name: String,
    var poroda: String,
    var rost: Int,
    var color: String,
    var ves: Int,
    var har: String
) {
    open fun Info() {
        println(
            "Кличка - $name, порода - $poroda, рост - $rost" +
                    "окрас - $color, вес - $ves, характер - $har"
        )
    }

    open fun ChangeName(newName: String) {
        name = newName
    }

    open fun DogGrow(newVes: Int) {
        ves += newVes
    }
}