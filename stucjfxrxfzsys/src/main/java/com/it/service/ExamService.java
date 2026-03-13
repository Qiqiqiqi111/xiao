package com.it.service;

import com.it.entity.Exam;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Exam)表服务接口
 *
 * @author makejava
 * @since 12-03 13:11:35
 */
public interface ExamService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Exam selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Exam exam);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Exam> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param exam 实例对象
     * @return 对象列表
     */
    List<Exam> selectList(Exam exam);

    /**
     * 新增数据
     *
     * @param exam 实例对象
     * @return 影响行数
     */
    int insert(Exam exam);

    /**
     * 批量新增
     *
     * @param exams 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Exam> exams);

    /**
     * 修改数据
     *
     * @param exam 实例对象
     * @return 修改
     */
    Exam update(Exam exam);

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

    int examPg(Exam exam);
}


