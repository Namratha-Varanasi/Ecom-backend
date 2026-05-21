package com.example.ecomm_project.service;

import com.example.ecomm_project.model.Product;
import com.example.ecomm_project.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts(){

      return productRepository.findAll();
    }

    public Product getProductById(int id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile image) throws IOException {

        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());

        return productRepository.save(product);

    }

    public Product updateProductById(Integer id, Product product, MultipartFile image) throws IOException {

        Product existingProduct = productRepository.findById(id).orElseThrow(()->new RuntimeException("No Product found"));

        existingProduct.setName(product.getName());
        existingProduct.setBrand(product.getBrand());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setDesc(product.getDesc());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setReleaseDate((product.getReleaseDate()));
        existingProduct.setAvailable(product.getAvailable());
        existingProduct.setStockQuantity(product.getStockQuantity());

        if(image!= null && !image.isEmpty())
        {
            existingProduct.setImageData(image.getBytes());
            existingProduct.setImageName(image.getOriginalFilename());
            existingProduct.setImageType(image.getContentType());
        }
      return productRepository.save(existingProduct);
    }

    public void DeleteProductById(Integer id) {

        productRepository.deleteById(id);
    }

    public List<Product> searchByKeyword(String keyword) {

       return productRepository.searchByKeyword(keyword.toLowerCase());
    }
}
