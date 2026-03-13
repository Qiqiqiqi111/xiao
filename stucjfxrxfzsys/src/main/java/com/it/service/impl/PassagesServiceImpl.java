package com.it.service.impl;

import com.it.dao.CoursesDao;
import com.it.dao.SysuserDao;
import com.it.entity.Passages;
import com.it.dao.PassagesDao;
import com.it.service.PassagesService;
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
 * (Passages表)服务实现类
 *
 * @author makejava
 * @since 11-05 18:19:37
 */
@Service("passagesService")
public class PassagesServiceImpl implements PassagesService {
    @Resource
    private PassagesDao passagesDao;

    @Resource
    private SysuserDao sysuserDao;

    @Resource
    private CoursesDao coursesDao;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Passages selectById(Integer id) {
        Passages obj = this.passagesDao.selectById(id);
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
    public PageResult selectPage(int start, int limit, Passages passages) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, passages));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Passages> getPageInfo(PageRequest pageRequest, Passages passages) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Passages> passagess = this.passagesDao.selectList(passages);
        for(Passages obj:passagess){
            obj.setCourses(coursesDao.selectById(obj.getCourseid()));
            obj.setSysuser(sysuserDao.selectById(obj.getTeacherid()));
        }
        return new PageInfo<>(passagess);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Passages> selectAll() {
        return this.passagesDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Passages> selectList(Passages passages) {
        return this.passagesDao.selectList(passages);
    }

    /**
     * 新增数据
     *
     * @param passages 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Passages passages) {
        return this.passagesDao.insert(passages);
    }

    /**
     * 批量新增
     *
     * @param passagess 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Passages> passagess) {
        return this.passagesDao.batchInsert(passagess);
    }

    /**
     * 修改数据
     *
     * @param passages 实例对象
     * @return 实例对象
     */
    @Override
    public Passages update(Passages passages) {
        this.passagesDao.update(passages);
        return this.selectById(passages.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.passagesDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.passagesDao.count();
    }
}


