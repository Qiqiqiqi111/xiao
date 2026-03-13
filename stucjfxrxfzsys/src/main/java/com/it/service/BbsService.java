package com.it.service;

import com.it.entity.Bbs;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (Bbs)表服务接口
 *
 * @author makejava
 * @since 11-04 17:39:19
 */
public interface BbsService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Bbs selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, Bbs bbs);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Bbs> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param bbs 实例对象
     * @return 对象列表
     */
    List<Bbs> selectList(Bbs bbs);

    /**
     * 新增数据
     *
     * @param bbs 实例对象
     * @return 影响行数
     */
    int insert(Bbs bbs);

    /**
     * 批量新增
     *
     * @param bbss 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Bbs> bbss);

    /**
     * 修改数据
     *
     * @param bbs 实例对象
     * @return 修改
     */
    Bbs update(Bbs bbs);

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
     * 热门查询
     *
     * @return 影响行数
     */
    List<Bbs> selectHotBbbsList();

}


