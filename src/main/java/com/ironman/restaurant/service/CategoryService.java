package com.ironman.restaurant.service;

import com.ironman.restaurant.dto.category.CategoryOverviewResponse;
import java.util.List;

public interface CategoryService {
  List<CategoryOverviewResponse> findAll();
}
