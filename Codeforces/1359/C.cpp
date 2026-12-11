// Problem: Codeforces 1359C (1359/C)
// https://codeforces.com/contest/1359/problem/C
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

ll hot, cold, T;
void solve() {
    cin >> hot >> cold >> T;

    if (T == hot || hot == cold){
        cout << 1 << endl;
        return;
    }

    if ((hot + cold) / 2>= T) {
        cout << 2 << endl;
        return;
    }

    ll l = 0, r = 10000000;
    
    while(l < r - 1) {
        ll mid = (l + r) / 2;

        ll num = (mid * (hot + cold) + hot);
        ll den = (2 * mid + 1);
        debug(mid, num, den * T);

        if (num == den * T) {
            r = l = mid;
        } else if (num < den * T) {
            r = mid;
        } else {
            l = mid;
        }
    }
    ll num1 = (l * (hot + cold) + hot);
    ll den1 = (2 * l + 1);
    
    ll num2 = ((l + 1) * (hot + cold) + hot);
    ll den2 = (2 * (l + 1) + 1);
    debug(den1 * (T * den2 - num2), den2 * (num1 - T * den1));

    if (den2 * (num1 - T * den1) <= den1 * (T * den2 - num2)){
        cout << 2 * l + 1 << endl;
    } else {
        cout << 2 * l + 3 << endl;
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