package com.it.service.impl;

import com.it.dao.CoursesDao;
import com.it.dao.RoletabDao;
import com.it.entity.Courses;
import com.it.entity.Sysuser;
import com.it.dao.SysuserDao;
import com.it.service.SysuserService;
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
 * (Sysuser表)服务实现类
 *
 * @author makejava
 * @since 07-21 10:19:19
 */
@Service("sysuserService")
public class SysuserServiceImpl implements SysuserService {
    @Resource
    private SysuserDao sysuserDao;
    @Resource
    private RoletabDao roletabDao;

    @Resource
    private CoursesDao coursesDao;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Sysuser selectById(Integer id) {
        Sysuser result = this.sysuserDao.selectById(id);
        result.setRoletab(roletabDao.selectById(Integer.valueOf(result.getRoleid())));
        Courses coursesP = new Courses();
        coursesP.setTeacherid(result.getId());
        List<Courses> coursesList = coursesDao.selectList(coursesP);
        result.setCoursesList(coursesList);
        return result;
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Sysuser sysuser) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, sysuser));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Sysuser> getPageInfo(PageRequest pageRequest, Sysuser sysuser) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        sysuser.setDelstatus(0);
        List<Sysuser> sysusers = this.sysuserDao.selectList(sysuser);
        for(Sysuser s:sysusers){
            s.setRoletab(roletabDao.selectById(s.getRoleid()));

        }
        return new PageInfo<>(sysusers);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Sysuser> selectAll() {
        return this.sysuserDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Sysuser> selectList(Sysuser sysuser) {
        return this.sysuserDao.selectList(sysuser);
    }

    /**
     * 新增数据
     *
     * @param sysuser 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Sysuser sysuser) {
        return this.sysuserDao.insert(sysuser);
    }

    /**
     * 批量新增
     *
     * @param sysusers 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Sysuser> sysusers) {
        return this.sysuserDao.batchInsert(sysusers);
    }

    /**
     * 修改数据
     *
     * @param sysuser 实例对象
     * @return 实例对象
     */
    @Override
    public Sysuser update(Sysuser sysuser) {
        this.sysuserDao.update(sysuser);
        return this.selectById(sysuser.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.sysuserDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.sysuserDao.count();
    }
}


