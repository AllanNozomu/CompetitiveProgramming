// Problem: Codeforces 1360F (1360/F)
// https://codeforces.com/contest/1360/problem/F
#include<bits/stdc++.h>
#define ff first
#define ss second
#define all(v) v.begin(),v.end()
#define pb(x) push_back(x)
#define mkp(a,b) make_pair(a,b)
#define mid(l,r) (l+r)/2

using namespace std;
 
typedef long long ll;
typedef pair<ll, ll> pll;
typedef pair<int, int> pii;
typedef vector<int> vi;
typedef vector<ll> vl;
typedef vector<pii> vii;
typedef vector<vector<int>> vvi;
typedef vector<string> vs;

auto cmp = [](pll p1, pll p2) {
    return p1.first + p1.second - p2.first - p2.second;
};
 
priority_queue<pll, vector<pll>, decltype(cmp)> pq(cmp);

int compare(string& s1, string& s2){
    int qty = 0;
    for (int i = 0 ; i < s1.size() && qty <= 1; ++i){
        if (s1[i] != s2[i]) qty++;
    }
    return qty <= 1;
}
 
void solve() {
    int n, m;
    cin >> n >> m;

    vs strs = vs(n);
    for (int i = 0; i < n; ++i){
        cin >> strs[i];
    }
    
    string ans = strs[0];
    char old;
    for (int i = 0; i < m; ++i){
        for (char c = 'a'; c <= 'z'; c++){
            old = ans[i];
            ans[i] = c;
            int correct = true;
            for (int j = 1; j < n; ++j){
                if (!compare(strs[j], ans)){
                    correct = false;
                    break;
                }
            }
            if (correct){
                cout << ans << endl;
                return;
            }
            ans[i] = old;
        }
    }
    cout << "-1" << endl;
}

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	cout.tie(0);

    int cases;
    cin >> cases;
 
    while(cases--) {
        solve();
    }
    return 0;
}