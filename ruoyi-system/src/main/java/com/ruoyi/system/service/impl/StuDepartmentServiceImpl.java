package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.StuDepartmentMapper;
import com.ruoyi.system.domain.StuDepartment;
import com.ruoyi.system.service.IStuDepartmentService;

/**
 * 院系信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-01-06
 */
@Service
public class StuDepartmentServiceImpl implements IStuDepartmentService 
{
    @Autowired
    private StuDepartmentMapper stuDepartmentMapper;

    /**
     * 查询院系信息
     * 
     * @param id 院系信息主键
     * @return 院系信息
     */
    @Override
    public StuDepartment selectStuDepartmentById(Long id)
    {
        return stuDepartmentMapper.selectStuDepartmentById(id);
    }

    /**
     * 查询院系信息列表
     * 
     * @param stuDepartment 院系信息
     * @return 院系信息
     */
    @Override
    public List<StuDepartment> selectStuDepartmentList(StuDepartment stuDepartment)
    {
        return stuDepartmentMapper.selectStuDepartmentList(stuDepartment);
    }

    /**
     * 新增院系信息
     * 
     * @param stuDepartment 院系信息
     * @return 结果
     */
    @Override
    public int insertStuDepartment(StuDepartment stuDepartment)
    {
        return stuDepartmentMapper.insertStuDepartment(stuDepartment);
    }

    /**
     * 修改院系信息
     * 
     * @param stuDepartment 院系信息
     * @return 结果
     */
    @Override
    public int updateStuDepartment(StuDepartment stuDepartment)
    {
        return stuDepartmentMapper.updateStuDepartment(stuDepartment);
    }

    /**
     * 批量删除院系信息
     * 
     * @param ids 需要删除的院系信息主键
     * @return 结果
     */
    @Override
    public int deleteStuDepartmentByIds(Long[] ids)
    {
        return stuDepartmentMapper.deleteStuDepartmentByIds(ids);
    }

    /**
     * 删除院系信息信息
     * 
     * @param id 院系信息主键
     * @return 结果
     */
    @Override
    public int deleteStuDepartmentById(Long id)
    {
        return stuDepartmentMapper.deleteStuDepartmentById(id);
    }
}
