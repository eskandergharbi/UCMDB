package com.nettom.ace.ucmdb.domain.dao.customer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

@Repository
public class IdGeneratorDao {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Long> reserveIds(String dataType, int numIds) throws Exception {
        String statement = "SELECT G.LAST_USED_ID FROM ID_GENERATOR G WHERE G.GENERATOR_NAME = ?";
        Query query = entityManager.createNativeQuery(statement);
        query.setParameter(1, dataType);

        Long max = 0L;
        List<?> resultList = query.getResultList();

        if (resultList.isEmpty()) {
            query = entityManager.createNativeQuery("INSERT INTO ID_GENERATOR (GENERATOR_NAME, LAST_USED_ID) VALUES (?, ?)");
            query.setParameter(1, dataType); 
            query.setParameter(2, BigDecimal.ZERO);
            query.executeUpdate();
        } else {
            max = ((Number) resultList.get(0)).longValue(); 
        }

        List<Long> ids = new ArrayList<>();
        statement = "UPDATE ID_GENERATOR SET LAST_USED_ID = ? WHERE GENERATOR_NAME = ?";
        query = entityManager.createNativeQuery(statement);
        query.setParameter(1, new BigDecimal(max + numIds));
        query.setParameter(2, dataType);

        int count = query.executeUpdate();
        if (count == 0) {
            throw new Exception("Could not reserve ID!!");
        }

        for (int i = 1; i <= numIds; i++) {
            ids.add(max + i);
        }

        return ids;
    }
}
