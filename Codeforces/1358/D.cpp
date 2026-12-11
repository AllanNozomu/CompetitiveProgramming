// Problem: Codeforces 1358D (1358/D)
// https://codeforces.com/contest/1358/problem/D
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

auto cmp = [](pll p1, pll p2) {
    return p1.first + p1.second - p2.first - p2.second;
};

priority_queue<pll, vector<pll>, decltype(cmp)> pq(cmp);

ll totaldays(ll d){
    return (d * (d + 1)) / 2;
}

int main()
{
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    ll d, n;

    cin >> d >> n;
    vll days = vll(2 * d);
    vll pf = vll(2 * d + 1);
    vll v = vll(2 * d + 1);

    for (int i = 0; i < d; ++i){
        cin >> days[d - 1 - i];
    }
    for (int i = 0; i < d; ++i){
        days[d + i] = days[i];
    }

    for (int i = 0; i < d; ++i){
        v[i + 1] = totaldays(days[i]);
        pf[i + 1] = days[i];
        if (i > 0){ 
            v[i + 1] += v[i];
            pf[i + 1] += pf[i];
        }
        
    }
    for (int i = 1; i <= d; ++i){
        v[d + i] = totaldays(days[d + i - 1]) + v[d + i - 1];
        pf[d + i] = days[i - 1] + pf[d + i - 1];
    }
    
    ll res = 0;
    for (int i = 0; i < d; ++i) {
        auto pos = lower_bound(all(pf), pf[i] + n);
        pos--;
        ll num_days = *pos - pf[i];
        ll dist = distance(pf.begin() + i, pos);
        
        ll total = v[i + dist] - v[i];

        if (num_days < n){
            ll day = days[i + dist];
            total += totaldays(day) - totaldays(day - (n - num_days));
        }

        res = max(res, total);
    }
    cout << res << endl;

    return 0;
}