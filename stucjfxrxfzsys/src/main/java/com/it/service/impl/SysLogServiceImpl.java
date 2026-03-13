package com.it.service.impl;

import com.it.entity.SysLog;
import com.it.dao.SysLogDao;
import com.it.service.SysLogService;
import org.springframework.stereotype.Service;
import com.it.common.page.PageResult;
import com.it.common.page.PageRequest;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.it.common.util.PageUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * (SysLog表)服务实现类
 *
 * @author makejava
 * @since 12-04 10:44:31
 */
@Service("sysLogService")
public class SysLogServiceImpl implements SysLogService {
    @Resource
    private SysLogDao sysLogDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public SysLog selectById(Integer id) {
        return this.sysLogDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, SysLog sysLog) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, sysLog));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<SysLog> getPageInfo(PageRequest pageRequest, SysLog sysLog) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<SysLog> sysLogs = this.sysLogDao.selectList(sysLog);
        return new PageInfo<>(sysLogs);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<SysLog> selectAll() {
        return this.sysLogDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<SysLog> selectList(SysLog sysLog) {
        return this.sysLogDao.selectList(sysLog);
    }

    /**
     * 新增数据
     *
     * @param sysLog 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(SysLog sysLog) {
        return this.sysLogDao.insert(sysLog);
    }

    /**
     * 批量新增
     *
     * @param sysLogs 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<SysLog> sysLogs) {
        return this.sysLogDao.batchInsert(sysLogs);
    }

    /**
     * 修改数据
     *
     * @param sysLog 实例对象
     * @return 实例对象
     */
    @Override
    public SysLog update(SysLog sysLog) {
        this.sysLogDao.update(sysLog);
        return this.selectById(sysLog.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.sysLogDao.deleteById(id);
    }

    @Override
    public int deleteAll() {
        return this.sysLogDao.deleteAll();
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.sysLogDao.count();
    }
}


