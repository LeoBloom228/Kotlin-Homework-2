fun main() {
    // Задание 1. Создать переменные всех пройденных типов данных и инициализировать их значения.
    val byteValue: Byte = 100
    val shortValue: Short = 30000
    val intValue: Int = 2_000_000
    val longValue: Long = 9_000_000_000L
    val floatValue: Float = 3.14f
    val doubleValue: Double = 2.718281828
    val booleanValue: Boolean = true
    val charValue: Char = 'K'
    val stringValue: String = "Kotlin"

    println("$byteValue $shortValue $intValue $longValue")
    println("$floatValue $doubleValue $booleanValue $charValue $stringValue")

    // Проверка методов
    greet("Лёня")                  // Задание 2
    println(isNegative(-5))        // Задание 3  true
    println(isNegative(7))         // Задание 3  false
    printSign(-5)                  // Задание 4
    printSign(7)
    printMultiplesOfThree()        // Задание 5
}

// Задание 2. Написать метод, которому в качестве параметра передается строка, обозначающая имя. Метод должен вывести в консоль сообщение «Привет, указанное_имя!».
fun greet(name: String) {
    println("Привет, $name!")
}

// Задание 3 Написать метод, которому в качестве параметра передается целое число. Метод должен вернуть true, если число отрицательное, и вернуть false если положительное.
fun isNegative(number: Int): Boolean {
    return number < 0
}

// Задание 4. Написать метод, которому в качестве параметра передается целое число, метод должен напечатать в консоль, положительное ли число передали или отрицательное.
fun printSign(number: Int) {
    if (number > 0) {
        println("Число положительное")
    } else if (number < 0) {
        println("Число отрицательное")
    } else {
        println("Число равно нулю")
    }
}

// Задание 5 Написать метод, который выводит последовательность чисел от 1000 до 0, кратных 3.
fun printMultiplesOfThree() {
    for (i in 1000 downTo 0) {
        if (i % 3 == 0) {
            println(i)
        }
    }
}