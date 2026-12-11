// Problem: Codeforces 1370C (1370/C)
// https://codeforces.com/contest/1370/problem/C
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

// unordered_map<ll, int> res;

int solve(ll n) {
    // if (res.find(n) != res.end()) 
    //     return res[n];
    ll cop = n;

    if (n == 1) {
        return 0;
    }
    if (n % 2 || n == 2) {
        return 1;
    }

    int factors = 0;
    while (n > 2 && n % 2 == 0) {
        n /= 2;
        factors++;
    }
    if (n == 2) {
        return 0;
    }

    int prime = 1;
    for (ll i = 3; i * i <= n; i += 2){
        if (n % i == 0) {
            prime = 0;
            break;
        }
    }
    if (!prime) return 1;

    if (prime && factors > 1) {
        return 1;
    }
    return 0;
}

int main()
{
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int n;
    cin >> n;
    while(n--) {
        ll a;
        cin >> a;

        if (solve(a)) {
            cout << "Ashishgup" << endl;
        } else {
            cout << "FastestFinger" << endl;
        }
    }
    
    return 0;
}