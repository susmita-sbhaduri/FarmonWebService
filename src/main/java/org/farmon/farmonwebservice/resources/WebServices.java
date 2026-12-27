/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.farmon.farmonwebservice.resources;

import jakarta.ws.rs.POST;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.naming.NamingException;
import org.farmon.farmondto.AllExpenseReportDTO;
import org.farmon.farmondto.BatchDetailsDTO;
import org.farmon.farmondto.BatchProgressDTO;
import org.farmon.farmondto.BuyerDTO;
import org.farmon.farmondto.CropDTO;
import org.farmon.farmondto.CropProductDTO;
import org.farmon.farmondto.EmpExpDTO;
import org.farmon.farmondto.EmpLeaveDTO;
import org.farmon.farmondto.EmployeeDTO;
import org.farmon.farmondto.ExpenseDTO;
import org.farmon.farmondto.FarmonDTO;
import org.farmon.farmondto.FarmonResponse;
import org.farmon.farmondto.FarmresourceDTO;
import org.farmon.farmondto.GrowthStageDTO;
import org.farmon.farmondto.HarvestDTO;
import org.farmon.farmondto.InvDetails;
import org.farmon.farmondto.InventoryDTO;
import org.farmon.farmondto.LabourCropDTO;
import org.farmon.farmondto.ProductStageDTO;
import org.farmon.farmondto.ResAcqReportDTO;
import org.farmon.farmondto.ResAcquireDTO;
import org.farmon.farmondto.ResourceCropDTO;
import org.farmon.farmondto.SalesDTO;
import org.farmon.farmondto.SensorDTO;
import org.farmon.farmondto.SensorDataDTO;
import org.farmon.farmondto.ShopDTO;
import org.farmon.farmondto.ShopResDTO;
import org.farmon.farmondto.TaskPlanDTO;
import org.farmon.farmondto.UserDTO;
import org.farmon.services.MasterDataServices;

@Path("allServices")
public class WebServices {

