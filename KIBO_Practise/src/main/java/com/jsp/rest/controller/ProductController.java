package com.jsp.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.rest.services.ProductService;
import com.kibocommerce.sdk.catalogadministration.models.CatalogAdminsProduct;
import com.kibocommerce.sdk.catalogadministration.models.CatalogAdminsProductCollection;
import com.kibocommerce.sdk.catalogadministration.models.ProductInCatalogInfo;
import com.kibocommerce.sdk.common.ApiException;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	ProductService service;
	
	//add products
	@PostMapping
	public ResponseEntity<?> addProducts(@RequestBody CatalogAdminsProduct product)
	{
		try {
			CatalogAdminsProduct addProduct  =service.addProduct(product);
			return ResponseEntity.ok(addProduct);
		}
		catch(ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
	
	@PostMapping("/addInCatalog/{productCode}")
	public ResponseEntity<?> addProductInCatalog(
	        @PathVariable String productCode,
	        @RequestBody ProductInCatalogInfo product) {
	    try {
	        ProductInCatalogInfo result =
	                service.addProductInCatalog(productCode, product);
	        return ResponseEntity.ok(result);
	    } catch (ApiException e) {
	        return ResponseEntity.status(e.getCode()).body(e.getMessage());
	    }
	}
	
	@GetMapping("/{productId}")
	public ResponseEntity<?> getProduct(@PathVariable String productCode){
		try {
			CatalogAdminsProduct getProduct=service.getProduct(productCode);
			return ResponseEntity.ok(getProduct);
		}
		catch(ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
	
    @GetMapping	
	public ResponseEntity<?> getProducts(){
		try {
			CatalogAdminsProductCollection getProducts=service.getProducts();
			return ResponseEntity.ok(getProducts);
			
		}
		catch(ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
	
    @PutMapping("/{productCode}")
    public ResponseEntity<?> updateProducts(
            @PathVariable String productCode,
            @RequestBody CatalogAdminsProduct product) {

        try {
            CatalogAdminsProduct updated =
                    service.updateProduct(productCode, product);
            return ResponseEntity.ok(updated);

        } catch (ApiException e) {
            return ResponseEntity.status(e.getCode()).body(e.getMessage());
        }
    }

    @GetMapping("/getProduct/{productCode}/{catalogId}")
	public ResponseEntity<?> getProductInCatalog(@PathVariable String productCode,@PathVariable Integer catalogId )
	{
		try {
			ProductInCatalogInfo getProductInCatalog=service.getProductInCatalog(productCode, catalogId);
			return ResponseEntity.ok(getProductInCatalog);
		}
		catch(ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
    
    @GetMapping("/getProduct/{productCode}")
    public ResponseEntity<?> getProductincatalogs(@PathVariable String productCode){
    	try {
    		List<ProductInCatalogInfo> list=service.getProductInCatalogs(productCode);
    		return ResponseEntity.ok(list);
    	}
    	catch(ApiException e) {
    		return ResponseEntity.status(e.getCode()).body(e.getMessage());
    	}
    	
    }
    
    @PutMapping("/update/{productCode}/{catalogId}")
    public ResponseEntity<?> updateProductInCatalog(@PathVariable String productCode,@PathVariable Integer catalogId,@RequestBody ProductInCatalogInfo product){
    	try {
    		ProductInCatalogInfo update=service.updateProductInCatalog(productCode, catalogId, product);
    		return ResponseEntity.ok(update);
    	}
    	catch(ApiException e) {
    		return ResponseEntity.status(e.getCode()).body(e.getMessage());
    	}
    }

    
    @DeleteMapping("/{productId}")
	public ResponseEntity<?> deleteProduct(@PathVariable String productId){
		try {
			service.deleteProduct(productId);
			return ResponseEntity.ok().body("Product deleted");
		}catch(ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
    
    @DeleteMapping("/delete/{productId}/{catalogId}")
    public ResponseEntity<?> deleteProductInCatalog(@PathVariable String productId,@PathVariable Integer catalogId){
    	try {
    		service.deleteProductInCatalog(productId,catalogId);
    		return ResponseEntity.ok().body("Product deleted in catalog");
    	}
    	catch(ApiException e) {
    		return ResponseEntity.status(e.getCode()).body(e.getMessage());
    	}
    }
}
