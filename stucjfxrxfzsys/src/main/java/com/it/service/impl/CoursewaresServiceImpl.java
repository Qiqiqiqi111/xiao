package com.it.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.it.common.page.PageRequest;
import com.it.common.page.PageResult;
import com.it.common.util.PageUtils;
import com.it.dao.*;
import com.it.entity.Actionrecord;
import com.it.entity.Coursewares;
import com.it.entity.Member;
import com.it.service.CoursewaresService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.DecimalFormat;
import java.util.List;

/**
 * (Coursewares表)服务实现类
 *
 * @author makejava
 * @since 08-26 14:34:40
 */
@Service("coursewaresService")
public class CoursewaresServiceImpl implements CoursewaresService {
    @Resource
    private CoursewaresDao coursewaresDao;
    @Resource
    private SysuserDao sysuserDao;
    @Resource
    private CoursesDao coursesDao;


    @Resource
    private MemberDao memberDao;

    @Resource
    private ActionrecordDao actionrecordDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Coursewares selectById(Integer id) {
        Coursewares obj = this.coursewaresDao.selectById(id);
        obj.setSysuser(sysuserDao.selectById(obj.getTeacherid()));
        obj.setCourses(coursesDao.selectById(obj.getCourseid()));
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
    public PageResult selectPage(int start, int limit, Coursewares coursewares) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, coursewares));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Coursewares> getPageInfo(PageRequest pageRequest, Coursewares coursewares) {
        DecimalFormat df = new DecimalFormat("#.00");
        int totalRs = 0; //我的学生总数
        String memberids = "";
        if (coursewares.getMymajorsid() != 0) {
            Member m = new Member();
            m.setDelstatus(0);
            m.setMymajorsid(String.valueOf(coursewares.getMymajorsid()));
            List<Member> memberList = this.memberDao.selectList(m);
            for (Member mb : memberList) {
                memberids += mb.getId() + ",";
            }
            totalRs = memberList.size();
        }


        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Coursewares> coursewaress = this.coursewaresDao.selectList(coursewares);
        for (Coursewares obj : coursewaress) {
            obj.setSysuser(sysuserDao.selectById(obj.getTeacherid()));
            obj.setCourses(coursesDao.selectById(obj.getCourseid()));
            double zscore = 0;
                String inParammMemberid[] = memberids.split(",");
                if (obj.getType() == 1 || obj.getType() == 2) {
                    Actionrecord actionrecord = new Actionrecord();
                    actionrecord.setType(2);
                    actionrecord.setDataid(obj.getId());
                    actionrecord.setInParammMemberid(inParammMemberid);
                    List<Actionrecord> alist = actionrecordDao.selectList(actionrecord);
                    obj.setWcCount(alist.size());
                } else {



                }

                obj.setTotalRs(totalRs);
                double percentage = Double.valueOf(obj.getWcCount()) / Double.valueOf(totalRs);
                obj.setPercentage(df.format(percentage * 100) + "%");

        }
        return new PageInfo<>(coursewaress);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Coursewares> selectAll() {
        return this.coursewaresDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Coursewares> selectList(Coursewares coursewares) {
        return this.coursewaresDao.selectList(coursewares);
    }

    /**
     * 新增数据
     *
     * @param coursewares 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Coursewares coursewares) {
        return this.coursewaresDao.insert(coursewares);
    }

    /**
     * 批量新增
     *
     * @param coursewaress 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Coursewares> coursewaress) {
        return this.coursewaresDao.batchInsert(coursewaress);
    }

    /**
     * 修改数据
     *
     * @param coursewares 实例对象
     * @return 实例对象
     */
    @Override
    public Coursewares update(Coursewares coursewares) {
        this.coursewaresDao.update(coursewares);
        return this.selectById(coursewares.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        Actionrecord o = new Actionrecord();
        o.setDataid(id);
        List<Actionrecord> actionrecordList = actionrecordDao.selectList(o);
        for(Actionrecord a:actionrecordList){
            if(a.getType() == 1 || a.getType() == 2){
                actionrecordDao.deleteById(a.getId());
            }
        }
        return this.coursewaresDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.coursewaresDao.count();
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPageByMajorid(int start, int limit, Coursewares coursewares, Member member) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfoByMajorid(pageRequest, coursewares, member));
    }


    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Coursewares> getPageInfoByMajorid(PageRequest pageRequest, Coursewares coursewares, Member member) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Coursewares> coursewaress = this.coursewaresDao.selectList(coursewares);
        for (Coursewares obj : coursewaress) {


        }
        return new PageInfo<>(coursewaress);
    }


    @Override
    public List<Member> selectTaskWCQK(Member member) {
        List<Member> memberList = this.memberDao.selectList(member);
        System.out.println("rs==" + memberList.size());
        Coursewares coursewares = this.coursewaresDao.selectById(member.getCoursewaresid());
        for (Member m : memberList) {

            if (coursewares.getType() == 1 || coursewares.getType() == 2) {//课件
                Actionrecord a = new Actionrecord();
                a.setDataid(member.getCoursewaresid());
                a.setType(2);
                a.setMemberid(m.getId());
                List<Actionrecord> actionrecordList = this.actionrecordDao.selectList(a);
                if (actionrecordList.size() > 0) {
                    m.setWcnote("<font color='green'><i class='fa fa-thumbs-up'></i><b>已完成</b></font>");
                } else {
                    m.setWcnote("<font color='red'><i class='fa fa-thumbs-down'></i><b>未完成</b></font>");
                }
            } else {

            }
        }

        return memberList;
    }
}


