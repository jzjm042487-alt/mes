package com.yuejun.springboot.wjjk.productcatalog;

import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.wjjk.productcatalog.dao.ProductCatalogDao;
import com.yuejun.springboot.wjjk.productcatalog.dao.QueryProductCatalogDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/productCatalog")
public class ProductCatalogController {

    @Autowired
    private ProductCatalogServiceImpl productCatalogServiceImpl;


    @ResponseBody
    @PostMapping("/queryRawmaterialcatalog")
    AjaxResult queryRawmaterialcatalog() {
        return productCatalogServiceImpl.queryRawmaterialcatalog();
    }


    @ResponseBody
    @PostMapping("/queryProductCatalog")
    AjaxResult queryProductCatalog(@RequestBody QueryProductCatalogDao var1) {
        return productCatalogServiceImpl.queryProductCatalog(var1);
    }


    @ResponseBody
    @PostMapping("/saveProductCatalog")
    AjaxResult saveProductCatalog(@RequestBody ProductCatalogDao var1) {
        return productCatalogServiceImpl.saveProductCatalog(var1);
    }


    @ResponseBody
    @PostMapping("/deleteProductCatalog/{id}")
    AjaxResult deleteProductCatalog(@PathVariable("id") String var1) {
        return productCatalogServiceImpl.deleteProductCatalog(var1);
    }


    @ResponseBody
    @PostMapping("/insertProductCatalogData")
    AjaxResult insertProductCatalogData() {
        return productCatalogServiceImpl.insertProductCatalogData();
    }

    @ResponseBody
    @PostMapping("/dataPush")
    AjaxResult dataPush() {
        return productCatalogServiceImpl.dataPush();
    }




}
