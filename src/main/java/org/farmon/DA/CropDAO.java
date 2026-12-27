/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.farmon.DA;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import jakarta.transaction.UserTransaction;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import org.farmon.JPA.CropJpaController;
import org.farmon.entities.Crop;
/**
 *
 * @author sb
 */
public class CropDAO extends CropJpaController{
    private UserTransaction myUtx;
    
    public CropDAO(UserTransaction utx, EntityManagerFactory emf) {
        super(utx, emf);
        this.myUtx = utx;
    }
    public List<Object[]> getCropListAll() {
        EntityManager em = getEntityManager();
        try {
            Query query = em.createNamedQuery("Crop.listAll");
            return query.getResultList();
        } catch (Exception e) {
            System.out.println("Error in getCropListAll: " + e.getMessage());
            return new ArrayList<>(); // Return empty list on failure
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public List<Object[]> getActiveCropList() {
        EntityManager em = getEntityManager();
        try {
            Query query = em.createNamedQuery("Crop.listActiveCrops");
            return query.getResultList();
        } catch (Exception e) {
            System.out.println("Error in getActiveCropList: " + e.getMessage());
            return new ArrayList<>(); // Return empty list on failure
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public Object[] getCropForHarvest(int harvestid) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Object[]> query = em.createNamedQuery("Crop.cropForHarvest", Object[].class);
            query.setParameter("harvestid", harvestid);
            return query.getSingleResult();
        } catch (jakarta.persistence.NoResultException e) {
            return null; // No matching row
        } catch (Exception e) {
            System.out.println("Error in getCropForHarvest: " + e.getMessage());
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }
    
    public List<Crop> getNonZCroplistForCropId(int cropid) {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.lstForNonzCropid", Crop.class);
        query.setParameter("cropid", cropid);
        return query.getResultList();
    }
    
    public List<Crop> getAllNonZStockCrop() {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.listAllNon0Crops", Crop.class);
        return query.getResultList();
    }
    
    public List<Crop> getZeroCroplistForCropId(int cropid) {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.lstForZeroCropid", Crop.class);
        query.setParameter("cropid", cropid);
        return query.getResultList();
    }
    
    public List<Crop> getAllZeroStockCrop() {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.listAll0Crops", Crop.class);
        return query.getResultList();
    }

    public List<Crop> getCroplistForCropId(int id) {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.cropForId", Crop.class); 
        query.setParameter("cropid", id);                   
        return query.getResultList();
    }
    
//    public List<Crop> getCropCountForCropId(int id) {
//        EntityManager em = getEntityManager();
//        TypedQuery<Crop> query = em.createNamedQuery("Crop.cropCountForCrop", Crop.class); 
//        query.setParameter("cropid", id);                   
//        return query.getResultList();
//    }
    
    public Crop getCropForId(int id) {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.cropForId", Crop.class); 
        query.setParameter("cropid", id);
        query.setMaxResults(1);            
        return query.getSingleResult();
    }
    
    public Crop getFirstRecForCropForIdHar(int cropid, int harvestid) {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.cropListForIdHarStartDt", Crop.class); 
        query.setParameter("cropid", cropid);
        query.setParameter("harvestid", harvestid);
        query.setMaxResults(1);            
        return query.getSingleResult();
    }
    
    public int getMaxIdCrop() {
        EntityManager em = getEntityManager();
        TypedQuery<Integer> query = em.createNamedQuery("Crop.getMaxIdCrop", Integer.class);        
        return query.getSingleResult();
    }
    
    public int getMaxCropId() {
        EntityManager em = getEntityManager();
        TypedQuery<Integer> query = em.createNamedQuery("Crop.getMaxCropId", Integer.class);        
        return query.getSingleResult();
    }
    
    public int deleteCropByCropId(int targetCropId) throws Exception {
        EntityManager em = null;
        int rowsDeleted = 0;
        try {
            myUtx.begin();
            em = getEntityManager();
            Query query = em.createNamedQuery("Crop.deleteCropByCropId");
            query.setParameter("cropid", targetCropId);
            rowsDeleted = query.executeUpdate();
            myUtx.commit();
        } catch (Exception ex) {
            if (myUtx != null) myUtx.rollback();
            throw ex;
        } finally {
            if (em != null) em.close();
        }
        return rowsDeleted;               
    }

    public int updateCropNameByCropId(int cropId, String newCropName) throws Exception {
        EntityManager em = null;
        int rowsUpdated = 0;
        try {
            myUtx.begin();
            em = getEntityManager();
            Query query = em.createNamedQuery("Crop.updateCropNameByCropId");
            query.setParameter("cropname", newCropName);
            query.setParameter("cropid", cropId);
            rowsUpdated = query.executeUpdate();
            myUtx.commit();

            // Clear cached Crop entities so subsequent reads reflect the new cropname
            em.getEntityManagerFactory().getCache().evict(Crop.class);
        } catch (Exception ex) {
            if (myUtx != null) {
                myUtx.rollback();
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
        return rowsUpdated;
    }
}
