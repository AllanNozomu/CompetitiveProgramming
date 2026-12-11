// Problem: Leetcode 690. Employee Importance (employee-importance)
// https://leetcode.com/problems/employee-importance
/*
// Definition for Employee.
class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};
*/

class Solution {
    public int getImportance(List<Employee> employees, int id) {
        final Map<Integer, Employee> employeesMap = new HashMap<>();

        for (final var employee : employees) {
            employeesMap.put(employee.id, employee);
        }

        final Set<Integer> visited =  new HashSet<>();
        return getImportance(employeesMap.get(id), employeesMap, visited);
    }

    public int getImportance(Employee employee, Map<Integer, Employee> employees, Set<Integer> visited){
        if (visited.contains(employee.id)) {
            return 0;
        }
        int importance = employee.importance;
        visited.add(employee.id);

        for (final var subId : employee.subordinates) {
            final var sub = employees.get(subId);
            importance += getImportance(sub, employees, visited);
        }
        return importance;
    }
}