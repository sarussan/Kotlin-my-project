import kotlin.time.measureTime

fun main(){
    print("Введите 2 числа и Операцию: ")
    val input = readLine() ?: return

    val parts = input.split(" ")
    if (parts.size !=3) {
        println("Нужно ввести в формате Число1 Число2 Операцию")
        return
    }
    val num1 = parts[0].toDouble()
    val num2 = parts[1].toDouble()
    val op = parts[2]

    if (num1 == null || num2 == null) {
        println("Ошибка")
        return
    }
    val result = when (op){
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        "/" ->{
        if (num2 == 0.0) {
println("Ошика")
                return
            }
                num1 / num2

            }
        else -> {

            ("Ошибка неизвестная операция")
            return
        }
    }
    println("Результат: $result")
}

