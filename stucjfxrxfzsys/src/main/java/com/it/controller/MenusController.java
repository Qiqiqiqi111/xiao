package com.it.controller;

import com.it.entity.Menus;
import com.it.service.MenusService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Menus)控制层
 *
 * @author makejava
 * @since 07-22 14:24:10
 */
@RestController
@RequestMapping("/menus")
public class MenusController {
    /**
     * 服务对象
     */
    @Resource
    private MenusService menusService;

    /**
     * 通过主键查询单条数据
     *
     * @param menus 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Menus> selectOne(Menus menus) {
        Menus result = menusService.selectById(menus.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param menus 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Menus> insert(Menus menus) {
        int result = menusService.insert(menus);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param menus 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Menus> update(Menus menus) {
        Menus result = menusService.update(menus);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param menus 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Menus> delete(Menus menus) {
        menus.setDelstatus(1);
        Menus result = menusService.update(menus);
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
    @RequestMapping(value = "selectAll", method = RequestMethod.POST)
    public ReturnData<List<Menus>> selectAll(int fatherid) {
        Menus menus = new Menus();
        menus.setFatherid(0);
        menus.setDelstatus(0);
        List<Menus> menuss = menusService.selectList(menus);
        if (menuss != null) {
            return ReturnData.GET_SUCCESS(menuss);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Menus menus) {
        PageResult pageResult = menusService.selectPage(start, limit, menus);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


