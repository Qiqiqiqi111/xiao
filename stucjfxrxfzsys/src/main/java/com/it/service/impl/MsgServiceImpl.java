package com.it.service.impl;

import com.it.dao.MemberDao;
import com.it.dao.SysuserDao;
import com.it.entity.Msg;
import com.it.dao.MsgDao;
import com.it.service.MsgService;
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
 * (Msg表)服务实现类
 *
 * @author makejava
 * @since 11-06 11:11:04
 */
@Service("msgService")
public class MsgServiceImpl implements MsgService {
    @Resource
    private MsgDao msgDao;

    @Resource
    private MemberDao memberDao;

    @Resource
    private SysuserDao sysuserDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Msg selectById(Integer id) {
        return this.msgDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Msg msg) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, msg));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Msg> getPageInfo(PageRequest pageRequest, Msg msg) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Msg> msgs = this.msgDao.selectList(msg);
        for(Msg obj:msgs){
            obj.setMember(memberDao.selectById(obj.getMemberid()));
            obj.setTeacher(sysuserDao.selectById(obj.getTeacherid()));
        }
        return new PageInfo<>(msgs);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Msg> selectAll() {
        return this.msgDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Msg> selectList(Msg msg) {
        return this.msgDao.selectList(msg);
    }

    /**
     * 新增数据
     *
     * @param msg 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Msg msg) {
        return this.msgDao.insert(msg);
    }

    /**
     * 批量新增
     *
     * @param msgs 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Msg> msgs) {
        return this.msgDao.batchInsert(msgs);
    }

    /**
     * 修改数据
     *
     * @param msg 实例对象
     * @return 实例对象
     */
    @Override
    public Msg update(Msg msg) {
        this.msgDao.update(msg);
        return this.selectById(msg.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.msgDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.msgDao.count();
    }
}


