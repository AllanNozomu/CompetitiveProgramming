// Problem: Codeforces 1353C (1353/C)
// https://codeforces.com/contest/1353/problem/C
#include<bits/stdc++.h>

using namespace std;

typedef long long ll; 
typedef pair<ll,ll> pll;
unordered_map<int,ll> res;

int main() {
    int cases;
    cin >> cases;
    ll count = 1;
    for (ll i = 3; i < 512345; i += 2){
      ll now = res[i - 2];
      now += (i * i - (i - 2) * (i - 2))*count++;
      res[i] = now;
    }

    while(cases--) {
        int n;
        cin >> n;
        cout << res[n] << endl;
    }
    return 0;
}
