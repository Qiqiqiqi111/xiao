package com.it.dao;

import com.it.entity.Sysuser;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * (Sysuser)表数据库访问层
 *
 * @author makejava
 * @since 07-21 10:19:19
 */
public interface SysuserDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Sysuser selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    List<Sysuser> selectPage(@Param("start") int start, @Param("limit") int limit);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Sysuser> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param sysuser 实例对象
     * @return 对象列表
     */
    List<Sysuser> selectList(Sysuser sysuser);

    /**
     * 新增数据
     *
     * @param sysuser 实例对象
     * @return 影响行数
     */
    int insert(Sysuser sysuser);

    /**
     * 批量新增
     *
     * @param sysusers 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Sysuser> sysusers);

    /**
     * 修改数据
     *
     * @param sysuser 实例对象
     * @return 影响行数
     */
    int update(Sysuser sysuser);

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


