package com.medicare.medicare_backend.entity;


	import jakarta.persistence.*;
	import java.util.ArrayList;
	import java.util.List;

	@Entity
	@Table(name = "doctors")
	public class Doctor {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String fullName;

	    @Column(unique = true, nullable = false)
	    private String email;

	    private String password;
	    private Long departmentId;
	    private String specialization;
	    private String qualification;
	    private int experienceYears;
	    private double consultationFee;
	    private String bio;

	    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	    private List<DoctorSlot> slots = new ArrayList<>();

	    public Doctor() {}

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getFullName() { return fullName; }
	    public void setFullName(String fullName) { this.fullName = fullName; }

	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }

	    public String getPassword() { return password; }
	    public void setPassword(String password) { this.password = password; }

	    public Long getDepartmentId() { return departmentId; }
	    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

	    public String getSpecialization() { return specialization; }
	    public void setSpecialization(String specialization) { this.specialization = specialization; }

	    public String getQualification() { return qualification; }
	    public void setQualification(String qualification) { this.qualification = qualification; }

	    public int getExperienceYears() { return experienceYears; }
	    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

	    public double getConsultationFee() { return consultationFee; }
	    public void setConsultationFee(double consultationFee) { this.consultationFee = consultationFee; }

	    public String getBio() { return bio; }
	    public void setBio(String bio) { this.bio = bio; }

	    public List<DoctorSlot> getSlots() { return slots; }
	    public void setSlots(List<DoctorSlot> slots) { this.slots = slots; 
	    }
	

	}
	
