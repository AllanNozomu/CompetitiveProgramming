// Problem: Codeforces 1360A (1360/A)
// https://codeforces.com/contest/1360/problem/A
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

auto cmp = [](pll p1, pll p2) {
    return p1.first + p1.second - p2.first - p2.second;
};

priority_queue<pll, vector<pll>, decltype(cmp)> pq(cmp);

int main()
{
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);

    int cases;
    cin >> cases;

    while (cases--)
    {
        int a, b;

        cin >> a >> b;

        int m = min(a, b);
        int M = max(a, b);
        cout << max(m + m, M) * max(m + m, M) << endl;
    }
    return 0;
}