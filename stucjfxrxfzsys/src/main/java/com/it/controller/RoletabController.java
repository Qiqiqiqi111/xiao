package com.it.controller;

import com.it.entity.Roletab;
import com.it.service.RoletabService;
import com.it.util.SysLogAnnotation;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Roletab)控制层
 *
 * @author makejava
 * @since 07-22 09:20:47
 */
@RestController
@RequestMapping("/roletab")
public class RoletabController {
    /**
     * 服务对象
     */
    @Resource
    private RoletabService roletabService;

    /**
     * 通过主键查询单条数据
     *
     * @param roletab 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Roletab> selectOne(Roletab roletab) {
        Roletab result = roletabService.selectById(roletab.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param roletab 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    @SysLogAnnotation(operModul = "角色管理模块", operType = "查询", operDesc = "新增角色")
    public ReturnData<Roletab> insert(Roletab roletab) {
        int result = roletabService.insert(roletab);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param roletab 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    @SysLogAnnotation(operModul = "角色模块", operType = "更新", operDesc = "更新角色")
    public ReturnData<Roletab> update(Roletab roletab) {
        Roletab result = roletabService.update(roletab);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param roletab 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    @SysLogAnnotation(operModul = "角色模块", operType = "更新", operDesc = "更新角色")
    public ReturnData<Roletab> delete(Roletab roletab) {
        roletab.setDelstatus(1);
        Roletab result = roletabService.update(roletab);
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
    public ReturnData<List<Roletab>> selectAll() {
        Roletab roletab = new Roletab();
        roletab.setDelstatus(0);
        roletab.setNotisadmin("y");
        List<Roletab> roletabs = roletabService.selectList(roletab);
        if (roletabs != null) {
            return ReturnData.GET_SUCCESS(roletabs);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Roletab roletab) {
        PageResult pageResult = roletabService.selectPage(start, limit, roletab);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


