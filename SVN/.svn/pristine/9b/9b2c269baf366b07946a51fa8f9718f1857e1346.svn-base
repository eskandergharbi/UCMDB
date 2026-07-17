package com.nettom.ace.ucmdb.domain.config;

import java.lang.reflect.Method;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

import com.mobinets.nep.client.app.HasLogger;
/**
 * Aspect to ensure that Hibernate does not perform auto-flush for read-only transactions.
 *
 * In Hibernate 5, even methods annotated with @Transactional(readOnly = true) will trigger 
 * an automatic flush before executing queries (flush mode AUTO), which can cause:
 *   - HistoryInterceptor's onFlushDirty/onSave to be invoked unnecessarily
 *   - Recursive flush loops if reflective calculations access repositories
 *   - Unexpected InvocationTargetExceptions during reflective field evaluation
 *
 * This aspect intercepts all methods (and classes) annotated with @Transactional(readOnly = true)
 * and sets the Hibernate session flush mode to MANUAL before execution, preventing Hibernate
 * from flushing the persistence context for read-only queries.  
 *
 * Supports both class-level and method-level @Transactional annotations.  
 * Specifically designed to fix the "HistoryInterceptor called on read-only findAll" issue.
 */

//@Aspect
//@Component
public class HibernateFlushModeConfig implements HasLogger{

    @PersistenceContext
    private EntityManager entityManager;

    @Around("execution(* com.nettom.ace..*.*(..)) && " +
            "(@within(org.springframework.transaction.annotation.Transactional) || " +
            "@annotation(org.springframework.transaction.annotation.Transactional))")    public void applyManualFlushForReadOnly(JoinPoint jp) {
        MethodSignature signature = (MethodSignature) jp.getSignature();
        Method method = signature.getMethod();

        org.springframework.transaction.annotation.Transactional tx =
                method.getAnnotation(org.springframework.transaction.annotation.Transactional.class);

        if (tx == null) {
            tx = jp.getTarget().getClass().getAnnotation(org.springframework.transaction.annotation.Transactional.class);
        }

        if (tx != null && tx.readOnly()) {
            try {
                Session session = entityManager.unwrap(Session.class);
                if (session != null && session.isOpen()) {
                    session.setHibernateFlushMode(org.hibernate.FlushMode.MANUAL);
                    getLogger().debug("Set Hibernate FlushMode to MANUAL for read-only transaction in method: " + method.getName());
                    getLogger().debug("Current FlushMode: " + session.getHibernateFlushMode());
                    getLogger().debug("Is Session Open: " + entityManager.getTransaction().toString());
                }
            } catch (Exception ex) {
                // safe fallback
            }
        }
        try {
            Session session = entityManager.unwrap(Session.class);
            if (session != null && session.isOpen()) {
                 session.setHibernateFlushMode(org.hibernate.FlushMode.AUTO);
                 getLogger().debug("Current FlushMode: " + session.getHibernateFlushMode());
                 getLogger().debug("Is Session Open: " + entityManager.getTransaction().toString());
            }
        } catch (Exception ex) {
            // safe fallback
        }
    }
}
