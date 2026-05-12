package org.example.jobseekingsystem.Model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Title must be included!")
    @Size(min = 5, message = "Title must consist of five letters or more")
    @Column(columnDefinition = "varchar(15)", nullable = false)
    private String title;


    @NotEmpty(message = "Location must be included!")
    @Size(min = 5, message = "Location must consist of five letters or more")
    @Column(columnDefinition = "varchar(15)", nullable = false)
    private String location;

    @NotNull(message = "Salary must be included!")
    @Positive(message = "Salary must be positive!")
    @Column(columnDefinition = "int", nullable = false)
    @Check(constraints = "salary > 0")
    private Integer salary;


    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "date default current_date", nullable = false)
    private LocalDate postingDate;
}
