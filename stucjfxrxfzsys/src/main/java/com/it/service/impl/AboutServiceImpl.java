package com.it.service.impl;

import com.it.entity.About;
import com.it.dao.AboutDao;
import com.it.service.AboutService;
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
 * (About表)服务实现类
 *
 * @author makejava
 * @since 11-01 22:26:14
 */
@Service("aboutService")
public class AboutServiceImpl implements AboutService {
    @Resource
    private AboutDao aboutDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public About selectById(Integer id) {
        return this.aboutDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, About about) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, about));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<About> getPageInfo(PageRequest pageRequest, About about) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<About> abouts = this.aboutDao.selectList(about);
        return new PageInfo<>(abouts);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<About> selectAll() {
        return this.aboutDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<About> selectList(About about) {
        return this.aboutDao.selectList(about);
    }

    /**
     * 新增数据
     *
     * @param about 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(About about) {
        return this.aboutDao.insert(about);
    }

    /**
     * 批量新增
     *
     * @param abouts 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<About> abouts) {
        return this.aboutDao.batchInsert(abouts);
    }

    /**
     * 修改数据
     *
     * @param about 实例对象
     * @return 实例对象
     */
    @Override
    public About update(About about) {
        this.aboutDao.update(about);
        return this.selectById(about.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.aboutDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.aboutDao.count();
    }
}


