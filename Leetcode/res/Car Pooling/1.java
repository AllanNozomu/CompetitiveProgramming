// Problem: Leetcode 1094. Car Pooling (car-pooling)
// https://leetcode.com/problems/car-pooling
/*
Author: allannozomu
Runtime: ms
Memory: MB
*/

import java.util.ArrayList;
import java.util.PriorityQueue;

class Solution {
    record Trip(int start, int end, int numPassengers) implements Comparable<Trip> {

        @Override
        public int compareTo(Trip trip) {
            return Integer.compare(start, trip.start);
        }

        public int compareToEnd(Trip trip) {
            return Integer.compare(end, trip.end);
        }

    }

    public boolean carPooling(int[][] trips, int capacity) {
        ArrayList<Trip> sortedTrips = new ArrayList<>();
        for (var trip : trips) {
            sortedTrips.add(new Trip(trip[1], trip[2], trip[0]));
        }
        sortedTrips.sort(Trip::compareTo);

        PriorityQueue<Trip> onboardedTrips = new PriorityQueue<>(Trip::compareToEnd);
        for (var trip : sortedTrips) {
            while (!onboardedTrips.isEmpty()) {
                var onboardedTrip = onboardedTrips.peek();
                if (onboardedTrip.end > trip.start) {
                    break;
                }
                onboardedTrips.poll();
                capacity += onboardedTrip.numPassengers;
            }

            if (trip.numPassengers > capacity) return false;

            capacity -= trip.numPassengers;
            onboardedTrips.add(trip);
        }

        return true;
    }
}
