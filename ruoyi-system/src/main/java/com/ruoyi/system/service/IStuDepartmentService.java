package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.StuDepartment;

/**
 * 院系信息Service接口
 * 
 * @author ruoyi
 * @date 2026-01-06
 */
public interface IStuDepartmentService 
{
    /**
     * 查询院系信息
     * 
     * @param id 院系信息主键
     * @return 院系信息
     */
    public StuDepartment selectStuDepartmentById(Long id);

    /**
     * 查询院系信息列表
     * 
     * @param stuDepartment 院系信息
     * @return 院系信息集合
     */
    public List<StuDepartment> selectStuDepartmentList(StuDepartment stuDepartment);

    /**
     * 新增院系信息
     * 
     * @param stuDepartment 院系信息
     * @return 结果
     */
    public int insertStuDepartment(StuDepartment stuDepartment);

    /**
     * 修改院系信息
     * 
     * @param stuDepartment 院系信息
     * @return 结果
     */
    public int updateStuDepartment(StuDepartment stuDepartment);

    /**
     * 批量删除院系信息
     * 
     * @param ids 需要删除的院系信息主键集合
     * @return 结果
     */
    public int deleteStuDepartmentByIds(Long[] ids);

    /**
     * 删除院系信息信息
     * 
     * @param id 院系信息主键
     * @return 结果
     */
    public int deleteStuDepartmentById(Long id);
}
