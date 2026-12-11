// Problem: Codeforces 1347B (1347/B)
// https://codeforces.com/contest/1347/problem/B
import java.lang.Integer.max
import java.lang.Integer.min

private fun readln() = readLine()!!
private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map{ it.toInt() }

fun main()
{
    var n = readInt()
    while(n > 0) {
        val (a,b) = readInts();
        val (c,d) = readInts();

        if (max(a,b) == max(c,d)  && max(c,d) == min(a,b) + min(c,d)) {
            println("Yes")
        } else
            println("No")
        n--;
    }
}