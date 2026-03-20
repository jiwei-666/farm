# Farm管理系统

## 项目概述
Farm管理系统是一个基于Spring Boot的后台管理系统，采用微服务架构设计，包含公共模块、主启动模块和系统模块。

## 项目结构

```
farm/
├── farm_common/              # 公共模块
│   └── 提供统一的异常处理、结果返回、工具类等通用功能
├── farm_main/                # 主启动模块
│   └── 应用入口，整合各模块
└── farm_system/              # 系统模块
    ├── controller/           # 控制器层
    ├── service/              # 业务逻辑层
    ├── mapper/               # 数据访问层
    ├── entity/               # 实体类
    └── security/             # 安全配置
```

## 技术栈
- Spring Boot
- MyBatis-Plus
- Spring Security
- JWT认证
- MySQL

## 功能模块

### 已完成功能

#### 1. 用户管理模块 (UserController)
- ✓ 分页查询用户列表
- ✓ 根据ID查询用户详情
- ✓ 新增用户
- ✓ 修改用户信息
- ✓ 重置用户密码
- ✓ 修改用户状态
- ✓ 删除用户
- ✓ 分配角色给用户

#### 2. 角色管理模块 (RoleController)
- ✓ 分页查询角色列表
- ✓ 根据ID查询角色详情
- ✓ 新增角色
- ✓ 修改角色
- ✓ 删除角色
- ✓ 修改角色状态
- ✓ 分配权限给角色
- ✓ 获取角色下拉列表
- ✓ 查询已分配该角色的用户
- ✓ 查询未分配该角色的用户
- ✓ 批量分配/取消分配用户角色

#### 3. 权限管理模块 (PermissionController)
- ✓ 权限相关功能

#### 4. 个人信息模块 (PersonalController)
- ✓ 修改个人信息
- ✓ 修改密码

#### 5. 验证码模块 (CaptchaController)
- ✓ 获取验证码

#### 6. 字典类型管理模块 (DictTypeController) - 新增
- ✓ 分页查询字典类型
- ✓ 根据ID查询字典类型详情
- ✓ 新增字典类型
- ✓ 修改字典类型
- ✓ 删除字典类型

#### 7. 字典数据管理模块 (DictDataController) - 新增
- ✓ 分页查询字典数据
- ✓ 根据ID查询字典数据详情
- ✓ 根据字典类型查询字典数据信息
- ✓ 新增字典数据
- ✓ 修改字典数据
- ✓ 删除字典数据

## 数据库设计

### 数据库表结构

#### 1. 用户表 (sys_user)
- user_id: 用户ID（主键，自增）
- user_name: 用户账号
- nick_name: 用户昵称
- email: 用户邮箱
- phonenumber: 手机号码
- sex: 用户性别（0男 1女 2未知）
- avatar: 头像地址
- password: 密码
- status: 账号状态（0正常 1停用）
- login_ip: 最后登录IP
- login_date: 最后登录时间
- pwd_update_date: 密码最后更新时间
- create_by: 创建者
- create_time: 创建时间
- update_by: 更新者
- update_time: 更新时间
- remark: 备注

#### 2. 角色表 (sys_role)
- role_id: 角色ID（主键，自增）
- role_name: 角色名称
- role_sort: 显示顺序
- status: 角色状态（0正常 1停用）
- create_by: 创建者
- create_time: 创建时间
- update_by: 更新者
- update_time: 更新时间
- remark: 备注

#### 3. 权限表 (sys_permission)
- permission_id: 权限ID（主键，自增）
- permission_name: 权限名称
- 其他权限相关字段

#### 4. 字典类型表 (sys_dict_type)
- dict_id: 字典主键（主键，自增）
- dict_name: 字典名称
- status: 状态（0正常 1停用）
- create_by: 创建者
- create_time: 创建时间
- update_by: 更新者
- update_time: 更新时间
- remark: 备注

#### 5. 字典数据表 (sys_dict_data)
- dict_code: 字典编码（主键，自增）
- dict_sort: 字典排序
- dict_label: 字典标签
- dict_value: 字典数值
- dict_type: 字典类型id
- is_default: 是否默认（Y是 N否）
- status: 状态（0正常 1停用）
- create_by: 创建者
- create_time: 创建时间
- update_by: 更新者
- update_time: 更新时间
- remark: 备注

### 关联表
- sys_user_role: 用户角色关联表
- sys_role_permission: 角色权限关联表

## 开发计划

### 待完成功能
- [ ] 进一步完善业务逻辑
- [ ] 添加更多业务模块
- [ ] 优化性能
- [ ] 增强安全机制
- [ ] 完善单元测试

## 当前进度
- ✅ 项目基础架构搭建完成
- ✅ 用户管理模块完成
- ✅ 角色管理模块完成
- ✅ 权限管理模块完成
- ✅ 个人信息模块完成
- ✅ 字典类型管理模块完成（本次新增）
- ✅ 字典数据管理模块完成（本次新增）

## 最近更新
- 新增字典类型管理模块，包含字典类型的CRUD操作
- 新增字典数据管理模块，包含字典数据的CRUD操作
- 新增字典数据的字典类型查询功能
- 更新CodeEnum错误码枚举类，新增字典相关错误码

