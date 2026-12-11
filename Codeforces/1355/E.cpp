// Problem: Codeforces 1355E (1355/E)
// https://codeforces.com/contest/1355/problem/E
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

int n, A, R, M;
vll pf, blocks;

ll calc(ll h) {
    ll best;
    ll pos = lower_bound(all(blocks), h) - blocks.begin();

    ll toAdd = h * pos - pf[pos];
    ll toRemove = pf[n] - pf[pos] - h * (n - pos);
    if (toAdd > toRemove) {
        return (toAdd - toRemove) * A + toRemove * M;
    }
    return (toRemove - toAdd) * R + toAdd * M;
}

int main()
{
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    cin >> n >> A >> R >> M;
    M = min(M, A + R);

    pf = vll(n + 1);
    blocks = vll(n);
    for (int i = 0 ; i < n; ++i){
        cin >> blocks[i];
    }
    sort(all(blocks));
    for (int i = 0 ; i < n; ++i){
        pf[i + 1] = pf[i] + blocks[i];
    }

    int l = 0, r = blocks[n - 1];
    while(r - l > 10000){
        int mid1 = l + (r - l)/3, mid2 = r - (r - l)/3;
        if (calc(mid1) < calc(mid2)) {
            r = mid2;
        } else {
            l = mid1;
        }
    }
    ll ans = calc(l);
    for (int i = l + 1; i <= r; ++i){
        ans = min(ans, calc(i));
    }
    cout << ans << endl;

    
    return 0;
}