    @Path("loginAuth")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String loginAuthentication(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        UserDTO userDto = masterDataService.getUserAuthDetails(farmondto.getUserDto().getUsername(),
                farmondto.getUserDto().getPassword());
        farmondto.setUserDto(userDto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("actiHarvestList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getActiveHarvestList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        List<HarvestDTO> harvests = masterDataService.getActiveHarvestList();

        farmondto.setHarvestlist(harvests);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("harvestRecord")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getHarvestRecWithId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        HarvestDTO harvest = masterDataService.getHarvestRecForId(farmondto.getHarvestrecord().
                getHarvestid());

        farmondto.setHarvestrecord(harvest);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editHarvestRec")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editHarvestRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editHarvestRecord(farmondto.getHarvestrecord());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("resCropList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getResCropsPerHarvest(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ResourceCropDTO> rescroplist = masterDataService.getResCropForHarvest(farmondto.getHarvestrecord().getHarvestid());
        farmondto.setRescroplist(rescroplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("resCropPerRes")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getResCropPerRes(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ResourceCropDTO> rescroplist = masterDataService.getResCropForResource(farmondto.
                getResourceCropDTO().getResourceId());
        farmondto.setRescroplist(rescroplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("resCropPerResDt")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getResCropPerResDt(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        Date startDate;
        Date endDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        startDate = formatter.parse(farmondto.getReportstartdt());
        endDate = formatter.parse(farmondto.getReportenddt());
        List<ResourceCropDTO> rescroplist = masterDataService
                .getRescropDetailsForRes(farmondto.getResourceCropDTO().getResourceId(),
                        startDate, endDate);
        farmondto.setRescroplist(rescroplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("resCropSumHarDt")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getRescropSumPerHarDt(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        Date startDate;
        Date endDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        startDate = formatter.parse(farmondto.getReportstartdt());
        endDate = formatter.parse(farmondto.getReportenddt());
        List<ResourceCropDTO> rescroplist = masterDataService
                .getSummaryPerResForHrvst(startDate, endDate,
                        farmondto.getResourceCropDTO().getHarvestId());
        farmondto.setRescroplist(rescroplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("resCropPerHarDt")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getRescropPerPerHarDt(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        Date startDate;
        Date endDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        startDate = formatter.parse(farmondto.getReportstartdt());
        endDate = formatter.parse(farmondto.getReportenddt());
        List<ResourceCropDTO> rescroplist = masterDataService
                .getRescropDetails(farmondto.getResourceCropDTO().getHarvestId(),
                        startDate, endDate);
        farmondto.setRescroplist(rescroplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("labCropSumHarDt")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getLabcropSumPerHarDt(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        Date startDate;
        Date endDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        startDate = formatter.parse(farmondto.getReportstartdt());
        endDate = formatter.parse(farmondto.getReportenddt());
        LabourCropDTO labcropsummary = masterDataService
                .getTotalLabcropReport(farmondto.getLabcroprecord().getHarvestId(),
                        startDate, endDate);
        farmondto.setLabcroprecord(labcropsummary);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("labCropDtlsHarDt")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getLabcropDtlsHarDt(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        Date startDate;
        Date endDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        startDate = formatter.parse(farmondto.getReportstartdt());
        endDate = formatter.parse(farmondto.getReportenddt());
        List<LabourCropDTO> labcropdetails = masterDataService
                .getLabcropDetails(farmondto.getLabcroprecord().getHarvestId(),
                        startDate, endDate);
        farmondto.setLabcroplist(labcropdetails);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("empExpensePerDt")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getEmpExpensePerDt(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        Date startDate;
        Date endDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        startDate = formatter.parse(farmondto.getReportstartdt());
        endDate = formatter.parse(farmondto.getReportenddt());
        List<ExpenseDTO> expenselist = masterDataService
                .getAllEmpExpenseInRange(startDate, endDate);
        farmondto.setExpenselist(expenselist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("empNameForId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getEmpNameForId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        EmployeeDTO emprec = masterDataService
                .getEmpNameForId(farmondto.getEmprec().getId());
        farmondto.setEmprec(emprec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("activeEmpExp")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getActiveEmpExpense(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        EmpExpDTO activerexmpexp = masterDataService.getEmpActiveExpRec(farmondto
                .getEmpexprec().getEmpid(), farmondto.getEmpexprec().getExpcategory());
        farmondto.setEmpexprec(activerexmpexp);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editEmpExp")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editEmpExpense(String termDTOJSON) throws NamingException{
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editEmpExpRecord(farmondto.getEmpexprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxEmpExpId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxEmpExpId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxid = String.valueOf(masterDataService.getMaxEmpExpenseId());
        EmpExpDTO empexprec = new EmpExpDTO();
        empexprec.setId(maxid);
        farmondto.setEmpexprec(empexprec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addEmpExp")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addEmpExpeRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addEmpExpRecord(farmondto.getEmpexprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("empLeaves")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getEmpLeaveCount(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        int leavecount = masterDataService.getCountLeaveEmp(farmondto.getEmpleaverec()
                .getEmpid());
        EmpLeaveDTO leaverec = new EmpLeaveDTO();
        leaverec.setId(String.valueOf(leavecount));
        farmondto.setEmpleaverec(leaverec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxEmpLeave")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxEmpLeave(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxid = String.valueOf(masterDataService.getMaxEmpLeaveId());
        EmpLeaveDTO empleaverec = new EmpLeaveDTO();
        empleaverec.setId(maxid);
        farmondto.setEmpleaverec(empleaverec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addEmpLeave")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addEmpLeave(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addEmpleaveRecord(farmondto.getEmpleaverec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("empLeaveList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getEmpLeaveList(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        List<EmpLeaveDTO> empleaves = masterDataService.getEmpleaveRecords();
        farmondto.setEmpleavelist(empleaves);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("empActiveLoans")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getActiveEmpLoans(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        List<EmpExpDTO> activeloans = masterDataService.getEmpActiveLoans();
        farmondto.setEmpexplist(activeloans);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("empPaidLoans")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getPaidEmpLoans(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        List<EmpExpDTO> activeloans = masterDataService.getEmpPaidLoans();
        farmondto.setEmpexplist(activeloans);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("empPaybkPerLoan")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getEmpPaybkPerLoan(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        List<EmpExpDTO> paybacklist = masterDataService
                .getPaybackList(farmondto.getEmpexprec().getEmpid(),
                        farmondto.getEmpexprec().getId());
        farmondto.setEmpexplist(paybacklist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxEmpId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxEmpId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxid = String.valueOf(masterDataService.getMaxEmployeeId());
        EmployeeDTO emprec = new EmployeeDTO();
        emprec.setId(maxid);
        farmondto.setEmprec(emprec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("getActiveEmp")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getActiveEmpRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<EmployeeDTO>activeemplist = masterDataService.getActiveEmployeeList();
        
        farmondto.setEmplist(activeemplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
//    @Path("empNameforId")
//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public String getEmpNameforId(String termDTOJSON) throws NamingException {
//        ObjectMapper objectMapper = new ObjectMapper();
//        FarmonDTO farmondto;
//        try {
//            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
//            farmondto = (FarmonDTO) DTO;
//        } catch (IOException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            farmondto = new FarmonDTO();
//            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
////            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
//        }
//        MasterDataServices masterDataService = new MasterDataServices();
//        EmployeeDTO emprec = masterDataService.getEmpNameForId(farmondto.getEmprec().getId()); 
//        
//        farmondto.setEmprec(emprec);
//        try {
//            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
//            return responseTermDTOJSON;
//        } catch (JsonProcessingException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            return null;
//        }
//    }
    
    @Path("addEmployee")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addEmployeeRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addEmployeeRecord(farmondto.getEmprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("editEmployee")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editEmployee(String termDTOJSON) throws NamingException{
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editEmployeeRecord(farmondto.getEmprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxResCropId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxResCropId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxid = String.valueOf(masterDataService.getMaxIdForResCrop());
        ResourceCropDTO rescroprec = new ResourceCropDTO();
        rescroprec.setApplicationId(maxid);
        farmondto.setResourceCropDTO(rescroprec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("resCropExpMonthly")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getResCropExpPerMonth(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
//        LocalDate today = LocalDate.now();
//
//        // Get the first day of previous month
//        LocalDate firstDayOfPrevMonth = today.minusMonths(1).with(TemporalAdjusters.firstDayOfMonth());
//
//        // Get the last day of previous month
//        LocalDate lastDayOfPrevMonth = today.minusMonths(1).with(TemporalAdjusters.lastDayOfMonth());
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

//        String firstDayFormatted = firstDayOfPrevMonth.format(formatter);
//        String lastDayFormatted = lastDayOfPrevMonth.format(formatter);
        String firstDayFormatted = farmondto.getReportstartdt();
        String lastDayFormatted = farmondto.getReportenddt();
        MasterDataServices masterDataService = new MasterDataServices();
        List<AllExpenseReportDTO> expenselist = masterDataService.getRescropExpRpt(firstDayFormatted,
                lastDayFormatted);
        farmondto.setAllexplist(expenselist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("resAcqReport")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getResAcqReport(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }

        MasterDataServices masterDataService = new MasterDataServices();
        List<ResAcqReportDTO> resacqreport = masterDataService.getAcqResources();
        farmondto.setResacqreport(resacqreport);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("labCropList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getLabCropsPerHarvest(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<LabourCropDTO> labcroplist = masterDataService.getLabCropForHarvest(farmondto.getHarvestrecord().getHarvestid());
        farmondto.setLabcroplist(labcroplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("farmresourceList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getFarmresList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<FarmresourceDTO> farmreslist = masterDataService.getResourceList();
        farmondto.setFarmresourcelist(farmreslist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("nonzeroresList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getNon0ResList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<FarmresourceDTO> farmreslist = masterDataService.getNonzeroResList();
        farmondto.setFarmresourcelist(farmreslist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("maxFarmresourceId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxResId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxfarmresid = String.valueOf(masterDataService.getMaxFarmresId());
        FarmresourceDTO farmresdto = new FarmresourceDTO();
        farmresdto.setResourceId(maxfarmresid);
        farmondto.setFarmresourcerec(farmresdto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("shopList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getShopList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ShopDTO> shoplist = masterDataService.getShopList();
        farmondto.setShoplist(shoplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("buyerList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getBuyerList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<BuyerDTO> buyerlist = masterDataService.getBuyerList();
        farmondto.setBuyerlist(buyerlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("maxBuyerId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxBuyerId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");         
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxid = String.valueOf(masterDataService.getMaxBuyerId());
        BuyerDTO buyerrec = new BuyerDTO();
        buyerrec.setBuyerId(maxid);
        farmondto.setBuyerrec(buyerrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addBuyer")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addBuyerRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addBuyerRecord(farmondto.getBuyerrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editBuyer")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editBuyer(String termDTOJSON) throws NamingException{
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        
        MasterDataServices masterDataService = new MasterDataServices();
        int editbuyer = masterDataService.editBuyerRecord(farmondto.getBuyerrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editbuyer);
        farmondto.setResponses(farmonres);
        
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delBuyer")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delBuyerRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delres = masterDataService.delBuyer(farmondto.getBuyerrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("buyerForId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getBuyerForId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();

        BuyerDTO buyerrec = masterDataService
                .getBuyerNameForId(farmondto.getBuyerrec().getBuyerId());
        farmondto.setBuyerrec(buyerrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("residForName")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getResidForName(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        FarmresourceDTO farmresrec = masterDataService.getResourceIdForName(farmondto.getFarmresourcerec().
                getResourceName());
        farmondto.setFarmresourcerec(farmresrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("resnameForId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getResNameForId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        FarmresourceDTO farmresrec = masterDataService.
                getResourceNameForId(Integer.parseInt(farmondto.getFarmresourcerec().getResourceId()));
        farmondto.setFarmresourcerec(farmresrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("shopresList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getShopresList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ShopResDTO> shopreslist = masterDataService.getResShopForPk(farmondto.getShopresrec().getResourceId(),
                farmondto.getShopresrec().getShopId());
        farmondto.setShopreslist(shopreslist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("addFarmresource")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addFarmresourceRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addResource(farmondto.getFarmresourcerec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("editFarmresource")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editFarmresourceRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editResource(farmondto.getFarmresourcerec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("maxShopresId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxShopresId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int maxid = masterDataService.getMaxIdForShopRes();
        ShopResDTO shopresdto = new ShopResDTO();
        shopresdto.setId(String.valueOf(maxid));
        farmondto.setShopresrec(shopresdto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("maxResAcqId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxResAcqId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int maxid = masterDataService.getMaxIdForResAquire();
        ResAcquireDTO resacqdto = new ResAcquireDTO();
        resacqdto.setAcquireId(String.valueOf(maxid));
        farmondto.setResacqrec(resacqdto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("maxExpId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxExpId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int maxid = masterDataService.getMaxIdForExpense();
        ExpenseDTO expenserec = new ExpenseDTO();
        expenserec.setExpenseId(String.valueOf(maxid));
        farmondto.setExpenserec(expenserec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("maxLabcropId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxLabcropId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int maxid = masterDataService.getMaxIdForLabCrop();
        LabourCropDTO labcroprec = new LabourCropDTO();
        labcroprec.setApplicationId(String.valueOf(maxid));
        farmondto.setLabcroprecord(labcroprec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("addLabcrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addLabcropRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addLabourCropRecord(farmondto.getLabcroprecord());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("delLabcrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delLabcropRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delres = masterDataService.delLabourCropRecord(farmondto.getLabcroprecord());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("addShopRes")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addShopResRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addShopResource(farmondto.getShopresrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("editShopRes")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editShopResRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editShopForRes(farmondto.getShopresrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delShopResid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String DelShopResid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delres = masterDataService.deleteShopResForResid(farmondto.
                getShopresrec().getResourceId());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("addResAcq")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addResAcqRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addAcquireResource(farmondto.getResacqrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("delResAcq")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delResAcqRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delres = masterDataService.delAcquireResource(farmondto.getResacqrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("resAcqResid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getResacqForResid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        ResAcquireDTO resacqrec = masterDataService.getResAcqPerResid(farmondto.
                getResacqrec().getResoureId());
        farmondto.setResacqrec(resacqrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("disResAcqResid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getDisResacqForResid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ResAcquireDTO> resacqreclist = masterDataService.getDistinctResAcqForResid();
        farmondto.setResacqreclist(resacqreclist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("disShopResId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getDisShopForResid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ShopResDTO> shopreslist = masterDataService.getDistinctShopForResid();
        farmondto.setShopreslist(shopreslist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addExpense")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addExpenseRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addExpenseRecord(farmondto.getExpenserec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editExpense")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editExpenseRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editExpenseRecord(farmondto.getExpenserec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("getExpenseRefCat")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getExpenseRefCat(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        ExpenseDTO exprec = masterDataService.getExpenseRefCat(farmondto.getExpenserec().getExpenseRefId(),
                farmondto.getExpenserec().getExpenseType());
        farmondto.setExpenserec(exprec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("delExpense")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delExpenseRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delres = masterDataService.delExpenseRecord(farmondto.getExpenserec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("delFarmresource")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delFarmresourceRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delres = masterDataService.delResource(farmondto.getFarmresourcerec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("shopresPerResid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getShopresperResid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ShopResDTO> shopreslist = masterDataService.getAllShopResForResid(farmondto.
                getShopresrec().getResourceId());
        farmondto.setShopreslist(shopreslist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("nonzeroStockList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getNonzeroShopresperResid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ShopResDTO> shopreslist = masterDataService.getShopResForResid(farmondto.
                getShopresrec().getResourceId());
        farmondto.setShopreslist(shopreslist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("distictShopRes")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getDistictShopResperResid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ShopResDTO> shopreslist = masterDataService.getDistictShopResForResid(farmondto.
                getShopresrec().getResourceId());
        farmondto.setShopreslist(shopreslist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("taskplanList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getTaskplanList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();

        List<TaskPlanDTO> taskplanlist = masterDataService.getAllTaskPlanList();

        farmondto.setTaskplanlist(taskplanlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("taskLstBtnDt")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getTaskLstBtnDt(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        Date startDate;
        Date endDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        startDate = formatter.parse(farmondto.getReportstartdt());
        endDate = formatter.parse(farmondto.getReportenddt());
        List<TaskPlanDTO> taskplanlist = masterDataService
                .getTaskdDetailsBetweenDates(startDate, endDate);
        farmondto.setTaskplanlist(taskplanlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("maxTaskplanId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxTaskplanId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxfarmresid = String.valueOf(masterDataService.getMaxTaskplanId());
        TaskPlanDTO taskplandto = new TaskPlanDTO();
        taskplandto.setTaskId(maxfarmresid);
        farmondto.setTaskplanrec(taskplandto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("addTaskplan")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addTaskRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addtaskplan = masterDataService.addTaskplanRecord(farmondto.getTaskplanrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addtaskplan);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("editTaskplan")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editTaskRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editaskplan = masterDataService.editTaskplanRecord(farmondto.getTaskplanrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editaskplan);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("deleteTaskplan")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String deleteTaskRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }

        MasterDataServices masterDataService = new MasterDataServices();
        int deleteaskplan = masterDataService.deleteTaskplanRecord(farmondto.getTaskplanrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(deleteaskplan);
        farmondto.setResponses(farmonres);

        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("addRescrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addRescropRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addrecrop = masterDataService.addResCropRecord(farmondto.getResourceCropDTO());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addrecrop);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("delRescrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delResCropRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delrescrop = masterDataService.delResCropRecord(farmondto.getResourceCropDTO());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delrescrop);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    @Path("taskplanPerId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getTaskplanForId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        TaskPlanDTO taskplandto = masterDataService.getTaskPlanForId(farmondto.
                getTaskplanrec().getTaskId());
        farmondto.setTaskplanrec(taskplandto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxShopId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxShopId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");         
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxid = String.valueOf(masterDataService.getMaxShopId());
        ShopDTO shoprec = new ShopDTO();
        shoprec.setShopId(maxid);
        farmondto.setShoprec(shoprec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addShop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addShopRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addShopRecord(farmondto.getShoprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editShop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editShop(String termDTOJSON) throws NamingException{
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        
        MasterDataServices masterDataService = new MasterDataServices();
        int editshop = masterDataService.editShopRecord(farmondto.getShoprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editshop);
        farmondto.setResponses(farmonres);
        
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("shopForId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getShopForId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();

        ShopDTO shoprec = masterDataService
                .getShopNameForId(farmondto.getShoprec().getShopId());
        farmondto.setShoprec(shoprec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delShop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delShopRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delres = masterDataService.delShop(farmondto.getShoprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    @Path("cropRec")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getCropRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        CropDTO croprecord = masterDataService.getCropForId(farmondto.getCroprec().getCropId());
        farmondto.setCroprec(croprecord);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("cropHarRecFirst")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getFirstCropHarRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        CropDTO croprecord = masterDataService.getFirstRecForCropForIdHar(farmondto.getCroprec().getCropId(),
                farmondto.getCroprec().getHarvestid());
        farmondto.setCroprec(croprecord);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("cropList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getCropList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropDTO> croplist = masterDataService.getCropList();
        farmondto.setCroplist(croplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("cropListForCropid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getCropListForCropid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropDTO> croplist = masterDataService.getCropListForCropid(farmondto.getCroprec()
                .getCropId());
        farmondto.setCroplist(croplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("nonZHarLstCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getNonZHarLstForCropid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropDTO> croplist = masterDataService.getNonZHarlistForCropid(farmondto.getCroprec()
                .getCropId());
        farmondto.setCroplist(croplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("nonZStockLstCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getNonZStockCropList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropDTO> croplist = masterDataService.getNonZStockCropList();
        farmondto.setCroplist(croplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("zeroHarLstCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getZeroHarLstForCropid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropDTO> croplist = masterDataService.getZeroHarlistForCropid(farmondto.getCroprec()
                .getCropId());
        farmondto.setCroplist(croplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("zeroStockLstCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getZeroStockCropList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropDTO> croplist = masterDataService.getZeroStockCropList();
        farmondto.setCroplist(croplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("cropListActive")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getActiveCropList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropDTO> croplist = masterDataService.getActiveCropList();
        farmondto.setCroplist(croplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("cropForHarvest")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getCropForHarvest(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        CropDTO croprec = masterDataService.getCropForHarvest(farmondto.getCroprec().getHarvestid());
        farmondto.setCroprec(croprec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("nonZeroCropprod")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getNonzeroProduct(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropProductDTO> cropprod = masterDataService.getNonzeroCropprodForCrop(
        farmondto.getCroprec().getCropId());
        farmondto.setCropprodlist(cropprod);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("listCropprodCropid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getAllProduct(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropProductDTO> cropprod = masterDataService.getAllCropprodForCrop(
        farmondto.getCropprodrec().getCropId());
        farmondto.setCropprodlist(cropprod);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("cropprodCropProd")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getProductForCropProd(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        CropProductDTO cropprod = masterDataService.getCropprodForCropProd(
        farmondto.getCropprodrec().getCropId(), farmondto.getCropprodrec().getProductId());
        farmondto.setCropprodrec(cropprod);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxIdCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxIdCrop(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");         
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxcropid = String.valueOf(masterDataService.getMaxIdCrop());
        CropDTO cropdto = new CropDTO();
        cropdto.setId(maxcropid);
        farmondto.setCroprec(cropdto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxCropId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxCropId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");         
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxcropid = String.valueOf(masterDataService.getMaxCropId());
        CropDTO cropdto = new CropDTO();
        cropdto.setCropId(maxcropid);
        farmondto.setCroprec(cropdto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addCropRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addCropRecord(farmondto.getCroprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editCropRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editCropRecord(farmondto.getCroprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delCropRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delrescrop = masterDataService.delCropRecord(farmondto.getCroprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delrescrop);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delCropCropid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delCropForCropid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delrescrop = masterDataService.delCropForCropid(farmondto.getCroprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delrescrop);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("updCropForCropid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String updCropForCropid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int updrescrop = masterDataService.updCropForCropid(farmondto.getCroprec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(updrescrop);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxInvId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxInvId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");         
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxcropid = String.valueOf(masterDataService.getMaxInventoryId());
        InventoryDTO invdto = new InventoryDTO();
        invdto.setInventoryId(maxcropid);
        farmondto.setInventoryrec(invdto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addInventory")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addInventoryRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addInventoryRecord(farmondto.getInventoryrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editInventory")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editInventoryRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editInventoryRecord(farmondto.getInventoryrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("invHarForCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getInvHarPerCrop(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<HarvestDTO> harvestlist = masterDataService.getInvHarvForCropid
                                                     (farmondto.getInventoryrec().getCropId());
        farmondto.setHarvestlist(harvestlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("lastInvHarForCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getLastInvHarPerCrop(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        HarvestDTO harvestrec = masterDataService.getLastInvHarvForCropid
                                                     (farmondto.getInventoryrec().getCropId());
        farmondto.setHarvestrecord(harvestrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    @Path("latestInvForCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getLatestInvForCrop(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        InvDetails invdetails = masterDataService.getLatestInvForCrop(farmondto.getInvdetailsrec().getCropId(), farmondto.getInvdetailsrec().getProductId(),
                farmondto.getInvdetailsrec().getHarvestId());
                              
        farmondto.setInvdetailsrec(invdetails);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("firstInvForCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getFirstInvForCrop(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        InvDetails invdetails = masterDataService.getFirstInvForCrop(farmondto.getInvdetailsrec().getCropId(), farmondto.getInvdetailsrec().getProductId(),
                farmondto.getInvdetailsrec().getHarvestId());
                              
        farmondto.setInvdetailsrec(invdetails);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("lastInvForSales")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getLastInvForSales(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        Date lastupdatedate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        lastupdatedate = formatter.parse(farmondto.getInventoryrec().getLastupdatedate());
        InventoryDTO invrec = masterDataService.getLastInvForSales(farmondto.getInventoryrec().getCropId(), farmondto.getInventoryrec().getProductId(),
                farmondto.getInventoryrec().getHarvestId(), lastupdatedate);
                              
        farmondto.setInventoryrec(invrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("sumHarCropProd")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getSumInvForCropProdHarvest(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        InventoryDTO invrec = masterDataService.getTotalInvCropProdHar(farmondto.getInventoryrec().getCropId(), farmondto.getInventoryrec().getProductId(),
                farmondto.getInventoryrec().getHarvestId());
                              
        farmondto.setInventoryrec(invrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("stockInvBefSale")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getStockInvBeforeSalesDt(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        Date lastupdatedate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        lastupdatedate = formatter.parse(farmondto.getInventoryrec().getLastupdatedate());
        InventoryDTO invrec = masterDataService.getInvStockBeforeSaledt(farmondto.getInventoryrec().getCropId(), farmondto.getInventoryrec().getProductId(),
                farmondto.getInventoryrec().getHarvestId(), lastupdatedate);
                              
        farmondto.setInventoryrec(invrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("saleHarCropProd")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getSaleInvForCropProdHarvest(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<InventoryDTO> recordlist = masterDataService.getSaleListCropProdHar(farmondto.getInventoryrec().getCropId(), farmondto.getInventoryrec().getProductId(),
                farmondto.getInventoryrec().getHarvestId());
                              
        farmondto.setInventorylist(recordlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("invHarCropProd")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getInvForCropProdHarvest(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<InventoryDTO> recordlist = masterDataService.getInvListCropProdHar(farmondto.getInventoryrec().getCropId(), farmondto.getInventoryrec().getProductId(),
                farmondto.getInventoryrec().getHarvestId());                              
        farmondto.setInventorylist(recordlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("invCropHar")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getInvForCropHarvest(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<InventoryDTO> recordlist = masterDataService.getInvListCropHar(farmondto.getInventoryrec().getCropId(), 
                farmondto.getInventoryrec().getHarvestId());                              
        farmondto.setInventorylist(recordlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
//    @Path("distinctHarInv")
//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public String getDistinctHarInv(String termDTOJSON) throws NamingException {
//        ObjectMapper objectMapper = new ObjectMapper();
//        FarmonDTO farmondto;
//        try {
//            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
//            farmondto = (FarmonDTO) DTO;
//        } catch (IOException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            farmondto = new FarmonDTO();
//            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
//        }
//        MasterDataServices masterDataService = new MasterDataServices();
//        List<HarvestDTO> harvestlist = masterDataService.getDistinctHarvInv();
//        farmondto.setHarvestlist(harvestlist);
//        try {
//            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
//            return responseTermDTOJSON;
//        } catch (JsonProcessingException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            return null;
//        }
//    }
    
    @Path("cropsForHarInv")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getCropsForHarInv(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropDTO> croplist = masterDataService.getCropForHarvInv(farmondto.
                getInventoryrec().getHarvestId());
        farmondto.setCroplist(croplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("cropprodsForHarCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getCropprodForHarCrop(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropProductDTO> cropprodlist = masterDataService.getCropProdForHarvCrop(farmondto.getInventoryrec().getHarvestId(), farmondto.getInventoryrec().getCropId());
        farmondto.setCropprodlist(cropprodlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delInvCropid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delInventoryCropid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int intcropid = masterDataService.delInventoryForCropid(farmondto.getInventoryrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(intcropid);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delInvRec")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delInventoryRecord(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int intcropid = masterDataService.delInventoryRecord(farmondto.getInventoryrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(intcropid);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxCroprodId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxCropProdId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");         
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxcropprodid = String.valueOf(masterDataService.getMaxCropProdId());
        CropProductDTO cropproddto = new CropProductDTO();
        cropproddto.setId(maxcropprodid);
        farmondto.setCropprodrec(cropproddto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxProdidForCropId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxProdidForCropId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");         
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxprodid = String.valueOf(masterDataService.getMaxCropProdIdForCropid(
        farmondto.getCropprodrec().getCropId()));
        CropProductDTO cropproddto = new CropProductDTO();
        cropproddto.setProductId(maxprodid);
        farmondto.setCropprodrec(cropproddto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addCropprod")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addCropProductRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addCropproductRecord(farmondto.getCropprodrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editCropProd")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editCropProdRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editCropProdRecord(farmondto.getCropprodrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delCropprodCropid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delCropProductCropid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int cropprodcropid = masterDataService.delCropProductForCropid(farmondto.getCropprodrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(cropprodcropid);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delCroprdCrpidPrdid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delCroprdCrpidPrdid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int cropprodcropid = masterDataService.delCropProdForCropidProdid(farmondto.getCropprodrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(cropprodcropid);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("updCroprdCrpidPrdid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String updCroprdCrpidPrdid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int cropprodcropid = masterDataService.updCropProdByCropidProdid(farmondto.getCropprodrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(cropprodcropid);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("distinctHarSales")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getDistinctHarSales(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<HarvestDTO> harvestlist = masterDataService.getDistinctHarvSales();
        farmondto.setHarvestlist(harvestlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("cropForHarSales")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getCropForHarSales(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropDTO> croplist = masterDataService.getCropForHarvSales(farmondto.getSalesrec().getHarvestId());
        farmondto.setCroplist(croplist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("crpprdForHarCrpSls")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getCropprodForHarCropSales(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<CropProductDTO> cropprodlist = masterDataService.getCropProdHarvCropSales
        (farmondto.getSalesrec().getHarvestId(), farmondto.getSalesrec().getCropId());
        farmondto.setCropprodlist(cropprodlist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("allSalesRecs")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getAllSalesRecords(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<SalesDTO> salesrecs = masterDataService.getAllSalesRecords();
        farmondto.setSaleslist(salesrecs);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("nonZeroSales")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getNonzeroSales(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<SalesDTO> salesrecs = masterDataService.getNonzeroSalesForCrop(
        farmondto.getSalesrec().getCropId());
        farmondto.setSaleslist(salesrecs);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("salesHarDtrange")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getSalesDtlsHarDtrange(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();

        Date startDate;
        Date endDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        startDate = formatter.parse(farmondto.getReportstartdt());
        endDate = formatter.parse(farmondto.getReportenddt());
        List<SalesDTO> salesdetails = masterDataService
                .getSalesForHarvestDates(farmondto.getSalesrec().getHarvestId(),
                        startDate, endDate);
        farmondto.setSaleslist(salesdetails);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxSalesId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxSalesId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");         
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxsalesid = String.valueOf(masterDataService.getMaxSalesId());
        SalesDTO salesdto = new SalesDTO();
        salesdto.setSalesId(maxsalesid);
        farmondto.setSalesrec(salesdto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addSales")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addSalesRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addSalesRecord(farmondto.getSalesrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editSales")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editSalesRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editSalesRecord(farmondto.getSalesrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delSales")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String delSalesRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");          
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int cropprodcropid = masterDataService.delSalesRecord(farmondto.getSalesrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(cropprodcropid);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("lastSalesHarForCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getLastSalesHarPerCrop(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        HarvestDTO harvestrec = masterDataService.getLastSalesHarvForCropid
                                                     (farmondto.getSalesrec().getCropId());
        farmondto.setHarvestrecord(harvestrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("latestSalesForCrop")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getLatestSalesForCrop(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        SalesDTO salesrec = masterDataService.getLatestSalesForCrop(farmondto.getSalesrec().getCropId(), farmondto.getSalesrec().getProdId(),
                farmondto.getSalesrec().getHarvestId());
                              
        farmondto.setSalesrec(salesrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("salesHarCropProd")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getSalesForCropProdHarvest(String termDTOJSON) throws NamingException, ParseException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");           
        }
        MasterDataServices masterDataService = new MasterDataServices();
        Date startDate;
        Date endDate;
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat formatter = new SimpleDateFormat(pattern);
        startDate = formatter.parse(farmondto.getReportstartdt());
        endDate = formatter.parse(farmondto.getReportenddt());
        SalesDTO record = masterDataService.getSalesSumCropProdHar(farmondto.getSalesrec().getCropId(), farmondto.getSalesrec().getProdId(),
                farmondto.getSalesrec().getHarvestId(), startDate, endDate);                              
        farmondto.setSalesrec(record);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("disBuyerSales")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getDisBuyerForSales(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<SalesDTO> saleslist = masterDataService.getDistinctBuyerForSales();
        farmondto.setSaleslist(saleslist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxStageId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxStageId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");         
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxstageid = String.valueOf(masterDataService.getMaxStageId());
        ProductStageDTO stagedto = new ProductStageDTO();
        stagedto.setId(maxstageid);
        farmondto.setProdstagerec(stagedto);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    @Path("addProdStage")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addProdStageRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addProdStageRecord(farmondto.getProdstagerec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("editProdStage")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String editProdStage(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int editres = masterDataService.editProdStageRecord(farmondto.getProdstagerec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_EDIT_RES(editres);
        farmondto.setResponses(farmonres);
        
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("delProdStage")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String deleteProdStage(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int delres = masterDataService.deleteProdStageRecord(farmondto.getProdstagerec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_DEL_RES(delres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("stagesCropProd")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getStagesForCropProd(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        List<ProductStageDTO> stagelist = masterDataService.getStagesForCropProd(farmondto.getProdstagerec().getCropId(),
                farmondto.getProdstagerec().getProductId());
        farmondto.setProdstagelist(stagelist);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("stgCropProdStgid")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getStageForCropProdStageid(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }
        MasterDataServices masterDataService = new MasterDataServices();
        ProductStageDTO stagerec = masterDataService.getStageForCropProdStgid(farmondto.getProdstagerec().getCropId(),
                farmondto.getProdstagerec().getProductId(), farmondto.getProdstagerec().getProdStageId());
        farmondto.setProdstagerec(stagerec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
//    @Path("grthStgCropPrdStgid")
//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public String getGrowthStgCropProdStgid(String termDTOJSON) throws NamingException {
//        ObjectMapper objectMapper = new ObjectMapper();
//        FarmonDTO farmondto;
//        try {
//            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
//            farmondto = (FarmonDTO) DTO;
//        } catch (IOException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            farmondto = new FarmonDTO();
//            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//        }
//        MasterDataServices masterDataService = new MasterDataServices();
//        List<GrowthStageDTO> growthstagelist = masterDataService.getGrowthStagesForCropProd(
//                farmondto.getGrowthstagerec().getCropId(), farmondto.getGrowthstagerec().getProductId(),
//                farmondto.getGrowthstagerec().getCurrentStageId());
//        farmondto.setGrowthstagelist(growthstagelist);
//        try {
//            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
//            return responseTermDTOJSON;
//        } catch (JsonProcessingException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            return null;
//        }
//    }
    
    @Path("maxBatchDtlsId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxBatchDtlsId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxid = String.valueOf(masterDataService.getMaxBatchDtlsId());
        BatchDetailsDTO batchdetailsrec = new BatchDetailsDTO();
        batchdetailsrec.setId(maxid);
        farmondto.setBatchdtlsrec(batchdetailsrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("maxBatchId")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getMaxBatchId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        String maxbatchid = String.valueOf(masterDataService.getMaxBatchId());
        BatchDetailsDTO batchdetailsrec = new BatchDetailsDTO();
        batchdetailsrec.setBatchId(maxbatchid);
        farmondto.setBatchdtlsrec(batchdetailsrec);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
//    @Path("addBatchDetails")
//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public String getMaxGrowthStageId(String termDTOJSON) throws NamingException {
//        ObjectMapper objectMapper = new ObjectMapper();
//        FarmonDTO farmondto;
//        try {
//            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
//            farmondto = (FarmonDTO) DTO;
//        } catch (IOException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            farmondto = new FarmonDTO();
//            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
////            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
//        }
//        MasterDataServices masterDataService = new MasterDataServices();
//        String maxid = String.valueOf(masterDataService.getMaxGrowthStageId());
//        GrowthStageDTO growthstagerec = new GrowthStageDTO();
//        growthstagerec.setId(maxid);
//        farmondto.setGrowthstagerec(growthstagerec);
//        try {
//            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
//            return responseTermDTOJSON;
//        } catch (JsonProcessingException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            return null;
//        }
//    }
    
    @Path("addBatchDetails")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addBatchDetailsRec(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addBatchDetailsRecord(farmondto.getBatchdtlsrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    @Path("addBatchProgress")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getAddBatchProgId(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
//            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
        }
        MasterDataServices masterDataService = new MasterDataServices();
        int addres = masterDataService.addBatchProgressRecord(farmondto.getBatchprogrec());
        FarmonResponse farmonres = new FarmonResponse();
        farmonres.setFarmon_ADD_RES(addres);
        farmondto.setResponses(farmonres);
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
//    @Path("getLCStgIds")
//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public String getGrowthStageLCIdList(String termDTOJSON) throws NamingException {
//        ObjectMapper objectMapper = new ObjectMapper();
//        FarmonDTO farmondto;
//        try {
//            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
//            farmondto = (FarmonDTO) DTO;
//        } catch (IOException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            farmondto = new FarmonDTO();
//            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
////            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
//        }
//        MasterDataServices masterDataService = new MasterDataServices();
//        List<GrowthStageDTO> growthstageLClist = masterDataService.getGrowthStageLCIdList();        
//        farmondto.setGrowthstagelist(growthstageLClist);
//        try {
//            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
//            return responseTermDTOJSON;
//        } catch (JsonProcessingException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            return null;
//        }
//    }
//    
//    @Path("getLatestGrtStgLc")
//    @POST
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    public String getLatestGrowthStageForLCId(String termDTOJSON) throws NamingException {
//        ObjectMapper objectMapper = new ObjectMapper();
//        FarmonDTO farmondto;
//        try {
//            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
//            farmondto = (FarmonDTO) DTO;
//        } catch (IOException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            farmondto = new FarmonDTO();
//            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
////            userdto.setResponseCode(HedwigResponseCode.JSON_FORMAT_PROBLEM);            
//        }
//        MasterDataServices masterDataService = new MasterDataServices();
//        GrowthStageDTO growthstagerec = masterDataService.getLatestGrthStgRecForLC(
//                farmondto.getGrowthstagerec().getLifeCycleId());
//        farmondto.setGrowthstagerec(growthstagerec);
//        try {
//            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
//            return responseTermDTOJSON;
//        } catch (JsonProcessingException ex) {
//            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
//            return null;
//        }
//    }
    
    @Path("sensorLog")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON) // Changed to return JSON
    public String receiveSensorData(String sensorJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        SensorDTO sensorDTO;
        FarmonDTO farmondto = new FarmonDTO();  
        farmondto.setUserDto(new UserDTO());
        try {
            // 1. Convert incoming JSON to SensorDTO
            sensorDTO = objectMapper.readValue(sensorJSON, SensorDTO.class);
            
            // 2. Save to database using your service layer
            MasterDataServices masterDataService = new MasterDataServices();
            int addres = masterDataService.addSensorDataRecord(sensorDTO);
            FarmonResponse farmonres = new FarmonResponse();
            farmonres.setFarmon_ADD_RES(addres);
            farmondto.setResponses(farmonres);            
            
        } catch (IOException ex) {
            Logger.getLogger(WebServices.class.getName()).log(Level.SEVERE, null, ex);
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");  
            FarmonResponse errRes = new FarmonResponse();
            errRes.setFarmon_ADD_RES(-1); 
            farmondto.setResponses(errRes);
        }
        
        // 4. Convert the generic DTO back to a JSON string and send it to the NodeMCU
        try {
            return objectMapper.writeValueAsString(farmondto.getResponses().getFarmon_ADD_RES());
        } catch (JsonProcessingException ex) {
            Logger.getLogger(WebServices.class.getName()).log(Level.SEVERE, null, ex);
            return "{\"responseMsg\":\"CRITICAL_JSON_ERROR\"}";
        }
    }
    
    
    
    @Path("sensorDataList")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String getSensorDataList(String termDTOJSON) throws NamingException {
        ObjectMapper objectMapper = new ObjectMapper();
        FarmonDTO farmondto;
        try {
            Object DTO = objectMapper.readValue(termDTOJSON, FarmonDTO.class);
            farmondto = (FarmonDTO) DTO;
        } catch (IOException ex) {            
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            farmondto = new FarmonDTO();
            farmondto.setUserDto(new UserDTO());
            farmondto.getUserDto().setResponseMsg("JSON_FORMAT_PROBLEM");
        }    
        MasterDataServices masterDataService = new MasterDataServices();
        List<SensorDataDTO> sensordatalist = masterDataService.getSensorDataList();
        farmondto.setSensordatalist(sensordatalist);            
        try {
            String responseTermDTOJSON = objectMapper.writeValueAsString(farmondto);
            return responseTermDTOJSON;
        } catch (JsonProcessingException ex) {
            Logger.getLogger(UserDTO.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
}
