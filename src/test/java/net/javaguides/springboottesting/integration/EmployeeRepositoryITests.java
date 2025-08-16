package net.javaguides.springboottesting.integration;

import net.javaguides.springboottesting.model.Employee;
import net.javaguides.springboottesting.repository.EmployeeRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;


import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class EmployeeRepositoryITests {
    @Autowired
    private EmployeeRepository employeeRepository;

    private Employee employee;

    @BeforeEach // it will run before each method
    public void setup(){
        employee = Employee.builder()
                .firstName("Ramesh")
                .lastName("Fadatare")
                .email("ramesh@gmail.com")
                .build();
    }

    //Junit test for save employee operation
    @DisplayName("Junit test for save employee operation")
    @Test
    public void givenEmployeeObject_whenSave_thenReturnSavedEmployee() {

        //given-precondition or setup
        Employee employee = Employee.builder()
                .firstName("Ramesh")
                .lastName("Ramesh")
                .email("ramesh@gmail.com")
                .build();
        //when-action or the behaviour that we are going test
        Employee savedEmployee = employeeRepository.save(employee);

        //then - verify the output
        Assertions.assertThat(savedEmployee).isNotNull();
        Assertions.assertThat(savedEmployee.getId()).isGreaterThan(0);

    }

    //JUnit test for get all employees operation
    // @DisplayName("JUnit test for get all employees operation")
    @Test
    public void givenEmployeesList_whenFindAll_thenEmployeesList() {
        //given-precondition or setup
        Employee employee = Employee.builder()
                .firstName("Ramesh")
                .lastName("Ramesh")
                .email("ramesh@gmail.com")
                .build();
        Employee employee1 = Employee.builder()
                .firstName("John")
                .lastName("Cena")
                .email("cena@gmail.com")
                .build();
        employeeRepository.save(employee);
        employeeRepository.save(employee1);

        //when-action or the behaviour that we are going test
        List<Employee> employeeList = employeeRepository.findAll();
        //then - verify the output
        assertThat(employeeList).isNotNull();
        assertThat(employeeList.size()).isEqualTo(3);
    }

    //JUnit test for get employee by id operation
    // @DisplayName("JUnit test for get employee by id operation")
    @Test
    public void givenEmployeeObject_whenFindById_thenReturnEmployeeObject() {
        //given-precondition or setup
        Employee employee = Employee.builder()
                .firstName("Ramesh")
                .lastName("Ramesh")
                .email("ramesh@gmail.com")
                .build();
        Employee savedEmployee = employeeRepository.save(employee);
        //when-action or the behaviour that we are going test
        Employee employeeDB = employeeRepository.findById(employee.getId()).get();
        //then - verify the output
        assertThat(employeeDB).isNotNull();
    }

      //issues in this code i dont know why
    //JUnit test for get employee by email operation
    // @DisplayName("JUnit test for get employee by email operation")
    @Test
    public void givenEmployeeEmail_whenFindByEmail_thenReturnEmployeeObject() {

        //given-precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Ramesh")
//                .lastName("fadatare")
//                .email("ramesh@gmail.com")
//                .build();
        Employee saved = employeeRepository.save(employee);
        //when-action or the behaviour that we are going test
        Employee employeeDB = employeeRepository.findByEmail(employee.getEmail()).get();
        //then - verify the output
       // assertThat(employeeDB).isNotNull();
        assertThat(employeeDB.getFirstName()).isEqualTo(employee.getFirstName());
        assertThat(employeeDB.getLastName()).isEqualTo(employee.getLastName());
        assertThat(employeeDB.getEmail()).isEqualTo(employee.getEmail());
    }

    //JUnit test for update employee operation
    @DisplayName("JUnit test for update employee operation")
    @Test
    public void given_when_then() {
        //given-precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Ramesh")
//                .lastName("fadatare")
//                .email("ramesh@gmail.com")
//                .build();
        employeeRepository.save(employee);

        //when-action or the behaviour that we are going test
        Employee savedemployee = employeeRepository.findById(employee.getId()).get();
        savedemployee.setEmail("ram@gmail.com");
        savedemployee.setFirstName("ram");

        Employee updatedEmployee = employeeRepository.save(savedemployee);

        //then - verify the output
        assertThat(updatedEmployee.getEmail()).isEqualTo("ram@gmail.com");
        assertThat(updatedEmployee.getFirstName()).isEqualTo("ram");
    }

    //JUnit test for
    @Test
    public void givenEmployeeObject_whenDelete_thenRemoveEmployee() {
        //given-precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Ramesh")
//                .lastName("Fadatare")
//                .email("ramesh@gmail.com")
//                .build();
        employeeRepository.save(employee);
        //when-action or the behaviour that we are going test
        employeeRepository.delete(employee);
        Optional<Employee> employeeOptional = employeeRepository.findById(employee.getId());
        //then - verify the output
        assertThat(employeeOptional).isEmpty();
    }


    //JUnit test for custom query using JPQL with index
    @DisplayName("JUnit test for custom query using JPQL with index")
    @Test
    public void givenFirstNameAndLastName_whenFindByJPQL_thenReturnEmployeeObject() {
        //given-precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Ramesh")
//                .lastName("Fadatare")
//                .email("ramesh@gmail.com")
//                .build();
        employeeRepository.save(employee);
        String firstName = "Ramesh";
        String lastName = "Fadatare";
        //when-action or the behaviour that we are going test
        Employee savedEmployee = employeeRepository.findByJPQL(firstName, lastName);
        //then - verify the output
        assertThat(savedEmployee).isNotNull();
    }


    //JUnit test for custom query using JPQL with NamedParams
    @DisplayName("JUnit test for custom query using JPQL with Named Params")
    @Test
    public void givenFirstNameAndLastName_whenFindByJPQLNamedParams_thenReturnEmployeeObject() {
        //given-precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Ramesh")
//                .lastName("Fadatare")
//                .email("ramesh@gmail.com")
//                .build();
        employeeRepository.save(employee);
        String firstName = "Ramesh";
        String lastName = "Fadatare";
        //when-action or the behaviour that we are going test
        Employee savedEmployee = employeeRepository.findByJPQLNamedParams(firstName, lastName);
        //then - verify the output
        assertThat(savedEmployee).isNotNull();
    }

         //JUnit test for custom query using native SQL with index
    @DisplayName("JUnit test for custom query using native SQL with index")
         @Test
         public void givenFirstNameAndLastName_whenFindByNativeSQL_thenReturnEmployeeObject(){
             //given-precondition or setup
//             Employee employee = Employee.builder()
//                     .firstName("Ramesh")
//                     .lastName("Fadatare")
//                     .email("ramesh@gmail.com")
//                     .build();
             employeeRepository.save(employee);


             //when-action or the behaviour that we are going test
             Employee savedEmployee = employeeRepository.findByNativeSQL(employee.getFirstName(), employee.getLastName());
             //then - verify the output
             assertThat(savedEmployee).isNotNull();
         }

    //JUnit test for custom query using native SQL with named params
    @DisplayName("JUnit test for custom query using native SQL with named params")
    @Test
    public void givenFirstNameAndLastName_whenFindByNativeSQLNamed_thenReturnEmployeeObject(){
        //given-precondition or setup
//        Employee employee = Employee.builder()
//                .firstName("Ramesh")
//                .lastName("Fadatare")
//                .email("ramesh@gmail.com")
//                .build();
        employeeRepository.save(employee);
        //when-action or the behaviour that we are going test
        Employee savedEmployee = employeeRepository.findByNativeSQLNamed(employee.getFirstName(), employee.getLastName());
        //then - verify the output
        assertThat(savedEmployee).isNotNull();
    }


}
