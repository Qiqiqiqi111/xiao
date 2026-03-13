package com.it.service.impl;

import com.it.dao.MajorsDao;
import com.it.entity.Member;
import com.it.dao.MemberDao;
import com.it.service.MemberService;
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
 * (Member表)服务实现类
 *
 * @author makejava
 * @since 10-19 10:58:20
 */
@Service("memberService")
public class MemberServiceImpl implements MemberService {
    @Resource
    private MemberDao memberDao;

    @Resource
    private MajorsDao majorsDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Member selectById(Integer id) {
        Member member = this.memberDao.selectById(id);
//        member.setMajors(majorsDao.selectById(member.getMajorsid()));

        return member;
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Member member) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, member));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Member> getPageInfo(PageRequest pageRequest, Member member) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Member> members = this.memberDao.selectList(member);
        for(Member obj : members){
//            obj.setMajors(majorsDao.selectById(obj.getMajorsid()));
        }
        return new PageInfo<>(members);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Member> selectAll() {
        return this.memberDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Member> selectList(Member member) {
        return this.memberDao.selectList(member);
    }

    /**
     * 新增数据
     *
     * @param member 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Member member) {
        return this.memberDao.insert(member);
    }

    /**
     * 批量新增
     *
     * @param members 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Member> members) {
        return this.memberDao.batchInsert(members);
    }

    /**
     * 修改数据
     *
     * @param member 实例对象
     * @return 实例对象
     */
    @Override
    public Member update(Member member) {
        this.memberDao.update(member);
        return this.selectById(member.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.memberDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.memberDao.count();
    }

    @Override
    public List<Member> getActiveList() {
        List<Member> list = this.memberDao.activeList();
        for(Member obj:list){
            Member member = memberDao.selectById(obj.getId());
            obj.setFilename(member.getFilename());
            obj.setTname(member.getTname());
        }
        return list;
    }

    @Override
    public HashMap<String, Object> newMemberAddTj() {
        HashMap<String,Object> res = new HashMap<String,Object>();
        ArrayList nlist = new ArrayList();
        ArrayList slist = new ArrayList();
        List<Member> list = memberDao.newMemberAddTj();
        for(Member member:list){
            nlist.add(member.getSavetime());
            slist.add(member.getNum());
        }
        res.put("nlist", nlist);
        res.put("slist", slist);
        return res;
    }

    @Override
    public HashMap<String, Object> getSexTj() {
        return null;
    }
}


