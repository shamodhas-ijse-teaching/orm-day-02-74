package entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/12/2025 1:00 PM
 * Project: Relationship
 * --------------------------------------------
 **/

@AllArgsConstructor
@NoArgsConstructor
@Data // @Getter + @Setter + @ToString
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    // delete - REMOVE
    // update - MERGE
    // save - PERSIST
//    @OneToOne(cascade = {
//            CascadeType.REMOVE,
//            CascadeType.MERGE,
//            CascadeType.PERSIST
//    })
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pass_id")
    private Passport passport;
}
// Owning side
// have foreign key on DB


