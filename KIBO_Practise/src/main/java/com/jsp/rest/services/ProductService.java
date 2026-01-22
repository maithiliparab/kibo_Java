package com.jsp.rest.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.rest.configuration.Config;
import com.kibocommerce.sdk.catalogadministration.api.ProductsApi;
import com.kibocommerce.sdk.catalogadministration.models.CatalogAdminsProduct;
import com.kibocommerce.sdk.catalogadministration.models.CatalogAdminsProductCollection;
import com.kibocommerce.sdk.catalogadministration.models.ProductInCatalogInfo;
import com.kibocommerce.sdk.common.ApiException;
import com.kibocommerce.sdk.common.ApiResponse;


@Service
public class ProductService {
	
	@Autowired
	Config configuration;
	
	//add the product
	public CatalogAdminsProduct addProduct(CatalogAdminsProduct catalogAdminsProduct) throws ApiException {
		ProductsApi api=ProductsApi.builder().withConfig(configuration.getConfiguration()).build();
		CatalogAdminsProduct addProducts=api.addProduct(catalogAdminsProduct);
		return addProducts;   
    }
	
	//add product in catalog
	 public ProductInCatalogInfo addProductInCatalog(String productCode, ProductInCatalogInfo productInCatalogInfo) throws ApiException {
         ProductsApi api=ProductsApi.builder().withConfig(configuration.getConfiguration()).build();
         ProductInCatalogInfo addProductInCatalogs=api.addProductInCatalog(productCode, productInCatalogInfo);
         return addProductInCatalogs;
	    }
	 
	
	 //get product By Id
	  public CatalogAdminsProduct getProduct(String productCode) throws ApiException {
		  ProductsApi api=ProductsApi.builder().withConfig(configuration.getConfiguration()).build();  
		  CatalogAdminsProduct getProduct =api.getProduct(productCode,null);
	        return getProduct;
	  }
	  
	  //get all products
	  public CatalogAdminsProductCollection getProducts() throws ApiException {
	        ProductsApi api=ProductsApi.builder().withConfig(configuration.getConfiguration()).build(); 
	        CatalogAdminsProductCollection getProducts=api.getProducts(null, null, null, null, null, null, null, null);
	        return getProducts;
	    }
	  
	  //update products  
	   public CatalogAdminsProduct updateProduct(String productCode,CatalogAdminsProduct updatedProduct) throws ApiException {
           ProductsApi api = ProductsApi.builder().withConfig(configuration.getConfiguration()).build();
           return api.updateProduct(productCode, updatedProduct);
		}
	   
	   //get Products in catalogs
	   public ProductInCatalogInfo getProductInCatalog(String productCode, Integer catalogId) throws ApiException {
	   ProductsApi api=ProductsApi.builder().withConfig(configuration.getConfiguration()).build();
	   return api.getProductInCatalog(productCode, catalogId);
	    }
	   
	   //get catlogDetails in product 
	   public List<ProductInCatalogInfo> getProductInCatalogs(String productCode) throws ApiException {
		ProductsApi api=ProductsApi.builder().withConfig(configuration.getConfiguration()).build();
	        List<ProductInCatalogInfo> list=api.getProductInCatalogs(productCode);
	        return list;
	    }
	   
	   //update product in catalog
	   public ProductInCatalogInfo updateProductInCatalog(String productCode, Integer catalogId, ProductInCatalogInfo productInCatalogInfo) throws ApiException {
	        ProductsApi api=ProductsApi.builder().withConfig(configuration.getConfiguration()).build();
	      return api.updateProductInCatalog(productCode, catalogId, productInCatalogInfo);
	    }
	   
	   //delete Product
	   public void deleteProduct(String productCode) throws ApiException {
		   ProductsApi api=ProductsApi.builder().withConfig(configuration.getConfiguration()).build();
		   api.deleteProduct(productCode);
	    }
	   
	   //delete product in catalog
	    public void deleteProductInCatalog(String productId, Integer catalogId) throws ApiException {
	    	ProductsApi api=ProductsApi.builder().withConfig(configuration.getConfiguration()).build();
			   api.deleteProductInCatalog(productId,catalogId);
	    }

}
