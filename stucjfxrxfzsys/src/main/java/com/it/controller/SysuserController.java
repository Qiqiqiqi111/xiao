package com.it.controller;

import com.it.entity.Menus;
import com.it.entity.Sysuser;
import com.it.service.MenusService;
import com.it.service.SysuserService;
import com.it.util.SysLogAnnotation;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.HashMap;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * (Sysuser)控制层
 *
 * @author makejava
 * @since 07-21 10:19:19
 */
@RestController
@RequestMapping("/sysuser")
public class SysuserController {
    /**
     * 服务对象
     */
    @Resource
    private SysuserService sysuserService;
    @Resource
    private MenusService menusService;
    /**
     * 通过主键查询单条数据
     *
     * @param sysuser 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Sysuser> selectOne(Sysuser sysuser) {
        Sysuser result = sysuserService.selectById(sysuser.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param sysuser 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    @SysLogAnnotation(operModul = "用户模块", operType = "新增", operDesc = "新增用户")
    public ReturnData<Sysuser> insert(Sysuser sysuser) {
        int result = sysuserService.insert(sysuser);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param sysuser 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    @SysLogAnnotation(operModul = "用户模块", operType = "更新", operDesc = "更新用户")
    public ReturnData<Sysuser> update(Sysuser sysuser) {
        Sysuser result = sysuserService.update(sysuser);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param sysuser 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    @SysLogAnnotation(operModul = "用户模块", operType = "删除", operDesc = "删除用户")
    public ReturnData<Sysuser> delete(Sysuser sysuser) {
        sysuser.setDelstatus(1);
        Sysuser result = sysuserService.update(sysuser);
        if (result != null) {
            return ReturnData.DELETE_SUCCESS();
        }
        return ReturnData.DELETE_FAIL();
    }

    /**
     * 查询全部
     *
     * @return Response对象
     */
    @RequestMapping(value = "selectAll", method = RequestMethod.GET)

    public ReturnData<List<Sysuser>> selectAll() {
        List<Sysuser> sysusers = sysuserService.selectAll();
        if (sysusers != null) {
            return ReturnData.GET_SUCCESS(sysusers);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 分页查询
     *
     * @param start 偏移
     * @param limit 条数
     * @return Response对象
     */
    @RequestMapping(value = "selectPage", method = RequestMethod.POST)
    @SysLogAnnotation(operModul = "用户模块", operType = "查询", operDesc = "查询用户列表")
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Sysuser sysuser) {
        PageResult pageResult = sysuserService.selectPage(start, limit, sysuser);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 系统用户登录
     *
     * @param sysuser 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "sysuserLogin", method = RequestMethod.POST)
    @SysLogAnnotation(operModul = "用户模块", operType = "查询", operDesc = "后台用户登录")
    public ReturnData<Sysuser> sysuserLogin(Sysuser sysuser, HttpServletRequest request) {
        List<Sysuser> sysusers = sysuserService.selectList(sysuser);
        if(sysusers.size() > 0){
            request.getSession().setAttribute("admin", sysusers.get(0));
            return ReturnData.GET_SUCCESS(sysusers.get(0));
        }
        return ReturnData.ERROR_ACCOUNT();
    }

    /**
     * 判断用户是否登录
     * @param sysuser
     * @param request
     * @return
     */
    @RequestMapping(value = "checkadmin", method = RequestMethod.POST)
    public ReturnData<Sysuser> checkadmin(Sysuser sysuser, HttpServletRequest request) {
        Sysuser admin = (Sysuser)request.getSession().getAttribute("admin");
        if (admin !=null) {
            Sysuser result = sysuserService.selectById(admin.getId());
            if(result != null){
                return ReturnData.GET_SUCCESS(result);
            }
        }
        return ReturnData.ERROR_ACCOUNT();
    }

    @RequestMapping(value = "loadMenus", method = RequestMethod.POST)
    public ReturnData<List<Menus>> loadMenus(int id, HttpServletRequest request) {
        Sysuser sysuser = sysuserService.selectById(id);
        List<Menus> result = menusService.selectMenuByRole(sysuser);
        System.out.println(ReturnData.GET_SUCCESS(result));

        if (result.size() > 0) {
            if(result != null){
                return ReturnData.GET_SUCCESS(result);
            }
        }
        return ReturnData.ERROR_ACCOUNT();
    }

    @RequestMapping(value = "checkUsername", method = RequestMethod.POST)
    public ReturnData<List<Sysuser>> checkUsername(Sysuser sysuser, HttpServletRequest request) {
        List<Sysuser> sysusers = sysuserService.selectList(sysuser);
        if(sysusers != null){
            return ReturnData.GET_SUCCESS(sysusers);
        }
        return ReturnData.ERROR_ACCOUNT();
    }


    /**
     * 系统用户退出
     * @param request
     */
    @RequestMapping(value = "adminExit", method = RequestMethod.POST)
    public void adminExit(HttpServletRequest request) {
        request.getSession().removeAttribute("admin");
    }

    /**
     * 查询数量
     * @return
     */
    @RequestMapping(value = "selectTeacherCount", method = RequestMethod.POST)
    public HashMap<String, Object> selectTeacherCount() {
        HashMap<String, Object> res = new HashMap<String, Object>();
        Sysuser s = new Sysuser();
        s.setDelstatus(0);
        s.setRoleid(2);
        int count = sysuserService.selectList(s).size();
        res.put("data",count);
        return res;
    }


}


