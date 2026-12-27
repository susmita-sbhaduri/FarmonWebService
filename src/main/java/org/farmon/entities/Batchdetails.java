/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.farmon.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author sb
 */
@Entity
@Table(name = "batchdetails")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Batchdetails.findAll", query = "SELECT b FROM Batchdetails b"),
    @NamedQuery(name = "Batchdetails.findById", query = "SELECT b FROM Batchdetails b WHERE b.id = :id"),
    @NamedQuery(name = "Batchdetails.findByHarvestid", query = "SELECT b FROM Batchdetails b WHERE b.harvestid = :harvestid"),
    @NamedQuery(name = "Batchdetails.findByCropid", query = "SELECT b FROM Batchdetails b WHERE b.cropid = :cropid"),
    @NamedQuery(name = "Batchdetails.findByProductid", query = "SELECT b FROM Batchdetails b WHERE b.productid = :productid"),
    @NamedQuery(name = "Batchdetails.findByBatchid", query = "SELECT b FROM Batchdetails b WHERE b.batchid = :batchid"),
    @NamedQuery(name = "Batchdetails.findByBatchname", query = "SELECT b FROM Batchdetails b WHERE b.batchname = :batchname"),
    @NamedQuery(name = "Batchdetails.findByStartdate", query = "SELECT b FROM Batchdetails b WHERE b.startdate = :startdate"),
    @NamedQuery(name = "Batchdetails.findByEnddate", query = "SELECT b FROM Batchdetails b WHERE b.enddate = :enddate"),
    @NamedQuery(name = "Batchdetails.findByAmount", query = "SELECT b FROM Batchdetails b WHERE b.amount = :amount")})
public class Batchdetails implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Column(name = "harvestid")
    private Integer harvestid;
    @Column(name = "cropid")
    private Integer cropid;
    @Column(name = "productid")
    private Integer productid;
    @Column(name = "batchid")
    private Integer batchid;
    @Size(max = 100)
    @Column(name = "batchname")
    private String batchname;
    @Column(name = "startdate")
    @Temporal(TemporalType.DATE)
    private Date startdate;
    @Column(name = "enddate")
    @Temporal(TemporalType.DATE)
    private Date enddate;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "amount")
    private BigDecimal amount;

    public Batchdetails() {
    }

    public Batchdetails(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getHarvestid() {
        return harvestid;
    }

    public void setHarvestid(Integer harvestid) {
        this.harvestid = harvestid;
    }

    public Integer getCropid() {
        return cropid;
    }

    public void setCropid(Integer cropid) {
        this.cropid = cropid;
    }

    public Integer getProductid() {
        return productid;
    }

    public void setProductid(Integer productid) {
        this.productid = productid;
    }

    public Integer getBatchid() {
        return batchid;
    }

    public void setBatchid(Integer batchid) {
        this.batchid = batchid;
    }

    public String getBatchname() {
        return batchname;
    }

    public void setBatchname(String batchname) {
        this.batchname = batchname;
    }

    public Date getStartdate() {
        return startdate;
    }

    public void setStartdate(Date startdate) {
        this.startdate = startdate;
    }

    public Date getEnddate() {
        return enddate;
    }

    public void setEnddate(Date enddate) {
        this.enddate = enddate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Batchdetails)) {
            return false;
        }
        Batchdetails other = (Batchdetails) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "org.farmon.entities.Batchdetails[ id=" + id + " ]";
    }
    
}
