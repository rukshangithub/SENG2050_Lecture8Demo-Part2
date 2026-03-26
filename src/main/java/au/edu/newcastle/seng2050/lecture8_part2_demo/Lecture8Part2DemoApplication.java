package au.edu.newcastle.seng2050.lecture8_part2_demo;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import au.edu.newcastle.seng2050.lecture8_part2_demo.entities.Department;
import au.edu.newcastle.seng2050.lecture8_part2_demo.entities.Employee;
import au.edu.newcastle.seng2050.lecture8_part2_demo.entities.Project;
import au.edu.newcastle.seng2050.lecture8_part2_demo.repositories.EmployeeRepository;
import lombok.experimental.var;

@SpringBootApplication
public class Lecture8Part2DemoApplication {

	private final EmployeeRepository employeeRepository;

    Lecture8Part2DemoApplication(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public static void main(String[] args) {

		Employee emp = new Employee();
		emp.setId(100);
		emp.setName("John Doe");
		emp.setSalary(50000.0);
		
		System.out.println(emp.getId()); // Output: 0 (default value for int)
		System.out.println(emp.getName()); // Output: John Doe
		System.out.println(emp.getSalary()); // Output: 50000.0	

		Employee emp2 = Employee.builder()
				.id(101)
				.name("Jane Smith")
				.salary(60000.0)
				.build();

		System.out.println(emp2.getId()); // Output: 101
		System.out.println(emp2.getName()); // Output: Jane Smith
		System.out.println(emp2.getSalary()); // Output: 60000.0

		var department = Department.builder()
				.id(1)
				.name("Marketing")
				.build();

		department.addEmployee(emp2);

		System.out.println(department.getName()); // Output: Marketing
		System.out.println(department.getEmployees().size()); // Output: 1
		System.out.println(department.getEmployees().get(0).getName()); // Output: Jane Smith

		var project = Project.builder()
				.id(1)
				.title("Project Alpha")
				.budget(100000.0)
				.build();

		project.addEmployee(emp2); // Adding emp2 to the project
		emp.addProject(project);	// Adding project to emp

		System.out.println(project.getTitle()); // Output: Project Alpha
		System.out.println(project.getEmployees().size()); // Output: 2
		System.out.println(project.getEmployees().stream().map(Employee::getName).toList()); // Output: [Jane Smith, John Doe]


		ConfigurableApplicationContext context = SpringApplication.run(Lecture8Part2DemoApplication.class, args);
		var employeeRepository = context.getBean(EmployeeRepository.class);
		
		var employee = Employee.builder()
				.name("Alice Johnson")
				.salary(70000.0)
				.build();

		employeeRepository.save(employee); //Saves the employee to the database

		var foundEmployee = employeeRepository.findById(1); //Finds the employee with id 1 from the database
		if (foundEmployee.isPresent()) {
			System.out.println("Found Employee: " + foundEmployee.get().getName());
		}

	
		List<Employee> employees = employeeRepository.findByName("Alice Johnson");
		employees.forEach(e -> {
			System.out.println("Employee found by name: " + e.getName() + ", Salary: " + e.getSalary());
		});


		employees = employeeRepository.findEmpSalRange(60000.0, 80000.0);
		employees.forEach(e -> {
			System.out.println("Employee found by salary range: " + e.getName() + ", Salary: " + e.getSalary());
		});
	}

}
