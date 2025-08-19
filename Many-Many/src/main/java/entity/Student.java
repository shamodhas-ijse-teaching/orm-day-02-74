package entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/19/2025 9:39 AM
 * Project: Relationship
 * --------------------------------------------
 **/

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private int id;
    private String name;

    @ManyToMany
    @JoinTable(
            name = "hello",
            joinColumns = @JoinColumn(name = "st_id"),
            // this table foreign key cloumn name (Student table)

            inverseJoinColumns = @JoinColumn(name = "co_id")
            // author table foreign key column name (Course table)
    )
    private List<Course> courses;
}
