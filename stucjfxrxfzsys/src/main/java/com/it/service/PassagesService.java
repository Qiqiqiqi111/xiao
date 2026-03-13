package com.it.service;

import com.it.entity.Passages;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Passages)表服务接口
 *
 * @author makejava
 * @since 11-05 18:19:37
 */
public interface PassagesService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Passages selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Passages passages);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Passages> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param passages 实例对象
     * @return 对象列表
     */
    List<Passages> selectList(Passages passages);

    /**
     * 新增数据
     *
     * @param passages 实例对象
     * @return 影响行数
     */
    int insert(Passages passages);

    /**
     * 批量新增
     *
     * @param passagess 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Passages> passagess);

    /**
     * 修改数据
     *
     * @param passages 实例对象
     * @return 修改
     */
    Passages update(Passages passages);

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


