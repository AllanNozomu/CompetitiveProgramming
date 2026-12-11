// Problem: Codeforces 1353E (1353/E)
// https://codeforces.com/contest/1353/problem/E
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
typedef vector<ll> vl;

auto cmp = [](pll p1, pll p2) {
    return p1.first + p1.second - p2.first - p2.second;
};
 
priority_queue<pll, vector<pll>, decltype(cmp)> pq(cmp);
 
int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	cout.tie(0);

    int cases;
    cin >> cases;
    vector<char> v;
 
    while(cases--) {
        ll n, k;
        cin >> n >> k;
        vector<string> ss(k);
		string s;

        int all = 0;
		cin >> s;
        for (int i = 0; i < n; ++i){
            ss[i % k] += s[i]; 
            all += s[i] == '1';
        }
        int ans = all;
 
        for (string &s : ss){
            vector<int> dp(s.size());
            int qty_1 = 0;
            int local_all = count(s.begin(), s.end(), '1');
            int local_ans = local_all;
 
            for (int i = 0 ; i < s.size(); ++i){
                int c = s[i] == '1';
                
				if (i > 0)
				{
                    dp[i] = min(dp[i-1] + !c, qty_1);
                }
				qty_1 += c;
                local_ans = min(local_ans, dp[i] + local_all - qty_1);
            }
            ans = min(ans, int(local_ans + all - count(s.begin(), s.end(), '1')));
        }
        cout << ans << endl;
 
    }
    return 0;
}