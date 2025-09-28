fun main() {
    print("Введите натуральное число: ")
    val input = readLine() ?: return
    val number = input.toIntOrNull()

    if (number == null  || number <=0){
        println("Ошибка: нужно ввести натуральное число (>0)")
        return
    }
    val  binary = Integer.toBinaryString(number)
    println("В двоичной системе $binary")


}