class Box<A, B, C>(val first: A, val second: B, val third: C) {

    fun sumOfNumbers(): Double {
        var sum = 0.0
        for (item in listOf<Any?>(first, second, third)) {
            if (item is Number) {
                sum += item.toDouble()
            }
        }
        return sum
    }
}

fun main() {
    val box1 = Box<String, Int, Float>("Первая коробка", 10, 1.5f)
    val box2 = Box<String, Int, Float>("Вторая коробка", 20, 2.5f)
    val box3 = Box<String, Int, Float>("Третья коробка", 30, 3.0f)

    val total = box1.sumOfNumbers() + box2.sumOfNumbers() + box3.sumOfNumbers()
    println("Сумма всех чисел в коробках: $total")
}