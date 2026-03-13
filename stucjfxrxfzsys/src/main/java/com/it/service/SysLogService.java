package com.it.service;

import com.it.entity.SysLog;

import java.util.List;
import java.util.Map;

import com.it.common.page.PageResult;

/**
 * (SysLog)表服务接口
 *
 * @author makejava
 * @since 12-04 10:44:31
 */
public interface SysLogService {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    SysLog selectById(Integer id);

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    PageResult selectPage(int start, int limit, SysLog sysLog);

    /**
     * 查询全部
     *
     * @return 对象列表
     */
    List<SysLog> selectAll();

    /**
     * 通过实体作为筛选条件查询
     *
     * @param sysLog 实例对象
     * @return 对象列表
     */
    List<SysLog> selectList(SysLog sysLog);

    /**
     * 新增数据
     *
     * @param sysLog 实例对象
     * @return 影响行数
     */
    int insert(SysLog sysLog);

    /**
     * 批量新增
     *
     * @param sysLogs 实例对象的集合
     * @return 影响行数
     */
    int batchInsert(List<SysLog> sysLogs);

    /**
     * 修改数据
     *
     * @param sysLog 实例对象
     * @return 修改
     */
    SysLog update(SysLog sysLog);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 影响行数
     */
    int deleteById(Integer id);
    int deleteAll();
    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    int count();
}


