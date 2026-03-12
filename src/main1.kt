import kotlin.math.abs
import kotlin.math.ln
import kotlin.math.pow

fun main() {
    print("Введіть x (-1 < x < 1): ")
    val x = readLine()!!.toDouble()

    val eps = 0.00001
    var sum = 0.0
    var k = 0
    var term: Double
    var count = 0

    do {
        term = 2 * x.pow(2 * k + 1) / (2 * k + 1)
        sum += term
        count++
        k++
    } while (abs(term) >= eps)

    val exact = ln((1 + x) / (1 - x))

    println("Сума ряду: $sum")
    println("Значення через Math.log: $exact")
    println("Кількість доданків: $count")
    println("Похибка: ${abs(sum - exact)}")
}