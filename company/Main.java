package company;

import java.util.*;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Project {
    int id;
    String name;

    Project(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class EmployeeProjectSystem {
    // Maps to store employees and projects
    Map<Integer, Employee> employeeMap = new HashMap<>();
    Map<Integer, Project> projectMap = new HashMap<>();

    // Mapping from employeeId to set of projectIds
    Map<Integer, Set<Integer>> employeeToProjects = new HashMap<>();

    public void addEmployee(Employee emp) {
        employeeMap.put(emp.id, emp);
    }

    public void addProject(Project proj) {
        projectMap.put(proj.id, proj);
    }

    public void assignEmployeeToProject(int empId, int projId) {
        if (!employeeMap.containsKey(empId)) {
            System.out.println("Invalid employee ID: " + empId);
            return;
        }
        if (!projectMap.containsKey(projId)) {
            System.out.println("Invalid project ID: " + projId);
            return;
        }

        employeeToProjects.putIfAbsent(empId, new HashSet<>());
        employeeToProjects.get(empId).add(projId);
    }

    public List<String> getProjectsByEmployee(int empId) {
        List<String> result = new ArrayList<>();

        if (!employeeMap.containsKey(empId)) {
            System.out.println("Invalid employee ID: " + empId);
            return result;
        }

        Set<Integer> projectIds = employeeToProjects.get(empId);
        if (projectIds == null || projectIds.isEmpty()) {
            System.out.println("This employee has no projects.");
            return result;
        }

        for (int pid : projectIds) {
            result.add(projectMap.get(pid).name);
        }

        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee emp1 = new Employee(1, "Alice");
        Employee emp2 = new Employee(2, "Bob");

        Project proj1 = new Project(101, "Inventory System");
        Project proj2 = new Project(102, "CRM Tool");

        EmployeeProjectSystem system = new EmployeeProjectSystem();

        system.addEmployee(emp1);
        system.addEmployee(emp2);
        system.addProject(proj1);
        system.addProject(proj2);

        system.assignEmployeeToProject(1, 101);
        system.assignEmployeeToProject(1, 102);
        system.assignEmployeeToProject(2, 102);

        List<String> aliceProjects = system.getProjectsByEmployee(1);
        System.out.println("Alice's Projects: " + aliceProjects);
    }
}

