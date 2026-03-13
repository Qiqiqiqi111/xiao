package com.it.dao;

import com.it.entity.Yqlink;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * (Yqlink)表数据库访问层
 *
 * @author makejava
 * @since 11-02 12:20:12
 */
public interface YqlinkDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Yqlink selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    List<Yqlink> selectPage(@Param("start") int start, @Param("limit") int limit);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Yqlink> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param yqlink 实例对象
     * @return 对象列表
     */
    List<Yqlink> selectList(Yqlink yqlink);

    /**
     * 新增数据
     *
     * @param yqlink 实例对象
     * @return 影响行数
     */
    int insert(Yqlink yqlink);

    /**
     * 批量新增
     *
     * @param yqlinks 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Yqlink> yqlinks);

    /**
     * 修改数据
     *
     * @param yqlink 实例对象
     * @return 影响行数
     */
    int update(Yqlink yqlink);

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


