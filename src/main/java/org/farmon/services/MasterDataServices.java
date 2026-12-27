/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.farmon.services;

import jakarta.persistence.Persistence;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.transaction.UserTransaction;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import org.farmon.DA.BatchdetailsDAO;
import org.farmon.DA.BatchprogDAO;
import org.farmon.DA.BuyerDAO;

import org.farmon.DA.UserDAO;
import org.farmon.DA.CropDAO;
import org.farmon.DA.CropprodDAO;
import org.farmon.DA.EmployeeDAO;
import org.farmon.DA.ExpenseDAO;
import org.farmon.DA.FarmresourceDAO;
import org.farmon.DA.EmpLeaveDAO;
import org.farmon.DA.EmpexpenseDAO;
//import org.bhaduri.machh.DA.EmployeeDAO;
//import org.bhaduri.machh.DA.ExpenseDAO;
import org.farmon.DA.HarvestDAO;
import org.farmon.DA.InventoryDAO;
import org.farmon.DA.LabourCropDAO;
import org.farmon.DA.ProdStageDAO;
import org.farmon.DA.ResAcquireDAO;
import org.farmon.DA.ResourceCropDAO;
import org.farmon.DA.SalesDAO;
import org.farmon.DA.ShopDAO;
import org.farmon.DA.ShopResDAO;
import org.farmon.DA.SiteDAO;
import org.farmon.DA.TaskplanDAO;
import org.farmon.DA.SensorDataDAO;
import org.farmon.DA.SensorDtlsDAO;
//import org.bhaduri.machh.DA.ShopResCropDAO;

import org.farmon.farmondto.EmpExpDTO;
import org.farmon.farmondto.EmpLeaveDTO;
import org.farmon.farmondto.FarmresourceDTO;
import org.farmon.farmondto.ResAcqReportDTO;
import org.farmon.farmondto.ResAcquireDTO;
//import org.bhaduri.machh.DTO.ResCropAllSummaryDTO;
//import org.bhaduri.machh.DTO.ResCropSummaryDTO;
import org.farmon.farmondto.ShopDTO;
//import org.bhaduri.machh.DTO.ShopResCropDTO;
import org.farmon.farmondto.ShopResDTO;
import org.farmon.farmondto.SiteDTO;
import org.farmon.farmondto.TaskPlanDTO;
import org.farmon.farmondto.HarvestDTO;
import org.farmon.farmondto.CropDTO;
import org.farmon.farmondto.ResourceCropDTO;
import org.farmon.farmondto.UserDTO;
import org.farmon.farmondto.ExpenseDTO;
import org.farmon.farmondto.LabourCropDTO;
import org.farmon.farmondto.AllExpenseReportDTO;
import org.farmon.farmondto.EmployeeDTO;
import org.farmon.farmondto.ResCropAllSummaryDTO;
import org.farmon.farmondto.SensorDTO;

import org.farmon.entities.Users;
import org.farmon.entities.Crop;
import org.farmon.entities.Resourcecrop;
import org.farmon.entities.Empexpense;
import org.farmon.entities.Empleave;
import org.farmon.entities.Employee;
import org.farmon.entities.Harvest;
import org.farmon.entities.Shop;
//import org.bhaduri.machh.entities.Shopresource;
import org.farmon.entities.Site;
import org.farmon.entities.Farmresource;
import org.farmon.entities.Expense;
import org.farmon.entities.Labourcrop;
import org.farmon.entities.Resourceaquire;
import org.farmon.entities.Shopresource;
import org.farmon.entities.Taskplan;

import static org.farmon.farmondto.FarmonResponseCodes.DB_DUPLICATE;
import static org.farmon.farmondto.FarmonResponseCodes.DB_NON_EXISTING;
import static org.farmon.farmondto.FarmonResponseCodes.DB_SEVERE;
import static org.farmon.farmondto.FarmonResponseCodes.SUCCESS;
import org.farmon.JPA.exceptions.NonexistentEntityException;
import org.farmon.JPA.exceptions.PreexistingEntityException;
import org.farmon.entities.Batchdetails;
import org.farmon.entities.Batchprogress;
import org.farmon.entities.Buyer;
import org.farmon.entities.Cropproduct;
import org.farmon.entities.Inventory;
import org.farmon.entities.Productstage;
import org.farmon.entities.Sales;

import org.farmon.entities.Sensordata;
import org.farmon.entities.Sensordetail;
import org.farmon.farmondto.BatchDetailsDTO;
import org.farmon.farmondto.BatchProgressDTO;
import org.farmon.farmondto.BuyerDTO;
import org.farmon.farmondto.CropProductDTO;
import org.farmon.farmondto.InvDetails;
import org.farmon.farmondto.InventoryDTO;
import org.farmon.farmondto.ProductStageDTO;
import org.farmon.farmondto.SalesDTO;
import org.farmon.farmondto.SensorDataDTO;
import org.farmon.farmondto.SensordtlsDTO;

public class MasterDataServices {

    private final EntityManagerFactory emf;
    private final UserTransaction utx;

    public MasterDataServices() throws NamingException {
        emf = Persistence.createEntityManagerFactory("org.farmon_Farmon_jar_1.0-SNAPSHOT");
        utx = (UserTransaction) new InitialContext().lookup("java:comp/UserTransaction");
    }

    public UserDTO getUserAuthDetails(String username, String password) {
        UserDAO useraccess = new UserDAO(utx, emf);
        UserDTO userAuthDto = new UserDTO();
        try {
            Users userInfo = useraccess.getUserDetails(username, password);
            userAuthDto.setID(userInfo.getId());
            userAuthDto.setUsername(userInfo.getUsername());
            userAuthDto.setPassword(userInfo.getPassword());
            return userAuthDto;
        } catch (NoResultException e) {
            System.out.println("No user found with provided credentials.");
            userAuthDto.setID("null");
            userAuthDto.setResponseMsg(e.getMessage());
            return userAuthDto;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getUserAuthDetails.");
            userAuthDto.setID("null");
            userAuthDto.setResponseMsg(exception.getMessage());
            return userAuthDto;
        }
    }

    public List<HarvestDTO> getActiveHarvestList() {
        HarvestDAO harvestdao = new HarvestDAO(utx, emf);
        List<HarvestDTO> recordList = new ArrayList<>();
        HarvestDTO record = new HarvestDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Harvest> harvestlist = harvestdao.getActiveList();
            for (int i = 0; i < harvestlist.size(); i++) {
                record.setHarvestid(String.valueOf(harvestlist.get(i).getHarvestid()));
                record.setSiteid(String.valueOf(harvestlist.get(i).getSiteid()));
                record.setSiteName(getSiteNameForId(String.valueOf(harvestlist.get(i).getSiteid()))
                        .getSiteName());
                record.setHarvestName(harvestlist.get(i).getHarvestname());

                mysqlDate = harvestlist.get(i).getSowingdt();
                record.setSowingDate(formatter.format(mysqlDate));
                record.setDesc(harvestlist.get(i).getDescription());
                recordList.add(record);
                record = new HarvestDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No crops are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getActiveHarvestList.");
            return null;
        }
    }

    public SiteDTO getSiteNameForId(String siteid) {
        SiteDAO sitedao = new SiteDAO(utx, emf);
        SiteDTO record = new SiteDTO();
        try {
            Site siterec = sitedao.getSiteName(Integer.parseInt(siteid));
            record.setSiteID(siteid);
            record.setSiteType(siterec.getSitetype());
            record.setSiteName(siterec.getSitename());
            if (siterec.getSize() != null) {
                record.setSize(String.format("%.2f", siterec.getSize().floatValue()));
            } else {
                record.setSize(null);
            }
            record.setUnit(siterec.getUnit());
            return record;
        } catch (NoResultException e) {
            System.out.println("No Site found for this siteid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getSiteNameForId(String siteid).");
            return null;
        }
    }

