package com.it.controller;

import com.it.common.ReturnData;
import com.it.common.page.PageResult;
import com.it.entity.Courses;
import com.it.entity.Passages;
import com.it.entity.Questions;
import com.it.entity.Sysuser;
import com.it.service.CoursesService;
import com.it.service.PassagesService;
import com.it.service.QuestionsService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;

/**
 * (Courses)控制层
 *
 * @author makejava
 * @since 08-25 16:12:39
 */
@RestController
@RequestMapping("/courses")
public class CoursesController {
    /**
     * 服务对象
     */
    @Resource
    private CoursesService coursesService;
    @Resource
    private PassagesService passagesService;

    @Resource
    private QuestionsService questionsService;

    /**
     * 通过主键查询单条数据
     *
     * @param courses 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Courses> selectOne(Courses courses) {
        Courses result = coursesService.selectById(courses.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param courses 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Courses> insert(Courses courses, HttpServletRequest request) {
        Sysuser admin = (Sysuser) request.getSession().getAttribute("admin");
        courses.setTeacherid(admin.getId());
        int result = coursesService.insert(courses);
        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 修改一条数据
     *
     * @param courses 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Courses> update(Courses courses) {
        Courses result = coursesService.update(courses);
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param courses 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Courses> delete(Courses courses) {
        courses.setDelstatus(1);
        Courses result = coursesService.update(courses);
        Passages p = new Passages();
        p.setCourseid(courses.getId());
        List<Passages> passagesList = passagesService.selectList(p);
        for (Passages passages : passagesList) {
            passagesService.deleteById(passages.getId());//删除章节
        }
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
    public ReturnData<List<Courses>> selectAll(Courses courses) {
        List<Courses> coursess = coursesService.selectList(courses);
        if (coursess != null) {
            return ReturnData.GET_SUCCESS(coursess);
        }
        return ReturnData.GET_FAIL();
    }
    /**
     * 查询全部
     *
     * @return Response对象
     */
    @RequestMapping(value = "selectAllByMajorid", method = RequestMethod.POST)
    public ReturnData<List<Courses>> selectAllByMajorid(Courses courses) {
        List<Courses> coursess = coursesService.selectList(courses);
        if (coursess != null) {
            return ReturnData.GET_SUCCESS(coursess);
        }
        return ReturnData.GET_FAIL();
    }
    /**
     * 根据老师ID查询全部
     *
     * @return Response对象
     */
    @RequestMapping(value = "selectAllByTeahcerId", method = RequestMethod.POST)
    public ReturnData<List<Courses>> selectAllByTeahcerId(HttpServletRequest request) {
        Courses obj = new Courses();
        Sysuser admin = (Sysuser) request.getSession().getAttribute("admin");
        if (admin.getRoleid() != 1) {
            obj.setTeacherid(admin.getId());
        }
        List<Courses> coursess = coursesService.selectList(obj);
        if (coursess != null) {
            return ReturnData.GET_SUCCESS(coursess);
        }
        return ReturnData.GET_FAIL();
    }


    /**
     * 根据课程查询试题
     * @param courses
     * @param request
     * @return
     */
    @RequestMapping(value = "selectQuestionNumByCourseId", method = RequestMethod.POST)
    public ReturnData<Courses> selectQuestionNumByCourseId(Courses courses, HttpServletRequest request) {
        Courses obj = coursesService.selectById(courses.getId());
        Questions p1 = new Questions();
        p1.setCourseid(courses.getId());
        p1.setNycd(courses.getNycd());
        p1.setType(1);
        p1.setPassagesid(courses.getPassagesid());
        p1.setDelstatus(0);
        p1.setIsteapub("y");
        p1.setStflag(courses.getStflag());
        obj.setTotalSingleNum(questionsService.selectList(p1).size());

        Questions p2 = new Questions();
        p2.setCourseid(courses.getId());
        p2.setNycd(courses.getNycd());
        p2.setType(2);
        p2.setPassagesid(courses.getPassagesid());
        p2.setDelstatus(0);
        p2.setIsteapub("y");
        p2.setStflag(courses.getStflag());
        obj.setTotalmultipleNum(questionsService.selectList(p2).size());

        Questions p3 = new Questions();
        p3.setCourseid(courses.getId());
        p3.setNycd(courses.getNycd());
        p3.setType(3);
        p3.setPassagesid(courses.getPassagesid());
        p3.setDelstatus(0);
        p3.setIsteapub("y");
        p3.setStflag(courses.getStflag());
        obj.setTotaljudgmentalNum(questionsService.selectList(p3).size());


        Questions p4 = new Questions();
        p4.setCourseid(courses.getId());
        p3.setNycd(courses.getNycd());
        p4.setType(4);
        p3.setPassagesid(courses.getPassagesid());
        p4.setDelstatus(0);
        p4.setIsteapub("y");
        p4.setStflag(courses.getStflag());
        obj.setTotalJdtNum(questionsService.selectList(p4).size());

        Questions p5 = new Questions();
        p5.setCourseid(courses.getId());
        p5.setNycd(courses.getNycd());
        p5.setType(5);
        p5.setPassagesid(courses.getPassagesid());
        p5.setDelstatus(0);
        p5.setIsteapub("y");
        p5.setStflag(courses.getStflag());
        obj.setTotalTktNum(questionsService.selectList(p5).size());


        if (obj != null) {
            return ReturnData.GET_SUCCESS(obj);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Courses courses, HttpServletRequest request) {
//        Sysuser admin = (Sysuser)request.getSession().getAttribute("admin");
//        if(admin !=null && admin.getRoleid() != 1){
//            courses.setTeacherid(admin.getId());
//        }
        PageResult pageResult = coursesService.selectPage(start, limit, courses);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }

    @RequestMapping(value = "selectCount", method = RequestMethod.POST)
    public HashMap<String, Object> selectCount() {
        HashMap<String, Object> res = new HashMap<String, Object>();
        int count = coursesService.count();
        res.put("data", count);
        return res;
    }


}


