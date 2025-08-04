package com.example.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "schemes")
public class Scheme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Schemes")
    private String schemeName;

    @Column(name = "Gender")
    private String gender;

    @Column(name = "Age")
    private String ageRange;

    @Column(name = "Residence")
    private String residence;

    @Column(name = "Benefit_Type")
    private String benefitType;

    @Column(name = "Occupation")
    private String occupation;

    @Column(name = "Differently")
    private String differently;

    @Column(name = "Caste")
    private String caste;

    @Column(name = "Income")
    private String income;

    @Column(name = "max_age")
    private Integer maxAge;


	@Column(name = "min_age")
    private Integer minAge;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSchemeName() {
		return schemeName;
	}

	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAgeRange() {
		return ageRange;
	}

	public void setAgeRange(String ageRange) {
		this.ageRange = ageRange;
	}

	public String getResidence() {
		return residence;
	}

	public void setResidence(String residence) {
		this.residence = residence;
	}

	public String getBenefitType() {
		return benefitType;
	}

	public void setBenefitType(String benefitType) {
		this.benefitType = benefitType;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public String getDifferently() {
		return differently;
	}

	public void setDifferently(String differently) {
		this.differently = differently;
	}

	public String getCaste() {
		return caste;
	}

	public void setCaste(String caste) {
		this.caste = caste;
	}

	public String getIncome() {
		return income;
	}

	public void setIncome(String income) {
		this.income = income;
	}

	public Integer getMaxAge() {
		return maxAge;
	}

	public void setMaxAge(Integer maxAge) {
		this.maxAge = maxAge;
	}

	public Integer getMinAge() {
		return minAge;
	}

	public void setMinAge(Integer minAge) {
		this.minAge = minAge;
	}

    // Getters and Setters
    // ...
    
    // Constructor, toString if needed
}
