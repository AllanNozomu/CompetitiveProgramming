// Problem: Codeforces 1370B (1370/B)
// https://codeforces.com/contest/1370/problem/B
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
    int n;
    cin >> n;
    n *= 2;
    vi  v = vi(n);

    vi pares;
    vi impares;

    for (int i = 0; i < n; ++i){
        cin >> v[i];
        v[i] %= 2;
        if (v[i]) impares.push_back(i + 1);
        else pares.push_back(i + 1);
    }
    if (impares.size() % 2 == 1) {
        impares.pop_back();
        pares.pop_back();
    } else {
        if (impares.size() > 0) {
            impares.pop_back();
            impares.pop_back();
        } else {
            pares.pop_back();
            pares.pop_back();
        }
    }
    for (int i = 0 ; i < pares.size(); i += 2) {
        cout << pares[i] << " " << pares[i + 1] << endl;
    }
    for (int i = 0 ; i < impares.size(); i += 2) {
        cout << impares[i] << " " << impares[i + 1] << endl;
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