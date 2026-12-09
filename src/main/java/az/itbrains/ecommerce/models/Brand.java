package az.itbrains.ecommerce.models;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Entity
@Table(name="brands")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class Brand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(length=50,nullable = false)
    String name;

    @Column(length=500,nullable = false)
    String description;
}
