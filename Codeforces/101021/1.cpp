// Problem: Codeforces 1010211 (101021/1)
// https://codeforces.com/gym/101021/problem/1
#include<bits/stdc++.h>

using namespace std;

typedef long long ll; 
typedef pair<ll,ll> pll;
unordered_map<int,ll> res;

int main() {
    int l = 1, r = 1000000;
    string ans;
    int mid;
    
    while(l < r) {
        mid = (l + r + 1) / 2;
        cout << mid << endl << flush;

        cin >> ans;
        if (ans == "<") {
            r = mid - 1;
        } else {
            l = mid;
        }
    }
    cout << "! " << l << endl << flush;

    return 0;
}
