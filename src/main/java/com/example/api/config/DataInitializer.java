package com.example.api.config;

import com.example.api.entity.Employee;
import com.example.api.entity.Organisation;
import com.example.api.repository.EmployeeRepository;
import com.example.api.repository.OrganisationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final OrganisationRepository organisationRepository;
    private final EmployeeRepository employeeRepository;

    @Bean
    CommandLineRunner init() {
        return args -> {
            // Create Organisations
            Organisation techCorp = Organisation.builder()
                    .name("TechCorp Solutions")
                    .address("123 Silicon Valley, CA 94025")
                    .industry("Technology")
                    .numberOfEmployees(150)
                    .build();

            Organisation financeCo = Organisation.builder()
                    .name("Finance Global Inc")
                    .address("456 Wall Street, NY 10001")
                    .industry("Finance")
                    .numberOfEmployees(500)
                    .build();

            Organisation healthCare = Organisation.builder()
                    .name("HealthCare Plus")
                    .address("789 Medical Plaza, Boston MA 02108")
                    .industry("Healthcare")
                    .numberOfEmployees(250)
                    .build();

            List<Organisation> organisations = organisationRepository.saveAll(
                    Arrays.asList(techCorp, financeCo, healthCare)
            );

            // Create Employees for TechCorp
            Employee emp1 = Employee.builder()
                    .firstName("John")
                    .lastName("Doe")
                    .email("john.doe@techcorp.com")
                    .department("Engineering")
                    .salary(95000.00)
                    .organisationId(organisations.get(0).getId())
                    .build();

            Employee emp2 = Employee.builder()
                    .firstName("Jane")
                    .lastName("Smith")
                    .email("jane.smith@techcorp.com")
                    .department("Product")
                    .salary(105000.00)
                    .organisationId(organisations.get(0).getId())
                    .build();

            Employee emp3 = Employee.builder()
                    .firstName("Bob")
                    .lastName("Johnson")
                    .email("bob.johnson@techcorp.com")
                    .department("Engineering")
                    .salary(88000.00)
                    .organisationId(organisations.get(0).getId())
                    .build();

            // Create Employees for Finance Global
            Employee emp4 = Employee.builder()
                    .firstName("Alice")
                    .lastName("Williams")
                    .email("alice.williams@financeglobal.com")
                    .department("Risk Management")
                    .salary(120000.00)
                    .organisationId(organisations.get(1).getId())
                    .build();

            Employee emp5 = Employee.builder()
                    .firstName("Charlie")
                    .lastName("Brown")
                    .email("charlie.brown@financeglobal.com")
                    .department("Trading")
                    .salary(150000.00)
                    .organisationId(organisations.get(1).getId())
                    .build();

            Employee emp6 = Employee.builder()
                    .firstName("Diana")
                    .lastName("Davis")
                    .email("diana.davis@financeglobal.com")
                    .department("Compliance")
                    .salary(95000.00)
                    .organisationId(organisations.get(1).getId())
                    .build();

            // Create Employees for HealthCare Plus
            Employee emp7 = Employee.builder()
                    .firstName("Edward")
                    .lastName("Miller")
                    .email("edward.miller@healthcareplus.com")
                    .department("Medical Services")
                    .salary(110000.00)
                    .organisationId(organisations.get(2).getId())
                    .build();

            Employee emp8 = Employee.builder()
                    .firstName("Fiona")
                    .lastName("Wilson")
                    .email("fiona.wilson@healthcareplus.com")
                    .department("Administration")
                    .salary(75000.00)
                    .organisationId(organisations.get(2).getId())
                    .build();

            Employee emp9 = Employee.builder()
                    .firstName("George")
                    .lastName("Taylor")
                    .email("george.taylor@healthcareplus.com")
                    .department("Research")
                    .salary(130000.00)
                    .organisationId(organisations.get(2).getId())
                    .build();

            Employee emp10 = Employee.builder()
                    .firstName("Helen")
                    .lastName("Anderson")
                    .email("helen.anderson@healthcareplus.com")
                    .department("Medical Services")
                    .salary(115000.00)
                    .organisationId(organisations.get(2).getId())
                    .build();

            employeeRepository.saveAll(Arrays.asList(
                    emp1, emp2, emp3, emp4, emp5, emp6, emp7, emp8, emp9, emp10
            ));

            System.out.println("===========================================");
            System.out.println("Sample data initialized successfully!");
            System.out.println("Created " + organisations.size() + " organisations");
            System.out.println("Created " + employeeRepository.count() + " employees");
            System.out.println("===========================================");
            System.out.println("API Endpoints available:");
            System.out.println("- GET    http://localhost:8080/employees");
            System.out.println("- GET    http://localhost:8080/employees/{id}");
            System.out.println("- POST   http://localhost:8080/employees");
            System.out.println("- PUT    http://localhost:8080/employees/{id}");
            System.out.println("- DELETE http://localhost:8080/employees/{id}");
            System.out.println("");
            System.out.println("- GET    http://localhost:8080/organisations");
            System.out.println("- GET    http://localhost:8080/organisations/{id}");
            System.out.println("- POST   http://localhost:8080/organisations");
            System.out.println("- PUT    http://localhost:8080/organisations/{id}");
            System.out.println("- DELETE http://localhost:8080/organisations/{id}");
            System.out.println("");
            System.out.println("Swagger UI: http://localhost:8080/docs");
            System.out.println("OpenAPI JSON: http://localhost:8080/api-docs");
            System.out.println("H2 Console: http://localhost:8080/h2-console");
            System.out.println("===========================================");
        };
    }
}
