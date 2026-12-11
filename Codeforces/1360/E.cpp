// Problem: Codeforces 1360E (1360/E)
// https://codeforces.com/contest/1360/problem/E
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

vs mapa;
vvi visited;
int quantos = 0;

void dfs(int i, int j) {
    if (visited[i][j]) return;

    quantos++;
    visited[i][j] = 1;
    if (i >= 1 && mapa[i - 1][j] == '1'){
        dfs(i - 1, j);
    }
    if (j >= 1 && mapa[i][j - 1] == '1'){
        dfs(i, j - 1);
    }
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
        int n;
        cin >> n;

        mapa = vs(n);
        visited = vvi(n, vi(n, 0));
        quantos = 0;

        int total = 0;
        for (int i = 0; i < n; ++i)
        {
            cin >> mapa[i];
            total += count(mapa[i].begin(), mapa[i].end(), '1');
        }

        vii starts;
        for (int i = 0; i < n; ++i)
        {
            if (mapa[i][n - 1] == '1')
                starts.push_back({i, n - 1});
            if (mapa[n - 1][i] == '1')
                starts.push_back({n - 1, i});
        }

        for (auto p : starts) {
            dfs(p.ff, p.ss);
        }
        if (total == 0 || quantos == total) {
            cout << "YES" << endl;
        } else {
            cout << "NO" << endl;
        }
    }
    return 0;
}