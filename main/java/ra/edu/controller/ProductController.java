package ra.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.edu.model.entity.Product;
import ra.edu.service.ProductService;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public String index(Model model){
        model.addAttribute("list", productService.getProducts());
        return "listProducts";
    }

    @GetMapping("/add")
    public String addProduct(Model model){
        model.addAttribute("product",new Product());
        return "insertProduct";
    }

    @PostMapping("/add")
    public String doAddProduct(@ModelAttribute("product")Product product, Model model){
        boolean bl = productService.insertProduct(product);
        if(bl){
            return "redirect:/products";
        }else{
            model.addAttribute("product",product);
            model.addAttribute("error","Thêm mới sản phẩm thất bại!");
            return "insertProduct";
        }
    }
}
