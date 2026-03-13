package com.it.controller;

import com.it.entity.Courseszsd;
import com.it.entity.Sysuser;
import com.it.service.CourseszsdService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * (Courseszsd)控制层
 *
 * @author makejava
 * @since
 */
@RestController
@RequestMapping("/courseszsd")
public class CourseszsdController {
    /**
     * 服务对象
     */
    @Resource
    private CourseszsdService courseszsdService;

    /**
     * 通过主键查询单条数据
     *
     * @param courseszsd 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Courseszsd> selectOne(Courseszsd courseszsd) {
        Courseszsd result = courseszsdService.selectById(courseszsd.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param courseszsd 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Courseszsd> insert(Courseszsd courseszsd, HttpServletRequest request) {
        Sysuser admin = (Sysuser)request.getSession().getAttribute("admin");
        courseszsd.setTeacherid(admin.getId());
        int result = courseszsdService.insert(courseszsd);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param courseszsd 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Courseszsd> update(Courseszsd courseszsd) {
        Courseszsd result = courseszsdService.update(courseszsd);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param courseszsd 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Courseszsd> delete(Courseszsd courseszsd) {
        int result = courseszsdService.deleteById(courseszsd.getId());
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
    @RequestMapping(value = "selectAll", method = RequestMethod.POST)
    public ReturnData<List<Courseszsd>> selectAll(Courseszsd courseszsd) {
        List<Courseszsd> courseszsds = courseszsdService.selectList(courseszsd);
        if (courseszsds != null) {
            return ReturnData.GET_SUCCESS(courseszsds);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Courseszsd courseszsd) {
        PageResult pageResult = courseszsdService.selectPage(start, limit, courseszsd);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


