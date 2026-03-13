package com.it.service;

import com.it.entity.Questions;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Questions)表服务接口
 *
 * @author makejava
 * @since 11-26 22:56:13
 */
public interface QuestionsService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Questions selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Questions questions);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Questions> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param questions 实例对象
     * @return 对象列表
     */
    List<Questions> selectList(Questions questions);

    /**
     * 新增数据
     *
     * @param questions 实例对象
     * @return 影响行数
     */
    int insert(Questions questions);
    int insertPDT(Questions questions);
    int insertJDT(Questions questions);
    /**
     * 批量新增
     *
     * @param questionss 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Questions> questionss);

    /**
     * 修改数据
     *
     * @param questions 实例对象
     * @return 修改
     */
    Questions update(Questions questions);
    Questions updatePDT(Questions questions);
    Questions updateJDT(Questions questions);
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

    List<Questions> selectByPaper(Questions questions);
}


