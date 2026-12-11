// Problem: Codeforces 1347C (1347/C)
// https://codeforces.com/contest/1347/problem/C
import java.lang.Integer.max
import java.lang.Integer.min
import java.util.HashSet

private fun readln() = readLine()!!
private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map{ it.toInt() }

fun solve(a : Int, b : Int) : Int =
    (a % 10) * b

fun main()
{
    var n = readInt()
    while(n > 0) {
        var a = readInt()
        var count = 1
        val res = HashSet<Int>()

        while (a > 0) {
            if (solve(a, count) != 0)
                res.add(solve(a, count))
            count *= 10;
            a /= 10
        }

        println(res.size)
        res.forEach{e -> print("%d ".format(e))}
        println()

        n--;
    }
}