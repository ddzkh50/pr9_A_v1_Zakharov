fun main()
{
    try {
        println("Сколько собак создать")
        val n = readln().toInt()
        val dogs = Array(n) {
            println("Введите в каждую строчку: кличку, породу, рост, корас, вес, характер")
            val tempName = readln()
            val tempPoroda = readln()
            val tempRost = readln().toInt()
            val tempOkras = readln()
            val tempVes = readln().toInt()
            val tempharakter = readln()

            Dog(tempName, tempPoroda, tempRost, tempOkras, tempVes, tempharakter)
        }
        println("Список собак")
        for (dog in dogs) {
            dog.Info()
        }
        var str: String = ""
        var i: Int
        while (true) {
            println("1 - сделать собку крупнее, 2 - Сменить имя")
            str = readln()
            println("Введите какую собку выбрать")
            i = readln()!!.toInt()
            when (str) {
                "1" -> {
                    dogs[i].DogGrow(readln()!!.toInt())
                }
                "2" -> {
                    dogs[i].ChangeName(readln())
                }
                else -> {
                    println("Неправильный ввод");
                    break
                }
            }
        }
        println("Введите в каждую строчку: кличку, породу, рост, корас, вес, характер, работу")
        val policeDog = ServiceDog(
            readln(),
            readln(),
            readln().toInt(),
            readln(),
            readln().toInt(),
            readln(),
            readln()
        )
        policeDog.Info()
    } catch (e: Exception){}
}