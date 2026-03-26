package com.boostmytool.beststore.contollers;

import com.boostmytool.beststore.models.Product;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;

import com.boostmytool.beststore.services.ProductsRepository;
import org.springframework.ui.Model;
import java.util.*;

@Controller
@RequestMapping("/")
public class FrondController {
    
    @Autowired
    private ProductsRepository repo;
    
    @GetMapping({""})
    public String FrondProductList (Model model) {
        List<Product> products = repo.findAll(Sort.by(Sort.Direction.DESC, "id"));
        model.addAttribute("products", products);
        return "index";
    }
    
    @GetMapping({"/show/{id}"})
    public String Show (Model model, @RequestParam int id) {
    	Product product = repo.findById(id).get();
        model.addAttribute("product", product);
        return "indexID";
    }
    
}
