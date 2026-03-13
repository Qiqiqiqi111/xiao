package com.it.dao;

import com.it.entity.Questions;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * (Questions)表数据库访问层
 *
 * @author makejava
 * @since 11-26 22:56:12
 */
public interface QuestionsDao {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    Questions selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    List<Questions> selectPage(@Param("start") int start, @Param("limit") int limit);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<Questions> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param questions 实例对象
     * @return 对象列表
     */
    List<Questions> selectList(Questions questions);

    /**
     * 新增数据
     *
     * @param questions 实例对象
     * @return 影响行数
     */
    int insert(Questions questions);

    /**
     * 批量新增
     *
     * @param questionss 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<Questions> questionss);

    /**
     * 修改数据
     *
     * @param questions 实例对象
     * @return 影响行数
     */
    int update(Questions questions);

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
    List<Questions> selectByPaper(Questions questions);

}


