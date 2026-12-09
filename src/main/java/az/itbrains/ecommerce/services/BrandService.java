package az.itbrains.ecommerce.services;

import az.itbrains.ecommerce.dtos.brand.BrandCreateDTO;
import az.itbrains.ecommerce.dtos.brand.BrandHomeDTO;
import az.itbrains.ecommerce.dtos.brand.BrandUpdateDTO;
import az.itbrains.ecommerce.models.Brand;

import java.util.List;

public interface BrandService {
    List<BrandHomeDTO> getHomeBrands();
    BrandCreateDTO createNewBrand(BrandCreateDTO createDTO);
    BrandUpdateDTO getUpdateBrand(Long id);
    BrandUpdateDTO updateBrand(Long id, BrandUpdateDTO updateDTO);
    void deleteBrand(Long id);
}
