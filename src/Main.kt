
fun main() {
    print("Введите строку: ")
    val input = readLine() ?: return

    val result = StringBuilder()

    var count = 1
    for (i in 1..input.lastIndex) {
        if (input[i] == input[i - 1]) {
            count++
        }
        else {
            result.append(input[i - 1])
            if (count > 1) result.append(count)
            count = 1
        }
    }
    // добавляем последний символ
    result.append(input.last())
    if (count > 1) result.append(count)

    println("Результат: $result")
}