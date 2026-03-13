package com.it.controller;

import com.it.common.ReturnData;
import com.it.common.page.PageResult;
import com.it.entity.Questions;
import com.it.service.QuestionsService;
import com.it.util.ExcelUtil;
import com.it.util.Info;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

/**
 * (Questions)控制层
 *
 * @author makejava
 * @since 11-26 22:56:11
 */
@RestController
@RequestMapping("/questions")
public class QuestionsController {
    /**
     * 服务对象
     */
    @Resource
    private QuestionsService questionsService;

    /**
     * 通过主键查询单条数据
     *
     * @param questions 参数对象
     * @return 单条数据
     */
    @RequestMapping(value = "get", method = RequestMethod.POST)
    public ReturnData<Questions> selectOne(Questions questions) {
        System.out.println();

        Questions result = questionsService.selectById(questions.getId());
        if (result != null) {
            return ReturnData.GET_SUCCESS(result);
        }
        return ReturnData.GET_FAIL();
    }

    /**
     * 新增一条数据
     *
     * @param questions 实体类
     * @return Response对象
     */
    @RequestMapping(value = "insert", method = RequestMethod.POST)
    public ReturnData<Questions> insert(Questions questions) {
        int result = 0;
        if (questions.getType() == 1 || questions.getType() == 2) {
            result = questionsService.insert(questions);
        }
        if (questions.getType() == 3) {
            result = questionsService.insertPDT(questions);
        }
        if (questions.getType() == 4 || questions.getType() == 5) {
            result = questionsService.insertJDT(questions);
        }

        if (result > 0) {
            return ReturnData.ADD_SUCCESS();
        }
        return ReturnData.ADD_FAIL();
    }

