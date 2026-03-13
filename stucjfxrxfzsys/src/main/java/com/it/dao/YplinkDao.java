package com.it.dao;

import com.it.entity.Yplink;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * (Yplink)表数据库访问层
 *
 * @author makejava
 * @since 11-02 12:07:20
 */
public interface YplinkDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Yplink selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    List<Yplink> selectPage(@Param("start") int start, @Param("limit") int limit);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Yplink> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param yplink 实例对象
     * @return 对象列表
     */
    List<Yplink> selectList(Yplink yplink);

    /**
     * 新增数据
     *
     * @param yplink 实例对象
     * @return 影响行数
     */
    int insert(Yplink yplink);

    /**
     * 批量新增
     *
     * @param yplinks 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Yplink> yplinks);

    /**
     * 修改数据
     *
     * @param yplink 实例对象
     * @return 影响行数
     */
    int update(Yplink yplink);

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