    public HarvestDTO getHarvestRecForId(String harvestid) {
        HarvestDAO harvestdao = new HarvestDAO(utx, emf);
        HarvestDTO record = new HarvestDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Harvest harvestrec = harvestdao.getHarvestForId(Integer.parseInt(harvestid));
            record.setHarvestid(harvestid);
            record.setSiteid(String.valueOf(harvestrec.getSiteid()));
            record.setSiteName(getSiteNameForId(String.valueOf(harvestrec.getSiteid()))
                    .getSiteName());

            record.setHarvestName(harvestrec.getHarvestname());

            mysqlDate = harvestrec.getSowingdt();
            record.setSowingDate(formatter.format(mysqlDate));
            mysqlDate = harvestrec.getHarvestingdt();
            if (mysqlDate != null) {
                record.setHarvestDate(formatter.format(mysqlDate));
            } else {
                record.setHarvestDate(null);
            }
            record.setDesc(harvestrec.getDescription());
            return record;
        } catch (NoResultException e) {
            System.out.println("No harvest record found for the given harvestid.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getHarvestRecForId(String harvestid).");
            return null;
        }
    }

    public List<ResourceCropDTO> getResCropForHarvest(String harvestid) {
        ResourceCropDAO rescropdao = new ResourceCropDAO(utx, emf);
        List<ResourceCropDTO> recordlist = new ArrayList<>();
        ResourceCropDTO record = new ResourceCropDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Resourcecrop> reclist = rescropdao.getResCropHarvest(Integer.parseInt(harvestid));

            for (int i = 0; i < reclist.size(); i++) {
                record.setApplicationId(reclist.get(i).getApplicationid().toString());
                record.setHarvestId(Integer.toString(reclist.get(i).getHarvestid()));
                record.setResourceId(Integer.toString(reclist.get(i).getResourceid()));
                record.setResourceName(getResourceNameForId(reclist.get(i).getResourceid())
                        .getResourceName());
                mysqlDate = reclist.get(i).getAppldate();
                record.setApplicationDt(formatter.format(mysqlDate));
                record.setAppliedAmount(String.format("%.2f", reclist.get(i).getAppliedamt().floatValue()));
                record.setAppliedAmtCost(String.format("%.2f", reclist.get(i).getAppamtcost().floatValue()));
                record.setResUnit(getResourceNameForId(reclist.get(i).getResourceid()).getUnit());
                recordlist.add(record);
                record = new ResourceCropDTO();
            }
            return recordlist;
        } catch (NoResultException e) {
            System.out.println("No resourcecrop record is found for this harvest.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResCropForHarvest(String harvestid).");
            return null;
        }
    }

    public FarmresourceDTO getResourceNameForId(int resourceid) {
        FarmresourceDAO resourcedao = new FarmresourceDAO(utx, emf);
        FarmresourceDTO record = new FarmresourceDTO();
        try {
            Farmresource resrec = resourcedao.getResourceName(resourceid);
            record.setResourceId(Integer.toString(resourceid));
            record.setResourceName(resrec.getResourcename());
            record.setAvailableAmt(String.format("%.2f", resrec.getAvailableamount().floatValue()));
            record.setUnit(resrec.getUnit());
            if (resrec.getCropweight() != null) {
                record.setCropweight(String.format("%.2f", resrec.getCropweight().floatValue()));
            }
            if (resrec.getCropwtunit() != null) {
                record.setCropwtunit(resrec.getCropwtunit());
            }
            return record;
        } catch (NoResultException e) {
            System.out.println("No resource found for this resourceid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResourceNameForId(int resourceid).");
            return null;
        }
    }

    public List<LabourCropDTO> getLabCropForHarvest(String harvestid) {
        LabourCropDAO labcropdao = new LabourCropDAO(utx, emf);
        List<LabourCropDTO> recordlist = new ArrayList<>();
        LabourCropDTO record = new LabourCropDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Labourcrop> reclist = labcropdao.getLabCropHarvest(Integer.parseInt(harvestid));

            for (int i = 0; i < reclist.size(); i++) {
                record.setApplicationId(reclist.get(i).getApplicationid().toString());
                record.setHarvestId(Integer.toString(reclist.get(i).getHarvestid()));
                mysqlDate = reclist.get(i).getAppldate();
                record.setApplicationDate(formatter.format(mysqlDate));
                String labourCategory = "LABHRVST";
                record.setAppliedAmount(getExpenseRefCat(record.getApplicationId(),
                        labourCategory).getExpenditure());
                record.setExpenseComments(getExpenseRefCat(record.getApplicationId(),
                        labourCategory).getCommString());
                recordlist.add(record);
                record = new LabourCropDTO();
            }
            return recordlist;
        } catch (NoResultException e) {
            System.out.println("No labourcrop record is found for this harvest.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getLabCropForHarvest(String harvestid).");
            return null;
        }
    }

    public int getMaxIdForLabCrop() {
        LabourCropDAO labourcropdao = new LabourCropDAO(utx, emf);
        try {
            return labourcropdao.getMaxLabCropId();
        } catch (NoResultException e) {
            System.out.println("No records");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxIdForLabCrop().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public int addLabourCropRecord(LabourCropDTO labourcroprec) {
        LabourCropDAO labourcropdao = new LabourCropDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Labourcrop rec = new Labourcrop();

            rec.setApplicationid(Integer.valueOf(labourcroprec.getApplicationId()));
            rec.setHarvestid(Integer.parseInt(labourcroprec.getHarvestId()));
            mysqlDate = formatter.parse(labourcroprec.getApplicationDate());
            rec.setAppldate(mysqlDate);
            labourcropdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this labourcrop record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addLabourCropRecord(LabourCropDTO labourcroprec).");
            return DB_SEVERE;
        }
    }

    public int delLabourCropRecord(LabourCropDTO labourcroprec) {
        LabourCropDAO labourcropdao = new LabourCropDAO(utx, emf);
        try {
            Labourcrop rec = new Labourcrop();
            rec.setApplicationid(Integer.valueOf(labourcroprec.getApplicationId()));
            labourcropdao.destroy(rec.getApplicationid());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("Record for this labourcrop does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in delLabourCropRecord(LabourCropDTO labourcroprec).");
            return DB_SEVERE;
        }
    }

    public ExpenseDTO getExpenseRefCat(String labappid, String expensecat) {
        ExpenseDAO expdao = new ExpenseDAO(utx, emf);
        ExpenseDTO retexpdto = new ExpenseDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Expense rec = expdao.getExpRecForLabHarvest(Integer.parseInt(labappid), expensecat);

            retexpdto.setExpenseId(rec.getExpenseid().toString());
            mysqlDate = rec.getDate();
            retexpdto.setDate(formatter.format(mysqlDate));
            retexpdto.setExpenseType(rec.getExpensetype());
            retexpdto.setExpenseRefId(rec.getExpenserefid().toString());
            retexpdto.setExpenditure(String.format("%.2f", rec.getExpediture()));
            retexpdto.setCommString(rec.getComments());

            return retexpdto;
        } catch (NoResultException e) {
            System.out.println("No Expense record found for this refid and category.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getExpenseRefCat().");
            return null;
        }
    }

    public List<FarmresourceDTO> getResourceList() {
        FarmresourceDAO resourcedao = new FarmresourceDAO(utx, emf);
        FarmresourceDTO record = new FarmresourceDTO();
        List<FarmresourceDTO> recordList = new ArrayList<>();
        try {
            List<Farmresource> resourcelist = resourcedao.getAllResource();
            for (int i = 0; i < resourcelist.size(); i++) {
                record.setResourceId(Integer.toString(resourcelist.get(i).getResourceid()));
                record.setResourceName(resourcelist.get(i).getResourcename());
                record.setAvailableAmt(String.format("%.2f", resourcelist.get(i).getAvailableamount().floatValue()));
                record.setUnit(resourcelist.get(i).getUnit());
                if (resourcelist.get(i).getCropweight() != null) {
                    record.setCropweight(String.format("%.2f", resourcelist.get(i).getCropweight().floatValue()));
                }
                if (resourcelist.get(i).getCropwtunit() != null) {
                    record.setCropwtunit(resourcelist.get(i).getCropwtunit());
                }
                recordList.add(record);
                record = new FarmresourceDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Resoureces are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResourceList().");
            return null;
        }
    }

    public List<FarmresourceDTO> getNonzeroResList() {
        FarmresourceDAO resourcedao = new FarmresourceDAO(utx, emf);
        FarmresourceDTO record = new FarmresourceDTO();
        List<FarmresourceDTO> recordList = new ArrayList<>();
        try {
            List<Farmresource> resourcelist = resourcedao.getNonzeroResource();
            for (int i = 0; i < resourcelist.size(); i++) {
                record.setResourceId(Integer.toString(resourcelist.get(i).getResourceid()));
                record.setResourceName(resourcelist.get(i).getResourcename());
                record.setAvailableAmt(String.format("%.2f", resourcelist.get(i).getAvailableamount().floatValue()));
                record.setUnit(resourcelist.get(i).getUnit());
                if (resourcelist.get(i).getCropweight() != null) {
                    record.setCropweight(String.format("%.2f", resourcelist.get(i).getCropweight().floatValue()));
                }
                if (resourcelist.get(i).getCropwtunit() != null) {
                    record.setCropwtunit(resourcelist.get(i).getCropwtunit());
                }
                recordList.add(record);
                record = new FarmresourceDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Resoureces are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResourceList().");
            return null;
        }
    }
    
    public ShopDTO getShopNameForId(String shopid) {
        ShopDAO shopdao = new ShopDAO(utx, emf);
        ShopDTO record = new ShopDTO();

        try {
            Shop shoprec = shopdao.getShopName(Integer.parseInt(shopid));
            record.setShopName(shoprec.getShopname());
            record.setShopId(shopid);
            record.setLocation(shoprec.getLocation());
            record.setContact(shoprec.getContact());
            record.setAvailabilityTime(shoprec.getAvailabilitytime());
            return record;
        } catch (NoResultException e) {
            System.out.println("No shop found for this shopid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getShopNameForId(int shopid).");
            return null;
        }
    }
    public int getMaxFarmresId() {
        FarmresourceDAO resourcedao = new FarmresourceDAO(utx, emf);
        try {
            return resourcedao.getMaxId();
        } catch (NoResultException e) {
            System.out.println("No records in Farmresource table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMacFarmresId().");
            return 0;
        }
    }

    public List<ShopDTO> getShopList() {
        ShopDAO shopdao = new ShopDAO(utx, emf);
        ShopDTO record = new ShopDTO();
        List<ShopDTO> recordList = new ArrayList<>();
        try {
            List<Shop> shoplist = shopdao.getAllShops();
            for (int i = 0; i < shoplist.size(); i++) {
                record.setShopId(shoplist.get(i).getShopid().toString());
                record.setShopName(shoplist.get(i).getShopname());
                record.setLocation(shoplist.get(i).getLocation());
                record.setContact(shoplist.get(i).getContact());
                record.setAvailabilityTime(shoplist.get(i).getAvailabilitytime());
                recordList.add(record);
                record = new ShopDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Shops are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getShopList().");
            return null;
        }
    }
    
    public List<BuyerDTO> getBuyerList() {
        BuyerDAO buyerdao = new BuyerDAO(utx, emf);
        BuyerDTO record = new BuyerDTO();
        List<BuyerDTO> recordList = new ArrayList<>();
        try {
            List<Buyer> buyerlist = buyerdao.getAllBuyers();
            for (int i = 0; i < buyerlist.size(); i++) {
                record.setBuyerId(buyerlist.get(i).getBuyerid().toString());
                record.setBuyerName(buyerlist.get(i).getBuyername());
                record.setLocation(buyerlist.get(i).getLocation());
                record.setContact(buyerlist.get(i).getContact());
                record.setAvailabilityTime(buyerlist.get(i).getAvailabilitytime());
                recordList.add(record);
                record = new BuyerDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Buyers are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getBuyerList().");
            return null;
        }
    }
    
    public BuyerDTO getBuyerNameForId(String buyerid) {
        BuyerDAO buyerdao = new BuyerDAO(utx, emf);
        BuyerDTO rec = new BuyerDTO();

        try {
            Buyer buyerrec = buyerdao.getBuyerName(Integer.parseInt(buyerid));            
            rec.setBuyerId(buyerrec.getBuyerid().toString());
            rec.setBuyerName(buyerrec.getBuyername());
            rec.setLocation(buyerrec.getLocation());
            rec.setContact(buyerrec.getContact());
            rec.setAvailabilityTime(buyerrec.getAvailabilitytime());
            return rec;
        } catch (NoResultException e) {
            System.out.println("No shop found for this buyerid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getBuyerNameForId.");
            return null;
        }
    }
    
     public int getMaxBuyerId() {
        BuyerDAO buyerdao = new BuyerDAO(utx, emf);
        try {
            return buyerdao.getMaxBuyerId();
        } catch (NoResultException e) {
            System.out.println("No records in Buyer table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxBuyerId().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public int addBuyerRecord(BuyerDTO buyerrec) {
        BuyerDAO buyerdao = new BuyerDAO(utx, emf);
        try {
            Buyer rec = new Buyer();
            rec.setBuyerid(Integer.valueOf(buyerrec.getBuyerId()));
            rec.setBuyername(buyerrec.getBuyerName());
            rec.setLocation(buyerrec.getLocation());
            rec.setContact(buyerrec.getContact());
            rec.setAvailabilitytime(buyerrec.getAvailabilityTime());
            buyerdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this Buyer record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addBuyerRecord.");
            return DB_SEVERE;
        }
    }

    public int editBuyerRecord(BuyerDTO buyerrec) {
        BuyerDAO buyerdao = new BuyerDAO(utx, emf);
        try {
            Buyer rec = new Buyer();
            rec.setBuyerid(Integer.valueOf(buyerrec.getBuyerId()));
            rec.setBuyername(buyerrec.getBuyerName());
            rec.setLocation(buyerrec.getLocation());
            rec.setContact(buyerrec.getContact());
            rec.setAvailabilitytime(buyerrec.getAvailabilityTime());
            buyerdao.edit(rec);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("This Buyer record to be edited, does not exist ");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editBuyerRecord.");
            return DB_SEVERE;
        }
    }

    public int delBuyer(BuyerDTO buyerrec) {
        BuyerDAO buyerdao = new BuyerDAO(utx, emf);
        try {
            Buyer rec = new Buyer();
            rec.setBuyerid(Integer.valueOf(buyerrec.getBuyerId()));
            buyerdao.destroy(rec.getBuyerid());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("Record for this Buyer does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in delBuyer.");
            return DB_SEVERE;
        }
    }

    public FarmresourceDTO getResourceIdForName(String resourcename) {
        FarmresourceDAO resourcedao = new FarmresourceDAO(utx, emf);
        FarmresourceDTO record = new FarmresourceDTO();
        try {
            Farmresource resrec = resourcedao.getResourceId(resourcename);
            record.setResourceId(Integer.toString(resrec.getResourceid()));
            record.setResourceName(resourcename);
            record.setAvailableAmt(String.format("%.2f", resrec.getAvailableamount().floatValue()));
            record.setUnit(resrec.getUnit());
            if (resrec.getCropweight() != null) {
                record.setCropweight(String.format("%.2f", resrec.getCropweight().floatValue()));
            }
            if (resrec.getCropwtunit() != null) {
                record.setCropwtunit(resrec.getCropwtunit());
            }
            return record;
        } catch (NoResultException e) {
            System.out.println("No resourceid found for this resourcename");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResourceIdForName.");
            return null;
        }
    }

    public List<ShopResDTO> getResShopForPk(String resourceId, String shopId) {
        ShopResDAO shopresdao = new ShopResDAO(utx, emf);
        List<ShopResDTO> recordList = new ArrayList<>();
        ShopResDTO record = new ShopResDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Shopresource> shopreslist = shopresdao.getShopResList(Integer.parseInt(resourceId), Integer.parseInt(shopId));
            for (int i = 0; i < shopreslist.size(); i++) {
                record.setId(String.valueOf(shopreslist.get(i).getId()));
                record.setShopId(String.valueOf(shopreslist.get(i).getShopid()));
                record.setResourceId(String.valueOf(shopreslist.get(i).getResourceid()));
                record.setShopName(getShopNameForId(String.valueOf(shopreslist.get(i).getShopid())).getShopName());
                record.setResourceName(getResourceNameForId(shopreslist.get(i).getResourceid()).getResourceName());
                record.setRate(String.format("%.2f", shopreslist.get(i).getRate().floatValue()));
                mysqlDate = shopreslist.get(i).getResrtdate();

                if (mysqlDate != null) {
                    record.setResRateDate(formatter.format(mysqlDate));
                } else {
                    record.setResRateDate("");
                }
                record.setStockPerRate(String.format("%.2f", shopreslist.get(i).getStockperrt()));
                recordList.add(record);
                record = new ShopResDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No ShopResource record is found for shop and resource id");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResShopForPk.");
            return null;
        }
    }

    public int addResource(FarmresourceDTO res) {
        FarmresourceDAO resourcedao = new FarmresourceDAO(utx, emf);
        try {
            Farmresource recentity = new Farmresource();
            recentity.setResourceid(Integer.valueOf(res.getResourceId()));
            recentity.setResourcename(res.getResourceName());
            recentity.setAvailableamount(BigDecimal.
                    valueOf(Double.parseDouble(res.getAvailableAmt())));
            recentity.setUnit(res.getUnit());
//            if (res.getCropweight() != null) {
//                recentity.setCropweight(BigDecimal.
//                        valueOf(Double.parseDouble(res.getCropweight())));
//            } else 
//                recentity.setCropweight(null);
//            recentity.setCropwtunit(res.getCropwtunit());

            recentity.setCropweight(null);
            recentity.setCropwtunit(null);

            resourcedao.create(recentity);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this Resource record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addResource(FarmresourceDTO res).");
            return DB_SEVERE;
        }
    }

    public int getMaxIdForShopRes() {
        ShopResDAO shopresdao = new ShopResDAO(utx, emf);
        try {
            return shopresdao.getMaxId();
        } catch (NoResultException e) {
            System.out.println("No records in shopresource table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxIdForShopRes().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public int addShopResource(ShopResDTO shopres) {
        ShopResDAO shopresdao = new ShopResDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Shopresource shopresrec = new Shopresource();
            shopresrec.setId(Integer.valueOf(shopres.getId()));
            shopresrec.setResourceid(Integer.parseInt(shopres.getResourceId()));
            shopresrec.setShopid(Integer.parseInt(shopres.getShopId()));
            shopresrec.setRate(BigDecimal.valueOf(Double.parseDouble(shopres.getRate())));
//            shopresrec.setResappid(Integer.valueOf(shopres.getResAppId()));            
//            shopresrec.setAppliedamt(BigDecimal
//                    .valueOf(Double.parseDouble(shopres.getAmtApplied())));
            if (shopres.getResRateDate() == null) {
                shopresrec.setResrtdate(null);
            } else {
                mysqlDate = formatter.parse(shopres.getResRateDate());
                shopresrec.setResrtdate(mysqlDate);
            }
            shopresrec.setStockperrt(BigDecimal.valueOf(Double.parseDouble(shopres.getStockPerRate())));
            shopresrec.setResappid(Integer.valueOf("0"));
            shopresrec.setAppliedamt(BigDecimal
                    .valueOf(Double.parseDouble("0.00")));
            shopresdao.create(shopresrec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this ShopResource record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addShopResource(ShopResDTO shopres).");
            return DB_SEVERE;
        }
    }

    public int editShopForRes(ShopResDTO shopres) {
        ShopResDAO shopresdao = new ShopResDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Shopresource shopresrec = new Shopresource();
            shopresrec.setId(Integer.valueOf(shopres.getId()));
            shopresrec.setShopid(Integer.parseInt(shopres.getShopId()));
            shopresrec.setResourceid(Integer.parseInt(shopres.getResourceId()));
            shopresrec.setRate(BigDecimal.valueOf(Double.parseDouble(shopres.getRate())));
            mysqlDate = formatter.parse(shopres.getResRateDate());
            shopresrec.setResrtdate(mysqlDate);
            shopresrec.setStockperrt(BigDecimal
                    .valueOf(Double.parseDouble(shopres.getStockPerRate())));
            shopresrec.setResappid(Integer.valueOf("0"));
            shopresrec.setAppliedamt(BigDecimal
                    .valueOf(Double.parseDouble("0.00")));
            shopresdao.edit(shopresrec);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("No shopresource record is found for shioid and resourceid");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editShopForRes(ShopResDTO shopres).");
            return DB_SEVERE;
        }
    }

    public int deleteShopResForResid(String resid) {
        ShopResDAO shopresdao = new ShopResDAO(utx, emf);
        try {
            int rowsDeleted = shopresdao.delForResid(Integer.parseInt(resid));
            if (rowsDeleted > 0) {
                return SUCCESS;
            } else {
                return DB_NON_EXISTING;
            }
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in deleteShopResForResid(String resid).");
            return DB_SEVERE;
        }
    }

    public int delResource(FarmresourceDTO res) {
        FarmresourceDAO resourcedao = new FarmresourceDAO(utx, emf);
        try {
            Farmresource recentity = new Farmresource();
            recentity.setResourceid(Integer.valueOf(res.getResourceId()));
            resourcedao.destroy(recentity.getResourceid());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("Record for this Farmresource does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in delResource(FarmresourceDTO res).");
            return DB_SEVERE;
        }
    }

    public List<ShopResDTO> getAllShopResForResid(String resid) { // for AcquireResource.java
        ShopResDAO shopresdao = new ShopResDAO(utx, emf);
        List<ShopResDTO> recordList = new ArrayList<>();
        ShopResDTO record = new ShopResDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Shopresource> shopreslist = shopresdao.getShopResLstPerRes(Integer.parseInt(resid));
            for (int i = 0; i < shopreslist.size(); i++) {
                record.setId(String.valueOf(shopreslist.get(i).getId()));
                record.setShopId(String.valueOf(shopreslist.get(i).getShopid()));
                record.setResourceId(String.valueOf(shopreslist.get(i).getResourceid()));
                record.setShopName(getShopNameForId(String.valueOf(shopreslist.get(i).getShopid())).getShopName());
                record.setResourceName(getResourceNameForId(shopreslist.get(i).getResourceid()).getResourceName());
                record.setRate(String.format("%.2f", shopreslist.get(i).getRate().floatValue()));
                record.setUnit(getResourceNameForId(shopreslist.get(i).getResourceid()).getUnit());
                record.setResAppId(String.valueOf(shopreslist.get(i).getResappid()));
                record.setAmtApplied(String.format("%.2f", shopreslist.get(i).getAppliedamt().floatValue()));
                mysqlDate = shopreslist.get(i).getResrtdate();

                if (mysqlDate != null) {
                    record.setResRateDate(formatter.format(mysqlDate));
                } else {
                    record.setResRateDate("");
                }
                record.setStockPerRate(String.format("%.2f", shopreslist.get(i).getStockperrt()));
                recordList.add(record);
                record = new ShopResDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No ShopResource records are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getAllShopResForResid().");
            return null;
        }
    }

    public List<ShopResDTO> getShopResForResid(String resid) { //shopres records with non-zero stock
        ShopResDAO shopresdao = new ShopResDAO(utx, emf);
        List<ShopResDTO> recordList = new ArrayList<>();
        ShopResDTO record = new ShopResDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Shopresource> shopreslist = shopresdao.getShopDtlssForRes(Integer.parseInt(resid));
            for (int i = 0; i < shopreslist.size(); i++) {
                record.setId(String.valueOf(shopreslist.get(i).getId()));
                record.setShopId(String.valueOf(shopreslist.get(i).getShopid()));
                record.setResourceId(String.valueOf(shopreslist.get(i).getResourceid()));
                record.setShopName(getShopNameForId(String.valueOf(shopreslist.get(i).getShopid())).getShopName());
                record.setResourceName(getResourceNameForId(shopreslist.get(i).getResourceid()).getResourceName());
                record.setRate(String.format("%.2f", shopreslist.get(i).getRate().floatValue()));
                record.setUnit(getResourceNameForId(shopreslist.get(i).getResourceid()).getUnit());
                record.setResAppId(String.valueOf(shopreslist.get(i).getResappid()));
                record.setAmtApplied(String.format("%.2f", shopreslist.get(i).getAppliedamt().floatValue()));
                mysqlDate = shopreslist.get(i).getResrtdate();

                if (mysqlDate != null) {
                    record.setResRateDate(formatter.format(mysqlDate));
                } else {
                    record.setResRateDate("");
                }
                record.setStockPerRate(String.format("%.2f", shopreslist.get(i).getStockperrt()));
                recordList.add(record);
                record = new ShopResDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No ShopResource records are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getShopResForResid().");
            return null;
        }
    }

    public List<ShopResDTO> getDistictShopResForResid(String resid) { // for EditResource.java
        ShopResDAO shopresdao = new ShopResDAO(utx, emf);
        List<ShopResDTO> recordList = new ArrayList<>();
        ShopResDTO record = new ShopResDTO();

        try {
            List<Integer> shopreslist = shopresdao.getDistictShopResPerRes(Integer.parseInt(resid));
            for (int i = 0; i < shopreslist.size(); i++) {
                record.setId(null);
                record.setShopId(String.valueOf(shopreslist.get(i)));
                record.setResourceId(null);
                record.setShopName(getShopNameForId(String.valueOf(shopreslist.get(i))).getShopName());
                record.setResourceName(null);
                record.setRate(null);
                record.setUnit(null);
                record.setResAppId(null);
                record.setAmtApplied(null);
                record.setResRateDate(null);
                record.setStockPerRate(null);
                recordList.add(record);
                record = new ShopResDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No shopid for ShopResource records are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getDistictShopResForResid().");
            return null;
        }
    }

    public int getMaxIdForResAquire() {
        ResAcquireDAO resourcedao = new ResAcquireDAO(utx, emf);
        try {
            return resourcedao.getMaxAqId();
        } catch (NoResultException e) {
            System.out.println("No records in resource acquire table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxIdForResAquire().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public int getMaxIdForExpense() {
        ExpenseDAO expensedao = new ExpenseDAO(utx, emf);
        try {
            return expensedao.getMaxExpId();
        } catch (NoResultException e) {
            System.out.println("No records in expense table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxIdForExpense().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public int addAcquireResource(ResAcquireDTO acqres) {
        ResAcquireDAO acqresdao = new ResAcquireDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Resourceaquire rec = new Resourceaquire();
            rec.setAquireid(Integer.valueOf(acqres.getAcquireId()));
            rec.setResourceid(Integer.parseInt(acqres.getResoureId()));
            rec.setAmount(BigDecimal.valueOf(Double.parseDouble(acqres.getAmount())));
            mysqlDate = formatter.parse(acqres.getAcquireDate());
            rec.setAquiredate(mysqlDate);
            acqresdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this ResourceAcquire record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addAcquireResource(ResAcquireDTO acqres).");
            return DB_SEVERE;
        }
    }

    public int delAcquireResource(ResAcquireDTO acqres) {
        ResAcquireDAO acqresdao = new ResAcquireDAO(utx, emf);
        try {
            Resourceaquire rec = new Resourceaquire();
            rec.setAquireid(Integer.valueOf(acqres.getAcquireId()));
            acqresdao.destroy(rec.getAquireid());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("Record for this resourceacquire does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in delAcquireResource(ResAcquireDTO acqres).");
            return DB_SEVERE;
        }
    }

    public ResAcquireDTO getResIdForAcqid(String resacqid) {
        ResAcquireDAO acqresdao = new ResAcquireDAO(utx, emf);
        ResAcquireDTO record = new ResAcquireDTO();
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Resourceaquire resacqrec = acqresdao.recAcqForAcqid(Integer.parseInt(resacqid));
            record.setAcquireId(Integer.toString(resacqrec.getAquireid()));
            record.setResoureId(Integer.toString(resacqrec.getResourceid()));
            record.setAmount(String.format("%.2f", resacqrec.getAmount().floatValue()));
            record.setAcquireDate(formatter.format(resacqrec.getAquiredate()));
            return record;
        } catch (NoResultException e) {
            System.out.println("No resourceid found for this resacqid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResIdForAcqid.");
            return null;
        }
    }

    public ResAcquireDTO getResAcqPerResid(String resid) {
        ResAcquireDAO acqresdao = new ResAcquireDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
//        List<ResAcquireDTO> recordList = new ArrayList<>();
        ResAcquireDTO record = new ResAcquireDTO();
        try {
            Resourceaquire result = acqresdao.resAcqPerResid(Integer.parseInt(resid));

            record.setAcquireId(result.getAquireid().toString());
            record.setResoureId(String.valueOf(result.getResourceid()));
            record.setAmount(String.format("%.2f", result.getAmount().floatValue()));
            mysqlDate = result.getAquiredate();

            if (mysqlDate != null) {
                record.setAcquireDate(formatter.format(mysqlDate));
            } else {
                record.setAcquireDate("");
            }
            return record;
        } catch (NoResultException e) {
            System.out.println("No resourceaquire records are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResAcqPerResid.");
            return null;
        }
    }

    public List<ResAcquireDTO> getDistinctResAcqForResid() { // for MaintainResource.java
        ResAcquireDAO resacqdao = new ResAcquireDAO(utx, emf);
        List<ResAcquireDTO> recordList = new ArrayList<>();
        ResAcquireDTO record = new ResAcquireDTO();

        try {
            List<Integer> reslist = resacqdao.getDistictResAcqPerRes();
            for (int i = 0; i < reslist.size(); i++) {
                record.setAcquireId(null);
                record.setResoureId(String.valueOf(reslist.get(i)));
                record.setAmount(null);
                record.setAcquireDate(null);
                recordList.add(record);
                record = new ResAcquireDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No resacquired(resid) records for resourceid are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getDistinctResAcqForResid().");
            return null;
        }
    }

    public List<ShopResDTO> getDistinctShopForResid() { // for MaintainShop.java
        ShopResDAO shopresdao = new ShopResDAO(utx, emf);
        List<ShopResDTO> recordList = new ArrayList<>();
        ShopResDTO record = new ShopResDTO();

        try {
            List<Integer> shoplist = shopresdao.getDistictShopForRes();
            for (int i = 0; i < shoplist.size(); i++) {
                record.setId(null);
                record.setShopId(String.valueOf(shoplist.get(i)));
                record.setResourceId(null);
                record.setShopName(null);
                record.setResourceName(null);
                record.setRate(null);
                record.setUnit(null);
                record.setResAppId(null);
                record.setAmtApplied(null);
                record.setResRateDate(null);
                record.setStockPerRate(null);
                recordList.add(record);
                record = new ShopResDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No shopres records with distict shopids are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getDistinctShopForResid().");
            return null;
        }
    }

    public int addExpenseRecord(ExpenseDTO exrec) {
        ExpenseDAO expdao = new ExpenseDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Expense rec = new Expense();
            rec.setExpenseid(Integer.valueOf(exrec.getExpenseId()));
            mysqlDate = formatter.parse(exrec.getDate());
            rec.setDate(mysqlDate);
            rec.setExpensetype(exrec.getExpenseType());
            rec.setExpenserefid(Integer.valueOf(exrec.getExpenseRefId()));
            rec.setExpediture(BigDecimal.valueOf(Double.parseDouble(exrec.getExpenditure())));
            rec.setComments(exrec.getCommString());
            expdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this Expense record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addExpenseRecord(ExpenseDTO exrec).");
            return DB_SEVERE;
        }
    }
    
    public int editExpenseRecord(ExpenseDTO exrec) {
        ExpenseDAO expdao = new ExpenseDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Expense rec = new Expense();
            rec.setExpenseid(Integer.valueOf(exrec.getExpenseId()));
            mysqlDate = formatter.parse(exrec.getDate());
            rec.setDate(mysqlDate);
            rec.setExpensetype(exrec.getExpenseType());
            rec.setExpenserefid(Integer.valueOf(exrec.getExpenseRefId()));
            rec.setExpediture(BigDecimal.valueOf(Double.parseDouble(exrec.getExpenditure())));
            rec.setComments(exrec.getCommString());
            expdao.edit(rec);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("No expense record is found for expenseid");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editExpenseRecord.");
            return DB_SEVERE;
        }
    }

    public int delExpenseRecord(ExpenseDTO exrec) {
        ExpenseDAO expdao = new ExpenseDAO(utx, emf);
        try {
            Expense rec = new Expense();
            rec.setExpenseid(Integer.valueOf(exrec.getExpenseId()));
            expdao.destroy(rec.getExpenseid());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("Record for this expense record does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in delExpenseRecord(ExpenseDTO exrec).");
            return DB_SEVERE;
        }
    }

    public int editResource(FarmresourceDTO res) {
        FarmresourceDAO resourcedao = new FarmresourceDAO(utx, emf);
        try {
            Farmresource recentity = new Farmresource();
            recentity.setResourceid(Integer.valueOf(res.getResourceId()));
            recentity.setResourcename(res.getResourceName());
            recentity.setAvailableamount(BigDecimal.valueOf(Double.parseDouble(res.getAvailableAmt())));
            recentity.setUnit(res.getUnit());
//            if (res.getCropweight() != null) {
//                recentity.setCropweight(BigDecimal.
//                        valueOf(Double.parseDouble(res.getCropweight())));
//            } else 
//                recentity.setCropweight(null);
//            recentity.setCropwtunit(res.getCropwtunit());

            recentity.setCropweight(null);
            recentity.setCropwtunit(null);
            resourcedao.edit(recentity);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("This Resource record does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editResource(FarmresourceDTO res).");
            return DB_SEVERE;
        }
    }

    public List<TaskPlanDTO> getAllTaskPlanList() {
        TaskplanDAO taskplandao = new TaskplanDAO(utx, emf);
        List<TaskPlanDTO> recordList = new ArrayList<>();
        TaskPlanDTO record = new TaskPlanDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Taskplan> taskplanlist = taskplandao.getAllData();
            for (int i = 0; i < taskplanlist.size(); i++) {
                record.setTaskId(taskplanlist.get(i).getId().toString());
                record.setTaskType(taskplanlist.get(i).getTasktype());
                mysqlDate = taskplanlist.get(i).getTaskdate();
                record.setTaskDt(formatter.format(mysqlDate));
                record.setTaskName(taskplanlist.get(i).getTaskname());
                record.setHarvestId(String.valueOf(taskplanlist.get(i).getHasvestid()));
                record.setHarvestDto(getHarvestRecForId(String.valueOf(taskplanlist.get(i).getHasvestid())));
                if (taskplanlist.get(i).getResourceid() == null) {
                    record.setResourceId(null);
                } else {
                    record.setResourceId(String.valueOf(taskplanlist.get(i).getResourceid()));
                }

                if (taskplanlist.get(i).getAppamtcost() == null) {
                    record.setAppliedAmtCost(null);
                } else {
                    record.setAppliedAmtCost(String.format("%.2f", taskplanlist.get(i).getAppamtcost()));
                }

                if (taskplanlist.get(i).getAppliedamt() == null) {
                    record.setAppliedAmount(null);
                } else {
                    record.setAppliedAmount(String.format("%.2f", taskplanlist.get(i).getAppliedamt()));
                }
                record.setAppliedFlag(taskplanlist.get(i).getAppliedflag());
                record.setComments(taskplanlist.get(i).getComments());
                recordList.add(record);
                record = new TaskPlanDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No task is planned so far.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getAllTaskPlanList.");
            return null;
        }
    }

    public int addResCropRecord(ResourceCropDTO rescroprec) {
        ResourceCropDAO rescropdao = new ResourceCropDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Resourcecrop rec = new Resourcecrop();
            rec.setApplicationid(Integer.valueOf(rescroprec.getApplicationId()));
            rec.setHarvestid(Integer.parseInt(rescroprec.getHarvestId()));
            rec.setResourceid(Integer.parseInt(rescroprec.getResourceId()));
            mysqlDate = formatter.parse(rescroprec.getApplicationDt());
            rec.setAppldate(mysqlDate);
            rec.setAppliedamt(BigDecimal.valueOf(Double.parseDouble(rescroprec.getAppliedAmount())));
            rec.setAppamtcost(BigDecimal.valueOf(Double.parseDouble(rescroprec.getAppliedAmtCost())));
            rescropdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this resourcecrop record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addResCropRecord(ResourceCropDTO rescroprec).");
            return DB_SEVERE;
        }
    }

    public int delResCropRecord(ResourceCropDTO rescroprec) {
        ResourceCropDAO rescropdao = new ResourceCropDAO(utx, emf);
        try {
            Resourcecrop rec = new Resourcecrop();
            rec.setApplicationid(Integer.valueOf(rescroprec.getApplicationId()));
            rescropdao.destroy(rec.getApplicationid());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("This resourcecrop record does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " delResCropRecord(ResourceCropDTO rescroprec).");
            return DB_SEVERE;
        }
    }

    public int getMaxIdForResCrop() {
        ResourceCropDAO rescropdao = new ResourceCropDAO(utx, emf);
        try {
            return rescropdao.getMaxResCropId();
        } catch (NoResultException e) {
            System.out.println("No records in resourcecrop table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxIdForResCrop().");
            //            return DB_SEVERE;
            return 0;
        }
    }

//    #################################Report batch#####################################################
    public List<AllExpenseReportDTO> getRescropExpRpt(String startdate, String enddate) {
        ResourceCropDAO rescropdao = new ResourceCropDAO(utx, emf);
        ExpenseDAO expensedao = new ExpenseDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        List<AllExpenseReportDTO> recordList = new ArrayList<>();
        AllExpenseReportDTO record = new AllExpenseReportDTO();

        float totalcost = 0;
        String acqid;
        try {
            List<Resourcecrop> rescroplist = rescropdao.getRescropForDates(formatter.parse(startdate),
                    formatter.parse(enddate));
            List<Expense> explist = expensedao.getExpMonthly(formatter.parse(startdate),
                    formatter.parse(enddate));
            pattern = "dd MMM yyyy";
            formatter = new SimpleDateFormat(pattern);

            for (int i = 0; i < rescroplist.size(); i++) {
                record.setExpenseCategory("ResourceApp");
                record.setExpenseName(getResourceNameForId(rescroplist.get(i).getResourceid()).getResourceName());
                record.setCost(String.format("%.2f", rescroplist.get(i).getAppamtcost()));

                mysqlDate = rescroplist.get(i).getAppldate();
                if (mysqlDate != null) {
                    record.setDate(formatter.format(mysqlDate));
                } else {
                    record.setDate("");
                }
                totalcost = totalcost + rescroplist.get(i).getAppamtcost().floatValue();
                recordList.add(record);
                record = new AllExpenseReportDTO();
            }

            for (int i = 0; i < explist.size(); i++) {
                if (explist.get(i).getExpensetype().equals("RES")) {
                    record.setExpenseCategory("ResourceAcq");
                    acqid = getResIdForAcqid(explist.get(i).getExpenserefid().toString()).getResoureId();
                    record.setExpenseName(getResourceNameForId(Integer.parseInt(acqid)).getResourceName());
                }
                if (explist.get(i).getExpensetype().equals("LABHRVST")) {
                    record.setExpenseCategory("Labour");
                    record.setExpenseName("Paid Labor");
                }

                if (explist.get(i).getExpensetype().equals("SALARY")
                        || explist.get(i).getExpensetype().equals("LOAN")
                        || explist.get(i).getExpensetype().equals("BONUS")
                        || explist.get(i).getExpensetype().equals("LEAVE")) {
                    record.setExpenseCategory(explist.get(i).getExpensetype());
                    record.setExpenseName(getEmpNameForId(explist.get(i).getExpenserefid().toString()).getName());
                }
                
                if (explist.get(i).getExpensetype().equals("SALE")) {
                    record.setExpenseCategory(explist.get(i).getExpensetype());
                    record.setExpenseName(getSalesRecordForId(explist.get(i).getExpenserefid().toString()).getProductname());
                }

                record.setCost(String.format("%.2f", explist.get(i).getExpediture()));
                totalcost = totalcost + explist.get(i).getExpediture().floatValue();
                mysqlDate = explist.get(i).getDate();
                if (mysqlDate != null) {
                    record.setDate(formatter.format(mysqlDate));
                } else {
                    record.setDate("");
                }
                recordList.add(record);
                record = new AllExpenseReportDTO();
                if (i == explist.size() - 1) {
                    record.setExpenseCategory("Total");
                    record.setExpenseName("");
                    record.setCost(String.format("%.2f", totalcost));
                    record.setDate("");
                    recordList.add(record);
                }
            }

//####################### with resource wise total ###################################            
//            for (int i = 0; i < reclist.size(); i++) {
//                record.setResourceName(getResourceNameForId(reclist.get(i).getResourceid()).getResourceName());
//                record.setAppliedAmtCost(String.format("%.2f", reclist.get(i).getAppamtcost()));
//
//                mysqlDate = reclist.get(i).getAppldate();
//                if (mysqlDate != null) {
//                    record.setApplicationDt(formatter.format(mysqlDate));
//                } else {
//                    record.setApplicationDt("");
//                }
//                recordList.add(record);
//                record = new ResourceCropDTO();
//                if((i+1) == reclist.size()){
//                    totalcost = totalcost + reclist.get(i).getAppamtcost().floatValue();
//                    record.setResourceName("Total");
//                    record.setApplicationDt("");
//                    record.setAppliedAmtCost(String.format("%.2f", totalcost));
//                    recordList.add(record);
//                } else {
//                    if (reclist.get(i).getResourceid() == reclist.get(i + 1).getResourceid()) {
//                        totalcost = totalcost + reclist.get(i).getAppamtcost().floatValue();
//
//                    } else {
//                        totalcost = totalcost + reclist.get(i).getAppamtcost().floatValue();
//                        record.setResourceName("Total");
//                        record.setApplicationDt("");
//                        record.setAppliedAmtCost(String.format("%.2f", totalcost));
//                        recordList.add(record);
//                        record = new ResourceCropDTO();
//                        totalcost = 0;
//                    }
//                }
//            }
//####################### with resource wise total ###################################
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Resourcecrop record is found.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getRescropCostMonthly.");
            return null;
        }
    }

    public List<ResAcqReportDTO> getAcqResources() {
        ResAcquireDAO acqresdao = new ResAcquireDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        List<ResAcqReportDTO> recordList = new ArrayList<>();
        ResAcqReportDTO record = new ResAcqReportDTO();
        float amounttotal = 0;
        float totalcost = 0;
        try {
            List<Resourceaquire> reclist = acqresdao.getAllResAcquired();
            String unit;
            for (int i = 0; i < reclist.size(); i++) {
                record.setResName(getResourceNameForId(reclist.get(i).getResourceid()).getResourceName());
                unit = getResourceNameForId(reclist.get(i).getResourceid()).getUnit();
                record.setUnit(unit);
                record.setAcqAmt(String.format("%.2f", reclist.get(i).getAmount()));
                String expenseCategory = "RES";
                record.setCost(getExpenseRefCat(reclist.get(i).getAquireid().toString(),
                        expenseCategory).getExpenditure());
                mysqlDate = reclist.get(i).getAquiredate();
                if (mysqlDate != null) {
                    record.setAcqDt(formatter.format(mysqlDate));
                } else {
                    record.setAcqDt("");
                }
                recordList.add(record);
                record = new ResAcqReportDTO();

                if ((i + 1) == reclist.size()) {//if the record is the lat one total record to be constructed.
                    amounttotal = amounttotal + reclist.get(i).getAmount().floatValue();
                    totalcost = totalcost + Float.parseFloat(getExpenseRefCat(reclist.get(i).getAquireid().toString(),
                            expenseCategory).getExpenditure());
                    record.setResName("Total");
                    record.setUnit(unit);
                    record.setAcqDt("");
                    record.setAcqAmt(String.format("%.2f", amounttotal));
                    record.setCost(String.format("%.2f", totalcost));
                    recordList.add(record);
                } else {
                    if (getResourceNameForId(reclist.get(i).getResourceid()).getResourceId().
                            equals(getResourceNameForId(reclist.get(i + 1).getResourceid()).getResourceId())) {
                        amounttotal = amounttotal + reclist.get(i).getAmount().floatValue();
                        totalcost = totalcost + Float.parseFloat(getExpenseRefCat(reclist.get(i).getAquireid().toString(),
                                expenseCategory).getExpenditure());
                    } else {
                        amounttotal = amounttotal + reclist.get(i).getAmount().floatValue();
                        totalcost = totalcost + Float.parseFloat(getExpenseRefCat(reclist.get(i).getAquireid().toString(),
                                expenseCategory).getExpenditure());
                        record.setResName("Total");
                        record.setUnit(unit);
                        record.setAcqDt("");
                        record.setAcqAmt(String.format("%.2f", amounttotal));
                        record.setCost(String.format("%.2f", totalcost));
                        recordList.add(record);
                        record = new ResAcqReportDTO();
                        amounttotal = 0;
                        totalcost = 0;
                    }
                }
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Resourceaquire record is found.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getAcqResources.");
            return null;
        }
    }

    public List<ResourceCropDTO> getResCropForResource(String resid) {
        ResourceCropDAO rescropdao = new ResourceCropDAO(utx, emf);
        List<ResourceCropDTO> recordlist = new ArrayList<>();
        ResourceCropDTO record = new ResourceCropDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Resourcecrop> reclist = rescropdao.getResCropResource(Integer.parseInt(resid));

            for (int i = 0; i < reclist.size(); i++) {
                record.setApplicationId(reclist.get(i).getApplicationid().toString());
                record.setHarvestId(Integer.toString(reclist.get(i).getHarvestid()));
                record.setResourceId(Integer.toString(reclist.get(i).getResourceid()));
                record.setResourceName(getResourceNameForId(reclist.get(i).getResourceid())
                        .getResourceName());
                mysqlDate = reclist.get(i).getAppldate();
                record.setApplicationDt(formatter.format(mysqlDate));
                record.setAppliedAmount(String.format("%.2f", reclist.get(i).getAppliedamt().floatValue()));
                record.setAppliedAmtCost(String.format("%.2f", reclist.get(i).getAppamtcost().floatValue()));
                record.setResUnit(getResourceNameForId(reclist.get(i).getResourceid()).getUnit());
                recordlist.add(record);
                record = new ResourceCropDTO();
            }
            return recordlist;
        } catch (NoResultException e) {
            System.out.println("No resourcecrop record is found for this resource.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResCropForResource");
            return null;
        }
    }

    public List<ResourceCropDTO> getRescropDetailsForRes(String resid, Date sdate, Date edate) {
        ResourceCropDAO rescropdao = new ResourceCropDAO(utx, emf);
        List<ResourceCropDTO> recordlist = new ArrayList<>();
        ResourceCropDTO record = new ResourceCropDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Resourcecrop> resultlist = rescropdao.getResCropDtlsResid(Integer.parseInt(resid),
                    sdate, edate);

            for (int i = 0; i < resultlist.size(); i++) {
                record.setApplicationId(Integer.toString(resultlist.get(i).getApplicationid()));
                record.setHarvestId(Integer.toString(resultlist.get(i).getHarvestid()));
                record.setResourceId(Integer.toString(resultlist.get(i).getResourceid()));
                record.setResourceName(getResourceNameForId(resultlist.get(i).getResourceid())
                        .getResourceName());
                record.setHarvestDto(getHarvestRecForId(Integer.toString(resultlist.get(i).getHarvestid())));
                mysqlDate = resultlist.get(i).getAppldate();
                record.setApplicationDt(formatter.format(mysqlDate));
                record.setAppliedAmount(String.format("%.2f", resultlist.get(i).
                        getAppliedamt().floatValue()));
                record.setAppliedAmtCost(String.format("%.2f", resultlist.get(i).
                        getAppamtcost().floatValue()));
                record.setResUnit(getResourceNameForId(resultlist.get(i).getResourceid()).getUnit());
                recordlist.add(record);
                record = new ResourceCropDTO();
            }
            return recordlist;

        } catch (NoResultException e) {
            System.out.println("No Resourcecrop records are found for resid, start and end date");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getRescropDetailsForRes().");
            return null;
        }
    }

    public List<ResourceCropDTO> getSummaryPerResForHrvst(Date sdate, Date edate, String harvestid) {
        //this is a group by one
        ResourceCropDAO rescropdao = new ResourceCropDAO(utx, emf);
        List<ResourceCropDTO> recordlist = new ArrayList<>();
        ResourceCropDTO record = new ResourceCropDTO();

        try {
            List<ResCropAllSummaryDTO> recordsummary = rescropdao.getSumForHarvest(sdate,
                    edate, Integer.parseInt(harvestid));

            for (int i = 0; i < recordsummary.size(); i++) {
                record.setApplicationId(null);
                record.setHarvestId(harvestid);
                record.setResourceId(Integer.toString(recordsummary.get(i).getResourceId()));
                record.setResourceName(getResourceNameForId(recordsummary.get(i).getResourceId())
                        .getResourceName());
                record.setHarvestDto(getHarvestRecForId(harvestid));
                record.setApplicationDt(null);
                record.setAppliedAmount(String.format("%.2f", recordsummary.get(i).
                        getAppliedAmount().floatValue()));
                record.setAppliedAmtCost(String.format("%.2f", recordsummary.get(i).
                        getAppliedCost().floatValue()));
                record.setResUnit(getResourceNameForId(recordsummary.get(i).getResourceId())
                        .getUnit());
                recordlist.add(record);
                record = new ResourceCropDTO();
            }
            return recordlist;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getSummaryPerResForHrvst.");
            return null;
        }
    }

    public LabourCropDTO getTotalLabcropReport(String harvestid, Date sdate, Date edate) {
        LabourCropDAO labcropdao = new LabourCropDAO(utx, emf);
        LabourCropDTO record = new LabourCropDTO();
        try {
            List<Labourcrop> reclist = labcropdao.getForHrstDtRange(Integer.parseInt(harvestid), sdate, edate);
            float appliedamt = 0;
            for (int i = 0; i < reclist.size(); i++) {
                String labourCategory = "LABHRVST";
                appliedamt = appliedamt + Float.parseFloat(getExpenseRefCat(reclist.get(i).getApplicationid().toString(),
                        labourCategory).getExpenditure());
            }
            record.setApplicationId("0");
            record.setHarvestId(harvestid);
            record.setApplicationDate(null);
            record.setAppliedAmount(String.format("%.2f", appliedamt));

            return record;
        } catch (NoResultException e) {
            System.out.println("No labourcrop record is found for this harvest and applied date.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getTotalLabcropReport.");
            return null;
        }
    }

    public List<ResourceCropDTO> getRescropDetails(String harvestid, Date sdate, Date edate) {
        ResourceCropDAO rescropdao = new ResourceCropDAO(utx, emf);
        List<ResourceCropDTO> recordlist = new ArrayList<>();
        ResourceCropDTO record = new ResourceCropDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Resourcecrop> resultlist = rescropdao.getResCropDtls(Integer.parseInt(harvestid),
                    sdate, edate);

            for (int i = 0; i < resultlist.size(); i++) {
                record.setApplicationId(Integer.toString(resultlist.get(i).getApplicationid()));
                record.setHarvestId(Integer.toString(resultlist.get(i).getHarvestid()));
                record.setResourceId(Integer.toString(resultlist.get(i).getResourceid()));
                record.setResourceName(getResourceNameForId(resultlist.get(i).getResourceid())
                        .getResourceName());
                record.setHarvestDto(getHarvestRecForId(Integer.toString(resultlist.get(i).getHarvestid())));
                mysqlDate = resultlist.get(i).getAppldate();
                record.setApplicationDt(formatter.format(mysqlDate));
                record.setAppliedAmount(String.format("%.2f", resultlist.get(i).
                        getAppliedamt().floatValue()));
                record.setAppliedAmtCost(String.format("%.2f", resultlist.get(i).
                        getAppamtcost().floatValue()));
                record.setResUnit(getResourceNameForId(resultlist.get(i).getResourceid()).getUnit());
                recordlist.add(record);
                record = new ResourceCropDTO();
            }
            return recordlist;

        } catch (NoResultException e) {
            System.out.println("No Resourcecrop records are found for harvestid, start and end date");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getRescropDetails().");
            return null;
        }
    }

    public List<LabourCropDTO> getLabcropDetails(String harvestid, Date sdate, Date edate) {
        LabourCropDAO labcropdao = new LabourCropDAO(utx, emf);
        List<LabourCropDTO> recordlist = new ArrayList<>();
        LabourCropDTO record = new LabourCropDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Labourcrop> reclist = labcropdao.getForHrstDtRange(Integer.parseInt(harvestid),
                    sdate, edate);

            for (int i = 0; i < reclist.size(); i++) {
                record.setApplicationId(reclist.get(i).getApplicationid().toString());
                record.setHarvestId(harvestid);
                mysqlDate = reclist.get(i).getAppldate();
                record.setApplicationDate(formatter.format(mysqlDate));
                String labourCategory = "LABHRVST";
                record.setAppliedAmount(getExpenseRefCat(record.getApplicationId(),
                        labourCategory).getExpenditure());
                record.setExpenseComments(getExpenseRefCat(record.getApplicationId(),
                        labourCategory).getCommString());
                recordlist.add(record);
                record = new LabourCropDTO();
            }
            return recordlist;

        } catch (NoResultException e) {
            System.out.println("No labourcrop record is found for this harvest and applied date.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getLabcropDetails().");
            return null;
        }
    }

    public int getMaxEmployeeId() {
        EmployeeDAO empdao = new EmployeeDAO(utx, emf);
        try {
            return empdao.getMaxEmpId();
        } catch (NoResultException e) {
            System.out.println("No records in employee table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxEmployeeId().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public int addEmployeeRecord(EmployeeDTO employeerec) {
        EmployeeDAO empdao = new EmployeeDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Employee rec = new Employee();
            rec.setId(Integer.valueOf(employeerec.getId()));
            rec.setName(employeerec.getName());
            rec.setAddress(employeerec.getAddress());
            rec.setContact(employeerec.getPhno());
            rec.setSalary(BigDecimal.valueOf(Double.parseDouble(employeerec.getSalary())));

            mysqlDate = formatter.parse(employeerec.getSdate());
            rec.setStartdate(mysqlDate);

            if (employeerec.getEdate() != null) {
                rec.setEnddate(formatter.parse(employeerec.getEdate()));
            } else {
                rec.setEnddate(null);
            }
            empdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this employee record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addEmployeeRecord.");
            return DB_SEVERE;
        }
    }

    public int editEmployeeRecord(EmployeeDTO employeerec) {
        EmployeeDAO empdao = new EmployeeDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Employee rec = new Employee();
            rec.setId(Integer.valueOf(employeerec.getId()));
            rec.setName(employeerec.getName());
            rec.setAddress(employeerec.getAddress());
            rec.setContact(employeerec.getPhno());
            rec.setSalary(BigDecimal.valueOf(Double.parseDouble(employeerec.getSalary())));

            mysqlDate = formatter.parse(employeerec.getSdate());
            rec.setStartdate(mysqlDate);

            if (employeerec.getEdate() != null) {
                rec.setEnddate(formatter.parse(employeerec.getEdate()));
            } else {
                rec.setEnddate(null);
            }
            empdao.edit(rec);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("This employee record to be edited, does not exist ");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editEmployeeRecord.");
            return DB_SEVERE;
        }
    }

    public List<EmployeeDTO> getActiveEmployeeList() {
        EmployeeDAO empdao = new EmployeeDAO(utx, emf);
        List<EmployeeDTO> recordList = new ArrayList<>();
        EmployeeDTO record = new EmployeeDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Employee> emplist = empdao.getActiveList();
            for (int i = 0; i < emplist.size(); i++) {
                record.setId(String.valueOf(emplist.get(i).getId()));
                record.setName(emplist.get(i).getName());
                record.setAddress(emplist.get(i).getAddress());
                record.setPhno(emplist.get(i).getContact());
                record.setSalary(String.format("%.2f", emplist.get(i).getSalary()));
                mysqlDate = emplist.get(i).getStartdate();
                record.setSdate(formatter.format(mysqlDate));
                record.setEdate(null);
                recordList.add(record);
                record = new EmployeeDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No employee are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getActiveEmployeeList.");
            return null;
        }
    }

    public EmployeeDTO getEmpNameForId(String empid) {
        EmployeeDAO empdao = new EmployeeDAO(utx, emf);
        EmployeeDTO record = new EmployeeDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Employee emprec = empdao.getEmpName(Integer.parseInt(empid));
            record.setId(empid);
            record.setName(emprec.getName());

            record.setAddress(emprec.getAddress());
            record.setPhno(emprec.getContact());
            record.setSalary(String.format("%.2f", emprec.getSalary()));
            mysqlDate = emprec.getStartdate();
            record.setSdate(formatter.format(mysqlDate));
            if (emprec.getEnddate() == null) {
                record.setEdate(null);
            } else {
                mysqlDate = emprec.getEnddate();
                record.setEdate(formatter.format(mysqlDate));
            }

            return record;
        } catch (NoResultException e) {
            System.out.println("No resource found for this resourceid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getResourceNameForId(int resourceid).");
            return null;
        }
    }

    public List<ExpenseDTO> getAllEmpExpenseInRange(Date sdate, Date edate) {
        ExpenseDAO expdao = new ExpenseDAO(utx, emf);
        List<ExpenseDTO> recordlist = new ArrayList<>();
        ExpenseDTO retexpdto = new ExpenseDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Expense> reclist = expdao.getEmpExpenses(sdate, edate);
            for (int i = 0; i < reclist.size(); i++) {
                retexpdto.setExpenseId(reclist.get(i).getExpenseid().toString());
                mysqlDate = reclist.get(i).getDate();
                retexpdto.setDate(formatter.format(mysqlDate));
                retexpdto.setExpenseType(reclist.get(i).getExpensetype());
                //Here the emp id is the ref id. we are populating the employee name in this field for this method
                retexpdto.setExpenseRefId(getEmpNameForId(
                        reclist.get(i).getExpenserefid().toString()).getName());
                retexpdto.setExpenditure(String.format("%.2f", reclist.get(i).getExpediture()));
                retexpdto.setCommString(reclist.get(i).getComments());
                recordlist.add(retexpdto);
                retexpdto = new ExpenseDTO();
            }
            return recordlist;
        } catch (NoResultException e) {
            System.out.println("No Expense record found for this employees and date range.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getAllEmpExpenseInRange().");
            return null;
        }
    }

    public EmpExpDTO getEmpActiveExpRec(String empid, String expcat) {
        EmpexpenseDAO empexpdao = new EmpexpenseDAO(utx, emf);

        EmpExpDTO record = new EmpExpDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Empexpense empexprecord = empexpdao.getExpenseList(Integer.parseInt(empid), expcat);

            record.setId(String.valueOf(empexprecord.getId()));
            record.setEmpid(empid);
            record.setExpcategory(empexprecord.getExpcategory());
            record.setTotal(String.format("%.2f", empexprecord.getTotalloan()));
            record.setOutstanding(String.format("%.2f", empexprecord.getOutstanding()));
            record.setEmprefid(String.valueOf(empexprecord.getExprefid()));
            if (empexprecord.getStartdate() == null) {
                record.setSdate(null);
            } else {
                mysqlDate = empexprecord.getStartdate();
                record.setSdate(formatter.format(mysqlDate));
            }
            record.setEdate(null);
            return record;
        } catch (NoResultException e) {
            System.out.println("No employee expense records are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getEmployeeExpRecs.");
            return null;
        }
    }

    public int getMaxEmpExpenseId() {
        EmpexpenseDAO empexpdao = new EmpexpenseDAO(utx, emf);
        try {
            return empexpdao.getMaxId();
        } catch (NoResultException e) {
            System.out.println("No records in empexpense table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxEmpExpenseId().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public int addEmpExpRecord(EmpExpDTO empexprec) {
        EmpexpenseDAO empexpdao = new EmpexpenseDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Empexpense rec = new Empexpense();
            rec.setId(Integer.valueOf(empexprec.getId()));
            rec.setEmployeeid(Integer.parseInt(empexprec.getEmpid()));
            rec.setTotalloan(BigDecimal.valueOf(Double.parseDouble(empexprec.getTotal())));
            rec.setOutstanding(BigDecimal.valueOf(Double.parseDouble(empexprec.getOutstanding())));
            rec.setExpcategory(empexprec.getExpcategory());
            if (empexprec.getExpcategory().equals("LOAN")) {
                rec.setExprefid(null);
            } else {
                rec.setExprefid(Integer.valueOf(empexprec.getEmprefid()));
            }
            mysqlDate = formatter.parse(empexprec.getSdate());
            rec.setStartdate(mysqlDate);

            if (empexprec.getEdate() != null) {
                rec.setEnddate(formatter.parse(empexprec.getEdate()));
            } else {
                rec.setEnddate(null);
            }
            empexpdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this empexpense record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addEmpExpRecord.");
            return DB_SEVERE;
        }
    }

    public int getCountLeaveEmp(String empid) {
        EmpLeaveDAO leavedao = new EmpLeaveDAO(utx, emf);
        try {
            Long longcount = leavedao.getLeaveCount(Integer.parseInt(empid));
            return longcount.intValue();
        } catch (NoResultException e) {
            System.out.println("No records in empleave table for this employee");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCountLeaveEmp().");
            return DB_SEVERE;
        }
    }

    public int getMaxEmpLeaveId() {
        EmpLeaveDAO leavedao = new EmpLeaveDAO(utx, emf);
        try {
            return leavedao.getMaxEmpLeaveId();
        } catch (NoResultException e) {
            System.out.println("No records in empleave table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxEmpLeaveId().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public int addEmpleaveRecord(EmpLeaveDTO leaverec) {
        EmpLeaveDAO leavedao = new EmpLeaveDAO(utx, emf);
        Date mysqlDate;
        String pattern = "dd MMM yyyy";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Empleave rec = new Empleave();
            rec.setId(Integer.valueOf(leaverec.getId()));
            rec.setEmployeeid(Integer.parseInt(leaverec.getEmpid()));
            rec.setComments(leaverec.getComments());

            mysqlDate = formatter.parse(leaverec.getLeavedate());
            rec.setLeavedate(mysqlDate);
            leavedao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this empleave record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addEmpleaveRecord.");
            return DB_SEVERE;
        }
    }

    public List<EmpLeaveDTO> getEmpleaveRecords() {
        EmpLeaveDAO leavedao = new EmpLeaveDAO(utx, emf);
        List<EmpLeaveDTO> recordList = new ArrayList<>();
        EmpLeaveDTO record = new EmpLeaveDTO();
        Date mysqlDate;
        String pattern = "dd MMM yyyy";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Empleave> reclist = leavedao.getLeaveList();
            for (int i = 0; i < reclist.size(); i++) {
                record.setId(String.valueOf(reclist.get(i).getId()));
                record.setEmpid(String.valueOf(reclist.get(i).getEmployeeid()));
                record.setEmpname(getEmpNameForId(String.valueOf(reclist.get(i).
                        getEmployeeid())).getName());
                mysqlDate = reclist.get(i).getLeavedate();
                record.setLeavedate(formatter.format(mysqlDate));
                record.setComments(reclist.get(i).getComments());
                recordList.add(record);
                record = new EmpLeaveDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No employee leave records are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getEmpleaveRecords.");
            return null;
        }
    }

    public List<EmpExpDTO> getEmpActiveLoans() {
        EmpexpenseDAO empexpdao = new EmpexpenseDAO(utx, emf);
        List<EmpExpDTO> recordList = new ArrayList<>();
        EmpExpDTO record = new EmpExpDTO();
        Date mysqlDate;
        String pattern = "dd MMM yyyy";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Empexpense> reclist = empexpdao.getLoanList();
            for (int i = 0; i < reclist.size(); i++) {
                record.setId(String.valueOf(reclist.get(i).getId()));
                record.setEmpid(String.valueOf(reclist.get(i).getEmployeeid()));
                record.setExpcategory(reclist.get(i).getExpcategory());
                record.setTotal(String.format("%.2f", reclist.get(i).getTotalloan()));
                record.setOutstanding(String.format("%.2f", reclist.get(i).getOutstanding()));
                record.setEmprefid(String.valueOf(reclist.get(i).getExprefid()));
                if (reclist.get(i).getStartdate() == null) {
                    record.setSdate(null);
                } else {
                    mysqlDate = reclist.get(i).getStartdate();
                    record.setSdate(formatter.format(mysqlDate));
                }
                record.setEdate(null);
                recordList.add(record);
                record = new EmpExpDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No employee loan records are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getEmpActiveLoans.");
            return null;
        }
    }

    public List<EmpExpDTO> getEmpPaidLoans() {
        EmpexpenseDAO empexpdao = new EmpexpenseDAO(utx, emf);
        List<EmpExpDTO> recordList = new ArrayList<>();
        EmpExpDTO record = new EmpExpDTO();
        Date mysqlDate;
        String pattern = "dd MMM yyyy";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Empexpense> reclist = empexpdao.getPaidLoans();
            for (int i = 0; i < reclist.size(); i++) {
                record.setId(String.valueOf(reclist.get(i).getId()));
                record.setEmpid(String.valueOf(reclist.get(i).getEmployeeid()));
                record.setExpcategory(reclist.get(i).getExpcategory());
                record.setTotal(String.format("%.2f", reclist.get(i).getTotalloan()));
                record.setOutstanding(String.format("%.2f", reclist.get(i).getOutstanding()));
                record.setEmprefid(String.valueOf(reclist.get(i).getExprefid()));
                if (reclist.get(i).getStartdate() == null) {
                    record.setSdate(null);
                } else {
                    mysqlDate = reclist.get(i).getStartdate();
                    record.setSdate(formatter.format(mysqlDate));
                }
                if (reclist.get(i).getEnddate() == null) {
                    record.setEdate(null);
                } else {
                    mysqlDate = reclist.get(i).getEnddate();
                    record.setEdate(formatter.format(mysqlDate));
                }
//                record.setEdate(null);
                recordList.add(record);
                record = new EmpExpDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No employee loan records are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getEmpPaidLoans.");
            return null;
        }
    }

    public List<EmpExpDTO> getPaybackList(String empid, String loanrefid) {
        EmpexpenseDAO empexpdao = new EmpexpenseDAO(utx, emf);
        List<EmpExpDTO> recordList = new ArrayList<>();
        EmpExpDTO record = new EmpExpDTO();
        Date mysqlDate;
        String pattern = "dd MMM yyyy";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Empexpense> reclist = empexpdao.getPaybkLst(Integer.parseInt(empid), Integer.parseInt(loanrefid));
            for (int i = 0; i < reclist.size(); i++) {
                record.setId(String.valueOf(reclist.get(i).getId()));
                record.setEmpid(String.valueOf(reclist.get(i).getEmployeeid()));
                record.setExpcategory(reclist.get(i).getExpcategory());
                record.setTotal(String.format("%.2f", reclist.get(i).getTotalloan()));
                record.setOutstanding(String.format("%.2f", reclist.get(i).getOutstanding()));
                record.setEmprefid(String.valueOf(reclist.get(i).getExprefid()));
                if (reclist.get(i).getStartdate() == null) {
                    record.setSdate(null);
                } else {
                    mysqlDate = reclist.get(i).getStartdate();
                    record.setSdate(formatter.format(mysqlDate));
                }
                record.setEdate(null);
                recordList.add(record);
                record = new EmpExpDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No employee payback records are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getPaybackList.");
            return null;
        }
    }

    public int editEmpExpRecord(EmpExpDTO empexprec) {
        EmpexpenseDAO empexpdao = new EmpexpenseDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Empexpense rec = new Empexpense();

            rec.setId(Integer.valueOf(empexprec.getId()));
            rec.setEmployeeid(Integer.parseInt(empexprec.getEmpid()));
            rec.setTotalloan(BigDecimal.valueOf(Double.parseDouble(empexprec.getTotal())));
            rec.setOutstanding(BigDecimal.valueOf(Double.parseDouble(empexprec.getOutstanding())));
            rec.setExpcategory(empexprec.getExpcategory());

            mysqlDate = formatter.parse(empexprec.getSdate());
            rec.setStartdate(mysqlDate);

            if (empexprec.getEdate() != null) {
                rec.setEnddate(formatter.parse(empexprec.getEdate()));
            } else {
                rec.setEnddate(null);
            }
            empexpdao.edit(rec);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("This empexpense record does not exist.");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editEmpExpRecord.");
            return DB_SEVERE;
        }
    }

    public int getMaxShopId() {
        ShopDAO shopdao = new ShopDAO(utx, emf);
        try {
            return shopdao.getMaxShopId();
        } catch (NoResultException e) {
            System.out.println("No records in Shop table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxShopId().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public int addShopRecord(ShopDTO shoprec) {
        ShopDAO shopdao = new ShopDAO(utx, emf);
        try {
            Shop rec = new Shop();
            rec.setShopid(Integer.valueOf(shoprec.getShopId()));
            rec.setShopname(shoprec.getShopName());
            rec.setLocation(shoprec.getLocation());
            rec.setContact(shoprec.getContact());
            rec.setAvailabilitytime(shoprec.getAvailabilityTime());
            shopdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this Shop record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addShopRecord.");
            return DB_SEVERE;
        }
    }

    public int editShopRecord(ShopDTO shoprec) {
        ShopDAO shopdao = new ShopDAO(utx, emf);

        try {
            Shop rec = new Shop();
            rec.setShopid(Integer.valueOf(shoprec.getShopId()));
            rec.setShopname(shoprec.getShopName());
            rec.setLocation(shoprec.getLocation());
            rec.setContact(shoprec.getContact());
            rec.setAvailabilitytime(shoprec.getAvailabilityTime());
            shopdao.edit(rec);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("This Shop record to be edited, does not exist ");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editShopRecord.");
            return DB_SEVERE;
        }
    }

    public int delShop(ShopDTO shopres) {
        ShopDAO shopdao = new ShopDAO(utx, emf);
        try {
            Shop shopentity = new Shop();
            shopentity.setShopid(Integer.valueOf(shopres.getShopId()));
            shopdao.destroy(shopentity.getShopid());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("Record for this Shop does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in delShop.");
            return DB_SEVERE;
        }
    }

//#######################  monthly expense total ###################################    
//    public List<ExpenseDTO> getExpenseMonthly(String startdate, String enddate) {
//        ExpenseDAO expensedao = new ExpenseDAO(utx, emf);
//        Date mysqlDate;
//        String pattern = "yyyy-MM-dd";
//        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
//        List<ExpenseDTO> recordList = new ArrayList<>();
//        ExpenseDTO record = new ExpenseDTO();
//        String acqid;
//        float totalcost = 0;
//        try {
//            List<Expense> reclist = expensedao.getExpMonthly(formatter.parse(startdate),
//                    formatter.parse(enddate));
//            pattern = "dd MMM yyyy";
//            formatter = new SimpleDateFormat(pattern);
//            for (int i = 0; i < reclist.size(); i++) {
//                
//                if(reclist.get(i).getExpensetype().equals("RES")){
//                    record.setExpenseType("Resource");
//                    acqid = getResIdForAcqid(reclist.get(i).getExpenserefid().toString()).getResoureId();
//                    record.setExpenseRefId(getResourceNameForId(Integer.parseInt(acqid)).getResourceName());
//                }
//                if(reclist.get(i).getExpensetype().equals("LABHRVST")){
//                    record.setExpenseType("Labour");
//                    record.setExpenseRefId("Paid Labor");
//                }
//                
//                if(reclist.get(i).getExpensetype().equals("SALARY")||
//                   reclist.get(i).getExpensetype().equals("LOAN")||
//                   reclist.get(i).getExpensetype().equals("BONUS")||
//                   reclist.get(i).getExpensetype().equals("LEAVE")){
//                   record.setExpenseType(reclist.get(i).getExpensetype()); 
//                   record.setExpenseRefId(getEmpNameForId(reclist.get(i).getExpenserefid().toString()).getName());
//                }               
//               
//                record.setExpenditure(String.format("%.2f", reclist.get(i).getExpediture()));
//                totalcost = totalcost + reclist.get(i).getExpediture().floatValue();
//                mysqlDate = reclist.get(i).getDate();
//                if (mysqlDate != null) {
//                    record.setDate(formatter.format(mysqlDate));
//                } else {
//                    record.setDate("");
//                }
//                recordList.add(record);
//                record = new ExpenseDTO(); 
//                if (i == reclist.size() - 1) {
//                    record.setExpenseType("Total");
//                    record.setExpenseRefId("");
//                    record.setExpenditure(String.format("%.2f", totalcost));
//                    record.setDate("");
//                    recordList.add(record);
//                }
//            }
//            
//            return recordList;
//        }
//        catch (NoResultException e) {
//            System.out.println("No Resourcecrop record is found.");            
//            return null;
//        }
//        catch (Exception exception) {
//            System.out.println(exception + " has occurred in getRescropCostMonthly.");
//            return null;
//        }
//    }     
//    #################################Report batch#####################################################    
    public LabourCropDTO getLabCropForId(String appliedid) {
        LabourCropDAO labcropdao = new LabourCropDAO(utx, emf);
        LabourCropDTO record = new LabourCropDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Labourcrop rec = labcropdao.getLabCropHarvestId(Integer.parseInt(appliedid));

            record.setApplicationId(rec.getApplicationid().toString());
            record.setHarvestId(Integer.toString(rec.getHarvestid()));
            mysqlDate = rec.getAppldate();
            record.setApplicationDate(formatter.format(mysqlDate));
            String labourCategory = "LABHRVST";
            record.setAppliedAmount(getExpenseRefCat(appliedid, labourCategory).getExpenditure());
            record.setExpenseComments(getExpenseRefCat(appliedid, labourCategory).getCommString());
            return record;
        } catch (NoResultException e) {
            System.out.println("No laborcrop record is found for this application Id.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getLabCropForId.");
            return null;
        }
    }

    public int getMaxTaskplanId() {
        TaskplanDAO taskplandao = new TaskplanDAO(utx, emf);
        try {
            return taskplandao.getMaxId();
        } catch (NoResultException e) {
            System.out.println("No records in resourcecrop table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxTaskplanId().");
            //            return DB_SEVERE;
            return 0;
        }
    }

    public List<TaskPlanDTO> getTaskdDetailsBetweenDates(Date startdate, Date enddate) {
        TaskplanDAO taskplandao = new TaskplanDAO(utx, emf);
        List<TaskPlanDTO> recordList = new ArrayList<>();
        TaskPlanDTO record = new TaskPlanDTO();
        Date mysqlDate;
        String pattern = "dd MMM yyyy";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Taskplan> taskplanlist = taskplandao.detailsBetweenDates(startdate, enddate);
            for (int i = 0; i < taskplanlist.size(); i++) {
                record.setTaskId(taskplanlist.get(i).getId().toString());
                record.setTaskType(taskplanlist.get(i).getTasktype());
                mysqlDate = taskplanlist.get(i).getTaskdate();
                record.setTaskDt(formatter.format(mysqlDate));
                record.setTaskName(taskplanlist.get(i).getTaskname());
                record.setHarvestId(String.valueOf(taskplanlist.get(i).getHasvestid()));
                record.setHarvestDto(getHarvestRecForId(String.valueOf(taskplanlist.get(i).getHasvestid())));
                if (taskplanlist.get(i).getResourceid() == null) {
                    record.setResourceId(null);
                    record.setResourceName(null);
                } else {
                    record.setResourceId(String.valueOf(taskplanlist.get(i).getResourceid()));
                    record.setResourceName(getResourceNameForId(taskplanlist.get(i).getResourceid())
                            .getResourceName() + "(" + getResourceNameForId(taskplanlist.get(i).getResourceid())
                                    .getUnit() + ")");
                }
                if (taskplanlist.get(i).getAppamtcost() == null) {
                    record.setAppliedAmtCost(null);
                } else {
                    record.setAppliedAmtCost(String.format("%.2f", taskplanlist.get(i).getAppamtcost()));
                }

                if (taskplanlist.get(i).getAppliedamt() == null) {
                    record.setAppliedAmount(null);
                } else {
                    record.setAppliedAmount(String.format("%.2f", taskplanlist.get(i).getAppliedamt()));
                }
                record.setAppliedFlag(taskplanlist.get(i).getAppliedflag());
                record.setComments(taskplanlist.get(i).getComments());
                recordList.add(record);
                record = new TaskPlanDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No task is planned for this date range.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getTaskdDetailsBetweenDates.");
            return null;
        }
    }

    public int addTaskplanRecord(TaskPlanDTO taskrec) {
        TaskplanDAO taskplandao = new TaskplanDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Taskplan record = new Taskplan();
            record.setId(Integer.valueOf(taskrec.getTaskId()));
            record.setTasktype(taskrec.getTaskType());
            record.setTaskname(taskrec.getTaskName());
            record.setHasvestid(Integer.parseInt(taskrec.getHarvestId()));
            if (taskrec.getResourceId() == null) {
                record.setResourceid(null);
            } else {
                record.setResourceid(Integer.valueOf(taskrec.getResourceId()));
            }

            if (taskrec.getAppliedAmount() == null) {
                record.setAppliedamt(null);
            } else {
                record.setAppliedamt(BigDecimal.valueOf(Double.parseDouble(taskrec
                        .getAppliedAmount())));
            }

            if (taskrec.getAppliedAmtCost() == null) {
                record.setAppamtcost(null);
            } else {
                record.setAppamtcost(BigDecimal.valueOf(Double.parseDouble(taskrec
                        .getAppliedAmtCost())));
            }

            mysqlDate = formatter.parse(taskrec.getTaskDt());
            record.setTaskdate(mysqlDate);
            record.setAppliedflag(taskrec.getAppliedFlag());
            record.setComments(taskrec.getComments());
            taskplandao.create(record);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this taskplan record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addTaskplanRecord.");
            return DB_SEVERE;
        }
    }

    public int editTaskplanRecord(TaskPlanDTO taskrec) {
        TaskplanDAO taskplandao = new TaskplanDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Taskplan record = new Taskplan();
            record.setId(Integer.valueOf(taskrec.getTaskId()));
            record.setTasktype(taskrec.getTaskType());
            record.setTaskname(taskrec.getTaskName());
            record.setHasvestid(Integer.parseInt(taskrec.getHarvestId()));
            if (taskrec.getResourceId() == null) {
                record.setResourceid(null);
            } else {
                record.setResourceid(Integer.valueOf(taskrec.getResourceId()));
            }
            if (taskrec.getAppliedAmount() == null) {
                record.setAppliedamt(null);
            } else {
                record.setAppliedamt(BigDecimal.valueOf(Double.parseDouble(taskrec
                        .getAppliedAmount())));
            }

            if (taskrec.getAppliedAmtCost() == null) {
                record.setAppamtcost(null);
            } else {
                record.setAppamtcost(BigDecimal.valueOf(Double.parseDouble(taskrec
                        .getAppliedAmtCost())));
            }

            mysqlDate = formatter.parse(taskrec.getTaskDt());
            record.setTaskdate(mysqlDate);
            record.setAppliedflag(taskrec.getAppliedFlag());
            record.setComments(taskrec.getComments());
            taskplandao.edit(record);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("This taskplan record does not exist.");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editTaskplanRecord.");
            return DB_SEVERE;
        }
    }

    public int deleteTaskplanRecord(TaskPlanDTO taskrec) {
        TaskplanDAO taskplandao = new TaskplanDAO(utx, emf);

        try {
            Taskplan record = new Taskplan();
            record.setId(Integer.valueOf(taskrec.getTaskId()));
            taskplandao.destroy(record.getId());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("Record for this Taskplan does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in deleteTaskplanRecord.");
            return DB_SEVERE;
        }
    }

    public TaskPlanDTO getTaskPlanForId(String id) {
        TaskplanDAO taskplandao = new TaskplanDAO(utx, emf);
        TaskPlanDTO record = new TaskPlanDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Taskplan taskplanrec = taskplandao.getTaskplanPerId(Integer.parseInt(id));

            record.setTaskId(taskplanrec.getId().toString());
            record.setTaskType(taskplanrec.getTasktype());
            mysqlDate = taskplanrec.getTaskdate();
            record.setTaskDt(formatter.format(mysqlDate));
            record.setTaskName(taskplanrec.getTaskname());
            record.setHarvestId(String.valueOf(taskplanrec.getHasvestid()));
            record.setHarvestDto(getHarvestRecForId(String.valueOf(taskplanrec.getHasvestid())));
            if (taskplanrec.getResourceid() == null) {
                record.setResourceId(null);
            } else {
                record.setResourceId(String.valueOf(taskplanrec.getResourceid()));
            }

            if (taskplanrec.getAppamtcost() == null) {
                record.setAppliedAmtCost(null);
            } else {
                record.setAppliedAmtCost(String.format("%.2f", taskplanrec.getAppamtcost()));
            }

            if (taskplanrec.getAppliedamt() == null) {
                record.setAppliedAmount(null);
            } else {
                record.setAppliedAmount(String.format("%.2f", taskplanrec.getAppliedamt()));
            }
            record.setAppliedFlag(taskplanrec.getAppliedflag());
            record.setComments(taskplanrec.getComments());
            return record;
        } catch (NoResultException e) {
            System.out.println("No task is found for this id.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getTaskPlanForId.");
            return null;
        }
    }

    public int editHarvestRecord(HarvestDTO harvestrec) {
        HarvestDAO harvestdao = new HarvestDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Harvest record = new Harvest();
            record.setHarvestid(Integer.valueOf(harvestrec.getHarvestid()));
            record.setSiteid(Integer.parseInt(harvestrec.getSiteid()));
            record.setHarvestname(harvestrec.getHarvestName());

            mysqlDate = formatter.parse(harvestrec.getSowingDate());
            record.setSowingdt(mysqlDate);
            if (harvestrec.getHarvestDate() != null) {
                mysqlDate = formatter.parse(harvestrec.getHarvestDate());
                record.setHarvestingdt(mysqlDate);
            } else {
                record.setHarvestingdt(null);
            }
            record.setDescription(harvestrec.getDesc());
            harvestdao.edit(record);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("This harvest record to be edited, does not exist ");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editHarvestRecord.");
            return DB_SEVERE;
        }
    }

    public CropDTO getCropForId(String cropid) {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Crop croprec = cropdao.getCropForId(Integer.parseInt(cropid));
            record.setCropId(croprec.getCropid().toString());
            record.setCropName(croprec.getCropname());
//            if (croprec.getTotalstock() == null) {
//                record.setTotalStock(null);
//            } else {
//                record.setTotalStock(String.format("%.2f", croprec.getTotalstock()));
//            }
            mysqlDate = croprec.getStartdate();
            if (mysqlDate == null) {
                record.setStartDate(null);
            } else {
                record.setStartDate(formatter.format(mysqlDate));
            }
//            mysqlDate = croprec.getEnddate();
//            if (mysqlDate == null) {
//                record.setEndDate(null);
//            } else {
//                record.setEndDate(formatter.format(mysqlDate));
//            }

            return record;
        } catch (NoResultException e) {
            System.out.println("No crop record is found for this cropid.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCropForId.");
            return null;
        }
    }
    
    public CropDTO getFirstRecForCropForIdHar(String cropid, String harvestId) {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Crop croprec = cropdao.getFirstRecForCropForIdHar(Integer.parseInt(cropid),
                   Integer.parseInt(harvestId));
            record.setId(croprec.getId().toString());
            record.setCropId(croprec.getCropid().toString());
            record.setCropName(croprec.getCropname());
            record.setHarvestid(harvestId);
            mysqlDate = croprec.getStartdate();
            if (mysqlDate == null) {
                record.setStartDate(null);
            } else {
                record.setStartDate(formatter.format(mysqlDate));
            }
            if (croprec.getTotalstock() == null) {
                record.setTotalStock(null);
            } else {
                record.setTotalStock(String.format("%.2f", croprec.getTotalstock()));
            }

            return record;
        } catch (NoResultException e) {
            System.out.println("No crop record is found for this cropid.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getFirstRecForCropForId.");
            return null;
        }
    }

    public List<CropDTO> getCropList() {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        List<CropDTO> recordList = new ArrayList<>();
//        Date mysqlDate;
//        String pattern = "yyyy-MM-dd";
//        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Object[]> croplist = cropdao.getCropListAll();
            for (int i = 0; i < croplist.size(); i++) {
                record.setCropId(String.valueOf(croplist.get(i)[0]));
                record.setCropName(String.valueOf(croplist.get(i)[1]));
                
//                if (croplist.get(i).getTotalstock() == null) {
//                    record.setTotalStock(null);
//                } else {
//                    record.setTotalStock(String.format("%.2f", croplist.get(i).getTotalstock()));
//                }
//                mysqlDate = croplist.get(i).getStartdate();
//                if (mysqlDate == null) {
//                    record.setStartDate(null);
//                } else {
//                    record.setStartDate(formatter.format(mysqlDate));
//                }
//                mysqlDate = croplist.get(i)[2];
//                if (croplist.get(i)[2] == null) {
//                    record.setEndDate(null);
//                } else {
//                    mysqlDate = (Date) croplist.get(i)[2];
//                    record.setEndDate(formatter.format(mysqlDate));
//                }

                recordList.add(record);
                record = new CropDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Crops are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCropList().");
            return null;
        }
    }
    
    public List<CropDTO> getCropListForCropid(String cropid) {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        List<CropDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Crop> croplist = cropdao.getCroplistForCropId(Integer.parseInt(cropid));
            for (int i = 0; i < croplist.size(); i++) {
                record.setId(String.valueOf(croplist.get(i).getId()));
                record.setCropId(String.valueOf(croplist.get(i).getCropid()));
                record.setCropName(croplist.get(i).getCropname());
                record.setHarvestid(String.valueOf(croplist.get(i).getHarvestid()));
                if (croplist.get(i).getTotalstock() == null) {
                    record.setTotalStock(null);
                } else {
                    record.setTotalStock(String.format("%.2f", croplist.get(i).getTotalstock()));
                }
                mysqlDate = croplist.get(i).getStartdate();
                if (mysqlDate == null) {
                    record.setStartDate(null);
                } else {
                    record.setStartDate(formatter.format(mysqlDate));
                }

                recordList.add(record);
                record = new CropDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Crops are there for this cropid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCropListForCropid().");
            return null;
        }
    }
    
    public List<CropDTO> getNonZHarlistForCropid(String cropid) {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        List<CropDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Crop> croplist = cropdao.getNonZCroplistForCropId(Integer.parseInt(cropid));
            for (int i = 0; i < croplist.size(); i++) {
                record.setId(String.valueOf(croplist.get(i).getId()));
                record.setCropId(String.valueOf(croplist.get(i).getCropid()));
                record.setCropName(croplist.get(i).getCropname());
                record.setHarvestid(String.valueOf(croplist.get(i).getHarvestid()));
                if (croplist.get(i).getTotalstock() == null) {
                    record.setTotalStock(null);
                } else {
                    record.setTotalStock(String.format("%.2f", croplist.get(i).getTotalstock()));
                }
                mysqlDate = croplist.get(i).getStartdate();
                if (mysqlDate == null) {
                    record.setStartDate(null);
                } else {
                    record.setStartDate(formatter.format(mysqlDate));
                }

                recordList.add(record);
                record = new CropDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Crops with count> 0 are there for this cropid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getNonZHarlistForCropid().");
            return null;
        }
    }
    
    public List<CropDTO> getNonZStockCropList() {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        List<CropDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Crop> croplist = cropdao.getAllNonZStockCrop();
            for (int i = 0; i < croplist.size(); i++) {
                record.setId(String.valueOf(croplist.get(i).getId()));
                record.setCropId(String.valueOf(croplist.get(i).getCropid()));
                record.setCropName(croplist.get(i).getCropname());
                record.setHarvestid(String.valueOf(croplist.get(i).getHarvestid()));
                if (croplist.get(i).getTotalstock() == null) {
                    record.setTotalStock(null);
                } else {
                    record.setTotalStock(String.format("%.2f", croplist.get(i).getTotalstock()));
                }
                mysqlDate = croplist.get(i).getStartdate();
                if (mysqlDate == null) {
                    record.setStartDate(null);
                } else {
                    record.setStartDate(formatter.format(mysqlDate));
                }

                recordList.add(record);
                record = new CropDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Crops with count> 0 are there in Crop Table.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getNonZStockCropList().");
            return null;
        }
    }
    
    public List<CropDTO> getZeroHarlistForCropid(String cropid) {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        List<CropDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Crop> croplist = cropdao.getZeroCroplistForCropId(Integer.parseInt(cropid));
            for (int i = 0; i < croplist.size(); i++) {
                record.setId(String.valueOf(croplist.get(i).getId()));
                record.setCropId(String.valueOf(croplist.get(i).getCropid()));
                record.setCropName(croplist.get(i).getCropname());
                record.setHarvestid(String.valueOf(croplist.get(i).getHarvestid()));
                if (croplist.get(i).getTotalstock() == null) {
                    record.setTotalStock(null);
                } else {
                    record.setTotalStock(String.format("%.2f", croplist.get(i).getTotalstock()));
                }
                mysqlDate = croplist.get(i).getStartdate();
                if (mysqlDate == null) {
                    record.setStartDate(null);
                } else {
                    record.setStartDate(formatter.format(mysqlDate));
                }

                recordList.add(record);
                record = new CropDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Crops with count= 0 are there for this cropid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getZeroHarlistForCropid().");
            return null;
        }
    }
    
    public List<CropDTO> getZeroStockCropList() {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        List<CropDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Crop> croplist = cropdao.getAllZeroStockCrop();
            for (int i = 0; i < croplist.size(); i++) {
                record.setId(String.valueOf(croplist.get(i).getId()));
                record.setCropId(String.valueOf(croplist.get(i).getCropid()));
                record.setCropName(croplist.get(i).getCropname());
                record.setHarvestid(String.valueOf(croplist.get(i).getHarvestid()));
                if (croplist.get(i).getTotalstock() == null) {
                    record.setTotalStock(null);
                } else {
                    record.setTotalStock(String.format("%.2f", croplist.get(i).getTotalstock()));
                }
                mysqlDate = croplist.get(i).getStartdate();
                if (mysqlDate == null) {
                    record.setStartDate(null);
                } else {
                    record.setStartDate(formatter.format(mysqlDate));
                }

                recordList.add(record);
                record = new CropDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Crops with count= 0 are there in Crop Table.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getZeroStockCropList().");
            return null;
        }
    }
    
    public List<CropDTO> getActiveCropList() {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        List<CropDTO> recordList = new ArrayList<>();
//        Date mysqlDate;
//        String pattern = "yyyy-MM-dd";
//        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Object[]> croplist = cropdao.getActiveCropList();
            for (int i = 0; i < croplist.size(); i++) {
                record.setCropId(String.valueOf(croplist.get(i)[0]));
                record.setCropName(String.valueOf(croplist.get(i)[1]));
                
//                if (croplist.get(i).getTotalstock() == null) {
//                    record.setTotalStock(null);
//                } else {
//                    record.setTotalStock(String.format("%.2f", croplist.get(i).getTotalstock()));
//                }
//                mysqlDate = croplist.get(i).getStartdate();
//                if (mysqlDate == null) {
//                    record.setStartDate(null);
//                } else {
//                    record.setStartDate(formatter.format(mysqlDate));
//                }
//                mysqlDate = croplist.get(i).getEnddate();
//                if (mysqlDate == null) {
//                    record.setEndDate(null);
//                } else {
//                    record.setEndDate(formatter.format(mysqlDate));
//                }

                recordList.add(record);
                record = new CropDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Crops are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getActiveCropList().");
            return null;
        }
    }
    
    
    public CropDTO getCropForHarvest(String harvestid) {
        CropDAO cropdao = new CropDAO(utx, emf);
        CropDTO record = new CropDTO();
        
        try {
            Object[] croprec = cropdao.getCropForHarvest(Integer.parseInt(harvestid));
            
            if (croprec != null && croprec.length >= 2) {                
                record.setCropId(croprec[0] != null ? croprec[0].toString() : null);
                record.setCropName(croprec[1] != null ? croprec[1].toString() : null);
            }
            return record;
        } catch (NoResultException e) {
            System.out.println("No Crop present for this harvest");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCropForHarvest().");
            return null;
        }
    }
    
    
    public List<CropProductDTO> getNonzeroCropprodForCrop(String cropid) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        CropProductDTO record = new CropProductDTO();
        List<CropProductDTO> recordList = new ArrayList<>();
        try {
            List<Cropproduct> prodlist = cropproddao.getNonzeroProdForCrop(Integer.parseInt(cropid));
            for (int i = 0; i < prodlist.size(); i++) {
                record.setId(prodlist.get(i).getId().toString());
                record.setCropId(prodlist.get(i).getCropid().toString());
                record.setProductId(prodlist.get(i).getProductid().toString());
                record.setProductName(prodlist.get(i).getProductname());
                record.setTotalstock(String.format("%.2f", prodlist.get(i).getTotalstock()));
                record.setUnit(prodlist.get(i).getUnit());
                recordList.add(record);
                record = new CropProductDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No product for this crop are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getNonzeroCropprodForCrop().");
            return null;
        }
    }
    
    public List<CropProductDTO> getAllCropprodForCrop(String cropid) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        CropProductDTO record = new CropProductDTO();
        List<CropProductDTO> recordList = new ArrayList<>();
        try {
            List<Cropproduct> prodlist = cropproddao.getAllProdForCrop(Integer.parseInt(cropid));
            for (int i = 0; i < prodlist.size(); i++) {
                record.setId(prodlist.get(i).getId().toString());
                record.setCropId(prodlist.get(i).getCropid().toString());
                record.setProductId(prodlist.get(i).getProductid().toString());
                record.setProductName(prodlist.get(i).getProductname());
                record.setTotalstock(String.format("%.2f", prodlist.get(i).getTotalstock()));
                record.setUnit(prodlist.get(i).getUnit());
                recordList.add(record);
                record = new CropProductDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No product for this crop are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getAllCropprodForCrop().");
            return null;
        }
    }
    
    public CropProductDTO getCropprodForCropProd(String cropid, String prodid) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        CropProductDTO record = new CropProductDTO();
        
        try {
            Cropproduct prodrec = cropproddao.getCropprodForcropProd(Integer.parseInt(cropid),
                    Integer.parseInt(prodid));
            record.setId(prodrec.getId().toString());
            record.setCropId(prodrec.getCropid().toString());
            record.setProductId(prodrec.getProductid().toString());
            record.setProductName(prodrec.getProductname());
            record.setTotalstock(String.format("%.2f", prodrec.getTotalstock()));
            record.setUnit(prodrec.getUnit());
            return record;
        } catch (NoResultException e) {
            System.out.println("No products for this crop and product id are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCropprodForCropProd().");
            return null;
        }
    }
    public List<HarvestDTO> getInvHarvForCropid(String cropid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        HarvestDTO record = new HarvestDTO();
        List<HarvestDTO> recordList = new ArrayList<>();

        try {
            List<Integer> harvestlist = invdao.getInvHarForCrop(Integer.parseInt(cropid));
            for (int i = 0; i < harvestlist.size(); i++) {
                record = getHarvestRecForId(String.valueOf(harvestlist.get(i)));
                recordList.add(record);
                record = new HarvestDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No zero or non-zero Inventory for this crop are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getInvHarvForCropid().");
            return null;
        }
    }
    
    public HarvestDTO getLastInvHarvForCropid(String cropid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        HarvestDTO record = new HarvestDTO();
        try {
            Inventory invrec = invdao.getLastInvHarForCrop(Integer.parseInt(cropid));            
            record = getHarvestRecForId(String.valueOf(invrec.getHasvestid()));                
            return record;
        } catch (NoResultException e) {
            System.out.println("No Inventory record this crop");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getLastInvHarvForCropid().");
            return null;
        }
    }
    public InvDetails getLatestInvForCrop(String cropid, String prodid, String harvestid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        InvDetails record = new InvDetails();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Inventory invrecord = invdao.getLastInvForCrop(Integer.parseInt(cropid),
                    Integer.parseInt(prodid), Integer.parseInt(harvestid));
            record.setInventoryId(invrecord.getId().toString());
            record.setCropId(cropid);
            record.setCropName("");
            record.setProductId(prodid);
            record.setProductName(getCropprodForCropProd(cropid, prodid).getProductName());
            record.setProductUnit(getCropprodForCropProd(cropid, prodid).getUnit());
            record.setHarvestId(harvestid);            
            record.setCurrentQty(String.format("%.2f", invrecord.getCurrentqty()));
            mysqlDate = invrecord.getLastupdatedate();
            if (mysqlDate == null) {
                record.setLastupdatedate(null);
            } else {
                record.setLastupdatedate(formatter.format(mysqlDate));
            }
            return record;
        } catch (NoResultException e) {
            System.out.println("No Inventory record for this crop+product+harvest");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getLatestInvForCrop().");
            return null;
        }
    }
    
    public InvDetails getFirstInvForCrop(String cropid, String prodid, String harvestid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        InvDetails record = new InvDetails();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Inventory invrecord = invdao.getFirstInvForCrop(Integer.parseInt(cropid),
                    Integer.parseInt(prodid), Integer.parseInt(harvestid));
            record.setInventoryId(invrecord.getId().toString());
            record.setCropId(cropid);
            record.setCropName("");
            record.setProductId(prodid);
            record.setProductName(getCropprodForCropProd(cropid, prodid).getProductName());
            record.setProductUnit(getCropprodForCropProd(cropid, prodid).getUnit());
            record.setHarvestId(harvestid);            
            record.setCurrentQty(String.format("%.2f", invrecord.getCurrentqty()));
            mysqlDate = invrecord.getLastupdatedate();
            if (mysqlDate == null) {
                record.setLastupdatedate(null);
            } else {
                record.setLastupdatedate(formatter.format(mysqlDate));
            }
            return record;
        } catch (NoResultException e) {
            System.out.println("No Inventory record for this crop+product+harvest");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getFirstInvForCrop().");
            return null;
        }
    }
    
    public InventoryDTO getLastInvForSales(String cropid, String prodid, String harvestid, 
            Date salesdate) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        InventoryDTO record = new InventoryDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Inventory invrecord = invdao.getLastInvForSales(Integer.parseInt(cropid),
                    Integer.parseInt(prodid), Integer.parseInt(harvestid), salesdate);
            record.setInventoryId(invrecord.getId().toString());
            record.setCropId(cropid);            
            record.setProductId(prodid);            
            record.setHarvestId(harvestid);            
            record.setCurrentQty(String.format("%.2f", invrecord.getCurrentqty()));
            mysqlDate = invrecord.getLastupdatedate();
            if (mysqlDate == null) {
                record.setLastupdatedate(null);
            } else {
                record.setLastupdatedate(formatter.format(mysqlDate));
            }
            return record;
        } catch (NoResultException e) {
            System.out.println("Inventory for this crop+product+harvest+salesdate");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getLastInvForSales().");
            return null;
        }
    }
    
    public InventoryDTO getTotalInvCropProdHar(String cropid, String prodid, String harvestid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        InventoryDTO record = new InventoryDTO();
        try {
            BigDecimal total = invdao.getTotalInvStock(Integer.parseInt(cropid)
                    , Integer.parseInt(prodid), Integer.parseInt(harvestid));
            record.setCurrentQty(total.toPlainString());
            return record;
        } catch (NoResultException e) {
            System.out.println("No records in Inventory table");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getTotalInvCropProdHar().");
            return null;
        }
    }
    
    public InventoryDTO getInvStockBeforeSaledt(String cropid, String prodid, String harvestid,
            Date salesdate) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        InventoryDTO record = new InventoryDTO();
        try {
            BigDecimal total = invdao.getInvStockBeforeSale(Integer.parseInt(cropid)
                    , Integer.parseInt(prodid), Integer.parseInt(harvestid), salesdate);
            record.setCurrentQty(total.toPlainString());
            return record;
        } catch (NoResultException e) {
            System.out.println("No records in Inventory table");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getInvStockBeforeSaledt().");
            return null;
        }
    }
    
    
    
    public List<InventoryDTO> getSaleListCropProdHar(String cropid, String prodid, String harvestid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        InventoryDTO record = new InventoryDTO();
        List<InventoryDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Inventory> invlist = invdao.getSaleForCropProdHar(Integer.parseInt(cropid)
                    , Integer.parseInt(prodid), Integer.parseInt(harvestid));
            for (int i = 0; i < invlist.size(); i++) 
            {
                record.setInventoryId(invlist.get(i).getId().toString());
                record.setCropId(cropid);            
                record.setProductId(prodid);            
                record.setHarvestId(harvestid);            
                record.setCurrentQty(String.format("%.2f", invlist.get(i).getCurrentqty()));
                mysqlDate = invlist.get(i).getLastupdatedate();
                if (mysqlDate == null) {
                    record.setLastupdatedate(null);
                } else {
                    record.setLastupdatedate(formatter.format(mysqlDate));
                }
                recordList.add(record);
                record = new InventoryDTO();
            }            
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No sales records in Inventory table for this crop, prod, harvest");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getSaleForCropProdHar().");
            return null;
        }
    }
    
    public List<InventoryDTO> getInvListCropProdHar(String cropid, String prodid, String harvestid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        InventoryDTO record = new InventoryDTO();
        List<InventoryDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Inventory> invlist = invdao.getInvForCropProdHar(Integer.parseInt(cropid)
                    , Integer.parseInt(prodid), Integer.parseInt(harvestid));
            for (int i = 0; i < invlist.size(); i++) 
            {
                record.setInventoryId(invlist.get(i).getId().toString());
                record.setCropId(cropid);            
                record.setProductId(prodid);            
                record.setHarvestId(harvestid);            
                record.setCurrentQty(String.format("%.2f", invlist.get(i).getCurrentqty()));
                mysqlDate = invlist.get(i).getLastupdatedate();
                if (mysqlDate == null) {
                    record.setLastupdatedate(null);
                } else {
                    record.setLastupdatedate(formatter.format(mysqlDate));
                }
                recordList.add(record);
                record = new InventoryDTO();
            }            
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No records in Inventory table for this crop, prod, harvest");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getInvListCropProdHar().");
            return null;
        }
    }
    
    public List<InventoryDTO> getInvListCropHar(String cropid, String harvestid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        InventoryDTO record = new InventoryDTO();
        List<InventoryDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Inventory> invlist = invdao.getInvForCropHar(Integer.parseInt(cropid)
                    , Integer.parseInt(harvestid));
            for (int i = 0; i < invlist.size(); i++) 
            {
                record.setInventoryId(invlist.get(i).getId().toString());
                record.setCropId(cropid);            
                record.setProductId(invlist.get(i).getProductid().toString());            
                record.setHarvestId(harvestid);            
                record.setCurrentQty(String.format("%.2f", invlist.get(i).getCurrentqty()));
                mysqlDate = invlist.get(i).getLastupdatedate();
                if (mysqlDate == null) {
                    record.setLastupdatedate(null);
                } else {
                    record.setLastupdatedate(formatter.format(mysqlDate));
                }
                recordList.add(record);
                record = new InventoryDTO();
            }            
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No records in Inventory table for this crop, harvest");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getInvListCropHar().");
            return null;
        }
    }
