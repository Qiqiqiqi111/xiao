package com.it.service.impl;

import com.it.entity.Jbtimu;
import com.it.dao.JbtimuDao;
import com.it.service.JbtimuService;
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
 * (Jbtimu表)服务实现类
 *
 * @author makejava
 * @since
 */
@Service("jbtimuService")
public class JbtimuServiceImpl implements JbtimuService {
    @Resource
    private JbtimuDao jbtimuDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Jbtimu selectById(Integer id) {
        return this.jbtimuDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Jbtimu jbtimu) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, jbtimu));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Jbtimu> getPageInfo(PageRequest pageRequest, Jbtimu jbtimu) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Jbtimu> jbtimus = this.jbtimuDao.selectList(jbtimu);
        return new PageInfo<>(jbtimus);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Jbtimu> selectAll() {
        return this.jbtimuDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Jbtimu> selectList(Jbtimu jbtimu) {
        return this.jbtimuDao.selectList(jbtimu);
    }

    /**
     * 新增数据
     *
     * @param jbtimu 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Jbtimu jbtimu) {
        return this.jbtimuDao.insert(jbtimu);
    }

    /**
     * 批量新增
     *
     * @param jbtimus 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Jbtimu> jbtimus) {
        return this.jbtimuDao.batchInsert(jbtimus);
    }

    /**
     * 修改数据
     *
     * @param jbtimu 实例对象
     * @return 实例对象
     */
    @Override
    public Jbtimu update(Jbtimu jbtimu) {
        this.jbtimuDao.update(jbtimu);
        return this.selectById(jbtimu.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.jbtimuDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.jbtimuDao.count();
    }
}


