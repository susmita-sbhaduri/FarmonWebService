/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.farmon.DA;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.UserTransaction;
import org.farmon.JPA.BatchdetailsJpaController;

/**
 *
 * @author sb
 */
public class BatchdetailsDAO extends BatchdetailsJpaController{
    public BatchdetailsDAO(UserTransaction utx, EntityManagerFactory emf) {
        super(utx, emf);
    }
    
    public int getMaxBatchDtlsId() {
        EntityManager em = getEntityManager();
        TypedQuery<Integer> query = em.createNamedQuery("Batchdetails.maxBatchDtlsId", Integer.class);        
        return query.getSingleResult();
    }
    
    public int getMaxBatchId() {
        EntityManager em = getEntityManager();
        TypedQuery<Integer> query = em.createNamedQuery("Batchdetails.maxBatchId", Integer.class);        
        return query.getSingleResult();
    }
    
}
