// Problem: Codeforces 1355A (1355/A)
// https://codeforces.com/contest/1355/problem/A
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
        ull n, k;
        cin >> n >> k;

        while (--k) {
            vector<int> v(10);
            ull bkp = n;
            while(bkp > 0) {
                v[bkp % 10]++;
                bkp /= 10;
            }
            int i1 = -1, i2 = -2;
            for (int i = 9; i >= 0 && i1 < 0; i--){
                if (v[i]) {
                    i1 = i;
                }
            }
            for (int i = 0; i <= 9 && i2 < 0; i++){
                if (v[i]) {
                    i2 = i;
                }
            }
            if (i1 * i2 == 0) {
                break;
            }
            n += i1 * i2;
        }
        cout << n << endl;
    }
    return 0;
}
