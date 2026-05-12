package org.example.jobseekingsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name must be included!")
    @Size(min = 5, message = "Name must consist of five letters or more")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Name must consist of characters only!")
    @Column(columnDefinition = "varchar(15)", nullable = false)
    private String name;



    @NotEmpty(message = "Email must be included!")
    @Email(message = "Email must be in a valid email format!")
    @Column(columnDefinition = "varchar(40)", unique = true, nullable = false)
    private String email;



    @NotEmpty(message = "Password must be included!")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,}$")
    @Column(columnDefinition = "varchar(30)", unique = true, nullable = false)
    private String password;


    @NotNull(message = "Age must be included!")
    @Positive(message = "Age must be positive!")
    @Min(value = 21, message = "You have to be 21 or more to register!")
    @Column(columnDefinition = "int", nullable = false)
    @Check(constraints = "age >= 21")
    private Integer age;


    @NotEmpty(message = "Role must be included!")
    @Pattern(regexp = "^(JOB_SEEKER|EMPLOYER)$")
    @Check(constraints = "role IN ('JOB_SEEKER', 'EMPLOYER')")
    private String role;

}
