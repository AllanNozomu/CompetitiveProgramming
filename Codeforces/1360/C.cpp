// Problem: Codeforces 1360C (1360/C)
// https://codeforces.com/contest/1360/problem/C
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
        int n;
        cin >> n;
        vi nums = vi(n);

        int par = 0, impar = 0;
        for (int i = 0; i < n; ++i)
        {
            cin >> nums[i];
            if (nums[i] % 2)
                impar++;
            else
                par++;
        }
        if (impar % 2 == 0)
        {
            cout << "YES" << endl;
        }
        else
        {
            sort(all(nums));
            int correct = 0;
            for (int i = 0; i < n - 1; ++i)
            {
                if (nums[i + 1] - nums[i] == 1)
                {
                    cout << "YES" << endl;
                    correct = 1;
                    break;
                }
            }
            if (!correct)
            {
                cout << "NO" << endl;
            }
        }
    }
    return 0;
}