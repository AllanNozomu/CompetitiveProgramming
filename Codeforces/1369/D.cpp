// Problem: Codeforces 1369D (1369/D)
// https://codeforces.com/contest/1369/problem/D
#include <bits/stdc++.h>
#define ff first
#define ss second
#define all(v) v.begin(), v.end()
#define rall(v) v.rbegin(), v.rend()
#define pb(x) push_back(x)
#define mkp(a, b) make_pair(a, b)
#define mid(l, r) (l + r) / 2
#define MOD 1000000007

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

vll res = vll(2000001);

void solve() {
    vll zeros = vll(2000001);
    vll ones = vll(2000001);
    vll threes = vll(2000001);

    zeros[1] = 1;
    ones[1] = 0;
    threes[1] = 0;
    for (int i = 2; i < 2000001; ++i) {
        ones[i] = (zeros[i - 1]) % MOD;
        zeros[i] = (zeros[i - 1] + ones[i - 1] * 2) % MOD;
        threes[i] = ones[i - 1] % MOD;

        res[i] = threes[i];
        if (i > 4) {
            res[i] += res[i - 3]% MOD;
        }
    }
}

int main()
{
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    solve();

    int n;
    cin >> n;
    while(n--) {
        int a;
        cin >> a;
        cout << (res[a] * 4) % MOD<< endl;
    }

}