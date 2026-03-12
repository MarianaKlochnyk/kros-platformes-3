import java.util.*
import kotlin.math.log10

fun main() {

    val scanner = Scanner(System.`in`)

    println("Введіть межі для x")
    val a = scanner.nextDouble()
    val b = scanner.nextDouble()

    val hx = (b - a) / 7

    println("Введіть межі для y")
    val c = scanner.nextDouble()
    val d = scanner.nextDouble()

    val hy = (d - c) / 7

    var y = c

    print(" y/x ")

    for (i in 0..7) {
        System.out.printf("%8.2f", a + hx * i)
    }

    println()

    for (i in 0..7) {

        System.out.printf("%5.2f", y)

        var x = a

        for (j in 0..7) {

            val u = 5 * log10(x + y)

            System.out.printf("%8.2f", u)

            x += hx
        }

        println()

        y += hy
    }
}