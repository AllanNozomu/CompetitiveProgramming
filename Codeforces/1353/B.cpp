// Problem: Codeforces 1353B (1353/B)
// https://codeforces.com/contest/1353/problem/B
#include<bits/stdc++.h>

using namespace std;

typedef long long ll; 
typedef pair<ll,ll> pll;


int main() {
    int cases;
    cin >> cases;
    while(cases--) {
        int n, m;
        cin >> n >> m;
        vector<ll> v1 = vector<ll>(n);
        vector<ll> v2 = vector<ll>(n);

        for (int i = 0 ; i < n; ++i){
            cin >> v1[i];
        }
        for (int i = 0 ; i < n; ++i){
            cin >> v2[i];
        }
        sort(v1.begin(), v1.end());
        sort(v2.rbegin(), v2.rend());

        for (int i = 0; i < m; ++i){
            if (v1[i] < v2[i]){
                v1[i] = v2[i];
            }
        }
        ll sum = 0;
        for (auto num : v1)
            sum += num;
        cout << sum << endl;
    }
    return 0;
}
