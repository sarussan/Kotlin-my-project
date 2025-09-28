fun main() {
    println("Введите строку: ")
    val input =readLine() ?: return

    val counts = mutableMapOf<Char, Int>()

    for (ch in input) {
        counts[ch] = counts.getOrDefault(ch, 0) + 1

    }
    val sorted = counts.toSortedMap()

    for ((char, count) in sorted){
        println("$char - $count")
    }
}