package com.misdaque.productcatalogservice.repositories;

import com.misdaque.productcatalogservice.models.Category;
import com.misdaque.productcatalogservice.models.Product;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProductRepoTest {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private CategoryRepo categoryRepo;

    @Test
    @Transactional
    public void testQuery() {

        List<Product> productsByAmountBetween = productRepo.findProductsByAmountBetween(50.0, 500.0);
        System.out.println();


    }

    @Test
    @Transactional
    public void testFetchModeAndFetchType() {

        Category category = categoryRepo.findById(5L).get();
        System.out.println();
        for (Product product : category.getProducts()) {
            System.out.println(product);
        }
    }

    @Test
    @Transactional
    public void testFetchModeAndFetchTypeWithNPlusOneProblem() {

        List<Category> categories = categoryRepo.findAll();
        System.out.println();

        for (Category category : categories) {
            System.out.println(category);
            for (Product product : category.getProducts()) {
                System.out.println(product);
            }
        }
    }

    @Test
    @Transactional
    public void testFetchModeAndFetchTypeWithNPlusOneProblemWithMultipleCategoryIds() {

        List<Category> categories = categoryRepo.findAllById(List.of(1L, 2L, 3L));
        System.out.println();

        for (Category category : categories) {
            System.out.println(category);
            for (Product product : category.getProducts()) {
                System.out.println(product);
            }
        }
    }
}