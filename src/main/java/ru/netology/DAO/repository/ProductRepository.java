package ru.netology.DAO.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<String> getProductNames(String customerName) {
        return entityManager.createQuery(
                        "SELECT o.productName FROM OrderEntity o WHERE LOWER(o.customer.name) = LOWER(:name)", String.class)
                .setParameter("name", customerName)
                .getResultList();
    }
}