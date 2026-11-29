package com.ironman.restaurant.controller;

import com.ironman.restaurant.dto.category.CategoryOverviewResponse;
import com.ironman.restaurant.service.CategoryService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

@RequiredArgsConstructor
@ApplicationScoped
@Path("/categories")
public class CategoryController {

  private final CategoryService categoryService;

  @APIResponse(
      responseCode = "200",
      description = "List of all categories",
      content =
          @Content(
              mediaType = MediaType.APPLICATION_JSON,
              schema =
                  @Schema(
                      type = SchemaType.ARRAY,
                      implementation = CategoryOverviewResponse.class)))
  @GET
  @Produces({MediaType.APPLICATION_JSON})
  public Response findAll() {
    return Response.ok(categoryService.findAll()).build();
  }
}
