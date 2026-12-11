// Problem: URI / beecrowd 1026
// https://judge.beecrowd.com/pt/problems/view/1026
#include <stdio.h>
 
int main() {
    long long unsigned int a, b;
    while(scanf("%lld %lld", &a, &b) != EOF) {
        printf("%lld\n", a ^ b);
    }
 
    return 0;
}