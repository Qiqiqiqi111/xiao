package com.it.controller;

import com.it.entity.SysLog;
import com.it.service.SysLogService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (SysLog)控制层
 *
 * @author makejava
 * @since 12-04 11:07:35
 */
@RestController
@RequestMapping("/sysLog")
public class SysLogController {
    /**
     * 服务对象
     */
    @Resource
    private SysLogService sysLogService;

    /**
     * 通过主键查询单条数据
     *
     * @param sysLog 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<SysLog> selectOne(SysLog sysLog) {
        SysLog result = sysLogService.selectById(sysLog.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param sysLog 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<SysLog> insert(SysLog sysLog) {
        int result = sysLogService.insert(sysLog);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param sysLog 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<SysLog> update(SysLog sysLog) {
        SysLog result = sysLogService.update(sysLog);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param sysLog 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<SysLog> delete(SysLog sysLog) {
        int result = sysLogService.deleteById(sysLog.getId());
        if (result > 0) {
            return ReturnData.DELETE_SUCCESS();
        }
        return ReturnData.DELETE_FAIL();
    }


    @RequestMapping(value = "deleteAll", method = RequestMethod.POST)
    public ReturnData<SysLog> deleteAll() {
        int result = sysLogService.deleteAll();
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
    public ReturnData<List<SysLog>> selectAll() {
        List<SysLog> sysLogs = sysLogService.selectAll();
        if (sysLogs != null) {
            return ReturnData.GET_SUCCESS(sysLogs);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, SysLog sysLog) {
        PageResult pageResult = sysLogService.selectPage(start, limit, sysLog);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


