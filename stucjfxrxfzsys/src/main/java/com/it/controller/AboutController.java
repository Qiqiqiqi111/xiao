package com.it.controller;

import com.it.entity.About;
import com.it.service.AboutService;
import com.it.util.Info;
import com.it.util.SysLogAnnotation;
import org.springframework.web.bind.annotation.*;
import com.it.common.ReturnData;
import com.it.common.page.PageResult;

import java.util.List;

import javax.annotation.Resource;

/**
 * (About)控制层
 *
 * @author makejava
 * @since 11-01 22:26:13
 */
@RestController
@RequestMapping("/about")
public class AboutController {
    /**
     * 服务对象
     */
    @Resource
    private AboutService aboutService;

    /**
     * 通过主键查询单条数据
     *
     * @param about 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<About> selectOne(About about) {
        About result = aboutService.selectById(about.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    @RequestMapping(value = "getDelHtml", method = RequestMethod.POST)
    public ReturnData<About> getDelHtml(About about) {
        About result = aboutService.selectById(about.getId());
        result.setContent(Info.delHTMLTag(result.getContent()));
        if(result.getContent().length() > 250){
            result.setContent(result.getContent().substring(0,250)+"...");
        }
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param about 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<About> insert(About about) {
        int result = aboutService.insert(about);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param about 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    @SysLogAnnotation(operModul = "关于我们模块", operType = "更新", operDesc = "更新信息")
    public ReturnData<About> update(About about) {
        About result = aboutService.update(about);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param about 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<About> delete(About about) {
        int result = aboutService.deleteById(about.getId());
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
    public ReturnData<List<About>> selectAll() {
        List<About> abouts = aboutService.selectAll();
        if (abouts != null) {
            return ReturnData.GET_SUCCESS(abouts);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, About about) {
        PageResult pageResult = aboutService.selectPage(start, limit, about);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

}


