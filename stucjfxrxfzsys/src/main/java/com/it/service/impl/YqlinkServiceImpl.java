package com.it.service.impl;

import com.it.entity.Yqlink;
import com.it.dao.YqlinkDao;
import com.it.service.YqlinkService;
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
 * (Yqlink表)服务实现类
 *
 * @author makejava
 * @since 11-02 12:20:13
 */
@Service("yqlinkService")
public class YqlinkServiceImpl implements YqlinkService {
    @Resource
    private YqlinkDao yqlinkDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Yqlink selectById(Integer id) {
        return this.yqlinkDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Yqlink yqlink) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, yqlink));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Yqlink> getPageInfo(PageRequest pageRequest, Yqlink yqlink) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Yqlink> yqlinks = this.yqlinkDao.selectList(yqlink);
        return new PageInfo<>(yqlinks);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Yqlink> selectAll() {
        return this.yqlinkDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Yqlink> selectList(Yqlink yqlink) {
        return this.yqlinkDao.selectList(yqlink);
    }

    /**
     * 新增数据
     *
     * @param yqlink 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Yqlink yqlink) {
        return this.yqlinkDao.insert(yqlink);
    }

    /**
     * 批量新增
     *
     * @param yqlinks 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Yqlink> yqlinks) {
        return this.yqlinkDao.batchInsert(yqlinks);
    }

    /**
     * 修改数据
     *
     * @param yqlink 实例对象
     * @return 实例对象
     */
    @Override
    public Yqlink update(Yqlink yqlink) {
        this.yqlinkDao.update(yqlink);
        return this.selectById(yqlink.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.yqlinkDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.yqlinkDao.count();
    }
}


