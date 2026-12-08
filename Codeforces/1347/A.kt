private fun readln() = readLine()!!
private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map{ it.toInt() }

fun main()
{
    var n = readInt()
    while(n > 0) {
        val (a,b) = readInts()
        println(a+b)
        n--;
    }
}