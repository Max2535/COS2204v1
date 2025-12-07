/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package max.cos2204v1;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Max
 */
@Entity
@Table(name = "member")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Member1.findAll", query = "SELECT m FROM Member1 m")
    , @NamedQuery(name = "Member1.control",query ="SELECT m FROM Member1 m WHERE m.memberUsername = :memberUsername AND m.memberPassword = :memberPassword")
    , @NamedQuery(name = "Member1.findByMemberId", query = "SELECT m FROM Member1 m WHERE m.memberId = :memberId")
    , @NamedQuery(name = "Member1.findByMemberUsername", query = "SELECT m FROM Member1 m WHERE m.memberUsername = :memberUsername")
    , @NamedQuery(name = "Member1.findByMemberPassword", query = "SELECT m FROM Member1 m WHERE m.memberPassword = :memberPassword")
    , @NamedQuery(name = "Member1.findByMemberType", query = "SELECT m FROM Member1 m WHERE m.memberType = :memberType")
    , @NamedQuery(name = "Member1.findByMemberEmail", query = "SELECT m FROM Member1 m WHERE m.memberEmail = :memberEmail")
    , @NamedQuery(name = "Member1.findByMemberBirthday", query = "SELECT m FROM Member1 m WHERE m.memberBirthday = :memberBirthday")
    , @NamedQuery(name = "Member1.findByMemberSex", query = "SELECT m FROM Member1 m WHERE m.memberSex = :memberSex")
    , @NamedQuery(name = "Member1.findByMemberFirstName", query = "SELECT m FROM Member1 m WHERE m.memberFirstName = :memberFirstName")
    , @NamedQuery(name = "Member1.findByMemberLastName", query = "SELECT m FROM Member1 m WHERE m.memberLastName = :memberLastName")
    , @NamedQuery(name = "Member1.findByMemberAddress", query = "SELECT m FROM Member1 m WHERE m.memberAddress = :memberAddress")
    , @NamedQuery(name = "Member1.findByDistrictId", query = "SELECT m FROM Member1 m WHERE m.districtId = :districtId")})
public class Member1 implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "member_id")
    private Integer memberId;
    @Size(max = 50)
    @Column(name = "member_username")
    private String memberUsername;
    @Size(max = 50)
    @Column(name = "member_password")
    private String memberPassword;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "member_type")
    private String memberType;
    @Lob
    @Column(name = "member_image")
    private byte[] memberImage;
    @Size(max = 100)
    @Column(name = "member_email")
    private String memberEmail;
    @Column(name = "member_birthday")
    @Temporal(TemporalType.DATE)
    private Date memberBirthday;
    @Size(max = 45)
    @Column(name = "member_sex")
    private String memberSex;
    @Size(max = 45)
    @Column(name = "member_first_name")
    private String memberFirstName;
    @Size(max = 45)
    @Column(name = "member_last_name")
    private String memberLastName;
    @Size(max = 45)
    @Column(name = "member_address")
    private String memberAddress;
    @Column(name = "DISTRICT_ID")
    private Integer districtId;

    public Member1() {
    }

    public Member1(Integer memberId) {
        this.memberId = memberId;
    }

    public Member1(Integer memberId, String memberType) {
        this.memberId = memberId;
        this.memberType = memberType;
    }

    public Integer getMemberId() {
        return memberId;
    }

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
    }

    public String getMemberUsername() {
        return memberUsername;
    }

    public void setMemberUsername(String memberUsername) {
        this.memberUsername = memberUsername;
    }

    public String getMemberPassword() {
        return memberPassword;
    }

    public void setMemberPassword(String memberPassword) {
        this.memberPassword = memberPassword;
    }

    public String getMemberType() {
        return memberType;
    }

    public void setMemberType(String memberType) {
        this.memberType = memberType;
    }

    public byte[] getMemberImage() {
        return memberImage;
    }

    public void setMemberImage(byte[] memberImage) {
        this.memberImage = memberImage;
    }

    public String getMemberEmail() {
        return memberEmail;
    }

    public void setMemberEmail(String memberEmail) {
        this.memberEmail = memberEmail;
    }

    public Date getMemberBirthday() {
        return memberBirthday;
    }

    public void setMemberBirthday(Date memberBirthday) {
        this.memberBirthday = memberBirthday;
    }

    public String getMemberSex() {
        return memberSex;
    }

    public void setMemberSex(String memberSex) {
        this.memberSex = memberSex;
    }

    public String getMemberFirstName() {
        return memberFirstName;
    }

    public void setMemberFirstName(String memberFirstName) {
        this.memberFirstName = memberFirstName;
    }

    public String getMemberLastName() {
        return memberLastName;
    }

    public void setMemberLastName(String memberLastName) {
        this.memberLastName = memberLastName;
    }

    public String getMemberAddress() {
        return memberAddress;
    }

    public void setMemberAddress(String memberAddress) {
        this.memberAddress = memberAddress;
    }

    public Integer getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Integer districtId) {
        this.districtId = districtId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (memberId != null ? memberId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Member1)) {
            return false;
        }
        Member1 other = (Member1) object;
        if ((this.memberId == null && other.memberId != null) || (this.memberId != null && !this.memberId.equals(other.memberId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "max.cos2204v1.Member1[ memberId=" + memberId + " ]";
    }
    
}
