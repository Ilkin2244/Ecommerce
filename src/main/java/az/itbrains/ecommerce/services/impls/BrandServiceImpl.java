package az.itbrains.ecommerce.services.impls;

import az.itbrains.ecommerce.dtos.brand.BrandCreateDTO;
import az.itbrains.ecommerce.dtos.brand.BrandHomeDTO;
import az.itbrains.ecommerce.dtos.brand.BrandUpdateDTO;
import az.itbrains.ecommerce.models.Brand;
import az.itbrains.ecommerce.repositories.BrandRepositories;
import az.itbrains.ecommerce.services.BrandService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {
    private final BrandRepositories brandRepositories;
    private final ModelMapper modelMapper;
    @Override
    public List<BrandHomeDTO> getHomeBrands() {
        return List.of();
    }
    @Override
    public BrandCreateDTO createNewBrand(BrandCreateDTO createDTO) {
        Brand findBrand = brandRepositories.findByNameInIgnoreCase(createDTO.getName());
        if(findBrand != null) {
            Brand brand = new Brand();git
            brand.setName(createDTO.getName());
            brand.setDescription(createDTO.getDescription());
            brandRepositories.save(brand);
        }
        return null;
    }
    @Override
    public BrandUpdateDTO getUpdateBrand(Long id) {
        return null;
    }
    @Override
    public BrandUpdateDTO updateBrand(Long id, BrandUpdateDTO updateDTO) {
        return null;
    }
    @Override
    public void deleteBrand(Long id) {
    }
}
