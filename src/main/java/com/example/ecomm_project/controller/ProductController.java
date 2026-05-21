package com.example.ecomm_project.controller;


import com.example.ecomm_project.model.Product;
import com.example.ecomm_project.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public String home() {
        return "Hello";
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> productList = productService.getAllProducts();
        return new ResponseEntity<>(productList, HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Product product = productService.getProductById(id);
        if (product != null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile image) {
        try {
            Product savedProduct = productService.addProduct(product, image);

                return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);

        } catch (Exception e) {

            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
    @GetMapping("/product/{id}/image")
    public ResponseEntity<?> getProductImagebyId(@PathVariable Integer id)
    {
        Product product = productService.getProductById(id);
        if(product != null) {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.valueOf(product.getImageType()));

            byte[] image = product.getImageData();
            if (image != null) {
                return new ResponseEntity<>(image, headers, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>("No Product with the" + id +" found", HttpStatus.NOT_FOUND);
    }

   @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id, @RequestPart Product product, @RequestPart MultipartFile image) {
       Product prod;

       try {
           prod = productService.updateProductById(id, product, image);

       } catch (IOException e) {
           throw new RuntimeException(e);
       }

       if (prod != null) {
           return new ResponseEntity<>("product updated", HttpStatus.OK);
       } else {
           return new ResponseEntity<>("Product cannot be updated", HttpStatus.NOT_FOUND);
       }
   }

   @DeleteMapping("/product/{id}")
   public ResponseEntity<?> deleteProduct(@PathVariable Integer id)
   {
       Product prod = productService.getProductById(id);
       if(prod!=null)
       {
            productService.DeleteProductById(id);
            return new ResponseEntity<>("Product Deleted", HttpStatus.NO_CONTENT);
       }
       return new ResponseEntity<>("No Product found with the id " +id+" to be Deleted", HttpStatus.NOT_FOUND);
   }

   @GetMapping("/products/search")
   public ResponseEntity<List<Product>> search(@RequestParam String keyword){

        List<Product> pList= productService.searchByKeyword(keyword);
        return new ResponseEntity<>(pList, HttpStatus.OK);

   }

}
