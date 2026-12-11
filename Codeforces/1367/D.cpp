// Problem: Codeforces 1367D (1367/D)
// https://codeforces.com/contest/1367/problem/D
#include <bits/stdc++.h>
#define ff first
#define ss second
#define all(v) v.begin(), v.end()
#define rall(v) v.rbegin(), v.rend()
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
    string s;
    int n;

    cin >> s;
    cin >> n;
    vi values = vi(n);
    vi vqty = vi(255);
    vector<char> res = vector<char>(n);

    sort(rall(s));

    vector<int> zeroes;

    for (char x : s) vqty[x]++;

    for (int i = 0 ; i < n; ++i){
        cin >> values[i];
        if (values[i] == 0) {
            zeroes.push_back(i);
        }
    }
    queue<vector<int>> q;
    q.push(zeroes);
    debug(s);
    int maxIndex = 0;

    while(!q.empty()){
        vector<int> nzeroes;

        vi now = q.front();
        q.pop();

        debug(now);

        while(vqty[s[maxIndex]] < now.size()) maxIndex++;
        char c = s[maxIndex];
        while(c == s[maxIndex]) maxIndex++;
        debug(c);
        for (auto pos : now){
            res[pos] = c;
            for (int i = 0; i < n; ++i){
                if (pos == i) continue;
                values[i] -= abs(pos - i);
                if (values[i] == 0){
                    nzeroes.push_back(i);
                }
            }
        }
        if (nzeroes.size() > 0) {
            q.push(nzeroes);
        }
    }
    for (char x : res) {
        cout << x;
    }cout<<endl;
}

int main()
{
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int nn;
    cin >> nn;
    while(nn--) solve();
    
    return 0;
}