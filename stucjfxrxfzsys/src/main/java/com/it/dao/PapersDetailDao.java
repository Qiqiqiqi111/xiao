package com.it.dao;

import com.it.entity.PapersDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * (PapersDetail)表数据库访问层
 *
 * @author makejava
 * @since 11-30 14:50:20
 */
public interface PapersDetailDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    PapersDetail selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    List<PapersDetail> selectPage(@Param("start") int start, @Param("limit") int limit);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<PapersDetail> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param papersDetail 实例对象
     * @return 对象列表
     */
    List<PapersDetail> selectList(PapersDetail papersDetail);

    /**
     * 新增数据
     *
     * @param papersDetail 实例对象
     * @return 影响行数
     */
    int insert(PapersDetail papersDetail);

    /**
     * 批量新增
     *
     * @param papersDetails 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<PapersDetail> papersDetails);

    /**
     * 修改数据
     *
     * @param papersDetail 实例对象
     * @return 影响行数
     */
    int update(PapersDetail papersDetail);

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


