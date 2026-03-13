package com.it.controller;

import com.it.entity.Majors;
import com.it.service.MajorsService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Majors)控制层
 *
 * @author makejava
 * @since 08-25 15:45:21
 */
@RestController
@RequestMapping("/majors")
public class MajorsController {
    /**
     * 服务对象
     */
    @Resource
    private MajorsService majorsService;

    /**
     * 通过主键查询单条数据
     *
     * @param majors 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Majors> selectOne(Majors majors) {
        Majors result = majorsService.selectById(majors.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param majors 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Majors> insert(Majors majors) {
        int result = majorsService.insert(majors);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param majors 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Majors> update(Majors majors) {
        Majors result = majorsService.update(majors);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param majors 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Majors> delete(Majors majors) {
        majors.setDelstatus(1);
        Majors result = majorsService.update(majors);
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
    public ReturnData<List<Majors>> selectAll() {
        List<Majors> majorss = majorsService.selectAll();
        if (majorss != null) {
            return ReturnData.GET_SUCCESS(majorss);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Majors majors) {
        PageResult pageResult = majorsService.selectPage(start, limit, majors);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


