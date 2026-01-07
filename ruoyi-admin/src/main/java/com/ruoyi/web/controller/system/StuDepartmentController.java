package com.ruoyi.web.controller.system;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.StuDepartment;
import com.ruoyi.system.service.IStuDepartmentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 院系信息Controller
 * 
 * @author ruoyi
 * @date 2026-01-06
 */
@RestController
@RequestMapping("/system/department")
public class StuDepartmentController extends BaseController
{
    @Autowired
    private IStuDepartmentService stuDepartmentService;

    /**
     * 查询院系信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:department:list')")
    @GetMapping("/list")
    public TableDataInfo list(StuDepartment stuDepartment)
    {
        startPage();
        List<StuDepartment> list = stuDepartmentService.selectStuDepartmentList(stuDepartment);
        return getDataTable(list);
    }

    /**
     * 导出院系信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:department:export')")
    @Log(title = "院系信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StuDepartment stuDepartment)
    {
        List<StuDepartment> list = stuDepartmentService.selectStuDepartmentList(stuDepartment);
        ExcelUtil<StuDepartment> util = new ExcelUtil<StuDepartment>(StuDepartment.class);
        util.exportExcel(response, list, "院系信息数据");
    }

    /**
     * 获取院系信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:department:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(stuDepartmentService.selectStuDepartmentById(id));
    }

    /**
     * 新增院系信息
     */
    @PreAuthorize("@ss.hasPermi('system:department:add')")
    @Log(title = "院系信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StuDepartment stuDepartment)
    {
        return toAjax(stuDepartmentService.insertStuDepartment(stuDepartment));
    }

    /**
     * 修改院系信息
     */
    @PreAuthorize("@ss.hasPermi('system:department:edit')")
    @Log(title = "院系信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StuDepartment stuDepartment)
    {
        return toAjax(stuDepartmentService.updateStuDepartment(stuDepartment));
    }

    /**
     * 删除院系信息
     */
    @PreAuthorize("@ss.hasPermi('system:department:remove')")
    @Log(title = "院系信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(stuDepartmentService.deleteStuDepartmentByIds(ids));
    }
}
