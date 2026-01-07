package com.ruoyi.system.service.impl;

import java.util.List;

import com.ruoyi.system.domain.StuDepartment;
import com.ruoyi.system.domain.vo.StuClassVo;
import com.ruoyi.system.mapper.StuDepartmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.StuClassMapper;
import com.ruoyi.system.domain.StuClass;
import com.ruoyi.system.service.IStuClassService;

/**
 * 班级信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-01-05
 */
@Service
public class StuClassServiceImpl implements IStuClassService 
{
    @Autowired
    private StuClassMapper stuClassMapper;

    @Autowired
    private StuDepartmentMapper stuDepartmentMapper;

    /**
     * 查询班级信息
     * 
     * @param id 班级信息主键
     * @return 班级信息
     */
    @Override
    public StuClass selectStuClassById(Long id)
    {
        return stuClassMapper.selectStuClassById(id);
    }

    /**
     * 查询班级信息列表
     * 
     * @param stuClass 班级信息
     * @return 班级信息
     */
    @Override
    public List<StuClassVo> selectStuClassList(StuClass stuClass)
    {
        return stuClassMapper.selectStuClassList(stuClass);
    }

    /**
     * 新增班级信息
     * 
     * @param stuClass 班级信息
     * @return 结果
     */
    @Override
    public int insertStuClass(StuClass stuClass)
    {
        return stuClassMapper.insertStuClass(stuClass);
    }

    /**
     * 修改班级信息
     * 
     * @param stuClass 班级信息
     * @return 结果
     */
    @Override
    public int updateStuClass(StuClass stuClass)
    {
        return stuClassMapper.updateStuClass(stuClass);
    }

    /**
     * 批量删除班级信息
     * 
     * @param ids 需要删除的班级信息主键
     * @return 结果
     */
    @Override
    public int deleteStuClassByIds(Long[] ids)
    {
        return stuClassMapper.deleteStuClassByIds(ids);
    }

    /**
     * 删除班级信息信息
     * 
     * @param id 班级信息主键
     * @return 结果
     */
    @Override
    public int deleteStuClassById(Long id)
    {
        return stuClassMapper.deleteStuClassById(id);
    }

    @Override
    public List<StuDepartment> queryDepartment() {
        return stuDepartmentMapper.selectStuDepartmentList(new StuDepartment());
    }
}
