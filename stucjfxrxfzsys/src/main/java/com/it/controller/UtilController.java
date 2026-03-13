package com.it.controller;

import com.it.common.ReturnData;
import com.it.common.page.PageResult;
import com.it.entity.*;
import com.it.service.*;
import com.it.util.Info;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * (工具类)控制层
 *
 * @author makejava
 * @since 07-21 10:19:19
 */
@RestController
@RequestMapping("/util")
public class UtilController {
    /**
     * 服务对象
     */
    @Resource
    private SysuserService sysuserService;
    @Resource
    private MenusService menusService;


    @Resource
    private MemberService memberService;


    @Resource
    private CoursesService coursesService;


    @Resource
    private ExamDetailService examDetailService;

    @Resource
    private QuestionsService questionsService;


    @Resource
    private ExamService examService;

    @Resource
    private PapersService papersService;
    @Resource
    private CourseszsdService courseszsdService;


    @RequestMapping(value = "uploadImg", method = RequestMethod.POST)
    public Map uploadImg(MultipartFile file, HttpServletRequest request) {
        String prefix = "";
        String dateStr = "";
        //保存上传
        OutputStream out = null;
        InputStream fileInput = null;
        try {
            if (file != null) {
                String originalName = file.getOriginalFilename();
                prefix = originalName.substring(originalName.lastIndexOf(".") + 1);
                Date date = new Date();
                String uuid = UUID.randomUUID() + "";
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                dateStr = simpleDateFormat.format(date);
                //String filepath = "D:\\ebooksysimages\\" + dateStr+"\\"+uuid+"." + prefix;
                String filepath = request.getRealPath("/upload/") + "/" + uuid + "." + prefix;


                File files = new File(filepath);
                //打印查看上传路径
                if (!files.getParentFile().exists()) {
                    files.getParentFile().mkdirs();
                }
                file.transferTo(files);
                Map<String, Object> map2 = new HashMap<>();
                Map<String, Object> map = new HashMap<>();
                map.put("code", 0);
                map.put("msg", "");
                map.put("data", map2);
                //map2.put("src","/images/"+ dateStr+"/"+uuid+"." + prefix);
                map2.put("src", uuid + "." + prefix);
                return map;
            }

        } catch (Exception e) {
        } finally {
            try {
                if (out != null) {
                    out.close();
                }
                if (fileInput != null) {
                    fileInput.close();
                }
            } catch (IOException e) {
            }
        }
        Map<String, Object> map = new HashMap<>();
        map.put("code", 1);
        map.put("msg", "");
        return map;

    }


