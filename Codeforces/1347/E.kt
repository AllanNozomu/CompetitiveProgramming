// Problem: Codeforces 1347E (1347/E)
// https://codeforces.com/contest/1347/problem/E
import java.util.*

private fun readln() = readLine()!!
private fun readInt() = readln().toInt()
private fun readStrings() = readln().split(" ")
private fun readInts() = readStrings().map{ it.toInt() }


fun main()
{
    var cases = readInt()
    while(cases-- > 0) {
        var n = readInt()

        if (n <= 3){
            println(-1);
        } else {
            var answer = "3 1 4 2"
            for (i in 5..n)
                answer = if (i % 2 == 1) "$i $answer" else "$answer $i"
            println(answer);
        }
    }
}