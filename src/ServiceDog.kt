class ServiceDog(
    name: String,
    poroda: String,
    rost: Int,
    okras: String,
    ves: Int,
    har: String,
    var job: String
) : Dog(name, poroda, rost, okras, ves, har)
{
    override fun Info(){
        super.Info()
        println("Работа - $job")
    }
    fun work(){
        println("$name - работает $job")
    }
}