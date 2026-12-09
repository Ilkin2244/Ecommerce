package az.itbrains.ecommerce.models;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Data
@Entity
@Table(name="products")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Column(length = 50,nullable = false)
    String name;

    @Column(length=500,nullable = false)
    String description;

    @Column(precision = 10,scale=2,nullable = false)
    BigDecimal price;

    @Column(precision = 10,scale=2,nullable = false)
    BigDecimal discountPrice;

    @Column(columnDefinition = "boolean default false")
    boolean isNew;

    @Column(columnDefinition = "int default 0")
    int quantity;

    @Column(length = 13,nullable = false)
    String barcode;

    @ManyToOne
    Brand brand;






}
