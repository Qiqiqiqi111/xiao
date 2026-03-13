package com.it.service.impl;

import com.it.dao.CoursesDao;
import com.it.dao.SysuserDao;
import com.it.entity.Actionrecord;
import com.it.dao.ActionrecordDao;
import com.it.entity.Courses;
import com.it.entity.PieData;
import com.it.service.ActionrecordService;
import org.springframework.stereotype.Service;
import com.it.common.page.PageResult;
import com.it.common.page.PageRequest;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.it.common.util.PageUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * (Actionrecord表)服务实现类
 *
 * @author makejava
 * @since 11-04 13:30:33
 */
@Service("actionrecordService")
public class ActionrecordServiceImpl implements ActionrecordService {
    @Resource
    private ActionrecordDao actionrecordDao;


    @Resource
    private CoursesDao coursesDao;

    @Resource
    private SysuserDao sysuserDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Actionrecord selectById(Integer id) {
        return this.actionrecordDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Actionrecord actionrecord) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, actionrecord));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Actionrecord> getPageInfo(PageRequest pageRequest, Actionrecord actionrecord) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Actionrecord> actionrecords = this.actionrecordDao.selectList(actionrecord);
        for(Actionrecord obj:actionrecords){
            if(obj.getType() ==1 || obj.getType() ==2){

            }else{
                obj.setCourses(coursesDao.selectById(obj.getDataid()));
            }

        }
        return new PageInfo<>(actionrecords);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Actionrecord> selectAll() {
        return this.actionrecordDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Actionrecord> selectList(Actionrecord actionrecord) {
        return this.actionrecordDao.selectList(actionrecord);
    }

    /**
     * 新增数据
     *
     * @param actionrecord 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Actionrecord actionrecord) {
        return this.actionrecordDao.insert(actionrecord);
    }

    /**
     * 批量新增
     *
     * @param actionrecords 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Actionrecord> actionrecords) {
        return this.actionrecordDao.batchInsert(actionrecords);
    }

    /**
     * 修改数据
     *
     * @param actionrecord 实例对象
     * @return 实例对象
     */
    @Override
    public Actionrecord update(Actionrecord actionrecord) {
        this.actionrecordDao.update(actionrecord);
        return this.selectById(actionrecord.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.actionrecordDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.actionrecordDao.count();
    }

    @Override
    public List<Actionrecord> favCountPhList() {
        List<Actionrecord> list = this.actionrecordDao.favCountPhList();

        return list;
    }


    @Override
    public List<Actionrecord> kcPhList() {
        List<Actionrecord> list = this.actionrecordDao.kcPhList();
        return list;
    }

}


