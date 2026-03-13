package com.it.dao;

import com.it.entity.Courseszsd;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * (Courseszsd)表数据库访问层
 *
 * @author makejava
 * @since
 */
public interface CourseszsdDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Courseszsd selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    List<Courseszsd> selectPage(@Param("start") int start, @Param("limit") int limit);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Courseszsd> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param courseszsd 实例对象
     * @return 对象列表
     */
    List<Courseszsd> selectList(Courseszsd courseszsd);

    /**
     * 新增数据
     *
     * @param courseszsd 实例对象
     * @return 影响行数
     */
    int insert(Courseszsd courseszsd);

    /**
     * 批量新增
     *
     * @param courseszsds 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Courseszsd> courseszsds);

    /**
     * 修改数据
     *
     * @param courseszsd 实例对象
     * @return 影响行数
     */
    int update(Courseszsd courseszsd);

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


