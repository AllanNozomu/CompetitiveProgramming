// Problem: Codeforces 1360D (1360/D)
// https://codeforces.com/contest/1360/problem/D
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
typedef vector<ll> vll;

auto cmp = [](pll p1, pll p2) {
    return p1.first + p1.second - p2.first - p2.second;
};

priority_queue<pll, vector<pll>, decltype(cmp)> pq(cmp);

int is_prime(int n)
{
    for (int i = 2; i < sqrt(n) + 1; i ++)
    {
        if (n % i == 0)
            return 0;
    }
    return 1;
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
        ll a, b;
        cin >> a >> b;

        ll qty = a / b;

        if (a <= b)
        {
            cout << 1 << endl;
        }
        else if (is_prime(a))
        {
            cout << a << endl;
        }
        else
        {
            ll res = a;
            for (ll i = 2; i < sqrt(a) + 1; ++i)
            {
                if (a % i == 0)
                {
                    if (a / i <= b)
                        res = min(res, i);
                    if (i <= b)
                        res = min(res, a / i);
                }
            }
            cout << res << endl;
        }
    }
    return 0;
}