    @RequestMapping(value = "downloadFile", method = RequestMethod.GET)
    public Map downloadFile(String filename, HttpServletRequest request, HttpServletResponse response) {
        if (filename != null) {
            //设置文件路径
            String realPath = request.getRealPath("/upload/");
//            String realPath = "D:\\tmp\\";
            File file = new File(realPath, filename);
            if (file.exists()) {
                response.setContentType("application/octet-stream");//
                response.setHeader("content-type", "application/octet-stream");
                response.setHeader("Content-Disposition", "attachment;fileName=" + filename);// 设置文件名
                byte[] buffer = new byte[1024];
                FileInputStream fis = null;
                BufferedInputStream bis = null;
                try {
                    fis = new FileInputStream(file);
                    bis = new BufferedInputStream(fis);
                    OutputStream os = response.getOutputStream();
                    int i = bis.read(buffer);
                    while (i != -1) {
                        os.write(buffer, 0, i);
                        i = bis.read(buffer);
                    }
//                    System.out.println("success");
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    if (bis != null) {
                        try {
                            bis.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    if (fis != null) {
                        try {
                            fis.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        Map<String, Object> map = new HashMap<>();
        map.put("code", 1);
        map.put("msg", "");
        return null;

    }


    /**
     * 性别统计
     *
     * @param request
     * @param response
     * @return
     */
    @RequestMapping(value = "getSexTj", method = RequestMethod.POST)
    public HashMap<String, Object> getSexTj(HttpServletRequest request, HttpServletResponse response) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        int total = 0;
        int otherTotal = 0;
        Member p = new Member();
        p.setDelstatus(0);
        List<Member> list = memberService.selectList(p);
        List<PieData> pieDataList = new ArrayList<PieData>();
        int manNum = 0;
        int womenNum = 0;
        for (int i = 0; i < list.size(); i++) {
            Member t = list.get(i);
            if (t.getSex().equals("男")) {
                manNum++;
            }
            if (t.getSex().equals("女")) {
                womenNum++;
            }
        }
        PieData pieData = new PieData();
        pieData.setName("男");
        pieData.setValue(manNum);
        PieData pieData2 = new PieData();
        pieData2.setName("女");
        pieData2.setValue(womenNum);
        pieDataList.add(pieData);
        pieDataList.add(pieData2);
        res.put("pieDataList", pieDataList);
        res.put("total", total);
        return res;
    }


    //成绩分析
    @RequestMapping(value = "getCJFX", method = RequestMethod.POST)
    public HashMap<String, Object> getCJFX(int id, String type, HttpServletRequest request, HttpServletResponse response) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        List<Questions> list1 = new ArrayList<Questions>();
        List<Questions> list2 = new ArrayList<Questions>();
        List<Questions> list3 = new ArrayList<Questions>();
        int zqCount1 = 0;
        int zqCount2 = 0;
        int zqCount3 = 0;
        Exam exam = examService.selectById(id);
        int paperid = exam.getPaperid();
        Courses courses = coursesService.selectById(papersService.selectById(paperid).getCourseid());

        ExamDetail examDetail = new ExamDetail();
        examDetail.setExamid(id);
        List<ExamDetail> examDetailList = examDetailService.selectList(examDetail);
        for (ExamDetail examDetail1 : examDetailList) {
            Questions questions = questionsService.selectById(examDetail1.getQuestionid());
            if (questions.getType() == 1) {
                list1.add(questions);
                if (examDetail1.getAnswer().equals(questions.getAnswer())) {
                    zqCount1++;
                }
            }
            if (questions.getType() == 2) {
                list2.add(questions);
                if (examDetail1.getAnswer().equals(questions.getAnswer())) {
                    zqCount2++;
                }
            }
            if (questions.getType() == 3) {
                list3.add(questions);
                if (examDetail1.getAnswer().equals(questions.getAnswer())) {
                    zqCount3++;
                }
            }
        }
        //单选题
        List<PieData> pieDataList = new ArrayList<PieData>();
        PieData pieData = new PieData();
        pieData.setName("正确");
        pieData.setValue(zqCount1);
        PieData pieData2 = new PieData();
        pieData2.setName("错误");
        pieData2.setValue(list1.size() - zqCount1);
        pieDataList.add(pieData);
        pieDataList.add(pieData2);

        //多选题
        List<PieData> pieDataList2 = new ArrayList<PieData>();
        PieData pieData3 = new PieData();
        pieData3.setName("正确");
        pieData3.setValue(zqCount2);
        PieData pieData4 = new PieData();
        pieData4.setName("错误");
        pieData4.setValue(list2.size() - zqCount2);
        pieDataList2.add(pieData3);
        pieDataList2.add(pieData4);

        //单选题
        List<PieData> pieDataList3 = new ArrayList<PieData>();
        PieData pieData5 = new PieData();
        pieData5.setName("正确");
        pieData5.setValue(zqCount3);
        PieData pieData6 = new PieData();
        pieData6.setName("错误");
        pieData6.setValue(list3.size() - zqCount3);
        pieDataList3.add(pieData5);
        pieDataList3.add(pieData6);
        res.put("pieDataList1", pieDataList);
        res.put("pieDataList2", pieDataList2);
        res.put("pieDataList3", pieDataList3);


        //该成绩历次分数趋势
        int studentid = examService.selectById(id).getStudentid();
        Exam examP = new Exam();
        examP.setStudentid(studentid);
        examP.setCourseid(courses.getId());
        examP.setType(type);
        List<Exam> examList = examService.selectList(examP);
        ArrayList nlist = new ArrayList();
        ArrayList slist = new ArrayList();
        for (Exam exam1 : examList) {
            Papers papers = papersService.selectById(exam1.getPaperid());
            nlist.add(papers.getPaperTitle());
            slist.add(exam1.getScore());
        }
        res.put("nlist", nlist);
        res.put("slist", slist);

        return res;
    }


    @RequestMapping(value = "getCjTj", method = RequestMethod.POST)
    public HashMap<String, Object> getCjTj(int paperid, HttpServletRequest request, HttpServletResponse response) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        DecimalFormat df = new DecimalFormat("#.0");
        List dataAxis = new ArrayList();
        List dataval = new ArrayList();
        Papers papers = papersService.selectById(paperid);
        //计算出试卷的及格分
        double jgscore = Double.valueOf(df.format(papers.getTotalScore() * 0.6));

        Exam exam = new Exam();
        exam.setPaperid(paperid);
        List<Exam> examList = examService.selectList(exam);
        int jgCount = 0;
        int bjgCount = 0;
        for (Exam exam1 : examList) {
            if (exam1.getScore() >= jgscore) {
                jgCount++;
            } else {
                bjgCount++;
            }
        }

        dataAxis.add("及格");
        dataval.add(jgCount);
        dataAxis.add("不及格");
        dataval.add(bjgCount);


//        p.setTypeIs12("y");
//        p.setPOrderbyPlayerCount("y");
//        List dataAxis = new ArrayList();
//        List dataval = new ArrayList();
//        List<Coursewares> list = coursewaresService.selectList(p);
//        for(Coursewares coursewares:list){
//            dataAxis.add(coursewares.getTitle());
//            dataval.add(coursewares.getLovenum());
//        }
        res.put("dataAxis", dataAxis);
        res.put("dataval", dataval);
        return res;
    }

    //考试前的截止时间判断
    @RequestMapping(value = "endTimePDforKs", method = RequestMethod.POST)
    public HashMap<String, Object> endTimePDforKs(int id, HttpServletRequest request, HttpServletResponse response) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        Papers papers = papersService.selectById(id);
        String endtime = papers.getEnddate() + " " + papers.getEndtime();

        long minsNumber = Info.getBetweenDayNumber(endtime, Info.getDateStr());
        if (minsNumber < 0) {
            res.put("data", 0);
        } else {
            res.put("data", -1);
        }

        return res;
    }


    //知识点成绩分析
    @RequestMapping(value = "getZSDFX", method = RequestMethod.POST)
    public HashMap<String, Object> getZSDFX(int id, HttpServletRequest request, HttpServletResponse response) {
        HashMap<String, Object> res = new HashMap<String, Object>();
        //查试卷
        Exam exam = examService.selectById(id);
        int paperid = exam.getPaperid();
        Courses courses = coursesService.selectById(papersService.selectById(paperid).getCourseid());
        //查知识点
        Courseszsd courseszsd = new Courseszsd();
        courseszsd.setCourseid(courses.getId());
        List<Courseszsd> courseszsdList = courseszsdService.selectList(courseszsd);
        //查该试卷下各知识点所属试题的数量
        for (Courseszsd obj : courseszsdList) {
            Questions p1 = new Questions();
            p1.setZsdid(String.valueOf(obj.getId()));
            p1.setPaperid(paperid);
            List<Questions> questions = questionsService.selectByPaper(p1);
            obj.setQcount(questions.size());
            int zqcount = 0;
            //查每个知识点的正确率
            for (Questions q : questions) {
                //查出此人这次考试的各题是否正确
                ExamDetail p2 = new ExamDetail();
                p2.setExamid(exam.getId());
                p2.setQuestionid(q.getId());
                List<ExamDetail> examDetailList = examDetailService.selectList(p2);
                if (examDetailList.size() > 0) {
                    if (examDetailList.get(0).getAnswer().equals(q.getAnswer())) {//对比答案
                        zqcount++;
                    }
                }
            }
            obj.setZqcount(zqcount);
            //算出正确率
            if (obj.getQcount() > 0) {


                double zsdZql_t = Double.valueOf(obj.getZqcount()) / Double.valueOf(obj.getQcount()) * 100;
                String formatted = String.format("%.2f", zsdZql_t);
                obj.setZsdZql(formatted+"%");
            }else{
                obj.setZsdZql("该试卷无本知识点试题");
            }
        }
        res.put("zsdfxlist", courseszsdList);
        return res;
    }

    /**
     * 调用AI分析学生成绩数据 - 已迁移到前端
     *
     * @param id 考试ID
     * @param type 分析类型（1:成绩分析，2:薄弱知识点分析，3:学习方法推荐）
     * @param request 请求对象
     * @param response 响应对象
     * @return AI分析结果
     */
    @RequestMapping(value = "generateAIAnalysis", method = RequestMethod.POST)
    public ReturnData generateAIAnalysis(int id, int type, HttpServletRequest request, HttpServletResponse response) {
        try {
            // 获取当前登录用户
            Member member = (Member) request.getSession().getAttribute("sessionmember");
            if (member == null) {
                return new ReturnData("400", "请先登录", null);
            }
            
            // 直接返回提示信息，告知用户AI分析已迁移到前端实现
            return new ReturnData("200", "分析功能已更新", 
                "AI分析功能已迁移到前端实现，请直接使用aiAnalysis.html页面进行智能分析。");
            
        } catch (Exception e) {
            e.printStackTrace();
            return new ReturnData("500", "分析失败：" + e.getMessage(), null);
        }
    }
}


