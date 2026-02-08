package com.example.jpahibernatelab;

import com.example.jpahibernatelab.entity.Category;
import com.example.jpahibernatelab.entity.Currency;
import com.example.jpahibernatelab.service.CategoryService;
import com.example.jpahibernatelab.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryService categoryService;
    private final CurrencyService currencyService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting Data Initialization...");


        Category category = categoryService.createCategory("Fiat");
        System.out.println("Created Category: " + category.getId() + " - " + category.getName());


        Currency usd = currencyService.createCurrency("USD", "US Dollar", category.getId());
        System.out.println("Created Currency: " + usd.getId() + " - " + usd.getCode());


        System.out.println("Categories count: " + categoryService.getAllCategories().size());
        System.out.println("Currencies count: " + currencyService.getAllCurrencies().size());


        categoryService.updateCategory(category.getId(), "Fiat Money");
        currencyService.updateCurrency(usd.getId(), "USD", "United States Dollar", null);
        System.out.println("Updated Category: " + categoryService.getCategoryById(category.getId()).getName());
        System.out.println("Updated Currency: " + currencyService.getAllCurrencies().get(0).getName());


        System.out.println("Pagination Test:");
        currencyService.getCurrenciesByCodeWithPagination("USD", PageRequest.of(0, 10))
                .forEach(c -> System.out.println("Found paginated currency: " + c.getName()));

        // 6. Delete
        // currencyService.deleteCurrency(usd.getId());
        // System.out.println("Deleted Currency. Count: " +
        // currencyService.getAllCurrencies().size());

        System.out.println("Data Initialization Completed Successfully.");
    }
}
