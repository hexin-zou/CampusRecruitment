package com.codeyuaiiao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value="TbResume对象", description="")
public class TbResume extends Model<TbResume> {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "求职者姓名")
    @TableField("username")
    private String username;

    @ApiModelProperty(value = "求职行业")
    @TableField("industry")
    private String industry;

    @ApiModelProperty(value = "工作经验")
    @TableField("work_experience")
    private String workExperience;

    @ApiModelProperty(value = "工作地点")
    @TableField("address")
    private String address;

    @ApiModelProperty(value = "期望薪资")
    @TableField("salary")
    private String salary;

    @ApiModelProperty(value = "意向职位")
    @TableField("intention_job")
    private String intentionJob;

    @ApiModelProperty(value = "求职状态")
    @TableField("job_status")
    private String jobStatus;

    @ApiModelProperty(value = "个人介绍")
    @TableField("personal_introduction")
    private String personalIntroduction;

    @ApiModelProperty(value = "发布时间")
    @TableField("create_time")
    private LocalDateTime createTime;

    @ApiModelProperty(value = "有效时间")
    @TableField("valid_time")
    private String validTime;


    public Integer getId() {
		return id;
	}


	public void setId(Integer id) {
		this.id = id;
	}


	public String getUsername() {
		return username;
	}


	public void setUsername(String username) {
		this.username = username;
	}


	public String getIndustry() {
		return industry;
	}


	public void setIndustry(String industry) {
		this.industry = industry;
	}


	public String getWorkExperience() {
		return workExperience;
	}


	public void setWorkExperience(String workExperience) {
		this.workExperience = workExperience;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getSalary() {
		return salary;
	}


	public void setSalary(String salary) {
		this.salary = salary;
	}


	public String getIntentionJob() {
		return intentionJob;
	}


	public void setIntentionJob(String intentionJob) {
		this.intentionJob = intentionJob;
	}


	public String getJobStatus() {
		return jobStatus;
	}


	public void setJobStatus(String jobStatus) {
		this.jobStatus = jobStatus;
	}


	public String getPersonalIntroduction() {
		return personalIntroduction;
	}


	public void setPersonalIntroduction(String personalIntroduction) {
		this.personalIntroduction = personalIntroduction;
	}


	public LocalDateTime getCreateTime() {
		return createTime;
	}


	public void setCreateTime(LocalDateTime createTime) {
		this.createTime = createTime;
	}


	public String getValidTime() {
		return validTime;
	}


	public void setValidTime(String validTime) {
		this.validTime = validTime;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	@Override
    protected Serializable pkVal() {
        return this.id;
    }

}
