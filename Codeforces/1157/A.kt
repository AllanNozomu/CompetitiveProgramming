// Problem: Codeforces 1157A (1157/A)
// https://codeforces.com/contest/1157/problem/A
private fun readln() = readLine()!!
private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map{ it.toInt() }

tailrec fun removeZeros(x : Int): Int =
    if (x % 10 != 0) x else removeZeros(x / 10)

fun main()
{
    var n = readInt()
    val visited = HashSet<Int>()
    while(visited.add(n)) {
        n = removeZeros(n + 1);
    }
    println(visited.size);
}