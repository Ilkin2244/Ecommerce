package az.itbrains.ecommerce.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@Entity
@Table(name="products")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class ProductPhoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(length = 100,nullable = false)
    String alt;

    @Column(nullable = false)
    String url;

    @Column(columnDefinition = "boolean default false")
    boolean isThumbnail;

    @ManyToOne
    Product product;

}
