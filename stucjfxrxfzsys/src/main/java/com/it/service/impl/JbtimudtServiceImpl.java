package com.it.service.impl;

import com.it.dao.CoursesDao;
import com.it.dao.JbtimuDao;
import com.it.dao.MemberDao;
import com.it.entity.Jbtimu;
import com.it.entity.Jbtimudt;
import com.it.dao.JbtimudtDao;
import com.it.service.JbtimudtService;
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
 * (Jbtimudt表)服务实现类
 *
 * @author makejava
 * @since
 */
@Service("jbtimudtService")
public class JbtimudtServiceImpl implements JbtimudtService {
    @Resource
    private JbtimudtDao jbtimudtDao;
    @Resource
    private MemberDao memberDao;
    @Resource
    private JbtimuDao jbtimuDao;
    @Resource
    private CoursesDao coursesDao;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Jbtimudt selectById(Integer id) {
        return this.jbtimudtDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Jbtimudt jbtimudt) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, jbtimudt));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Jbtimudt> getPageInfo(PageRequest pageRequest, Jbtimudt jbtimudt) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Jbtimudt> jbtimudts = this.jbtimudtDao.selectList(jbtimudt);
        for(Jbtimudt obj:jbtimudts){
            obj.setMember(memberDao.selectById(obj.getMemberid()));
            Jbtimu jbtimu = jbtimuDao.selectById(obj.getJbtmid());
            jbtimu.setCourses(coursesDao.selectById(jbtimu.getCourseid()));
            obj.setJbtimu(jbtimu);
        }
        return new PageInfo<>(jbtimudts);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Jbtimudt> selectAll() {
        return this.jbtimudtDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Jbtimudt> selectList(Jbtimudt jbtimudt) {
        return this.jbtimudtDao.selectList(jbtimudt);
    }

    /**
     * 新增数据
     *
     * @param jbtimudt 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Jbtimudt jbtimudt) {
        return this.jbtimudtDao.insert(jbtimudt);
    }

    /**
     * 批量新增
     *
     * @param jbtimudts 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Jbtimudt> jbtimudts) {
        return this.jbtimudtDao.batchInsert(jbtimudts);
    }

    /**
     * 修改数据
     *
     * @param jbtimudt 实例对象
     * @return 实例对象
     */
    @Override
    public Jbtimudt update(Jbtimudt jbtimudt) {
        this.jbtimudtDao.update(jbtimudt);
        return this.selectById(jbtimudt.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.jbtimudtDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.jbtimudtDao.count();
    }
}


