<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="班级名称" prop="calssName">
        <el-input
          v-model="queryParams.calssName"
          placeholder="请输入班级名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="班级编号" prop="classNo">
        <el-input
          v-model="queryParams.classNo"
          placeholder="请输入班级编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="负责人" prop="classLeader">
        <el-input
          v-model="queryParams.classLeader"
          placeholder="请输入负责人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系方式" prop="classLeaderPhone">
        <el-input
          v-model="queryParams.classLeaderPhone"
          placeholder="请输入联系方式"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所属院系" prop="departmentId">
        <el-input
          v-model="queryParams.departmentId"
          placeholder="请输入所属院系"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:class:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:class:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:class:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:class:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="classList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="班级主键" align="center" prop="id" />
      <el-table-column label="班级名称" align="center" prop="calssName" />
      <el-table-column label="班级编号" align="center" prop="classNo" />
      <el-table-column label="负责人" align="center" prop="classLeader" />
      <el-table-column label="联系方式" align="center" prop="classLeaderPhone" />
      <el-table-column label="所属院系" align="center" prop="departmentName" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:class:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:class:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改班级信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="班级名称" prop="calssName">
          <el-input v-model="form.calssName" placeholder="请输入班级名称" />
        </el-form-item>
        <el-form-item label="班级编号" prop="classNo">
          <el-input v-model="form.classNo" placeholder="请输入班级编号" />
        </el-form-item>
        <el-form-item label="负责人" prop="classLeader">
          <el-input v-model="form.classLeader" placeholder="请输入班级负责人" />
        </el-form-item>
        <el-form-item label="联系方式" prop="classLeaderPhone">
          <el-input v-model="form.classLeaderPhone" placeholder="请输入联系方式" />
        </el-form-item>
        <el-form-item label="所属院系" prop="departmentId">
<!--          <el-input v-model="form.departmentId" placeholder="请输入所属院系" />-->
          <el-select v-model="form.departmentId" placeholder="请选择院系">
            <el-option
              v-for="dept in depts"
              :key="dept.id"
              :label="dept.departmentName"
              :value="dept.id"
            />
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listClass, getClass, delClass, addClass, updateClass, queryDepartment} from "@/api/system/class"

export default {
  name: "Class",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 班级信息表格数据
      classList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        calssName: null,
        classNo: null,
        classLeader: null,
        classLeaderPhone: null,
        departmentId: null
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        classNo: [
          { required: true, message: "班级编号不能为空", trigger: "blur" },
          { min: 1, max: 20, message: '班级编号长度必须介于 1 和 20 之间', trigger: 'blur' }
        ],
        calssName: [
          { required: true, message: "班级名称不能为空", trigger: "blur" }
        ],
        classLeader: [
          { required: true, message: "班级负责人不能为空", trigger: "blur" }
        ],
        classLeaderPhone: [
          { required: true, message: "联系方式不能为空", trigger: "blur" },
          {
            pattern: /^1[3|4|5|6|7|8|9][0-9]\d{8}$/,
            message: "请输入正确的手机号码",
            trigger: "blur"
          }
        ]
      },
      depts:[
        {
          id:1,
          departmentName: '计算机'
        },
        {
          id:2,
          departmentName: '数学'
        },
      ]
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** 查询班级信息列表 */
    getList() {
      this.loading = true
      listClass(this.queryParams).then(response => {
        this.classList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // 取消按钮
    cancel() {
      this.open = false
      this.reset()
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        calssName: null,
        classNo: null,
        classLeader: null,
        classLeaderPhone: null,
        departmentId: null
      }
      this.resetForm("form")
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      queryDepartment().then(response => {
        this.depts = response.data
      })
      this.reset()
      this.open = true
      this.title = "添加班级信息"
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      queryDepartment().then(response => {
        this.depts = response.data
      })
      this.reset()
      const id = row.id || this.ids
      getClass(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改班级信息"
      })
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateClass(this.form).then(response => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addClass(this.form).then(response => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('是否确认删除班级信息编号为"' + ids + '"的数据项？').then(function() {
        return delClass(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('system/class/export', {
        ...this.queryParams
      }, `class_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
