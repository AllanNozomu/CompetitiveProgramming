// Problem: Codeforces 1353D (1353/D)
// https://codeforces.com/contest/1353/problem/D
#include<bits/stdc++.h>

using namespace std;

typedef long long ll; 
typedef pair<ll,ll> pll;
unordered_map<int,ll> res;

int cont;
vector<int> v;
priority_queue<pair<int,pll>> q;

int main() {
    int cases;
    cin >> cases;

    while(cases--) {
        int a;
        cin >> a;
        v = vector<int>(a);
        cont = 1;
        q.push({a, {0, a - 1}});
        while(!q.empty()) {
            auto now = q.top();
            q.pop();
            int ini = -now.second.first;
            int fim = now.second.second;
            int mid = (ini + fim) / 2;

            if (v[mid] != 0) continue;
            v[mid] = cont++;

            if (ini != mid && mid != fim) {
                if (mid - ini >= fim - mid){
                    q.push({(mid - ini), {-(ini), mid-1}});
                    q.push({(fim - mid),{-(mid+1), fim}});
                }
                else {
                    q.push({(fim-mid), {-(mid+1), fim}});
                    q.push({(mid - ini), {-ini, mid-1}});
                }
            }
            if (mid != fim){
                q.push({(fim-mid),{-(mid+1), fim}});
            }
        }
        for (auto a : v)
            cout << a << " ";
        cout << endl;

    }
    return 0;
}
