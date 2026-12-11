// Problem: Codeforces 1355D (1355/D)
// https://codeforces.com/contest/1355/problem/D
#include<bits/stdc++.h>

using namespace std;

typedef long long ll; 
typedef long long ull; 
typedef pair<ll,ll> pll;
typedef vector<int> vi;
typedef vector<ll> vl;

auto cmp = [](pll p1, pll p2) {
    return p1.first + p1.second - p2.first - p2.second;
};

priority_queue<pll, vector<pll>, decltype(cmp)> pq(cmp);

int main() {
    int n, s;
    cin >> n >> s;

    if (n == s) {
        cout << "NO" << endl;
        return 0;
    }
    if (n == 1) {
        cout << "YES" << endl;
        cout << s << endl;
        cout << "1" << endl;
        return 0;
    }
    if (n - 1 >= (s - 1) - (n - 1)) {
        cout << "NO" << endl;
        return 0;
    }
    cout << "YES" << endl;
    for (int i = 1 ; i < n; ++i) {
        cout << 1 << " ";
    }
    cout << s - n + 1 << endl;
    cout << s - n << endl;

    return 0;
}
