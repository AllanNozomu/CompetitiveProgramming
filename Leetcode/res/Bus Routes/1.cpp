// Problem: Leetcode 815. Bus Routes (bus-routes)
// https://leetcode.com/problems/bus-routes
class Solution {
public:
    int numBusesToDestination(vector<vector<int>>& routes, int source, int target) {
        if (source == target) {
            return 0;
        }
        
        unordered_map<int,vector<int>> stop_bus;
        unordered_map<int,vector<int>> bus_stop;
        unordered_map<int,unordered_set<int>> bus_bus;
        
        int bus_index = 0;
        for (auto &route : routes) {
            for (int stop : route) {
                bus_stop[bus_index].push_back(stop);
                stop_bus[stop].push_back(bus_index);
            }
            bus_index++;
        }
        
        bus_index = 0;
        for (auto &route : routes) {
            for (int stop : route) {
                for (int bus_in_stop : stop_bus[stop]) {
                    if (bus_in_stop != bus_index) {
                        bus_bus[bus_index].insert(bus_in_stop);
                    }
                }
            }
            bus_index++;
        }
        
        int bus_count = 0;
        queue<pair<int,int>> bus_queue;
        vector<bool> visited = vector<bool>(routes.size());
        
        for (int bus : stop_bus[source]) {
            bus_queue.push(make_pair(bus, 1));
            visited[bus] = true;
        }
        
        while(!bus_queue.empty()) {
            auto current_bus = bus_queue.front();
            bus_queue.pop();
            int bus_index = current_bus.first;
            int bus_amount = current_bus.second;
            
            for (int next_stop : bus_stop[bus_index]) {
                if (next_stop == target) {
                    return bus_amount;
                }
                for (int next_bus : stop_bus[next_stop]) {
                    if (!visited[next_bus]) {
                        visited[next_bus] = true;
                        bus_queue.push(make_pair(next_bus, bus_amount + 1));
                    }
                }
            }
        }
        return -1;
    }
};