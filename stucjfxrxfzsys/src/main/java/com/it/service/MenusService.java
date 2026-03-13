package com.it.service;

import com.it.entity.Menus;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;
import com.it.entity.Sysuser;

/**
 * (Menus)表服务接口
 *
 * @author makejava
 * @since 07-22 14:24:13
 */
public interface MenusService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Menus selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Menus menus);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Menus> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param menus 实例对象
     * @return 对象列表
     */
    List<Menus> selectList(Menus menus);

    /**
     * 新增数据
     *
     * @param menus 实例对象
     * @return 影响行数
     */
    int insert(Menus menus);

    /**
     * 批量新增
     *
     * @param menuss 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Menus> menuss);

    /**
     * 修改数据
     *
     * @param menus 实例对象
     * @return 修改
     */
    Menus update(Menus menus);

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
     * 根据权限ID查询
     * @param sysuser
     * @return
     */
    List<Menus> selectMenuByRole(Sysuser sysuser);

    String test123(Sysuser sysuser);
}


