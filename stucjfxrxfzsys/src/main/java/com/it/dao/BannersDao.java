package com.it.dao;

import com.it.entity.Banners;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * (Banners)表数据库访问层
 *
 * @author makejava
 * @since 10-19 11:15:08
 */
public interface BannersDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Banners selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    List<Banners> selectPage(@Param("start") int start, @Param("limit") int limit);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Banners> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param banners 实例对象
     * @return 对象列表
     */
    List<Banners> selectList(Banners banners);

    /**
     * 新增数据
     *
     * @param banners 实例对象
     * @return 影响行数
     */
    int insert(Banners banners);

    /**
     * 批量新增
     *
     * @param bannerss 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Banners> bannerss);

    /**
     * 修改数据
     *
     * @param banners 实例对象
     * @return 影响行数
     */
    int update(Banners banners);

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


