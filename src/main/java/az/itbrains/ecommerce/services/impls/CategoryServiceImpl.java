package az.itbrains.ecommerce.services.impls;

import az.itbrains.ecommerce.dtos.category.CategoryCreateDTO;
import az.itbrains.ecommerce.dtos.category.CategoryFeaturedDTO;
import az.itbrains.ecommerce.dtos.category.CategoryHomeDTO;
import az.itbrains.ecommerce.models.Category;
import az.itbrains.ecommerce.repositories.CategoryRepository;
import az.itbrains.ecommerce.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final ModelMapper modelMapper;
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(ModelMapper modelMapper, CategoryRepository categoryRepository) {
        this.modelMapper = modelMapper;
        this.categoryRepository = categoryRepository;
    }


    @Override
    public List<CategoryHomeDTO> geAllCategories() {
        List<Category>categoryList=categoryRepository.findAll();
        if(!categoryList.isEmpty()){

            List<CategoryHomeDTO> categories=categoryList
                    .stream()
                    .map(category -> modelMapper.map(category,CategoryHomeDTO.class))
                    .toList();
            return categories;
                }
        return List.of();
    }

    @Override
    public List<CategoryFeaturedDTO> getAllFeaturedCategories() {
        return null;
    }

    @Override
    public CategoryCreateDTO createCategory(CategoryCreateDTO createDTO) {
        return null;
    }
}
