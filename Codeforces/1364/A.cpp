// Problem: Codeforces 1364A (1364/A)
// https://codeforces.com/contest/1364/problem/A
#include <bits/stdc++.h>
#define ff first
#define ss second
#define all(v) v.begin(), v.end()
#define pb(x) push_back(x)
#define mkp(a, b) make_pair(a, b)
#define mid(l, r) (l + r) / 2

using namespace std;

void __print(int x) {cerr << x;}
void __print(long x) {cerr << x;}
void __print(long long x) {cerr << x;}
void __print(unsigned x) {cerr << x;}
void __print(unsigned long x) {cerr << x;}
void __print(unsigned long long x) {cerr << x;}
void __print(float x) {cerr << x;}
void __print(double x) {cerr << x;}
void __print(long double x) {cerr << x;}
void __print(char x) {cerr << '\'' << x << '\'';}
void __print(const char *x) {cerr << '\"' << x << '\"';}
void __print(const string &x) {cerr << '\"' << x << '\"';}
void __print(bool x) {cerr << (x ? "true" : "false");}

template<typename T, typename V>
void __print(const pair<T, V> &x) {cerr << '{'; __print(x.first); cerr << ','; __print(x.second); cerr << '}';}
template<typename T>
void __print(const T &x) {int f = 0; cerr << '{'; for (auto &i: x) cerr << (f++ ? "," : ""), __print(i); cerr << "}";}
void _print() {cerr << "]\n";}
template <typename T, typename... V>
void _print(T t, V... v) {__print(t); if (sizeof...(v)) cerr << ", "; _print(v...);}
#ifndef ONLINE_JUDGE
#define debug(x...) cerr << "[" << #x << "] = ["; _print(x)
#else
#define debug(x...)
#endif

typedef long long ll;
typedef pair<ll, ll> pll;
typedef pair<int, int> pii;
typedef vector<int> vi;
typedef vector<ll> vll;
typedef vector<pii> vii;
typedef vector<vector<int>> vvi;
typedef vector<string> vs;

void solve() {
    int n, m;
    cin >> n >> m;

    vi nums = vi(n);
    ll sum = 0;
    int all_zero = 1;
    for (int i = 0 ; i < n; ++i){
        cin >> nums[i];
        nums[i] = nums[i] % m;
        sum += nums[i];
        if (nums[i]) all_zero = 0;
    }
    if (all_zero) {
        cout << -1 << endl;
        return;
    }
    if (sum % m) {
        cout << n << endl;
        return;
    } else {
        int res1 = 0;
        ll sum = 0;
        for (int i = 0 ; i < n; ++i) {
            sum += nums[i];
            if (sum % m)
                res1 = i + 1;
        }
        int res2 = 0;
        sum = 0;
        for (int i = n - 1 ; i >= 0; --i) {
            sum += nums[i];
            if (sum % m)
                res2 = n - i;
        }
        cout << max(res1, res2) << endl;
    }

}

int main()
{
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int n;
    cin >> n;
    
    while(n--) solve();
    
    return 0;
}