package com.it.service;

import com.it.entity.Courses;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Courses)表服务接口
 *
 * @author makejava
 * @since 08-25 16:12:43
 */
public interface CoursesService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Courses selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Courses courses);


    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Courses> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param courses 实例对象
     * @return 对象列表
     */
    List<Courses> selectList(Courses courses);

    /**
     * 新增数据
     *
     * @param courses 实例对象
     * @return 影响行数
     */
    int insert(Courses courses);

    /**
     * 批量新增
     *
     * @param coursess 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Courses> coursess);

    /**
     * 修改数据
     *
     * @param courses 实例对象
     * @return 修改
     */
    Courses update(Courses courses);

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


