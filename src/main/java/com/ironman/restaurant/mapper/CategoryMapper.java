package com.ironman.restaurant.mapper;

import com.ironman.restaurant.dto.category.CategoryOverviewResponse;
import com.ironman.restaurant.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI)
public interface CategoryMapper {

  @Mapping(target = "id", source = "id")
  @Mapping(target = "name", source = "name")
  @Mapping(target = "description", source = "description")
  CategoryOverviewResponse toOverviewResponse(Category category);
}
