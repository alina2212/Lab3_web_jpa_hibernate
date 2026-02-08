package com.example.jpahibernatelab.service;

import com.example.jpahibernatelab.entity.Category;
import com.example.jpahibernatelab.entity.Currency;
import com.example.jpahibernatelab.repository.CategoryRepository;
import com.example.jpahibernatelab.repository.CurrencyRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CurrencyService {
    private final CurrencyRepository currencyRepository;
    private final CategoryRepository categoryRepository;

    @Transactional
    public Currency createCurrency(String code, String name, Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Currency currency = new Currency();
        currency.setCode(code);
        currency.setName(name);
        currency.setCategory(category);

        return currencyRepository.save(currency);
    }

    @Transactional(readOnly = true)
    public List<Currency> getAllCurrencies() {
        return currencyRepository.findAllWithCategory();
    }

    @Transactional
    public void deleteCurrency(Long id) {
        currencyRepository.deleteById(id);
    }

    @Transactional
    public Currency updateCurrency(Long id, String code, String name, Long categoryId) {
        Currency currency = currencyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Currency not found"));

        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            currency.setCategory(category);
        }

        if (code != null)
            currency.setCode(code);
        if (name != null)
            currency.setName(name);

        return currencyRepository.save(currency);
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<Currency> getCurrenciesByCodeWithPagination(
            String code, org.springframework.data.domain.Pageable pageable) {
        return currencyRepository.findByCodeWithPagination(code, pageable);
    }
}