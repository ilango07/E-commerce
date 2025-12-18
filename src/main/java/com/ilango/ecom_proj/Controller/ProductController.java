package com.ilango.ecom_proj.Controller;



import com.ilango.ecom_proj.Model.Product;
import com.ilango.ecom_proj.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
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
    private ProductService service;


    @GetMapping("/products")
    public ResponseEntity<List<Product>> getproducts(){
        return new ResponseEntity<>(service.getproducts(),HttpStatus.OK);
    }


    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getproductbyid(@PathVariable int id) {
        Product product = service.getproductbyid(id);
        if (product == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
    }
    @PostMapping("/product")
    public ResponseEntity<?> addproduct(@RequestPart Product product, @RequestPart MultipartFile imageFile ){
        try {
            Product product1 = service.addproduct(product, imageFile);
            return new ResponseEntity<>(product1, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getimagebyid(@PathVariable int productId) {
        Product product=service.getimagebyid(productId);
        byte[] ImageFile=product.getImageData();
        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType()))
                .body(ImageFile);
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateproductbyid(@PathVariable int id,@RequestPart Product product, @RequestPart MultipartFile imageFile ) throws IOException {
        try{
            Product product1=service.updateproductbyid(id,product,imageFile);
            if(product1!=null){
                return new ResponseEntity<>("Updated",HttpStatus.OK);
            }
            else {
                return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
        }




    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteproductbyid(@PathVariable int id) {
        Product product1=service.getproductbyid(id);

        if(product1!=null){
            service.deleteproductbyid(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>("Failed to delete product", HttpStatus.BAD_REQUEST);
        }


    }

}






