package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 院系信息对象 stu_department
 *
 * @author ruoyi
 * @date 2026-01-06
 */
public class StuDepartment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 编号 */
    @Excel(name = "编号")
    private String departmentNo;  // 已改为 String

    /** 名称 */
    @Excel(name = "名称")
    private String departmentName;

    /** 院系领导 */
    @Excel(name = "院系领导")
    private String departmentLeader;

    /** 联系方式 */
    @Excel(name = "联系方式")
    private String leaderPhone;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setDepartmentNo(String departmentNo)  // 参数类型改为 String
    {
        this.departmentNo = departmentNo;
    }

    public String getDepartmentNo()  // 返回值类型改为 String
    {
        return departmentNo;
    }

    public void setDepartmentName(String departmentName)
    {
        this.departmentName = departmentName;
    }

    public String getDepartmentName()
    {
        return departmentName;
    }

    public void setDepartmentLeader(String departmentLeader)
    {
        this.departmentLeader = departmentLeader;
    }

    public String getDepartmentLeader()
    {
        return departmentLeader;
    }

    public void setLeaderPhone(String leaderPhone)
    {
        this.leaderPhone = leaderPhone;
    }

    public String getLeaderPhone()
    {
        return leaderPhone;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("departmentNo", getDepartmentNo())
                .append("departmentName", getDepartmentName())
                .append("departmentLeader", getDepartmentLeader())
                .append("leaderPhone", getLeaderPhone())
                .toString();
    }
}