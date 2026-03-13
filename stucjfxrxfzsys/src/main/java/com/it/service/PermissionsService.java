package com.it.service;

import com.it.entity.MenusJson;
import com.it.entity.Permissions;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Permissions)表服务接口
 *
 * @author makejava
 * @since 07-27 15:56:53
 */
public interface PermissionsService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Permissions selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Permissions permissions);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Permissions> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param permissions 实例对象
     * @return 对象列表
     */
    List<Permissions> selectList(Permissions permissions);

    /**
     * 新增数据
     *
     * @param permissions 实例对象
     * @return 影响行数
     */
    int insert(Permissions permissions);

    /**
     * 批量新增
     *
     * @param permissionss 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Permissions> permissionss);

    /**
     * 修改数据
     *
     * @param permissions 实例对象
     * @return 修改
     */
    Permissions update(Permissions permissions);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    int count();

    /**
     * 预览角色权限
     * @param roleid
     * @return
     */
    List<MenusJson> getAuthorizeByRoleid(int roleid);

    int roleAuthorization(int roleid,String jsonStr);
}


