package com.it.service.impl;

import com.it.entity.ExamDetail;
import com.it.dao.ExamDetailDao;
import com.it.service.ExamDetailService;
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
 * (ExamDetail表)服务实现类
 *
 * @author makejava
 * @since 12-03 13:11:35
 */
@Service("examDetailService")
public class ExamDetailServiceImpl implements ExamDetailService {
    @Resource
    private ExamDetailDao examDetailDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public ExamDetail selectById(Integer id) {
        return this.examDetailDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, ExamDetail examDetail) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, examDetail));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<ExamDetail> getPageInfo(PageRequest pageRequest, ExamDetail examDetail) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<ExamDetail> examDetails = this.examDetailDao.selectList(examDetail);
        return new PageInfo<>(examDetails);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<ExamDetail> selectAll() {
        return this.examDetailDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<ExamDetail> selectList(ExamDetail examDetail) {
        return this.examDetailDao.selectList(examDetail);
    }

    /**
     * 新增数据
     *
     * @param examDetail 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(ExamDetail examDetail) {
        return this.examDetailDao.insert(examDetail);
    }

    /**
     * 批量新增
     *
     * @param examDetails 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<ExamDetail> examDetails) {
        return this.examDetailDao.batchInsert(examDetails);
    }

    /**
     * 修改数据
     *
     * @param examDetail 实例对象
     * @return 实例对象
     */
    @Override
    public ExamDetail update(ExamDetail examDetail) {
        this.examDetailDao.update(examDetail);
        return this.selectById(examDetail.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.examDetailDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.examDetailDao.count();
    }
}


