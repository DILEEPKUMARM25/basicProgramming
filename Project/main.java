package Project;

import java.util.*;

class Employee {
	int id; /// 1 ,2
	String name;// Alice , bob

	Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}
}

class Project {
	int id; /// 101 102
	String name;/// is crs

	Project(int id, String name) {
		this.id = id;
		this.name = name;
	}
}

class Assignment {
	int employeeId;
	int projectId;

	Assignment(int employeeId, int projectId) {
		this.employeeId = employeeId;
		this.projectId = projectId;
	}
}

class EmployeeProjectSystem {
	List<Employee> employees = new ArrayList<>(); /// [(1, "Alice"),(2, "Bob")]
	List<Project> projects = new ArrayList<>(); //// [(101, "Inventory System"),(102, "CRM Tool")]
	List<Assignment> assignments = new ArrayList<>();/// [(1, 101),(1, 102),(2, 102)]

	public void addEmployee(Employee e) {
		employees.add(e);
	}

	public void addProject(Project p) {
		projects.add(p);
	}

	public void assignEmployeeToProject(int empId, int projId) {

		boolean employeeFound = false;
		for (Employee e : employees) {
			if (e.id == empId) {
				employeeFound = true;
				break;
			}
		}

		boolean projectFound = false;
		for (Project p : projects) {
			if (p.id == projId) {
				projectFound = true;
				break;
			}
		}

		if (!employeeFound || !projectFound) /// true become false
		{
			System.out.println("Invalid employee or project ID.");
			return;
		}

		Assignment a = new Assignment(empId, projId);
		assignments.add(a);
	}

	public void getProjectsByEmployee(int empId) {
		List<String> projectNames = new ArrayList<>();
		List<String> EmpNames = new ArrayList<>();

		for (Assignment a : assignments) {
			if (a.employeeId == empId) {

				for (Project p : projects) {
					if (a.projectId == p.id) {
						projectNames.add(p.name);

					}
				}
			}

		}

		for (Employee e : employees) {
			if (e.id == empId) {
				EmpNames.add(e.name);
			}
		}

		if (projectNames.isEmpty()) {
			System.out.println("This employee is not assigned to any projects.");
		} else {
			System.out.println(empId + " " + EmpNames + ": " + projectNames);
		}
	}
}

public class main {
	public static void main(String[] args) {
		EmployeeProjectSystem system = new EmployeeProjectSystem();

		Employee e1 = new Employee(1, "Dileep");
		Employee e2 = new Employee(2, "Manju");
		system.addEmployee(e1);
		system.addEmployee(e2);

		Project p1 = new Project(101, "CS");
		Project p2 = new Project(102, "ECE");
		system.addProject(p1);
		system.addProject(p2);

		system.assignEmployeeToProject(1, 101);
		system.assignEmployeeToProject(1, 102);
		system.assignEmployeeToProject(2, 102);

		system.getProjectsByEmployee(1);
		system.getProjectsByEmployee(2);
	}
}
