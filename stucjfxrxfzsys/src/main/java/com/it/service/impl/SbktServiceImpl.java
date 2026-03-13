package com.it.service.impl;

import com.it.dao.CoursesDao;
import com.it.dao.MemberDao;
import com.it.entity.Courses;
import com.it.entity.Member;
import com.it.entity.Sbkt;
import com.it.dao.SbktDao;
import com.it.service.SbktService;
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
 * (Sbkt表)服务实现类
 *
 * @author makejava
 * @since
 */
@Service("sbktService")
public class SbktServiceImpl implements SbktService {
    @Resource
    private SbktDao sbktDao;
    @Resource
    private CoursesDao coursesDao;
    @Resource
    private MemberDao memberDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Sbkt selectById(Integer id) {
        return this.sbktDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Sbkt sbkt) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, sbkt));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Sbkt> getPageInfo(PageRequest pageRequest, Sbkt sbkt) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Sbkt> sbkts = this.sbktDao.selectList(sbkt);
        for(Sbkt obj:sbkts){
            obj.setMember(memberDao.selectById(obj.getMemberid()));
            obj.setCourses(coursesDao.selectById(obj.getCourseid()));
        }
        return new PageInfo<>(sbkts);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Sbkt> selectAll() {
        return this.sbktDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Sbkt> selectList(Sbkt sbkt) {
        return this.sbktDao.selectList(sbkt);
    }

    /**
     * 新增数据
     *
     * @param sbkt 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Sbkt sbkt) {
        Courses courses = coursesDao.selectById(sbkt.getCourseid());
        sbkt.setTeacherid(courses.getTeacherid());
        return this.sbktDao.insert(sbkt);
    }

    /**
     * 批量新增
     *
     * @param sbkts 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Sbkt> sbkts) {
        return this.sbktDao.batchInsert(sbkts);
    }

    /**
     * 修改数据
     *
     * @param sbkt 实例对象
     * @return 实例对象
     */
    @Override
    public Sbkt update(Sbkt sbkt) {
        this.sbktDao.update(sbkt);
        return this.selectById(sbkt.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.sbktDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.sbktDao.count();
    }
}


