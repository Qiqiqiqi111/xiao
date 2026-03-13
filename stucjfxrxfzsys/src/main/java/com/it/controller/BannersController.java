package com.it.controller;

import com.it.entity.Banners;
import com.it.service.BannersService;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (Banners)控制层
 *
 * @author makejava
 * @since 10-19 11:15:08
 */
@RestController
@RequestMapping("/banners")
public class BannersController {
    /**
     * 服务对象
     */
    @Resource
    private BannersService bannersService;

    /**
     * 通过主键查询单条数据
     *
     * @param banners 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Banners> selectOne(Banners banners) {
        Banners result = bannersService.selectById(banners.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param banners 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Banners> insert(Banners banners) {
        int result = bannersService.insert(banners);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param banners 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Banners> update(Banners banners) {
        Banners result = bannersService.update(banners);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param banners 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Banners> delete(Banners banners) {
        int result = bannersService.deleteById(banners.getId());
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
    public ReturnData<List<Banners>> selectAll() {
        List<Banners> bannerss = bannersService.selectAll();
        if (bannerss != null) {
            return ReturnData.GET_SUCCESS(bannerss);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Banners banners) {
        PageResult pageResult = bannersService.selectPage(start, limit, banners);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


