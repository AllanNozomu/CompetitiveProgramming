// Problem: Codeforces 1353A (1353/A)
// https://codeforces.com/contest/1353/problem/A
#include<bits/stdc++.h>

using namespace std;

typedef long long ll; 
typedef pair<ll,ll> pll;


int main() {
    int cases;
    cin >> cases;
    while(cases--) {
        ll n, m;
        cin >> n >> m;

        if (n == 1 || n == 0)
            cout << 0 << endl;
        else {
           if (n == 2)
              cout << m << endl;
           else
              cout << m * 2 << endl; 

        }
    }
    return 0;
}
