package au.edu.newcastle.seng2050.lecture8_part2_demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import au.edu.newcastle.seng2050.lecture8_part2_demo.entities.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Integer> {

    List<Employee> findByName(String name); // select * from employee where name = ?

    @Query("SELECT e FROM Employee e WHERE e.salary > :min AND e.salary < :max ORDER BY e.salary DESC") 
    List<Employee> findEmpSalRange(@Param("min") double min, @Param("max") double max);
}
