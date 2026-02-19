package com.lms.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Instructor extends User {
    @OneToMany(mappedBy = "instructor")
    @JsonIgnore
    private List<Course> coursesTeaching = new ArrayList<>();
}
