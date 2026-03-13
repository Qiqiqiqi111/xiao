package com.it.dao;

import com.it.entity.About;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * (About)表数据库访问层
 *
 * @author makejava
 * @since 11-01 22:26:13
 */
public interface AboutDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    About selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    List<About> selectPage(@Param("start") int start, @Param("limit") int limit);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<About> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param about 实例对象
     * @return 对象列表
     */
    List<About> selectList(About about);

    /**
     * 新增数据
     *
     * @param about 实例对象
     * @return 影响行数
     */
    int insert(About about);

    /**
     * 批量新增
     *
     * @param abouts 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<About> abouts);

    /**
     * 修改数据
     *
     * @param about 实例对象
     * @return 影响行数
     */
    int update(About about);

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


