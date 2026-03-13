package com.it.service;

import com.it.entity.ExamDetail;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (ExamDetail)表服务接口
 *
 * @author makejava
 * @since 12-03 13:11:35
 */
public interface ExamDetailService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    ExamDetail selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, ExamDetail examDetail);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<ExamDetail> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param examDetail 实例对象
     * @return 对象列表
     */
    List<ExamDetail> selectList(ExamDetail examDetail);

    /**
     * 新增数据
     *
     * @param examDetail 实例对象
     * @return 影响行数
     */
    int insert(ExamDetail examDetail);

    /**
     * 批量新增
     *
     * @param examDetails 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<ExamDetail> examDetails);

    /**
     * 修改数据
     *
     * @param examDetail 实例对象
     * @return 修改
     */
    ExamDetail update(ExamDetail examDetail);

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


