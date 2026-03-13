package com.it.service.impl;

import com.it.dao.MemberDao;
import com.it.entity.Bbsreply;
import com.it.dao.BbsreplyDao;
import com.it.service.BbsreplyService;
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
 * (Bbsreply表)服务实现类
 *
 * @author makejava
 * @since 11-04 19:11:06
 */
@Service("bbsreplyService")
public class BbsreplyServiceImpl implements BbsreplyService {
    @Resource
    private BbsreplyDao bbsreplyDao;
    @Resource
    private MemberDao memberDao;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Bbsreply selectById(Integer id) {
        return this.bbsreplyDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Bbsreply bbsreply) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, bbsreply));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Bbsreply> getPageInfo(PageRequest pageRequest, Bbsreply bbsreply) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Bbsreply> bbsreplys = this.bbsreplyDao.selectList(bbsreply);
        for(Bbsreply obj:bbsreplys){
            obj.setMember(memberDao.selectById(obj.getMemberid()));
            Bbsreply p = new Bbsreply();
            p.setFid(obj.getId());
            List<Bbsreply> sreplyList = this.bbsreplyDao.selectList(p);
            for(Bbsreply sobj:sreplyList){
                sobj.setMember(memberDao.selectById(sobj.getMemberid()));
            }
            obj.setSreplyList(sreplyList);
        }
        return new PageInfo<>(bbsreplys);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Bbsreply> selectAll() {
        return this.bbsreplyDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Bbsreply> selectList(Bbsreply bbsreply) {
        return this.bbsreplyDao.selectList(bbsreply);
    }

    /**
     * 新增数据
     *
     * @param bbsreply 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Bbsreply bbsreply) {
        return this.bbsreplyDao.insert(bbsreply);
    }

    /**
     * 批量新增
     *
     * @param bbsreplys 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Bbsreply> bbsreplys) {
        return this.bbsreplyDao.batchInsert(bbsreplys);
    }

    /**
     * 修改数据
     *
     * @param bbsreply 实例对象
     * @return 实例对象
     */
    @Override
    public Bbsreply update(Bbsreply bbsreply) {
        this.bbsreplyDao.update(bbsreply);
        return this.selectById(bbsreply.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.bbsreplyDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.bbsreplyDao.count();
    }
}


