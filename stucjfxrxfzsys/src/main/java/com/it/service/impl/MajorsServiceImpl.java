package com.it.service.impl;

import com.it.entity.Majors;
import com.it.dao.MajorsDao;
import com.it.service.MajorsService;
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
 * (Majors表)服务实现类
 *
 * @author makejava
 * @since 08-25 15:45:22
 */
@Service("majorsService")
public class MajorsServiceImpl implements MajorsService {
    @Resource
    private MajorsDao majorsDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Majors selectById(Integer id) {
        return this.majorsDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Majors majors) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, majors));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Majors> getPageInfo(PageRequest pageRequest, Majors majors) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Majors> majorss = this.majorsDao.selectList(majors);
        return new PageInfo<>(majorss);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Majors> selectAll() {
        return this.majorsDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Majors> selectList(Majors majors) {
        return this.majorsDao.selectList(majors);
    }

    /**
     * 新增数据
     *
     * @param majors 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Majors majors) {
        return this.majorsDao.insert(majors);
    }

    /**
     * 批量新增
     *
     * @param majorss 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Majors> majorss) {
        return this.majorsDao.batchInsert(majorss);
    }

    /**
     * 修改数据
     *
     * @param majors 实例对象
     * @return 实例对象
     */
    @Override
    public Majors update(Majors majors) {
        this.majorsDao.update(majors);
        return this.selectById(majors.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.majorsDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.majorsDao.count();
    }
}


