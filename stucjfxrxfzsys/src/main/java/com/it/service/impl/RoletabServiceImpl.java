package com.it.service.impl;

import com.it.entity.Roletab;
import com.it.dao.RoletabDao;
import com.it.service.RoletabService;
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
 * (Roletab表)服务实现类
 *
 * @author makejava
 * @since 07-22 09:20:48
 */
@Service("roletabService")
public class RoletabServiceImpl implements RoletabService {
    @Resource
    private RoletabDao roletabDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Roletab selectById(Integer id) {
        return this.roletabDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Roletab roletab) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, roletab));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Roletab> getPageInfo(PageRequest pageRequest, Roletab roletab) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Roletab> roletabs = this.roletabDao.selectList(roletab);
        return new PageInfo<>(roletabs);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Roletab> selectAll() {
        return this.roletabDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Roletab> selectList(Roletab roletab) {
        return this.roletabDao.selectList(roletab);
    }

    /**
     * 新增数据
     *
     * @param roletab 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Roletab roletab) {
        return this.roletabDao.insert(roletab);
    }

    /**
     * 批量新增
     *
     * @param roletabs 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Roletab> roletabs) {
        return this.roletabDao.batchInsert(roletabs);
    }

    /**
     * 修改数据
     *
     * @param roletab 实例对象
     * @return 实例对象
     */
    @Override
    public Roletab update(Roletab roletab) {
        this.roletabDao.update(roletab);
        return this.selectById(roletab.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.roletabDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.roletabDao.count();
    }
}


