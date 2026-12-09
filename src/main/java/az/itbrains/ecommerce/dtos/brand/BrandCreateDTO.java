package az.itbrains.ecommerce.dtos.brand;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)

public class BrandCreateDTO {
    String name;
    String description;
}
