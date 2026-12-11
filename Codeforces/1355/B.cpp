// Problem: Codeforces 1355B (1355/B)
// https://codeforces.com/contest/1355/problem/B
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
    int cases;
    cin >> cases;

    while(cases--) {
        int n;
        cin >> n;
        vector<int> e(n);
        for (int i = 0; i < n; ++i){
            cin >> e[i];
        }
        sort(e.begin(), e.end());
        int groups = 0;

        int cont = 0;
        int bigger = 0;

        for (auto x : e) {
            cont++;
            bigger = max(bigger, x);
            if (bigger <= cont) {
                groups++;
                cont = 0;
            }
        }
        cout << groups << endl;
    }
    return 0;
}