    /**
     * 批量导入试题
     *
     * @param
     * @return
     */
    @RequestMapping(value = "patchInsert", method = RequestMethod.POST)
    public HashMap<String, Object> patchInsert(HttpServletRequest request, HttpServletResponse response) throws IOException {

        HashMap<String, Object> res = new HashMap<String, Object>();

        MultipartHttpServletRequest multipartRequest = null;
        if (request instanceof MultipartHttpServletRequest) {
            multipartRequest = (MultipartHttpServletRequest) (request);
        }

        //Sysuser teacher = (Sysuser)request.getSession().getAttribute("admin");
        MultipartFile file = multipartRequest.getFile("file");
        int courseid = Integer.valueOf(request.getParameter("courseid"));
        int passagesid = Integer.valueOf(request.getParameter("passagesid"));
        int zsdid = Integer.valueOf(request.getParameter("zsdid"));
        int teacherid = Integer.valueOf(request.getParameter("teacherid"));
        String stflag = request.getParameter("stflag");
        if (file.isEmpty()) {
            try {
                throw new Exception("文件不存在！");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        InputStream in = null;
        try {
            in = file.getInputStream();
        } catch (IOException e) {
            e.printStackTrace();
        }

        List<List<Object>> listob = null;
        try {
            listob = new ExcelUtil().getBankListByExcel(in, file.getOriginalFilename());
        } catch (Exception e) {
            e.printStackTrace();
        }
        int sucnum = 0;
        int erronum = 0;

        //该处可调用service相应方法进行数据保存到数据库中，现只对数据输出
        for (int i = 0; i < listob.size(); i++) {

            List<Object> lo = listob.get(i);

            if (lo != null) {
                Questions obj = new Questions();
                obj.setCourseid(courseid);
                obj.setPassagesid(String.valueOf(passagesid));
                obj.setZsdid(String.valueOf(zsdid));
                obj.setTeacherid(teacherid);
                obj.setStflag(stflag);
                obj.setType(Integer.valueOf(String.valueOf(lo.get(0))));
                obj.setTitle(String.valueOf(lo.get(1)));
                obj.setScore(Double.valueOf(String.valueOf(lo.get(6))));
                obj.setJx(String.valueOf(lo.get(8)));
                obj.setNycd(String.valueOf(lo.get(9)));
                if (String.valueOf(lo.get(0)).equals("1") || String.valueOf(lo.get(0)).equals("2")) {//选择题
                    obj.setAnswera(String.valueOf(lo.get(2)));
                    obj.setAnswerb(String.valueOf(lo.get(3)));
                    obj.setAnswerc(String.valueOf(lo.get(4)));
                    obj.setAnswerd(String.valueOf(lo.get(5)));
                    obj.setAnswer(String.valueOf(lo.get(7)));
                        if (String.valueOf(lo.get(7)).indexOf("A") > -1) {
                            obj.setOptionsA("true");
                        } else {
                            obj.setOptionsA("");
                        }
                        if (String.valueOf(lo.get(7)).indexOf("B") > -1) {
                            obj.setOptionsB("true");
                        } else {
                            obj.setOptionsB("");
                        }
                        if (String.valueOf(lo.get(7)).indexOf("C") > -1) {
                            obj.setOptionsC("true");
                        } else {
                            obj.setOptionsC("");
                        }
                        if (String.valueOf(lo.get(7)).indexOf("D") > -1) {
                            obj.setOptionsD("true");
                        } else {
                            obj.setOptionsD("");
                        }
                    questionsService.insert(obj);

                } else if (String.valueOf(lo.get(0)).equals("3")) {
                    obj.setAnswera(String.valueOf(lo.get(2)));
                    obj.setAnswerb(String.valueOf(lo.get(3)));
                    obj.setAnswer(String.valueOf(lo.get(7)));
                    if (obj.getAnswer().equals("正确")) {
                        obj.setOptionsA("true");
                    } else {
                        obj.setOptionsA("");
                    }
                    if (obj.getAnswer().equals("错误")) {
                        obj.setOptionsB("true");
                    } else {
                        obj.setOptionsB("");
                    }
                    questionsService.insertPDT(obj);
                }
                sucnum++;
            }
        }
        res.put("message", "文件导入成功" + sucnum + "条，失败" + erronum + "条!");
        return res;
    }

    /**
     * 修改一条数据
     *
     * @param questions 实体类
     * @return Response对象
     */
    @RequestMapping(value = "update", method = RequestMethod.POST)
    public ReturnData<Questions> update(Questions questions) {
        Questions result = null;
        if (questions.getType() == 1 || questions.getType() == 2) {
            result = questionsService.update(questions);
        }
        if (questions.getType() == 3) {
            result = questionsService.updatePDT(questions);
        }
        if (questions.getType() == 4 || questions.getType() == 5) {
            result = questionsService.updateJDT(questions);
        }
        if (result != null) {
            return ReturnData.UPDATE_SUCCESS(result);
        }
        return ReturnData.UPDATE_FAIL();
    }

    /**
     * 删除一条数据
     *
     * @param questions 参数对象
     * @return Response对象
     */
    @RequestMapping(value = "delete", method = RequestMethod.POST)
    public ReturnData<Questions> delete(Questions questions) {
        int result = questionsService.deleteById(questions.getId());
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
    public ReturnData<List<Questions>> selectAll(Questions questions) {
        List<Questions> questionss = questionsService.selectList(questions);
        if (questionss != null) {
            return ReturnData.GET_SUCCESS(questionss);
        }
        return ReturnData.GET_FAIL();
    }

    @RequestMapping(value = "selectPageForST", method = RequestMethod.POST)
    public ReturnData<PageResult> selectPageForST(Integer start, Integer limit, Questions questions) {
        PageResult pageResult = questionsService.selectPage(start, limit, questions);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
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
    public ReturnData<PageResult> selectPage(Integer start, Integer limit, Questions questions) {
        PageResult pageResult = questionsService.selectPage(start, limit, questions);
        if (pageResult != null) {
            return ReturnData.GET_SUCCESS(pageResult);
        }
        return ReturnData.GET_FAIL();
    }
    //刷题提交
    @RequestMapping(value = "submitForST", method = RequestMethod.POST)
    public HashMap<String, Object> submitForST(@RequestBody Questions questions) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        JSONArray jsonArray = JSONArray.fromObject(questions.getArray());
        String result = "";
        for (int i = 0; i < jsonArray.size(); i++) {//遍历操作转化json对象
            Object obj = jsonArray.get(i);
            JSONObject jsonObject = JSONObject.fromObject(obj);
            int questionid = Integer.valueOf(jsonObject.get("questionid").toString());
            Questions question = questionsService.selectById(questionid);

            String trueAnswer = "";
            if (jsonObject.get("optionid") != null) {
                trueAnswer = jsonObject.get("optionid").toString().replace("[", "").replace("]", "").replace(",", "").replace("\"", "");
                if (question.getType() == 2) {
                    trueAnswer = Info.myStrSort(trueAnswer);
                }
            }
            if (trueAnswer.equals(question.getAnswer())) {
                result = "正确";
                res.put("icon", 6);
            } else {
                result = "错误";
                res.put("icon", 5);
            }

            res.put("jx", question.getJx());
        }
        res.put("result", result);
        return res;
    }
}


