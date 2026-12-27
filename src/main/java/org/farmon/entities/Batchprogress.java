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
@Table(name = "batchprogress")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Batchprogress.findAll", query = "SELECT b FROM Batchprogress b"),
    @NamedQuery(name = "Batchprogress.findById", query = "SELECT b FROM Batchprogress b WHERE b.id = :id"),
    @NamedQuery(name = "Batchprogress.findByBatchid", query = "SELECT b FROM Batchprogress b WHERE b.batchid = :batchid"),
    @NamedQuery(name = "Batchprogress.findByStageid", query = "SELECT b FROM Batchprogress b WHERE b.stageid = :stageid"),
    @NamedQuery(name = "Batchprogress.findByAmount", query = "SELECT b FROM Batchprogress b WHERE b.amount = :amount"),
    @NamedQuery(name = "Batchprogress.findByUnit", query = "SELECT b FROM Batchprogress b WHERE b.unit = :unit"),
    @NamedQuery(name = "Batchprogress.findByDate", query = "SELECT b FROM Batchprogress b WHERE b.date = :date"),
    @NamedQuery(name = "Batchprogress.findByDiscardamt", query = "SELECT b FROM Batchprogress b WHERE b.discardamt = :discardamt"),
    @NamedQuery(name = "Batchprogress.findByDiscardreason", query = "SELECT b FROM Batchprogress b WHERE b.discardreason = :discardreason")})
public class Batchprogress implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id")
    private Integer id;
    @Column(name = "batchid")
    private Integer batchid;
    @Column(name = "stageid")
    private Integer stageid;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "amount")
    private BigDecimal amount;
    @Size(max = 100)
    @Column(name = "unit")
    private String unit;
    @Column(name = "date")
    @Temporal(TemporalType.DATE)
    private Date date;
    @Column(name = "discardamt")
    private BigDecimal discardamt;
    @Size(max = 150)
    @Column(name = "discardreason")
    private String discardreason;

    public Batchprogress() {
    }

    public Batchprogress(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getBatchid() {
        return batchid;
    }

    public void setBatchid(Integer batchid) {
        this.batchid = batchid;
    }

    public Integer getStageid() {
        return stageid;
    }

    public void setStageid(Integer stageid) {
        this.stageid = stageid;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public BigDecimal getDiscardamt() {
        return discardamt;
    }

    public void setDiscardamt(BigDecimal discardamt) {
        this.discardamt = discardamt;
    }

    public String getDiscardreason() {
        return discardreason;
    }

    public void setDiscardreason(String discardreason) {
        this.discardreason = discardreason;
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
        if (!(object instanceof Batchprogress)) {
            return false;
        }
        Batchprogress other = (Batchprogress) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "org.farmon.entities.Batchprogress[ id=" + id + " ]";
    }
    
}
