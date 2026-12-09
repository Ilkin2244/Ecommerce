package az.itbrains.ecommerce.repositories;

import az.itbrains.ecommerce.models.Brand;
import az.itbrains.ecommerce.models.ProductPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BrandRepositories extends JpaRepository<Brand,Long> {
    Brand findByNameInIgnoreCase(String name);
}