//    public List<HarvestDTO> getDistinctHarvInv() {
//        InventoryDAO invdao = new InventoryDAO(utx, emf);
//        HarvestDTO record = new HarvestDTO();
//        List<HarvestDTO> recordList = new ArrayList<>();
//        try {
//            List<Integer> harvestlist = invdao.getDintictHarInv();
//            for (int i = 0; i < harvestlist.size(); i++) {
//                record = getHarvestRecForId(String.valueOf(harvestlist.get(i)));
//                recordList.add(record);
//                record = new HarvestDTO();
//            }
//            return recordList;
//        } catch (NoResultException e) {
//            System.out.println("No zero or non-zero Inventory record");
//            return null;
//        } catch (Exception exception) {
//            System.out.println(exception + " has occurred in getDistinctHarvInv().");
//            return null;
//        }
//    }
    
    public List<CropDTO> getCropForHarvInv(String harvestid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        CropDTO record = new CropDTO();
        List<CropDTO> recordList = new ArrayList<>();
        try {
            List<Integer> croplist = invdao.getCropidForHarInv(Integer.parseInt(harvestid));
            for (int i = 0; i < croplist.size(); i++) {
                record = getCropForId(String.valueOf(croplist.get(i)));
                recordList.add(record);
                record = new CropDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Inventory record for the given harvestid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCropForHarvInv().");
            return null;
        }
    }
    
    public List<CropProductDTO> getCropProdForHarvCrop(String harvestid, String cropid) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        CropProductDTO record = new CropProductDTO();
        List<CropProductDTO> recordList = new ArrayList<>();
        try {
            List<Integer> cropprodlist = invdao.getCropProdForHarCrop(Integer.parseInt(harvestid)
            , Integer.parseInt(cropid));
            for (int i = 0; i < cropprodlist.size(); i++) {
                record = getCropprodForCropProd(String.valueOf(cropid),
                        String.valueOf(cropprodlist.get(i)));
                recordList.add(record);
                record = new CropProductDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Inventory record for the given harvestid and cropid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCropProdForHarvCrop().");
            return null;
        }
    }

    public int getMaxIdCrop() {
        CropDAO cropdao = new CropDAO(utx, emf);
        try {
            return cropdao.getMaxIdCrop();
        } catch (NoResultException e) {
            System.out.println("No records in Crop table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxIdCrop().");
            return 0;
        }
    }
    
    public int getMaxCropId() {
        CropDAO cropdao = new CropDAO(utx, emf);
        try {
            return cropdao.getMaxCropId();
        } catch (NoResultException e) {
            System.out.println("No records in Crop table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxCropId().");
            return 0;
        }
    }

    public int addCropRecord(CropDTO croprec) {
        CropDAO cropdao = new CropDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Crop rec = new Crop();
            rec.setId(Integer.valueOf(croprec.getId()));
            rec.setCropid(Integer.valueOf(croprec.getCropId()));
            rec.setCropname(croprec.getCropName());
            rec.setHarvestid(Integer.valueOf(croprec.getHarvestid()));
            rec.setTotalstock(BigDecimal.valueOf(Double.parseDouble(croprec.getTotalStock())));
            mysqlDate = formatter.parse(croprec.getStartDate());
            rec.setStartdate(mysqlDate);
//            rec.setEnddate(null);

            cropdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this crop record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addCropRecord.");
            return DB_SEVERE;
        }
    }

    public int delCropRecord(CropDTO croprec) {
        CropDAO cropdao = new CropDAO(utx, emf);
        try {
            Crop rec = new Crop();
            rec.setCropid(Integer.valueOf(croprec.getId()));
            cropdao.destroy(rec.getId());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("This crop record does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " delCropRecord.");
            return DB_SEVERE;
        }
    }
    
    public int delCropForCropid(CropDTO croprec) {
        CropDAO cropdao = new CropDAO(utx, emf);
        try {
            int rowsDeleted = cropdao.deleteCropByCropId(
                    Integer.parseInt(croprec.getCropId()));

            if (rowsDeleted > 0) {
                return SUCCESS;
            } else {
                return DB_NON_EXISTING;
            }

        } catch (Exception exception) {
            System.out.println(exception + " has occurred in "
                    + "delCropForCropid(CropDTO croprec).");
            return DB_SEVERE;
        }
    }
    
    public int updCropForCropid(CropDTO croprec) {
        CropDAO cropdao = new CropDAO(utx, emf);
        try {
            int rowsUpdated = cropdao.updateCropNameByCropId(
                    Integer.parseInt(croprec.getCropId()), croprec.getCropName());

            if (rowsUpdated > 0) {
                return SUCCESS;
            } else {
                return DB_NON_EXISTING;
            }

        } catch (Exception exception) {
            System.out.println(exception + " has occurred in "
                    + "updCropForCropid(CropDTO croprec).");
            return DB_SEVERE;
        }
    }
    
    public int editCropRecord(CropDTO croprec) {
        CropDAO cropdao = new CropDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Crop rec = new Crop();
            rec.setCropid(Integer.valueOf(croprec.getCropId()));
            rec.setCropname(croprec.getCropName());
            rec.setTotalstock(BigDecimal.valueOf(Double.parseDouble(croprec.getTotalStock())));
            mysqlDate = formatter.parse(croprec.getStartDate());
            rec.setStartdate(mysqlDate);
//            mysqlDate = formatter.parse(croprec.getEndDate());
//            rec.setEnddate(mysqlDate);

            cropdao.edit(rec);
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("This crop record does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editCropRecord.");
            return DB_SEVERE;
        }
    }
    
    
    
    public int getMaxInventoryId() {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        try {
            return invdao.getMaxInventoryId();
        } catch (NoResultException e) {
            System.out.println("No records in Inventory table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxInventoryId().");
            return 0;
        }
    }
    
    

    public int addInventoryRecord(InventoryDTO invrec) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Inventory rec = new Inventory();
            rec.setId(Integer.valueOf(invrec.getInventoryId()));
            rec.setCropid(Integer.valueOf(invrec.getCropId()));
            rec.setHasvestid(Integer.valueOf(invrec.getHarvestId()));
            rec.setProductid(Integer.valueOf(invrec.getProductId()));
            rec.setCurrentqty(BigDecimal.valueOf(Double.parseDouble(invrec.getCurrentQty())));
            mysqlDate = formatter.parse(invrec.getLastupdatedate());
            rec.setLastupdatedate(mysqlDate);
            invdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this inventory record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addInventoryRecord.");
            return DB_SEVERE;
        }
    }
    
    public int editInventoryRecord(InventoryDTO invrec) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Inventory rec = new Inventory();
            rec.setId(Integer.valueOf(invrec.getInventoryId()));
            rec.setCropid(Integer.valueOf(invrec.getCropId()));
            rec.setHasvestid(Integer.valueOf(invrec.getHarvestId()));
            rec.setProductid(Integer.valueOf(invrec.getProductId()));
            rec.setCurrentqty(BigDecimal.valueOf(Double.parseDouble(invrec.getCurrentQty())));
            mysqlDate = formatter.parse(invrec.getLastupdatedate());
            rec.setLastupdatedate(mysqlDate);
            invdao.edit(rec);
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("This inventory record does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editInventoryRecord.");
            return DB_SEVERE;
        }
    }
    
    public int delInventoryForCropid(InventoryDTO invrec) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        try {
            int rowsDeleted = invdao.deleteInvByCropId(
                    Integer.parseInt(invrec.getCropId()));

            if (rowsDeleted > 0) {
                return SUCCESS;
            } else {
                return DB_NON_EXISTING;
            }

        } catch (Exception exception) {
            System.out.println(exception + " has occurred in "
                    + "delInventoryForCropid.");
            return DB_SEVERE;
        }
    }
    
    public int delInventoryRecord(InventoryDTO invrec) {
        InventoryDAO invdao = new InventoryDAO(utx, emf);
        try {
            Inventory rec = new Inventory();
            rec.setId(Integer.valueOf(invrec.getInventoryId()));
            invdao.destroy(rec.getId());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("This inventory record does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " delInventoryRecord.");
            return DB_SEVERE;
        }
    }
    
    public int getMaxCropProdId() {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        try {
            return cropproddao.getMaxCropProdId();
        } catch (NoResultException e) {
            System.out.println("No records in Cropproduct table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxCropProdId().");
            return 0;
        }
    }
    
    public int getMaxCropProdIdForCropid(String cropid) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        try {
            return cropproddao.getMaxProdidForCropid(Integer.parseInt(cropid));
        } catch (NoResultException e) {
            System.out.println("No records in Cropproduct table for the given cropid");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxCropProdIdForCropid().");
            return 0;
        }
    }

    public int addCropproductRecord(CropProductDTO cropprodrec) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        try {
            Cropproduct rec = new Cropproduct();
            rec.setId(Integer.valueOf(cropprodrec.getId()));
            rec.setCropid(Integer.valueOf(cropprodrec.getCropId()));
            rec.setProductid(Integer.valueOf(cropprodrec.getProductId()));
            rec.setProductname(cropprodrec.getProductName());
            rec.setUnit(cropprodrec.getUnit());
            rec.setTotalstock(BigDecimal.valueOf(Double.parseDouble(cropprodrec.getTotalstock())));

            cropproddao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this cropproduct record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addCropproductRecord.");
            return DB_SEVERE;
        }
    }
    
    public int editCropProdRecord(CropProductDTO cropprodrec) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        
        try {
            Cropproduct rec = new Cropproduct();
            rec.setId(Integer.valueOf(cropprodrec.getId()));
            rec.setCropid(Integer.valueOf(cropprodrec.getCropId()));
            rec.setProductid(Integer.valueOf(cropprodrec.getProductId()));
            rec.setProductname(cropprodrec.getProductName());
            rec.setUnit(cropprodrec.getUnit());
            rec.setTotalstock(BigDecimal.valueOf(Double.parseDouble(cropprodrec.getTotalstock())));

            cropproddao.edit(rec);
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("This cropproduct record does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editCropProdRecord.");
            return DB_SEVERE;
        }
    }
    
    public int delCropProductRecord(CropProductDTO cropprodrec) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        try {
            Cropproduct rec = new Cropproduct();
            rec.setId(Integer.valueOf(cropprodrec.getId()));
            cropproddao.destroy(rec.getId());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("This crop record does not exist for the Id");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " delCropProductRecord.");
            return DB_SEVERE;
        }
    }

    public int delCropProductForCropid(CropProductDTO cropprodrec) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        try {
            int rowsDeleted = cropproddao.deleteByCropId(
                    Integer.parseInt(cropprodrec.getCropId()));

            if (rowsDeleted > 0) {
                return SUCCESS;
            } else {
                return DB_NON_EXISTING;
            }

        } catch (Exception exception) {
            System.out.println(exception + " has occurred in "
                    + "delCropProductForCropid.");
            return DB_SEVERE;
        }
    }
    
    public int delCropProdForCropidProdid(CropProductDTO cropprodrec) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        try {
            int rowsDeleted = cropproddao.delByCropIdProdId(
                    Integer.parseInt(cropprodrec.getCropId()), 
                    Integer.parseInt(cropprodrec.getProductId()));

            if (rowsDeleted > 0) {
                return SUCCESS;
            } else {
                return DB_NON_EXISTING;
            }

        } catch (Exception exception) {
            System.out.println(exception + " has occurred in "
                    + "delCropProdForCropidProdid.");
            return DB_SEVERE;
        }
    }
    
    public int updCropProdByCropidProdid(CropProductDTO cropprodrec) {
        CropprodDAO cropproddao = new CropprodDAO(utx, emf);
        try {
            int rowsUpdated = cropproddao.updCroprodByCropIdProdId(
                    Integer.parseInt(cropprodrec.getCropId()), 
                    Integer.parseInt(cropprodrec.getProductId()),
                    cropprodrec.getProductName(),
                    cropprodrec.getUnit()
                    );

            if (rowsUpdated > 0) {
                return SUCCESS;
            } else {
                return DB_NON_EXISTING;
            }

        } catch (Exception exception) {
            System.out.println(exception + " has occurred in "
                    + "updCropProdByCropidProdid.");
            return DB_SEVERE;
        }
    }
    
    public List<HarvestDTO> getDistinctHarvSales() {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        HarvestDTO record = new HarvestDTO();
        List<HarvestDTO> recordList = new ArrayList<>();
        try {
            List<Integer> harvestlist = salesdao.getDintictHarSales();
            for (int i = 0; i < harvestlist.size(); i++) {
                record = getHarvestRecForId(String.valueOf(harvestlist.get(i)));
                recordList.add(record);
                record = new HarvestDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No zero or non-zero Sales record");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getDistinctHarvSales().");
            return null;
        }
    }
    
    public List<CropDTO> getCropForHarvSales(String harvestid) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        CropDTO record = new CropDTO();
        List<CropDTO> recordList = new ArrayList<>();
        try {
            List<Integer> croplist = salesdao.getCropidForHarSales(Integer.parseInt(harvestid));
            for (int i = 0; i < croplist.size(); i++) {
                record = getCropForId(String.valueOf(croplist.get(i)));
                recordList.add(record);
                record = new CropDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Sales record for the given harvestid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCropForHarvSales().");
            return null;
        }
    }
    
    public List<CropProductDTO> getCropProdHarvCropSales(String harvestid, String cropid) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        CropProductDTO record = new CropProductDTO();
        List<CropProductDTO> recordList = new ArrayList<>();
        try {
            List<Integer> cropprodlist = salesdao.getCropProdForHarCropSales(
                    Integer.parseInt(harvestid)
                   ,Integer.parseInt(cropid));
            for (int i = 0; i < cropprodlist.size(); i++) {
                record = getCropprodForCropProd(String.valueOf(cropid),
                        String.valueOf(cropprodlist.get(i)));
                recordList.add(record);
                record = new CropProductDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No Sales record for the given harvestid and cropid");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getCropProdHarvCropSales().");
            return null;
        }
    }
    
    public SalesDTO getSalesRecordForId(String id) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        SalesDTO record = new SalesDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Sales salesrecord = salesdao.getSalesForId(Integer.parseInt(id));

            record.setSalesId(salesrecord.getId().toString());
            record.setCropId(salesrecord.getCropid().toString());
            record.setCropName(getCropForId(salesrecord.getCropid().toString()).getCropName());
            record.setProdId(salesrecord.getProductid().toString());
            record.setHarvestId(salesrecord.getHarvestid().toString());
            record.setHarvestName(getHarvestRecForId(salesrecord.getHarvestid().toString()).getHarvestName());
            record.setSiteid(getHarvestRecForId(salesrecord.getHarvestid().toString()).getSiteid());
            record.setSiteName(getHarvestRecForId(salesrecord.getHarvestid().toString()).getSiteName());
            record.setProductname(getCropprodForCropProd(salesrecord.getCropid().toString(),
                    salesrecord.getProductid().toString()).getProductName());
            record.setProdunit(getCropprodForCropProd(salesrecord.getCropid().toString(),
                    salesrecord.getProductid().toString()).getUnit());
            record.setCurrentInventoryQty("");
            record.setQuantitySold(String.format("%.2f", salesrecord.getQuantitysold()));
            record.setPriceperUnit(String.format("%.2f", salesrecord.getPriceperunit()));
            record.setBuyerId(salesrecord.toString());
            record.setBuyerName(getBuyerNameForId(salesrecord.getBuyerid().toString()).getBuyerName());
            mysqlDate = salesrecord.getDate();
            if (mysqlDate == null) {
                record.setSalesDate(null);
            } else {
                record.setSalesDate(formatter.format(mysqlDate));
            }
            return record;
        } catch (NoResultException e) {
            System.out.println("No sales record exists for this id");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getSalesRecordForId().");
            return null;
        }
    }
    
    public List<SalesDTO> getAllSalesRecords() {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        SalesDTO record = new SalesDTO();
        List<SalesDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Sales> saleslist = salesdao.getAllSales();
            for (int i = 0; i < saleslist.size(); i++) {
                record.setSalesId(saleslist.get(i).getId().toString());
                record.setCropId(saleslist.get(i).getCropid().toString());
                record.setCropName(getCropForId(saleslist.get(i).getCropid().toString()).getCropName());
                record.setProdId(saleslist.get(i).getProductid().toString());
                record.setHarvestId(saleslist.get(i).getHarvestid().toString());
                record.setHarvestName(getHarvestRecForId(saleslist.get(i).getHarvestid().toString()).getHarvestName());
                record.setSiteid(getHarvestRecForId(saleslist.get(i).getHarvestid().toString()).getSiteid());
                record.setSiteName(getHarvestRecForId(saleslist.get(i).getHarvestid().toString()).getSiteName());
                record.setProductname(getCropprodForCropProd(saleslist.get(i).getCropid().toString(), 
                        saleslist.get(i).getProductid().toString()).getProductName());
                record.setProdunit(getCropprodForCropProd(saleslist.get(i).getCropid().toString(), 
                        saleslist.get(i).getProductid().toString()).getUnit());
                record.setCurrentInventoryQty("");
                record.setQuantitySold(String.format("%.2f", saleslist.get(i).getQuantitysold()));
                record.setPriceperUnit(String.format("%.2f", saleslist.get(i).getPriceperunit()));
                record.setBuyerId(saleslist.get(i).toString());
                record.setBuyerName(getBuyerNameForId(saleslist.get(i).getBuyerid().toString()).getBuyerName());
                mysqlDate = saleslist.get(i).getDate();
                if (mysqlDate == null) {
                    record.setSalesDate(null);
                } else {
                    record.setSalesDate(formatter.format(mysqlDate));
                }
                recordList.add(record);
                record = new SalesDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No sales records are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getAllSalesRecords().");
            return null;
        }
    }
    
    public List<SalesDTO> getNonzeroSalesForCrop(String cropid) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        SalesDTO record = new SalesDTO();
        List<SalesDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Sales> saleslist = salesdao.getNonzeroSalesForCrop(Integer.parseInt(cropid));
            for (int i = 0; i < saleslist.size(); i++) {
                record.setSalesId(saleslist.get(i).getId().toString());
                record.setCropId(saleslist.get(i).getCropid().toString());
                record.setProdId(saleslist.get(i).getProductid().toString());
                record.setHarvestId(saleslist.get(i).getHarvestid().toString());
                record.setProductname(getCropprodForCropProd(cropid, 
                        saleslist.get(i).getProductid().toString()).getProductName());
                record.setProdunit(getCropprodForCropProd(cropid, 
                        saleslist.get(i).getProductid().toString()).getUnit());
                record.setCurrentInventoryQty("");
                record.setQuantitySold(String.format("%.2f", saleslist.get(i).getQuantitysold()));
                record.setPriceperUnit(String.format("%.2f", saleslist.get(i).getPriceperunit()));
                record.setBuyerId(saleslist.get(i).toString());
                record.setBuyerName("");
                mysqlDate = saleslist.get(i).getDate();
                if (mysqlDate == null) {
                    record.setSalesDate(null);
                } else {
                    record.setSalesDate(formatter.format(mysqlDate));
                }
                recordList.add(record);
                record = new SalesDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No sales for this crop are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getNonzeroSalesForCrop().");
            return null;
        }
    }
    
    public List<SalesDTO> getSalesForHarvestDates(String harvestid, Date sdate, Date edate) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        SalesDTO record = new SalesDTO();
        List<SalesDTO> recordList = new ArrayList<>();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            List<Sales> saleslist = salesdao.getSalesForHarvstDtrange(
                    Integer.parseInt(harvestid), sdate, edate);
            for (int i = 0; i < saleslist.size(); i++) {
                record.setSalesId(saleslist.get(i).getId().toString());
                record.setCropId(saleslist.get(i).getCropid().toString());
                record.setProdId(saleslist.get(i).getProductid().toString());
                record.setHarvestId(saleslist.get(i).getHarvestid().toString());
                record.setProductname(getCropprodForCropProd(saleslist.get(i).getCropid().toString(), 
                        saleslist.get(i).getProductid().toString()).getProductName());
                record.setProdunit(getCropprodForCropProd(saleslist.get(i).getCropid().toString(), 
                        saleslist.get(i).getProductid().toString()).getUnit());
                record.setCurrentInventoryQty("");
                record.setQuantitySold(String.format("%.2f", saleslist.get(i).getQuantitysold()));
                record.setPriceperUnit(String.format("%.2f", saleslist.get(i).getPriceperunit()));
                record.setBuyerId(saleslist.get(i).toString());
                record.setBuyerName("");
                mysqlDate = saleslist.get(i).getDate();
                if (mysqlDate == null) {
                    record.setSalesDate(null);
                } else {
                    record.setSalesDate(formatter.format(mysqlDate));
                }
                String labourCategory = "SALE";
                record.setTotalSales(getExpenseRefCat(saleslist.get(i).getId().toString(),
                        labourCategory).getExpenditure());
                record.setExpenseComments(getExpenseRefCat(saleslist.get(i).getId().toString(),
                        labourCategory).getCommString());
                recordList.add(record);
                record = new SalesDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No sales for this harvest are there.");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getAllSalesForHarvest().");
            return null;
        }
    }
    
    public int getMaxSalesId() {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        try {
            return salesdao.getMaxSalesId();
        } catch (NoResultException e) {
            System.out.println("No records in Sales table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxSalesId().");
            return 0;
        }
    }
    
    public int addSalesRecord(SalesDTO salesrec) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Sales rec = new Sales();
            rec.setId(Integer.valueOf(salesrec.getSalesId()));
            rec.setCropid(Integer.valueOf(salesrec.getCropId()));
            rec.setHarvestid(Integer.valueOf(salesrec.getHarvestId()));
            rec.setProductid(Integer.valueOf(salesrec.getProdId()));
            rec.setQuantitysold(BigDecimal.valueOf(Double.parseDouble(salesrec.getQuantitySold())));
            rec.setPriceperunit(BigDecimal.valueOf(Double.parseDouble(salesrec.getPriceperUnit())));
            mysqlDate = formatter.parse(salesrec.getSalesDate());
            rec.setDate(mysqlDate);
            rec.setBuyerid(Integer.valueOf(salesrec.getBuyerId()));
            salesdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this Sales record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addSalesRecord.");
            return DB_SEVERE;
        }
    }
    
    public int editSalesRecord(SalesDTO salesrec) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Sales rec = new Sales();
            rec.setId(Integer.valueOf(salesrec.getSalesId()));
            rec.setCropid(Integer.valueOf(salesrec.getCropId()));
            rec.setHarvestid(Integer.valueOf(salesrec.getHarvestId()));
            rec.setProductid(Integer.valueOf(salesrec.getProdId()));
            rec.setQuantitysold(BigDecimal.valueOf(Double.parseDouble(salesrec.getQuantitySold())));
            rec.setPriceperunit(BigDecimal.valueOf(Double.parseDouble(salesrec.getPriceperUnit())));
            mysqlDate = formatter.parse(salesrec.getSalesDate());
            rec.setDate(mysqlDate);
            rec.setBuyerid(Integer.valueOf(salesrec.getBuyerId()));
            salesdao.edit(rec);
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("This sales record does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editSalesRecord.");
            return DB_SEVERE;
        }
    }
    
    public int delSalesRecord(SalesDTO salesrec) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        try {
            Sales rec = new Sales();
            rec.setId(Integer.valueOf(salesrec.getSalesId()));
            salesdao.destroy(rec.getId());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("This sales record does not exist for the Id");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " delSalesRecord.");
            return DB_SEVERE;
        }
    }
    
    public HarvestDTO getLastSalesHarvForCropid(String cropid) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        HarvestDTO record = new HarvestDTO();
        try {
            Sales salesrec = salesdao.getLastSalesHarForCrop(Integer.parseInt(cropid));            
            record = getHarvestRecForId(String.valueOf(salesrec.getHarvestid()));                
            return record;
        } catch (NoResultException e) {
            System.out.println("No Sales record this crop");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getLastSalesHarvForCropid().");
            return null;
        }
    }
    
    public SalesDTO getLatestSalesForCrop(String cropid, String prodid, String harvestid) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        SalesDTO record = new SalesDTO();
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Sales salesrec = salesdao.getLastSalesForCrop(Integer.parseInt(cropid),
                    Integer.parseInt(prodid), Integer.parseInt(harvestid));
            record.setSalesId(salesrec.getId().toString());
            record.setCropId(cropid);
            record.setProdId(prodid);
            record.setHarvestId(harvestid);
            record.setProductname(getCropprodForCropProd(cropid, prodid).getProductName());
            record.setProdunit(getCropprodForCropProd(cropid, prodid).getUnit());
            record.setCurrentInventoryQty("");
            record.setQuantitySold(String.format("%.2f", salesrec.getQuantitysold()));
            record.setPriceperUnit(String.format("%.2f", salesrec.getPriceperunit()));
            record.setBuyerId(salesrec.getBuyerid().toString());
            record.setBuyerName("");
            
            mysqlDate = salesrec.getDate();
            if (mysqlDate == null) {
                record.setSalesDate(null);
            } else {
                record.setSalesDate(formatter.format(mysqlDate));
            }
            return record;
        } catch (NoResultException e) {
            System.out.println("Sales for this crop+product+harvest");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getLatestSalesForCrop().");
            return null;
        }
    }
    
    public SalesDTO getSalesSumCropProdHar(String cropid, String prodid, 
             String harvestid, Date startDate, Date endDate) {
        SalesDAO salesdao = new SalesDAO(utx, emf);
        SalesDTO record = new SalesDTO();        
        try {
            Object[] totals = salesdao.getSalesSumCropProdHar(Integer.parseInt(cropid)
                    , Integer.parseInt(prodid), Integer.parseInt(harvestid), startDate, endDate);
            BigDecimal totalQty = BigDecimal.ZERO;
            if (totals[0] != null) {
                // Depending on your DB column type, this might be a Long or Double. 
                // Assuming BigDecimal based on your previous code!
                totalQty = (BigDecimal) totals[0];
            }
            BigDecimal totalSalesRs = BigDecimal.ZERO;
            if (totals[1] != null) {
                totalSalesRs = (BigDecimal) totals[1];
            }
            record.setQuantitySold(String.format("%.2f", totalQty));
            record.setPriceperUnit(String.format("%.2f", totalSalesRs));          
            return record;
        } catch (NoResultException e) {
            System.out.println("No totals exist in Sales table for this crop, prod, harvest and dates");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getSalesSumCropProdHar().");
            return null;
        }
    }
     
     public List<SalesDTO> getDistinctBuyerForSales() { // for MaintainBuyer.java
        SalesDAO salesdao = new SalesDAO(utx, emf);
        List<SalesDTO> recordList = new ArrayList<>();
        SalesDTO record = new SalesDTO();

        try {
            List<Integer> buyerlist = salesdao.getDistictBuyerForSales();
            for (int i = 0; i < buyerlist.size(); i++) {
                record.setSalesId(null);
                record.setCropId(null);
                record.setProdId(null);
                record.setHarvestId(null);
                record.setProductname(null);
                record.setProdunit(null);
                record.setCurrentInventoryQty(null);
                record.setQuantitySold(null);
                record.setPriceperUnit(null);
                record.setBuyerId(String.valueOf(buyerlist.get(i)));
                record.setBuyerName(null);
                record.setSalesDate(null);
                recordList.add(record);
                record = new SalesDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No sales records with distict buyerids are found");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getDistinctBuyerForSales().");
            return null;
        }
    }
     
    public int getMaxStageId() {
        ProdStageDAO sagedao = new ProdStageDAO(utx, emf);
        try {
            return sagedao.getMaxStageId();
        } catch (NoResultException e) {
            System.out.println("No records in Productstage table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxStageId().");
            return 0;
        }
    }
    
    public int addProdStageRecord(ProductStageDTO stagerec) {
        ProdStageDAO sagedao = new ProdStageDAO(utx, emf);
        
        try {
            Productstage rec = new Productstage();
            rec.setId(Integer.valueOf(stagerec.getId()));
            rec.setCropid(Integer.valueOf(stagerec.getCropId()));
            rec.setProductid(Integer.valueOf(stagerec.getProductId()));
            rec.setStageid(Integer.valueOf(stagerec.getProdStageId()));
            rec.setStagename(stagerec.getProdStageName());
            sagedao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this product staage record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addProdStageRecord.");
            return DB_SEVERE;
        }
    }
    
    public int editProdStageRecord(ProductStageDTO stagerec) {
        ProdStageDAO sagedao = new ProdStageDAO(utx, emf);        
        try {
            Productstage rec = new Productstage();
            rec.setId(Integer.valueOf(stagerec.getId()));
            rec.setCropid(Integer.valueOf(stagerec.getCropId()));
            rec.setProductid(Integer.valueOf(stagerec.getProductId()));
            rec.setStageid(Integer.valueOf(stagerec.getProdStageId()));
            rec.setStagename(stagerec.getProdStageName());
            sagedao.edit(rec);
            return SUCCESS;
        } catch (NoResultException e) {
            System.out.println("The Productstage Record to be edited, does not exist ");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in editProdStageRecord.");
            return DB_SEVERE;
        }
    }
    
    public int deleteProdStageRecord(ProductStageDTO stagerec) {
        ProdStageDAO sagedao = new ProdStageDAO(utx, emf); 
        try {
            Productstage rec = new Productstage();
            rec.setId(Integer.valueOf(stagerec.getId()));
            sagedao.destroy(rec.getId());
            return SUCCESS;
        } catch (NonexistentEntityException e) {
            System.out.println("Record for this Prodstage does not exist");
            return DB_NON_EXISTING;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in deleteProdStageRecord.");
            return DB_SEVERE;
        }
    }
     
    public List<ProductStageDTO> getStagesForCropProd(String cropid, String prodid) {
        ProdStageDAO sagedao = new ProdStageDAO(utx, emf);
        ProductStageDTO record = new ProductStageDTO();
        List<ProductStageDTO> recordList = new ArrayList<>();
        
        try {
            List<Productstage> stagelist = sagedao.getStagesForCropProd(Integer.parseInt(cropid)
            , Integer.parseInt(prodid));
            for (int i = 0; i < stagelist.size(); i++) {
                record.setId(stagelist.get(i).getId().toString());
                record.setCropId(stagelist.get(i).getCropid().toString());
                record.setCropName(getCropForId(stagelist.get(i).getCropid().toString())
                        .getCropName());
                record.setProductId(stagelist.get(i).getProductid().toString());
                record.setProductName(getCropprodForCropProd(cropid, prodid).getProductName());
                record.setProdStageId(stagelist.get(i).getStageid().toString());
                record.setProdStageName(stagelist.get(i).getStagename());
                
                recordList.add(record);
                record = new ProductStageDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No stages for this crop and product are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getStagesForCropProd().");
            return null;
        }
    }
    
    public ProductStageDTO getStageForCropProdStgid(String cropid, String prodid, String stageid) {
        ProdStageDAO sagedao = new ProdStageDAO(utx, emf);
        ProductStageDTO record = new ProductStageDTO();
        try {
            Productstage stagerec = sagedao.getStageForCropProdStg(Integer.parseInt(cropid),
                     Integer.parseInt(prodid), Integer.parseInt(stageid));
            record.setId(stagerec.getId().toString());
            record.setCropId(stagerec.getCropid().toString());
            record.setCropName(getCropForId(stagerec.getCropid().toString())
                    .getCropName());
            record.setProductId(stagerec.getProductid().toString());
            record.setProductName(getCropprodForCropProd(cropid, prodid).getProductName());
            record.setProdStageId(stagerec.getStageid().toString());
            record.setProdStageName(stagerec.getStagename());
            return record;
        } catch (NoResultException e) {
            System.out.println("No stages for this crop and product are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getFirstStageForCropProd().");
            return null;
        }
    }
    
//    public List<GrowthStageDTO> getGrowthStagesForCropProd(String cropid, String prodid, 
//            String stageid) {
//        GrowthstageDAO stagedao = new GrowthstageDAO(utx, emf);
//        GrowthStageDTO record = new GrowthStageDTO();
//        List<GrowthStageDTO> recordList = new ArrayList<>();
//        Date mysqlDate;
//        String pattern = "yyyy-MM-dd";
//        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
//        try {
//            List<Growthstage> stagelist = stagedao.getGrowthStagesForCropProd(Integer.parseInt(cropid)
//            , Integer.parseInt(prodid), Integer.parseInt(stageid));
//            for (int i = 0; i < stagelist.size(); i++) {
//                record.setId(stagelist.get(i).getId().toString());
//                record.setHarvestId(stagelist.get(i).getHarvestid().toString());
//                record.setCropId(stagelist.get(i).getCropid().toString());
//                record.setCropName(getCropForId(stagelist.get(i).getCropid().toString())
//                        .getCropName());
//                record.setProductId(stagelist.get(i).getProductid().toString());
//                record.setProductName(getCropprodForCropProd(cropid, prodid).getProductName());
//                record.setCurrentStageId(stagelist.get(i).getCurrentstageid().toString());
//                record.setCurrentStageName(getStageForCropProdStgid(cropid, prodid,
//                        stagelist.get(i).getCurrentstageid().toString()).getProdStageName());
//                record.setLifeCycleId(stagelist.get(i).getLifecycleid().toString());
//                record.setProductCount(stagelist.get(i).getCount().toString());
//                mysqlDate = stagelist.get(i).getDate();
//                if (mysqlDate == null) {
//                    record.setUpdateDate(null);
//                } else {
//                    record.setUpdateDate(formatter.format(mysqlDate));
//                }
//                recordList.add(record);
//                record = new GrowthStageDTO();
//            }
//            return recordList;
//        } catch (NoResultException e) {
//            System.out.println("No stages for this crop, product and stage are added");
//            return null;
//        } catch (Exception exception) {
//            System.out.println(exception + " has occurred in getGrowthStagesForCropProd().");
//            return null;
//        }
//    }
//    
    
    
    public int getMaxBatchDtlsId() {
        BatchdetailsDAO batchdao = new BatchdetailsDAO(utx, emf);
        try {
            return batchdao.getMaxBatchDtlsId();
        } catch (NoResultException e) {
            System.out.println("No records in batchdetails table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxBatchDtlsId().");
            //            return DB_SEVERE;
            return 0;
        }
    }
    
    public int getMaxBatchId() {
        BatchdetailsDAO batchdao = new BatchdetailsDAO(utx, emf);
        try {
            return batchdao.getMaxBatchId();
        } catch (NoResultException e) {
            System.out.println("No records in batchdetails table for getting maximum batchid");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxBatchId().");
            //            return DB_SEVERE;
            return 0;
        }
    }
    
//    public List<GrowthStageDTO> getGrowthStageLCIdList() {
//        GrowthstageDAO stagedao = new GrowthstageDAO(utx, emf);
//        List<GrowthStageDTO> recordList = new ArrayList<>();
//        GrowthStageDTO record = new GrowthStageDTO();
//        try {
//            List<Integer> LCIdList = stagedao.getGrowthStagesForLCId();
//            for (int i = 0; i < LCIdList.size(); i++) {
//                record.setLifeCycleId(String.valueOf(LCIdList.get(i)));
//                recordList.add(record);
//                record = new GrowthStageDTO();
//            }
//            return recordList;
//        } catch (NoResultException e) {
//            System.out.println("No records in growthstage table");
//            return null;
//        } catch (Exception exception) {
//            System.out.println(exception + " has occurred in getGrowthStageLCIdList().");
//            return null;
//        }
//    }
//    
//    public GrowthStageDTO getLatestGrthStgRecForLC(String lcid){
//        GrowthstageDAO stagedao = new GrowthstageDAO(utx, emf);
//        GrowthStageDTO record = new GrowthStageDTO();
//        Date mysqlDate;
//        String pattern = "yyyy-MM-dd";
//        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
//        try {
//            Growthstage stagerec = stagedao.getLatestLcRec(Integer.parseInt(lcid));
//            record.setId(stagerec.getId().toString());
//            record.setHarvestId(stagerec.getHarvestid().toString());
//            record.setHarvestName(getHarvestRecForId(stagerec.getHarvestid().toString()).getHarvestName());
//            record.setSiteName(getHarvestRecForId(stagerec.getHarvestid().toString()).getSiteName());
//            record.setCropId(stagerec.getCropid().toString());
//            record.setCropName(getCropForId(stagerec.toString()).getCropName());
//            record.setProductId(stagerec.getProductid().toString());
//            record.setProductName(getCropprodForCropProd(stagerec.getCropid().toString()
//                    , stagerec.getProductid().toString()).getProductName());
//            record.setCurrentStageId(stagerec.getCurrentstageid().toString());
//            record.setCurrentStageName(getStageForCropProdStgid(stagerec.getCropid().toString()
//                    , stagerec.getProductid().toString()
//                    , stagerec.getCurrentstageid().toString()).getProdStageName());
//            record.setLifeCycleId(stagerec.getLifecycleid().toString());
//            record.setProductCount(stagerec.getCount().toString());
//            mysqlDate = stagerec.getDate();
//            if (mysqlDate == null) {
//                record.setUpdateDate(null);
//            } else {
//                record.setUpdateDate(formatter.format(mysqlDate));
//            }
//            return record;
//        }
//        catch (NoResultException e) {
//            System.out.println("No records in growthstage table with the given LifecycleId");
//            return null;
//        } catch (Exception exception) {
//            System.out.println(exception + " has occurred in getLatestGrthStgRecForLC().");
//            return null;
//        }
//
//    }
    
    public int addBatchDetailsRecord(BatchDetailsDTO batchdetailsrec) {
        BatchdetailsDAO batchdao = new BatchdetailsDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Batchdetails rec = new Batchdetails();
            rec.setId(Integer.valueOf(batchdetailsrec.getId()));
            rec.setCropid(Integer.valueOf(batchdetailsrec.getCropId()));
            rec.setHarvestid(Integer.valueOf(batchdetailsrec.getHarvestId()));
            rec.setProductid(Integer.valueOf(batchdetailsrec.getProductId()));
            rec.setBatchid(Integer.valueOf(batchdetailsrec.getBatchId()));
            rec.setAmount(BigDecimal.valueOf(Double.parseDouble(batchdetailsrec.getProductAmount())));
            
            mysqlDate = formatter.parse(batchdetailsrec.getStartDate());
            rec.setStartdate(mysqlDate);
            
            batchdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this Batchdetails record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addBatchDetailsRecord.");
            return DB_SEVERE;
        }
    }
    
    public int getMaxBatchProgId() {
        BatchprogDAO batchprogdao = new BatchprogDAO(utx, emf);
        try {
            return batchprogdao.getMaxBatchProgId();
        } catch (NoResultException e) {
            System.out.println("No records in batchprogress table for getting maximum id");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxBatchProgId().");
            //            return DB_SEVERE;
            return 0;
        }
    }
    
    public int addBatchProgressRecord(BatchProgressDTO batchprogressrec) {
        BatchprogDAO batchprogdao = new BatchprogDAO(utx, emf);
        Date mysqlDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        try {
            Batchprogress rec = new Batchprogress();
            rec.setId(Integer.valueOf(batchprogressrec.getId()));
            rec.setBatchid(Integer.valueOf(batchprogressrec.getBatchId()));
            rec.setStageid(Integer.valueOf(batchprogressrec.getStageId()));
            rec.setAmount(BigDecimal.valueOf(Double.parseDouble(batchprogressrec.getProductAmount())));
            rec.setUnit(batchprogressrec.getProductUnit());
            
            mysqlDate = formatter.parse(batchprogressrec.getUpdateDate());
            rec.setDate(mysqlDate);            
            batchprogdao.create(rec);
            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this Batchprogress record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addBatchProgressRecord.");
            return DB_SEVERE;
        }
    }
    
    public int addSensorDataRecord(SensorDTO sensorRec) {
        SensorDataDAO sensordao = new SensorDataDAO(utx, emf);
        try {
            Sensordata rec = new Sensordata();
            int idsensordata = getMaxSensDataId() + 1;
            rec.setId(idsensordata);
            rec.setSensorid(Integer.toString(sensorRec.getBoardId()));
            rec.setData(BigDecimal.valueOf(sensorRec.getData()));
            LocalDateTime nowHrMin = LocalDateTime.now().withSecond(0).withNano(0);
            Date dateForDatabase = Date.from(nowHrMin.atZone(ZoneId.systemDefault()).toInstant());
            rec.setUpdatetime(dateForDatabase);
            sensordao.create(rec);

            return SUCCESS;
        } catch (PreexistingEntityException e) {
            System.out.println("Record is already there for this Sensordata record");
            return DB_DUPLICATE;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in addSensorDataRecord().");
            return DB_SEVERE;
        }
    }

    public int getMaxSensDataId() {
        SensorDataDAO sensordao = new SensorDataDAO(utx, emf);
        try {
            return sensordao.getMaxSenId();
        } catch (NoResultException e) {
            System.out.println("No records in Sensordata table");
            return 0;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getMaxSensDataId().");
            return 0;
        }
    }
    
    

    public List<SensorDataDTO> getSensorDataList() {
        SensorDataDAO sensordao = new SensorDataDAO(utx, emf);
        SensorDataDTO record = new SensorDataDTO();
        List<SensorDataDTO> recordList = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MMM-dd HH:mm");
        String formattedDate;
        try {
            List<Sensordata> sensordata = sensordao.getAllSensorData();
            for (int i = 0; i < sensordata.size(); i++) {
                record.setId(Integer.toString(sensordata.get(i).getId()));
                record.setIdsensor(getSendtlsForId(sensordata.get(i).getSensorid()).getParameter());
                record.setData(String.format("%.2f", sensordata.get(i).getData().floatValue()));
                Date dbDate = sensordata.get(i).getUpdatetime();
                formattedDate = sdf.format(dbDate);
                record.setUpdatetime(formattedDate);
                recordList.add(record);
                record = new SensorDataDTO();
            }
            return recordList;
        } catch (NoResultException e) {
            System.out.println("No sensor data are added");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getSensorDataList().");
            return null;
        }
    }

    public SensordtlsDTO getSendtlsForId(String id) {
        SensorDtlsDAO sensordao = new SensorDtlsDAO(utx, emf);
        SensordtlsDTO record = new SensordtlsDTO();

        try {
            Sensordetail sensorec = sensordao.getParamName(Integer.parseInt(id));
            record.setId(id);
            record.setIdsensor(sensorec.getSensorid());
            record.setParameter(sensorec.getParameter());
            return record;
        } catch (NoResultException e) {
            System.out.println("No sensor found for this id");
            return null;
        } catch (Exception exception) {
            System.out.println(exception + " has occurred in getSendtlsForId.");
            return null;
        }
    }
}
