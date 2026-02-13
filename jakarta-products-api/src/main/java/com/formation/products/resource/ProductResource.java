package com.formation.products.resource;

import com.formation.products.model.Product;
import com.formation.products.service.ProductService;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.net.URI;
import java.util.List;

@Path("/products")
@RequestScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @Inject
    private ProductService productService;

    @Context
    private UriInfo uriInfo;

    // GET /products ou GET /products?category=X
    @GET
    public Response getProducts(@QueryParam("category") String category) {
        List<Product> products;
        if (category != null && !category.isEmpty()) {
            products = productService.getProductsByCategory(category);
        } else {
            products = productService.getAllProducts();
        }
        return Response.ok(products).build();
    }

    // GET /products/{id}
    @GET
    @Path("/{id}")
    public Response getProduct(@PathParam("id") String id) {
        return productService.getProduct(id)
                .map(product -> Response.ok(product).build())
                .orElse(Response.status(Response.Status.NOT_FOUND)
                        .entity(new ErrorMessage("Produit non trouvé"))
                        .build());
    }

    // POST /products
    @POST
    public Response createProduct(Product product) {
        Product created = productService.createProduct(product);
        URI location = uriInfo.getAbsolutePathBuilder()
                .path(created.getId())
                .build();
        return Response.created(location).entity(created).build();
    }

    // PUT /products/{id}
    @PUT
    @Path("/{id}")
    public Response updateProduct(@PathParam("id") String id, Product updatedProduct) {
        try {
            Product updated = productService.updateProduct(id, updatedProduct);
            return Response.ok(updated).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorMessage(e.getMessage()))
                    .build();
        }
    }

    // PATCH /products/{id}/stock
    @PATCH
    @Path("/{id}/stock")
    public Response updateStock(@PathParam("id") String id, int quantity) {
        try {
            productService.updateStock(id, quantity);
            return Response.ok().build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorMessage(e.getMessage()))
                    .build();
        }
    }

    // DELETE /products/{id}
    @DELETE
    @Path("/{id}")
    public Response deleteProduct(@PathParam("id") String id) {
        try {
            productService.deleteProduct(id);
            return Response.noContent().build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorMessage(e.getMessage()))
                    .build();
        }
    }

    // Classe interne pour gérer les messages d'erreur
    public static class ErrorMessage {
        private String message;

        public ErrorMessage() {}

        public ErrorMessage(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }
    }
}
