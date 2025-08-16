package net.javaguides.springboottesting.service;

import net.javaguides.springboottesting.exception.ResourceNotFoundException;
import net.javaguides.springboottesting.model.Employee;
import net.javaguides.springboottesting.repository.EmployeeRepository;
import net.javaguides.springboottesting.service.impl.EmployeeServiceImpl;
import  static org.assertj.core.api.Assertions.assertThat;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTests {

    @Mock
    private EmployeeRepository employeeRepository;
    @InjectMocks
    private EmployeeServiceImpl employeeServiceimpl;
    private Employee employee;

    @BeforeEach
    public void setup() {
        this.employee = Employee.builder()
                .id(1L)
                .firstName("Ramesh")
                .lastName("Fadatare")
                .email("ramesh@gmail.com")
                .build();
    }

    @DisplayName("JUnit test for saveEmployee method")
    @Test
    public void givenEmployeeObject_whenSaveEmployee_thenReturnEmployeeObject() {
        
        //given-precondition or setup
        given(employeeRepository.findByEmail(employee.getEmail()))
                .willReturn(Optional.empty());
        given(employeeRepository.save(employee))
                .willReturn(employee);
        //when-action or the behaviour that we are going test
        Employee savedEmployee = employeeServiceimpl.saveEmployee(employee);
        //then - verify the output
        assertThat(savedEmployee).isNotNull();
    }

    //JUnit test for saveEmployee 2nd method
    @DisplayName("JUnit test for saveEmployee method which throws exception")
    @Test
    public void givenExistingEmail_whenSaveEmployee_thenThrowsException() {
        //given-precondition or setup
        given(employeeRepository.findByEmail(employee.getEmail()))
                .willReturn(Optional.of(employee));

        //given(employeeRepository.save(employee)).willReturn(employee);
        //when-action or the behaviour that we are going test
      org.junit.jupiter.api.Assertions.assertThrows(ResourceNotFoundException.class,()->{
        employeeServiceimpl.saveEmployee(employee);
      });
        //then - verify the output
        verify(employeeRepository,never()).save(any(Employee.class));
    }


        //JUnit test for getAllEmployees method
    @DisplayName("JUnit test for getAllEmployees method")
        @Test
        public void givenEmployeesList_whenGetAllEmployees_thenReturnEmployeesList(){
            //given-precondition or setup
            Employee employee1=Employee.builder()
                .id(2L)
                .firstName("Tony")
                .lastName("stark")
                .email("tony@gmail.com")
                .build();
            given(employeeRepository.findAll()).willReturn(List.of(employee,employee1));
           // when-action or the behaviour that we are going test
            List<Employee> employeesList = employeeServiceimpl.getAllEmployees();

            //then - verify the output
            assertThat(employeesList).isNotNull();
            assertThat(employeesList.size()).isEqualTo(2);
        }

    //JUnit test for getAllEmployees method
    @DisplayName("JUnit test for getAllEmployees method Negative Scenerio")
    @Test
    public void givenEmployeesList_whenGetAllEmployees_thenReturnEmployeesListForNegativeScenerio(){
        //given-precondition or setup
        Employee employee1=Employee.builder()
                .id(2L)
                .firstName("Tony")
                .lastName("stark")
                .email("tony@gmail.com")
                .build();
        given(employeeRepository.findAll()).willReturn(Collections.emptyList());
        // when-action or the behaviour that we are going test
        List<Employee> employeesList = employeeServiceimpl.getAllEmployees();

        //then - verify the output
        assertThat(employeesList).isEmpty();
        assertThat(employeesList.size()).isEqualTo(0);
    }

    // JUnit test for getEmployeeById method
     @Test
     @DisplayName("JUnit test for getEmployeeById method")
    public void givenEmployeeId_whenGetEmployeeById_thenReturnEmployeeObject(){
        //given
        given(employeeRepository.findById(1L)).willReturn(Optional.of(employee));
        //when
         Employee savedEmployee = employeeServiceimpl.getEmployeeById(employee.getId()).get();
         //then
         assertThat(savedEmployee).isNotNull();
     }

          //JUnit test for updateEmployee method
          @Test
          @DisplayName("JUnit test for updateEmployee method")
          public void givenEmployeeObject_whenUpdateEmployee_thenReturnUpdatedEmployee(){
              //given-precondition or setup
              given(employeeRepository.save(employee)).willReturn(employee);
              employee.setFirstName("Ram");
              employee.setEmail("ram@gmail.com");
              //when-action or the behaviour that we are going test
              Employee updatedEmployee = employeeServiceimpl.updateEmployee(employee);
              //then - verify the output
              assertThat(updatedEmployee.getFirstName()).isEqualTo("Ram");
              assertThat(updatedEmployee.getEmail()).isEqualTo("ram@gmail.com");
          }

         // Junit test for deleteEmployee method
    @DisplayName("Junit test for deleteEmployee method ")
    @Test
    public void givenExistingEmployeeId_whenDeleteEmployee_thenDeleteCalled() {
        // Given
        long employeeId = 1L;
   willDoNothing().given(employeeRepository).deleteById(employeeId);
        // When
        employeeServiceimpl.deleteEmployee(employeeId);

        // Then
        verify(employeeRepository, times(1)).deleteById(employeeId);
    }





}
