// Problem: Codeforces 1366D (1366/D)
// https://codeforces.com/contest/1366/problem/D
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

vector<int> primes = vector<int>(10000001, 1);
vector<int> crive = vector<int>(10000001, 1);

int main()
{
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    for (ll i = 4 ; i <= 10000000; i += 2){
        crive[i] = 2;
    }
    for (ll i = 3 ; i * i <= 10000000; i+=2){
        if (crive[i] == 1){
            for (ll j = i * i; j <= 10000000; j += i){
                crive[j] = i;
            }
        }
    }

    int n;
    cin >> n;
    vector<pii> res;

    while(n--){
        int num;
        cin >> num;
        
        unordered_set<int> numbers;
        while(num > 1){
            if (crive[num] == 1){
                numbers.insert(num);
                break;
            }
            numbers.insert(crive[num]);
            num /= crive[num];
        }
        if (numbers.size() <= 1){
            res.push_back(mkp(-1, -1));
        } else {
            ll a = 1;
            ll b = 1;
            for (int div : numbers){
                if (a < b) {
                    a *= div;
                } else {
                    b *= div;
                }
            }
            res.push_back(mkp(a, b));
        }
    }


    for (auto p : res) cout << p.ff  << " ";
    cout << endl;
    for (auto p : res) cout << p.ss  << " ";
    cout << endl;
    return 0;
}