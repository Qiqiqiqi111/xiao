package com.it.controller;

import com.it.entity.Brands;
import com.it.service.BrandsService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Brands)控制层
 *
 * @author makejava
 * @since 07-29 10:50:06
 */
@RestController
@RequestMapping("/brands")
public class BrandsController {
    /**
     * 服务对象
     */
    @Resource
    private BrandsService brandsService;

    /**
     * 通过主键查询单条数据
     *
     * @param brands 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Brands> selectOne(Brands brands) {
        Brands result = brandsService.selectById(brands.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param brands 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Brands> insert(Brands brands) {
        int result = brandsService.insert(brands);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param brands 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Brands> update(Brands brands) {
        Brands result = brandsService.update(brands);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param brands 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Brands> delete(Brands brands) {
        brands.setDelstatus(1);
        Brands result = brandsService.update(brands);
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
    public ReturnData<List<Brands>> selectAll() {
        List<Brands> brandss = brandsService.selectAll();
        if (brandss != null) {
            return ReturnData.GET_SUCCESS(brandss);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Brands brands) {
        PageResult pageResult = brandsService.selectPage(start, limit, brands);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


