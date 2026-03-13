package com.it.service;

import com.it.entity.Courseszsd;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Courseszsd)表服务接口
 *
 * @author makejava
 * @since
 */
public interface CourseszsdService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Courseszsd selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Courseszsd courseszsd);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Courseszsd> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param courseszsd 实例对象
     * @return 对象列表
     */
    List<Courseszsd> selectList(Courseszsd courseszsd);

    /**
     * 新增数据
     *
     * @param courseszsd 实例对象
     * @return 影响行数
     */
    int insert(Courseszsd courseszsd);

    /**
     * 批量新增
     *
     * @param courseszsds 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Courseszsd> courseszsds);

    /**
     * 修改数据
     *
     * @param courseszsd 实例对象
     * @return 修改
     */
    Courseszsd update(Courseszsd courseszsd);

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


