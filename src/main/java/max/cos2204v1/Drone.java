/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package max.cos2204v1;

import java.io.Serializable;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.inject.Named;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Max
 */
@Entity
@Table(name = "drone")
@Named("drone")
@ManagedBean
@ViewScoped
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Drone.findAll", query = "SELECT d FROM Drone d")
    , @NamedQuery(name = "Drone.findByDroneId", query = "SELECT d FROM Drone d WHERE d.droneId = :droneId")
    , @NamedQuery(name = "Drone.findByOnhand", query = "SELECT d FROM Drone d WHERE d.onhand = :onhand")
    , @NamedQuery(name = "Drone.findByDroneName", query = "SELECT d FROM Drone d WHERE d.droneName = :droneName")
    , @NamedQuery(name = "Drone.findByPrice", query = "SELECT d FROM Drone d WHERE d.price = :price")})
public class Drone implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "drone_id")
    private Integer droneId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "onhand")
    private int onhand;
    @Size(max = 100)
    @Column(name = "drone_name")
    private String droneName;
    @Basic(optional = false)
    @NotNull
    @Column(name = "price")
    private int price;
    @Lob
    @Size(max = 65535)
    @Column(name = "drone_deteil")
    private String droneDeteil;
    @Lob
    @Column(name = "drone_image")
    private byte[] droneImage;
    @Lob
    @Column(name = "slides_1")
    private byte[] slides1;
    @Lob
    @Column(name = "slides_2")
    private byte[] slides2;
    @Lob
    @Column(name = "slides_3")
    private byte[] slides3;

    public Drone() {
    }

    public Drone(Integer droneId) {
        this.droneId = droneId;
    }

    public Drone(Integer droneId, int onhand, int price) {
        this.droneId = droneId;
        this.onhand = onhand;
        this.price = price;
    }

    public Integer getDroneId() {
        return droneId;
    }

    public void setDroneId(Integer droneId) {
        this.droneId = droneId;
    }

    public int getOnhand() {
        return onhand;
    }

    public void setOnhand(int onhand) {
        this.onhand = onhand;
    }

    public String getDroneName() {
        return droneName;
    }

    public void setDroneName(String droneName) {
        this.droneName = droneName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getDroneDeteil() {
        return droneDeteil;
    }

    public void setDroneDeteil(String droneDeteil) {
        this.droneDeteil = droneDeteil;
    }

    public byte[] getDroneImage() {
        return droneImage;
    }

    public void setDroneImage(byte[] droneImage) {
        this.droneImage = droneImage;
    }

    public byte[] getSlides1() {
        return slides1;
    }

    public void setSlides1(byte[] slides1) {
        this.slides1 = slides1;
    }

    public byte[] getSlides2() {
        return slides2;
    }

    public void setSlides2(byte[] slides2) {
        this.slides2 = slides2;
    }

    public byte[] getSlides3() {
        return slides3;
    }

    public void setSlides3(byte[] slides3) {
        this.slides3 = slides3;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (droneId != null ? droneId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Drone)) {
            return false;
        }
        Drone other = (Drone) object;
        if ((this.droneId == null && other.droneId != null) || (this.droneId != null && !this.droneId.equals(other.droneId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "max.cos2204v1.Drone[ droneId=" + droneId + " ]";
    }
    
}
