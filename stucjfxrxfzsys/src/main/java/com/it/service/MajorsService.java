package com.it.service;

import com.it.entity.Majors;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Majors)表服务接口
 *
 * @author makejava
 * @since 08-25 15:45:22
 */
public interface MajorsService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Majors selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Majors majors);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Majors> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param majors 实例对象
     * @return 对象列表
     */
    List<Majors> selectList(Majors majors);

    /**
     * 新增数据
     *
     * @param majors 实例对象
     * @return 影响行数
     */
    int insert(Majors majors);

    /**
     * 批量新增
     *
     * @param majorss 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Majors> majorss);

    /**
     * 修改数据
     *
     * @param majors 实例对象
     * @return 修改
     */
    Majors update(Majors majors);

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


