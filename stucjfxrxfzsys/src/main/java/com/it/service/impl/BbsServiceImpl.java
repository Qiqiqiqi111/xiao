package com.it.service.impl;

import com.it.dao.BbsreplyDao;
import com.it.dao.MemberDao;
import com.it.entity.Bbs;
import com.it.dao.BbsDao;
import com.it.entity.Bbsreply;
import com.it.service.BbsService;
import com.it.util.Info;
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
 * (Bbs表)服务实现类
 *
 * @author makejava
 * @since 11-04 17:39:20
 */
@Service("bbsService")
public class BbsServiceImpl implements BbsService {
    @Resource
    private BbsDao bbsDao;

    @Resource
    private MemberDao memberDao;

    @Resource
    private BbsreplyDao bbsreplyDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Bbs selectById(Integer id) {
        Bbs bbs = this.bbsDao.selectById(id);
        bbs.setMember(memberDao.selectById(bbs.getMemberid()));
        return bbs;
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Bbs bbs) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, bbs));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Bbs> getPageInfo(PageRequest pageRequest, Bbs bbs) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Bbs> bbss = this.bbsDao.selectList(bbs);
        for(Bbs obj:bbss){
            obj.setMember(memberDao.selectById(obj.getMemberid()));
            obj.setContent(Info.delHTMLTag(obj.getContent()));
            if(obj.getContent().length() > 90){
                obj.setContent(obj.getContent().substring(0,90)+"...");
            }
            Bbsreply p = new Bbsreply();
            p.setBbsid(obj.getId());
            p.setFid(0);
            obj.setReplyList(bbsreplyDao.selectList(p));
        }
        return new PageInfo<>(bbss);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Bbs> selectAll() {
        return this.bbsDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Bbs> selectList(Bbs bbs) {
        return this.bbsDao.selectList(bbs);
    }

    /**
     * 新增数据
     *
     * @param bbs 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Bbs bbs) {
        return this.bbsDao.insert(bbs);
    }

    /**
     * 批量新增
     *
     * @param bbss 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Bbs> bbss) {
        return this.bbsDao.batchInsert(bbss);
    }

    /**
     * 修改数据
     *
     * @param bbs 实例对象
     * @return 实例对象
     */
    @Override
    public Bbs update(Bbs bbs) {
        this.bbsDao.update(bbs);
        return this.selectById(bbs.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.bbsDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.bbsDao.count();
    }

    @Override
    public List<Bbs> selectHotBbbsList() {
        List<Bbs> bbss = this.bbsDao.selectHotBbbsList();
        for(Bbs obj:bbss){
            obj.setMember(memberDao.selectById(obj.getMemberid()));
            obj.setContent(Info.delHTMLTag(obj.getContent()));
            if(obj.getContent().length() > 18){
                obj.setContent(obj.getContent().substring(0,18)+"...");
            }
        }
        return bbss;
    }

}


