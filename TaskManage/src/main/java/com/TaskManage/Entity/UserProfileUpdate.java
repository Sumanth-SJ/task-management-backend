package com.TaskManage.Entity;

import java.time.LocalDateTime;

import javax.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Table(name="user_profiles")

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserProfileUpdate {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long userId;
	
	private String userName;
	@Column(unique=true)
	private String userOfficialEmail;
	
	private String department;
	private String designation;
	private String organizationName;
	
	private boolean active=true;
	private LocalDateTime createdAt=LocalDateTime.now();
	
	
	public Long getUserId() {
	    return userId;
	}

	public void setUserId(Long userId) {
	    this.userId = userId;
	}

	public String getUserName() {
	    return userName;
	}

	public void setUserName(String userName) {
	    this.userName = userName;
	}

	public String getUserOfficialEmail() {
	    return userOfficialEmail;
	}

	public void setUserOfficialEmail(String userOfficialEmail) {
	    this.userOfficialEmail = userOfficialEmail;
	}

	public String getDepartment() {
	    return department;
	}

	public void setDepartment(String department) {
	    this.department = department;
	}

	public String getDesignation() {
	    return designation;
	}

	public void setDesignation(String designation) {
	    this.designation = designation;
	}

	public String getOrganizationName() {
	    return organizationName;
	}

	public void setOrganizationName(String organizationName) {
	    this.organizationName = organizationName;
	}

	public boolean isActive() {
	    return active;
	}

	public void setActive(boolean active) {
	    this.active = active;
	}

	public LocalDateTime getCreatedAt() {
	    return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
	    this.createdAt = createdAt;
	}


}
