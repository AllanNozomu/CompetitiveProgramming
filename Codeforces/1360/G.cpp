// Problem: Codeforces 1360G (1360/G)
// https://codeforces.com/contest/1360/problem/G
#include<bits/stdc++.h>
#define ff first
#define ss second
#define all(v) v.begin(),v.end()
#define pb(x) push_back(x)
#define mkp(a,b) make_pair(a,b)
#define mid(l,r) (l+r)/2

using namespace std;
 
typedef long long ll; 
typedef pair<ll,ll> pll;
typedef pair<int,int> pii;
typedef vector<int> vi;
typedef vector<vi> vvi;
typedef vector<ll> vl;

auto cmp = [](pll p1, pll p2) {
    return p1.first + p1.second - p2.first - p2.second;
};
 
priority_queue<pll, vector<pll>, decltype(cmp)> pq(cmp);


void solve() {
    int n, m, a, b;
    cin >> n >> m >> a >> b;

    

    if (a && b){
        for (int off = 1; off <= a; ++off){
            
            int correct = 1;
            int offset = 0;
            int qty = 0;

            if ((off * (n - 1)) % m != m - a) continue;
            
            vvi v = vvi(n, vi(m, 0));

            for (int i = 0; i < n; ++i) {
                for (int k = offset; k < offset + a; ++k) 
                    v[i][k % m] = 1;
                offset += off;
            }

            for (int i = 0; i < m; ++i){
                int qty = 0;
                for (int j = 0; j < n; ++j){
                    qty += v[j][i];
                }
                if (qty != b) correct = 0;
            }
            if (correct) {
                cout << "YES" << endl;
                for (auto l : v) {
                    for (auto r : l) 
                        cout << r;
                    cout << endl;
                }
                return;
            }
        }
        cout << "NO" << endl;
    }
}

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	cout.tie(0);

    int cases;
    cin >> cases;
    int n = 0;
    while(cases--) {
       solve();
    }
    return 0;
}