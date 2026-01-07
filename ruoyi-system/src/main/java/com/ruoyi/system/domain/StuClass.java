package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 班级信息对象 stu_class
 * 
 * @author ruoyi
 * @date 2026-01-05
 */
public class StuClass extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 班级主键 */
    private Long id;

    /** 班级名称 */
    @Excel(name = "班级名称")
    private String calssName;

    /** 班级编号 */
    @Excel(name = "班级编号")
    private Long classNo;

    /** 班级负责人 */
    @Excel(name = "班级负责人")
    private String classLeader;

    /** 联系方式 */
    @Excel(name = "联系方式")
    private String classLeaderPhone;

    /** 所属院系 */

    private Long departmentId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCalssName(String calssName) 
    {
        this.calssName = calssName;
    }

    public String getCalssName() 
    {
        return calssName;
    }

    public void setClassNo(Long classNo) 
    {
        this.classNo = classNo;
    }

    public Long getClassNo() 
    {
        return classNo;
    }

    public void setClassLeader(String classLeader) 
    {
        this.classLeader = classLeader;
    }

    public String getClassLeader() 
    {
        return classLeader;
    }

    public void setClassLeaderPhone(String classLeaderPhone) 
    {
        this.classLeaderPhone = classLeaderPhone;
    }

    public String getClassLeaderPhone() 
    {
        return classLeaderPhone;
    }

    public void setDepartmentId(Long departmentId) 
    {
        this.departmentId = departmentId;
    }

    public Long getDepartmentId() 
    {
        return departmentId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("calssName", getCalssName())
            .append("classNo", getClassNo())
            .append("classLeader", getClassLeader())
            .append("classLeaderPhone", getClassLeaderPhone())
            .append("departmentId", getDepartmentId())
            .toString();
    }
}
