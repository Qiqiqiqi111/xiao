package com.it.service;

import com.it.entity.PapersDetail;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (PapersDetail)表服务接口
 *
 * @author makejava
 * @since 11-30 14:50:22
 */
public interface PapersDetailService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    PapersDetail selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, PapersDetail papersDetail);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<PapersDetail> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param papersDetail 实例对象
     * @return 对象列表
     */
    List<PapersDetail> selectList(PapersDetail papersDetail);

    /**
     * 新增数据
     *
     * @param papersDetail 实例对象
     * @return 影响行数
     */
    int insert(PapersDetail papersDetail);

    /**
     * 批量新增
     *
     * @param papersDetails 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<PapersDetail> papersDetails);

    /**
     * 修改数据
     *
     * @param papersDetail 实例对象
     * @return 修改
     */
    PapersDetail update(PapersDetail papersDetail);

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


