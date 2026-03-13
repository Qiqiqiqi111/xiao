package com.it.service;

import com.it.entity.Coursewares;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;
import com.it.entity.Member;

/**
 * (Coursewares)表服务接口
 *
 * @author makejava
 * @since 08-26 14:34:40
 */
public interface CoursewaresService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Coursewares selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Coursewares coursewares);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Coursewares> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param coursewares 实例对象
     * @return 对象列表
     */
    List<Coursewares> selectList(Coursewares coursewares);

    /**
     * 新增数据
     *
     * @param coursewares 实例对象
     * @return 影响行数
     */
    int insert(Coursewares coursewares);

    /**
     * 批量新增
     *
     * @param coursewaress 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Coursewares> coursewaress);

    /**
     * 修改数据
     *
     * @param coursewares 实例对象
     * @return 修改
     */
    Coursewares update(Coursewares coursewares);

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
     * 分页查询 通过专业查询作业
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPageByMajorid(int start, int limit, Coursewares coursewares,Member member);



    List<Member> selectTaskWCQK(Member member);
}


