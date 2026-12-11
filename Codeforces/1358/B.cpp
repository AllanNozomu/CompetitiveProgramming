// Problem: Codeforces 1358B (1358/B)
// https://codeforces.com/contest/1358/problem/B
#include <bits/stdc++.h>
#define ff first
#define ss second
#define all(v) v.begin(), v.end()
#define pb(x) push_back(x)
#define mkp(a, b) make_pair(a, b)
#define mid(l, r) (l + r) / 2

using namespace std;

typedef long long ll;
typedef pair<ll, ll> pll;
typedef pair<int, int> pii;
typedef vector<int> vi;
typedef vector<ll> vl;
typedef vector<pii> vii;
typedef vector<vector<int>> vvi;
typedef vector<string> vs;

auto cmp = [](pll p1, pll p2) {
    return p1.first + p1.second - p2.first - p2.second;
};

priority_queue<pll, vector<pll>, decltype(cmp)> pq(cmp);

void solve() {
    int n;
    cin >> n;

    vi g = vi(n);

    int acc = 0;
    for (int i = 0; i < n; ++i){
        cin >> g[i];
    }
    sort(all(g));
    int slow = 0, fast = 0;
    while(fast < n) {
        if (g[fast] <= fast - slow + 1 + acc) {
            acc += fast - slow + 1;
            slow = fast + 1;
        }
        fast++;
    }
    cout << acc + 1 << endl;
}

int main()
{
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int cases;
    cin >> cases;

    while (cases--)
    {
        solve();
    }
    return 0;
}