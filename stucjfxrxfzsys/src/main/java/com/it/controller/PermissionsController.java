package com.it.controller;

import com.it.entity.MenusJson;
import com.it.entity.Permissions;
import com.it.service.PermissionsService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;

import javax.annotation.Resource;

/**
 * (Permissions)控制层
 *
 * @author makejava
 * @since 07-27 15:56:53
 */
@RestController
@RequestMapping("/permissions")
public class PermissionsController {
    /**
     * 服务对象
     */
    @Resource
    private PermissionsService permissionsService;

    /**
     * 通过主键查询单条数据
     *
     * @param permissions 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Permissions> selectOne(Permissions permissions) {
        Permissions result = permissionsService.selectById(permissions.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param permissions 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Permissions> insert(Permissions permissions) {
        int result = permissionsService.insert(permissions);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param permissions 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Permissions> update(Permissions permissions) {
        Permissions result = permissionsService.update(permissions);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param permissions 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Permissions> delete(Permissions permissions) {
        int result = permissionsService.deleteById(permissions.getId());
        if (result > 0) {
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
    public ReturnData<List<Permissions>> selectAll() {
        List<Permissions> permissionss = permissionsService.selectAll();
        if (permissionss != null) {
            return ReturnData.GET_SUCCESS(permissionss);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Permissions permissions) {
        PageResult pageResult = permissionsService.selectPage(start, limit, permissions);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }


    /**
     * 预览角色授权
     * @param roleid
     * @return
     */
    @RequestMapping(value = "toAuthorize", method = RequestMethod.POST)
    public ReturnData<List<MenusJson>> toAuthorize(Integer roleid) {
        List<MenusJson> results = permissionsService.getAuthorizeByRoleid(roleid);
        if (results != null) {
            return ReturnData.GET_SUCCESS(results);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 保存授权
     * @param roleid
     * @param jsonStr
     * @return
     */
    @RequestMapping(value = "permissionsAdd", method = RequestMethod.POST)
    public ReturnData<Permissions> permissionsAdd(Integer roleid, String jsonStr){
        int results = permissionsService.roleAuthorization(roleid,jsonStr);
        if (results > 0) {
            return ReturnData.GET_SUCCESS();
        }
        return ReturnData.GET_FAIL();
    }


}


