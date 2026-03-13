package com.it.service.impl;

import com.it.dao.MenusDao;
import com.it.entity.Menus;
import com.it.entity.MenusJson;
import com.it.entity.Permissions;
import com.it.dao.PermissionsDao;
import com.it.service.PermissionsService;
import org.json.JSONArray;
import org.json.JSONException;
import org.springframework.stereotype.Service;
import com.it.common.page.PageResult;
import com.it.common.page.PageRequest;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.it.common.util.PageUtils;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * (Permissions表)服务实现类
 *
 * @author makejava
 * @since 07-27 15:56:53
 */
@Service("permissionsService")
public class PermissionsServiceImpl implements PermissionsService {
    @Resource
    private PermissionsDao permissionsDao;
    @Resource
    private MenusDao menusDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Permissions selectById(Integer id) {
        return this.permissionsDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Permissions permissions) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, permissions));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Permissions> getPageInfo(PageRequest pageRequest, Permissions permissions) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Permissions> permissionss = this.permissionsDao.selectList(permissions);
        return new PageInfo<>(permissionss);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Permissions> selectAll() {
        return this.permissionsDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Permissions> selectList(Permissions permissions) {
        return this.permissionsDao.selectList(permissions);
    }

    /**
     * 新增数据
     *
     * @param permissions 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Permissions permissions) {
        return this.permissionsDao.insert(permissions);
    }

    /**
     * 批量新增
     *
     * @param permissionss 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Permissions> permissionss) {
        return this.permissionsDao.batchInsert(permissionss);
    }

    /**
     * 修改数据
     *
     * @param permissions 实例对象
     * @return 实例对象
     */
    @Override
    public Permissions update(Permissions permissions) {
        this.permissionsDao.update(permissions);
        return this.selectById(permissions.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.permissionsDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.permissionsDao.count();
    }

    @Override
    public List<MenusJson> getAuthorizeByRoleid(int roleid) {
        Permissions permissions = new Permissions();
        permissions.setRoleid(roleid);
        //已赋权限
        List<Permissions> permissionslist = permissionsDao.selectList(permissions);
        Menus pmenus = new Menus();
        pmenus.setFatherid(0);
        pmenus.setDelstatus(0);
        List<Menus> fatherMenuslist = menusDao.selectList(pmenus);//查出所有一级菜单
        List<MenusJson> menusJsonList = new ArrayList<MenusJson>();
        System.out.println("gg="+fatherMenuslist.size());
        for(Menus fatherMenus:fatherMenuslist){
            Menus pmenus2 = new Menus();
            pmenus2.setFatherid(fatherMenus.getId());
            pmenus2.setDelstatus(0);
            MenusJson fatherMenusJson = this.menus2TMenusJson(fatherMenus);
            List<Menus> sonMenuslist = menusDao.selectList(pmenus2);//查出其下所有二级菜单
            List<MenusJson> sonrMenusJsonList = new ArrayList<MenusJson>();
            for(Menus childmenus:sonMenuslist) {
                MenusJson sonrMenusJson = this.menus2TMenusJson(childmenus);
                Permissions ppermissions = new Permissions();
                ppermissions.setRoleid(roleid);
                ppermissions.setMenuid(childmenus.getId());
                List<Permissions> cklist2 = permissionsDao.selectList(ppermissions);
                if(cklist2.size() > 0){
                    sonrMenusJson.setChecked(true);
                }
                sonrMenusJsonList.add(sonrMenusJson);
                fatherMenusJson.setChildren(sonrMenusJsonList);
            }
            menusJsonList.add(fatherMenusJson);
        }
        return menusJsonList;
    }

    @Override
    @Transactional
    public int roleAuthorization(int roleid, String jsonStr) {
        int result = 0;
        try {
            this.permissionsDao.deleteAll(roleid);
            JSONArray arr = new JSONArray(jsonStr);
            org.json.JSONObject obj = null;
            for(int i=0,l=arr.length();i<l;i++){
                obj=arr.getJSONObject(i);
                System.out.println(obj.get("title"));
                Permissions permissions = new Permissions();
                permissions.setRoleid(roleid);
                permissions.setMenuid(Integer.valueOf(obj.get("id").toString()));
                permissionsDao.insert(permissions);
                JSONArray arrSon=new JSONArray(obj.get("children").toString());
                org.json.JSONObject objSon = null;
                for(int j=0,m=arrSon.length();j<m;j++){
                    objSon=arrSon.getJSONObject(j);
                    System.out.println(objSon.get("title"));
                    Permissions permissionsson = new Permissions();
                    permissionsson.setRoleid(roleid);
                    permissionsson.setMenuid(Integer.valueOf(objSon.get("id").toString()));
                    permissionsDao.insert(permissionsson);
                }
            }
            result = 1;
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();//回滚
            e.printStackTrace();
            result = 2;
        }
        return result;
    }

    private MenusJson menus2TMenusJson(Menus menus){
        MenusJson menusJson = new MenusJson();
        menusJson.setId(menus.getId());
        menusJson.setTitle(menus.getName());
        menusJson.setField("menuid");
        menusJson.setSpread(true);
        return menusJson;
    }
}


