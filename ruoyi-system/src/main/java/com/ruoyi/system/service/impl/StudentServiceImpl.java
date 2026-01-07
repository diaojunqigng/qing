package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.ruoyi.system.domain.StuClass;
import com.ruoyi.system.domain.StuDepartment;
import com.ruoyi.system.domain.vo.CLassTreeVo;
import com.ruoyi.system.domain.vo.StuClassVo;
import com.ruoyi.system.domain.vo.StudentVo;
import com.ruoyi.system.mapper.StuClassMapper;
import com.ruoyi.system.mapper.StuDepartmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.ConnectionUtils;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.StudentMapper;
import com.ruoyi.system.domain.Student;
import com.ruoyi.system.service.IStudentService;

/**
 * 学生信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-01-05
 */
@Service
public class StudentServiceImpl implements IStudentService 
{
    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private StuDepartmentMapper stuDepartmentMapper;

    @Autowired
    private StuClassMapper stuClassMapper;

    /**
     * 查询学生信息
     * 
     * @param id 学生信息主键
     * @return 学生信息
     */
    @Override
    public Student selectStudentById(Long id)
    {
        return studentMapper.selectStudentById(id);
    }

    /**
     * 查询学生信息列表
     * 
     * @param student 学生信息
     * @return 学生信息
     */
    @Override
    public List<StudentVo> selectStudentList(Student student)
    {
        return studentMapper.selectStudentList(student);
    }

    /**
     * 新增学生信息
     * 
     * @param student 学生信息
     * @return 结果
     */
    @Override
    public int insertStudent(Student student)
    {
        return studentMapper.insertStudent(student);
    }

    /**
     * 修改学生信息
     * 
     * @param student 学生信息
     * @return 结果
     */
    @Override
    public int updateStudent(Student student)
    {
        return studentMapper.updateStudent(student);
    }

    /**
     * 批量删除学生信息
     * 
     * @param ids 需要删除的学生信息主键
     * @return 结果
     */
    @Override
    public int deleteStudentByIds(Long[] ids)
    {
        return studentMapper.deleteStudentByIds(ids);
    }

    /**
     * 删除学生信息信息
     * 
     * @param id 学生信息主键
     * @return 结果
     */
    @Override
    public int deleteStudentById(Long id)
    {
        return studentMapper.deleteStudentById(id);
    }

    @Override
    public List<CLassTreeVo> queryClassTree() {

        List<CLassTreeVo> classList = new ArrayList<>();
        List<StuDepartment> depts = stuDepartmentMapper.selectStuDepartmentList(new StuDepartment());
        if(null != depts && depts.size() > 0){
            for(StuDepartment d : depts){
                CLassTreeVo vo = new CLassTreeVo();
                vo.setId(d.getId());
                vo.setLabel(d.getDepartmentName());
                StuClass params = new StuClass();
                params.setDepartmentId(d.getId());
                List<StuClassVo> classes = stuClassMapper.selectStuClassList(params);
                List<CLassTreeVo> cs = new ArrayList<>();
                if(null != classes && classes.size() > 0){
                    CLassTreeVo claVo = new CLassTreeVo();
                    for(StuClassVo s : classes){
                        claVo.setId(s.getId());
                        claVo.setLabel(s.getCalssName());
                        cs.add(claVo);
                    }
                }
                vo.setChildren(cs);
                classList.add(vo);
            }
        }
        return classList;
    }
}
