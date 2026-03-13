package com.it.controller;

import com.it.entity.Passages;
import com.it.entity.Sysuser;
import com.it.service.PassagesService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * (Passages)控制层
 *
 * @author makejava
 * @since 11-05 18:19:36
 */
@RestController
@RequestMapping("/passages")
public class PassagesController {
    /**
     * 服务对象
     */
    @Resource
    private PassagesService passagesService;

    /**
     * 通过主键查询单条数据
     *
     * @param passages 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Passages> selectOne(Passages passages) {
        Passages result = passagesService.selectById(passages.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param passages 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Passages> insert(Passages passages, HttpServletRequest request) {
        Sysuser admin = (Sysuser)request.getSession().getAttribute("admin");
        passages.setTeacherid(admin.getId());
        int result = passagesService.insert(passages);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param passages 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Passages> update(Passages passages) {
        Passages result = passagesService.update(passages);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param passages 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Passages> delete(Passages passages) {
        int result = passagesService.deleteById(passages.getId());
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
    public ReturnData<List<Passages>> selectAll(Passages passages) {
        List<Passages> passagess = passagesService.selectList(passages);
        if (passagess != null) {
            return ReturnData.GET_SUCCESS(passagess);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Passages passages, HttpServletRequest request) {
//        Sysuser admin = (Sysuser)request.getSession().getAttribute("admin");
//        if(admin !=null && admin.getRoleid() != 1){
//            passages.setTeacherid(admin.getId());
//        }
        PageResult pageResult = passagesService.selectPage(start, limit, passages);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


