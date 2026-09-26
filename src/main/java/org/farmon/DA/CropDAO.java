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
    }
//    public List<String> listCropCat() {
//        EntityManager em = getEntityManager();
//        TypedQuery<String> query = em.createNamedQuery("Crop.listAllCropCat", String.class);
//        List<String> listofcropcat = query.getResultList();
//        return listofcropcat;
//    }
    
//    public List<String> listCropName(String cropcategory) {
//        EntityManager em = getEntityManager();
//        TypedQuery<String> query = em.createNamedQuery("Crop.listNameByCat", String.class);
//        query.setParameter("cropcategory", cropcategory);        
//        List<String> listofcroppk = query.getResultList();
//        return listofcroppk;
//    }
//    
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
//        EntityManager em = getEntityManager();
//        TypedQuery<Crop> query = em.createNamedQuery("Crop.listActiveCrops", Crop.class);            
//        List<Crop> listofcrop = query.getResultList();
//        return listofcrop;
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
    
//    public List<Crop> getCropsPerSite(int siteid) {
//        EntityManager em = getEntityManager();
//        TypedQuery<Crop> query = em.createNamedQuery("Crop.getCropsPerSite", Crop.class);   
//        query.setParameter("siteid", siteid);
//        List<Crop> listofcrop = query.getResultList();
//        return listofcrop;
//    }
    
    public List<Crop> getCroplistForCropId(int id) {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.cropForId", Crop.class); 
        query.setParameter("cropid", id);                   
        return query.getResultList();
    }
    
    public List<Crop> getCropCountForCropId(int id) {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.cropCountForCrop", Crop.class); 
        query.setParameter("cropid", id);                   
        return query.getResultList();
    }
    
    public Crop getCropForId(int id) {
        EntityManager em = getEntityManager();
        TypedQuery<Crop> query = em.createNamedQuery("Crop.cropForId", Crop.class); 
        query.setParameter("cropid", id);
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
    
}
