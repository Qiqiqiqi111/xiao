package com.it.service.impl;

import com.it.entity.PapersDetail;
import com.it.dao.PapersDetailDao;
import com.it.service.PapersDetailService;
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
 * (PapersDetail表)服务实现类
 *
 * @author makejava
 * @since 11-30 14:50:22
 */
@Service("papersDetailService")
public class PapersDetailServiceImpl implements PapersDetailService {
    @Resource
    private PapersDetailDao papersDetailDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public PapersDetail selectById(Integer id) {
        return this.papersDetailDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, PapersDetail papersDetail) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, papersDetail));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<PapersDetail> getPageInfo(PageRequest pageRequest, PapersDetail papersDetail) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<PapersDetail> papersDetails = this.papersDetailDao.selectList(papersDetail);
        return new PageInfo<>(papersDetails);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<PapersDetail> selectAll() {
        return this.papersDetailDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<PapersDetail> selectList(PapersDetail papersDetail) {
        return this.papersDetailDao.selectList(papersDetail);
    }

    /**
     * 新增数据
     *
     * @param papersDetail 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(PapersDetail papersDetail) {
        return this.papersDetailDao.insert(papersDetail);
    }

    /**
     * 批量新增
     *
     * @param papersDetails 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<PapersDetail> papersDetails) {
        return this.papersDetailDao.batchInsert(papersDetails);
    }

    /**
     * 修改数据
     *
     * @param papersDetail 实例对象
     * @return 实例对象
     */
    @Override
    public PapersDetail update(PapersDetail papersDetail) {
        this.papersDetailDao.update(papersDetail);
        return this.selectById(papersDetail.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.papersDetailDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.papersDetailDao.count();
    }
}


