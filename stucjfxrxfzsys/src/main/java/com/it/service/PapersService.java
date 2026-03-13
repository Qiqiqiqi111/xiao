package com.it.service;

import com.it.entity.Member;
import com.it.entity.Papers;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Papers)表服务接口
 *
 * @author makejava
 * @since 11-30 13:04:08
 */
public interface PapersService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Papers selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Papers papers);
    PageResult selectPapersByMajorid(int start, int limit, Papers papers, Member member);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Papers> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param papers 实例对象
     * @return 对象列表
     */
    List<Papers> selectList(Papers papers);

    /**
     * 新增数据
     *
     * @param papers 实例对象
     * @return 影响行数
     */
    int insert(Papers papers);
    int insertForSD(Papers papers);

    /**
     * 批量新增
     *
     * @param paperss 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Papers> paperss);

    /**
     * 修改数据
     *
     * @param papers 实例对象
     * @return 修改
     */
    Papers update(Papers papers);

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


