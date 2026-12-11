// Problem: Codeforces 1347D (1347/D)
// https://codeforces.com/contest/1347/problem/D
import java.lang.Integer.max
import java.lang.Integer.min
import java.util.HashSet

private fun readln() = readLine()!!
private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map{ it.toInt() }

fun main()
{
    var n = readInt()
    while(n-- > 0) {
        var trash = readInt()
        var candles = readInts()

        var a = 0; var b = candles.size - 1
        var totalA = 0; var totalB = 0;
        var last = 1; var count = 0;
        var turns = 0;

        var turn = true
        while (a <= b) {
            if (turn) {
                totalA += candles[a]
                count += candles[a++]
            } else {
                totalB += candles[b]
                count += candles[b--]
            }
            if (count >= last){
                last = count + 1
                count = 0
                turn = !turn
                turns++
            }
        }
        if (count > 0) turns++
        println("%d %d %d".format(turns, totalA, totalB))
    }
}