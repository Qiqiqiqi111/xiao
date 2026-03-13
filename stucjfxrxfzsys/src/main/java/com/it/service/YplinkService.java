package com.it.service;

import com.it.entity.Yplink;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Yplink)表服务接口
 *
 * @author makejava
 * @since 11-02 12:07:21
 */
public interface YplinkService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Yplink selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Yplink yplink);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Yplink> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param yplink 实例对象
     * @return 对象列表
     */
    List<Yplink> selectList(Yplink yplink);

    /**
     * 新增数据
     *
     * @param yplink 实例对象
     * @return 影响行数
     */
    int insert(Yplink yplink);

    /**
     * 批量新增
     *
     * @param yplinks 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Yplink> yplinks);

    /**
     * 修改数据
     *
     * @param yplink 实例对象
     * @return 修改
     */
    Yplink update(Yplink yplink);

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
}


