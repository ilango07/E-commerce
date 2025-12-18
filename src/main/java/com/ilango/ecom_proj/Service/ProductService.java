package com.ilango.ecom_proj.Service;




import com.ilango.ecom_proj.Model.Product;
import com.ilango.ecom_proj.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public List<Product> getproducts() {
        return repo.findAll();
    }

    public Product getproductbyid(int id) {
        return repo.findById(id).get();

    }

    public Product addproduct(Product product, MultipartFile imageFile) throws IOException {
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());
        return repo.save(product);


    }

    public Product getimagebyid(int productId) {
        return repo.findById(productId).orElse(null);
    }

    public Product updateproductbyid(int id, Product product, MultipartFile imageFile) throws IOException {
        product.setImageData(imageFile.getBytes());
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        return repo.save(product);
    }


    public void deleteproductbyid(int id) {
        repo.deleteById(id);
    }
}


