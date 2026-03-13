package com.it.service;

import com.it.entity.Actionrecord;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Actionrecord)表服务接口
 *
 * @author makejava
 * @since 11-04 13:30:33
 */
public interface ActionrecordService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Actionrecord selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Actionrecord actionrecord);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Actionrecord> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param actionrecord 实例对象
     * @return 对象列表
     */
    List<Actionrecord> selectList(Actionrecord actionrecord);

    /**
     * 新增数据
     *
     * @param actionrecord 实例对象
     * @return 影响行数
     */
    int insert(Actionrecord actionrecord);

    /**
     * 批量新增
     *
     * @param actionrecords 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Actionrecord> actionrecords);

    /**
     * 修改数据
     *
     * @param actionrecord 实例对象
     * @return 修改
     */
    Actionrecord update(Actionrecord actionrecord);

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
     * 收藏排行
     * @return
     */
    List<Actionrecord> favCountPhList();



    List<Actionrecord> kcPhList();
}


