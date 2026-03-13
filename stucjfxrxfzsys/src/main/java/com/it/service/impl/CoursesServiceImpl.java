package com.it.service.impl;

import com.it.dao.*;
import com.it.entity.Courses;
import com.it.entity.Courseszsd;
import com.it.entity.Passages;
import com.it.service.CoursesService;
import org.springframework.stereotype.Service;
import com.it.common.page.PageResult;
import com.it.common.page.PageRequest;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.it.common.util.PageUtils;

import javax.annotation.Resource;
import java.text.DecimalFormat;
import java.util.List;

/**
 * (Courses表)服务实现类
 *
 * @author makejava
 * @since 08-25 16:12:43
 */
@Service("coursesService")
public class CoursesServiceImpl implements CoursesService {
    @Resource
    private CoursesDao coursesDao;
    @Resource
    private MajorsDao majorsDao;
    @Resource
    private SysuserDao sysuserDao;
    @Resource
    private PassagesDao passagesDao;

    @Resource
    private CourseszsdDao courseszsdDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Courses selectById(Integer id) {
        Courses obj = this.coursesDao.selectById(id);
        obj.setMajors(majorsDao.selectById(obj.getMajorid()));
        obj.setSysuser(sysuserDao.selectById(obj.getTeacherid()));
        Passages passages = new Passages();
        passages.setCourseid(id);
        obj.setPassagesList(passagesDao.selectList(passages));

        Courseszsd courseszsd = new Courseszsd();
        courseszsd.setCourseid(id);
        obj.setCourseszsdList(courseszsdDao.selectList(courseszsd));
        return obj;
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Courses courses) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, courses));
    }


    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Courses> getPageInfo(PageRequest pageRequest, Courses courses) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Courses> coursess = this.coursesDao.selectList(courses);
        for(Courses obj: coursess){
            obj.setMajors(majorsDao.selectById(obj.getMajorid()));
            obj.setSysuser(sysuserDao.selectById(obj.getTeacherid()));
        }
        return new PageInfo<>(coursess);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Courses> selectAll() {
        return this.coursesDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Courses> selectList(Courses courses) {
        return this.coursesDao.selectList(courses);
    }

    /**
     * 新增数据
     *
     * @param courses 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Courses courses) {
        return this.coursesDao.insert(courses);
    }

    /**
     * 批量新增
     *
     * @param coursess 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Courses> coursess) {
        return this.coursesDao.batchInsert(coursess);
    }

    /**
     * 修改数据
     *
     * @param courses 实例对象
     * @return 实例对象
     */
    @Override
    public Courses update(Courses courses) {

        this.coursesDao.update(courses);
        return this.selectById(courses.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.coursesDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.coursesDao.count();
    }



}


