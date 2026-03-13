package com.it.service.impl;

import com.it.entity.Menus;
import com.it.dao.MenusDao;
import com.it.entity.Sysuser;
import com.it.service.MenusService;
import org.springframework.stereotype.Service;
import com.it.common.page.PageResult;
import com.it.common.page.PageRequest;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.it.common.util.PageUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * (Menus表)服务实现类
 *
 * @author makejava
 * @since 07-22 14:24:13
 */
@Service("menusService")
public class MenusServiceImpl implements MenusService {
    @Resource
    private MenusDao menusDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Menus selectById(Integer id) {
        return this.menusDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Menus menus) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, menus));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Menus> getPageInfo(PageRequest pageRequest, Menus menus) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Menus> menuss = this.menusDao.selectList(menus);
        return new PageInfo<>(menuss);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Menus> selectAll() {
        return this.menusDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Menus> selectList(Menus obj) {
        List<Menus> list = this.menusDao.selectList(obj);
        for(Menus menus:list){
            Menus p1 = new Menus();
            p1.setFatherid(menus.getId());
            p1.setDelstatus(0);
            List<Menus> childlist = menusDao.selectList(p1);
            menus.setChildlist(childlist);
            for(Menus childmenus:childlist){
                Menus p2 = new Menus();
                p2.setFatherid(menus.getId());
                p2.setDelstatus(0);
                List<Menus> minlist = menusDao.selectList(p2);
                childmenus.setMinlist(minlist);
            }
        }
        return list;
    }

    /**
     * 新增数据
     *
     * @param menus 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Menus menus) {
        return this.menusDao.insert(menus);
    }

    /**
     * 批量新增
     *
     * @param menuss 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Menus> menuss) {
        return this.menusDao.batchInsert(menuss);
    }

    /**
     * 修改数据
     *
     * @param menus 实例对象
     * @return 实例对象
     */
    @Override
    public Menus update(Menus menus) {
        this.menusDao.update(menus);
        return this.selectById(menus.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.menusDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.menusDao.count();
    }

    @Override
    public List<Menus> selectMenuByRole(Sysuser sysuser) {
//        List<Menus> pubmenuslist = this.menusDao.selectMenuByRole(sysuser.getRoleid());
        List<Menus> fatherList = new ArrayList();
//        if(sysuser.getRoleid() == 1){
//            Menus pmenus1 = new Menus();
//            pmenus1.setDelstatus(0);
//            pmenus1.setFatherid(0);
//            fatherList= menusDao.selectList(pmenus1);
//            for(Menus m:fatherList){
//                Menus pmenus2 = new Menus();
//                pmenus2.setDelstatus(0);
//                pmenus2.setFatherid(m.getId());
//                List<Menus> childList = menusDao.selectList(pmenus2);
//                m.setChildlist(childList);
//            }
//        }else{
//            Menus pmenus3 = new Menus();
//            pmenus3.setDelstatus(0);
//            pmenus3.setFatherid(0);
//            pmenus3.setRoleid(sysuser.getRoleid());
//            fatherList= menusDao.selectMenuByRole(pmenus3);
//            for(Menus m:fatherList){
//                Menus pmenus4 = new Menus();
//                pmenus4.setDelstatus(0);
//                pmenus4.setFatherid(m.getId());
//                pmenus4.setRoleid(sysuser.getRoleid());
//                List<Menus> childList = menusDao.selectMenuByRole(pmenus4);
//                m.setChildlist(childList);
//            }
//        }
        Menus pmenus3 = new Menus();
        pmenus3.setDelstatus(0);
        pmenus3.setFatherid(0);
        pmenus3.setRoleid(sysuser.getRoleid());
        fatherList= menusDao.selectMenuByRole(pmenus3);
        for(Menus m:fatherList){
            Menus pmenus4 = new Menus();
            pmenus4.setDelstatus(0);
            pmenus4.setFatherid(m.getId());
            pmenus4.setRoleid(sysuser.getRoleid());
            List<Menus> childList = menusDao.selectMenuByRole(pmenus4);
            m.setChildlist(childList);
        }
        return fatherList;
    }

    @Override
    public String test123(Sysuser sysuser) {
        List<Menus> fatherList = new ArrayList();
        if(sysuser.getRoleid() == 1){
            Menus pmenus1 = new Menus();
            pmenus1.setDelstatus(0);
            pmenus1.setFatherid(0);
            fatherList= menusDao.selectList(pmenus1);
            for(Menus m:fatherList){
                Menus pmenus2 = new Menus();
                pmenus2.setDelstatus(0);
                pmenus2.setFatherid(m.getId());
                List<Menus> childList = menusDao.selectList(pmenus2);
                m.setChildlist(childList);
            }
        }else{
            Menus pmenus3 = new Menus();
            pmenus3.setDelstatus(0);
            pmenus3.setFatherid(0);
            pmenus3.setRoleid(sysuser.getRoleid());
            fatherList= menusDao.selectMenuByRole(pmenus3);
            for(Menus m:fatherList){
                Menus pmenus4 = new Menus();
                pmenus4.setDelstatus(0);
                pmenus4.setFatherid(m.getId());
                pmenus4.setRoleid(sysuser.getRoleid());
                List<Menus> childList = menusDao.selectMenuByRole(pmenus4);
                m.setChildlist(childList);
            }
        }
        StringBuffer sb = new StringBuffer();
        for(Menus m1:fatherList){
            sb.append("<a href=\"index.html#\"><i class=\"fa fa-cutlery\"></i> <span class=\"nav-label\">"+m1.getName()+"</span><span class=\"fa arrow\"></span></a>");
            sb.append("<ul class=\"nav nav-second-level\">");
            for(Menus m2:m1.getChildlist()){
                sb.append("<li><a href=\"javascript:;\" @click=\"skip("+m2.getUrl()+",$event)\">"+m2.getName()+"</a></li>");
            }
            sb.append("</ul>");

        }
        return sb.toString();
    }
}


