package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 学生信息对象 student
 * 
 * @author ruoyi
 * @date 2026-01-05
 */
public class Student extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 学生ID */
    private Long id;

    /** 学号 */
    @Excel(name = "学号")
    private Long stuNo;

    /** 学生名称 */
    @Excel(name = "学生名称")
    private String stuName;

    /** 年龄 */
    @Excel(name = "年龄")
    private Long stuAge;

    /** 电话 */
    @Excel(name = "电话")
    private String stuPhone;

    /** 住址 */
    @Excel(name = "住址")
    private String stuAddr;

    /** 所属班级 */
    private int stuClassId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setStuNo(Long stuNo) 
    {
        this.stuNo = stuNo;
    }

    public Long getStuNo() 
    {
        return stuNo;
    }

    public void setStuName(String stuName) 
    {
        this.stuName = stuName;
    }

    public String getStuName() 
    {
        return stuName;
    }

    public void setStuAge(Long stuAge) 
    {
        this.stuAge = stuAge;
    }

    public Long getStuAge() 
    {
        return stuAge;
    }

    public void setStuPhone(String stuPhone) 
    {
        this.stuPhone = stuPhone;
    }

    public String getStuPhone() 
    {
        return stuPhone;
    }

    public void setStuAddr(String stuAddr) 
    {
        this.stuAddr = stuAddr;
    }

    public String getStuAddr() 
    {
        return stuAddr;
    }

    public int getStuClassId() {
        return stuClassId;
    }

    public void setStuClassId(int stuClassId) {
        this.stuClassId = stuClassId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("stuNo", getStuNo())
            .append("stuName", getStuName())
            .append("stuAge", getStuAge())
            .append("stuPhone", getStuPhone())
            .append("stuAddr", getStuAddr())
            .append("stuClassId", getStuClassId())
            .toString();
    }
}
