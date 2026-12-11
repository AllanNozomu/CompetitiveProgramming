// Problem: Codeforces 1367C (1367/C)
// https://codeforces.com/contest/1367/problem/C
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

vi occupied;

void setOccupied(int a, int k){
    for (int i = a - k; i <= a + k; ++i){
        if (i >= 0 && i < occupied.size()){
            occupied[i] = 2;
        }
    }
}

void solve() {
    int n, k;
    cin >> n >> k;

    occupied = vi(n);
    string s;
    cin >> s;
    
    for (int i = 0 ; i < n; ++i){
        occupied[i] = s[i] - '0';
    }
    for (int i = 0 ; i < n; ++i){
        if (occupied[i] == 1) {
            setOccupied(i, k);
        }
    }
    int mesas = 0;
    for (int i = 0 ; i < n; ++i){
        if (occupied[i] == 0){
            mesas++;
            setOccupied(i, k);
        }
    }
    cout << mesas << endl;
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