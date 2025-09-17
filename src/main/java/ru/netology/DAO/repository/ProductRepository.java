package ru.netology.DAO.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class ProductRepository {

    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private final String sqlQuery;

    private static final Logger log = LoggerFactory.getLogger(ProductRepository.class);

    @Autowired
    public ProductRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
        this.sqlQuery = read("myScript.sql");
    }

    public List<String> getProductNames(String name) {
        Map<String, Object> params = new HashMap<>();
        params.put("name", name);

        log.info("Выполняется запрос с параметром name = {}", name);

        List<String> products = namedParameterJdbcTemplate.query(
                sqlQuery,
                params,
                (rs, rowNum) -> rs.getString("product_name")
        );

        if (products.isEmpty()) {
            log.warn("По клиенту с именем '{}' продукты не найдены", name);
        } else {
            log.info("Найдено продуктов: {}", products.size());
            products.forEach(product -> log.info("Продукт: {}", product));
        }

        return products;
    }

    private static String read(String scriptFileName) {
        try (InputStream is = new ClassPathResource(scriptFileName).getInputStream();
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))) {
            return bufferedReader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}