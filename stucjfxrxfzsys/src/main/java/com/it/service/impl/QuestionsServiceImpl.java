package com.it.service.impl;

import com.it.dao.*;
import com.it.entity.Questions;
import com.it.entity.QuestionsDetail;
import com.it.service.QuestionsService;
import org.springframework.stereotype.Service;
import com.it.common.page.PageResult;
import com.it.common.page.PageRequest;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.it.common.util.PageUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * (Questions表)服务实现类
 *
 * @author makejava
 * @since 11-26 22:56:13
 */
@Service("questionsService")
public class QuestionsServiceImpl implements QuestionsService {
    @Resource
    private QuestionsDao questionsDao;
    @Resource
    private CoursesDao coursesDao;

    @Resource
    private SysuserDao sysuserDao;

    @Resource
    private QuestionsDetailDao questionsDetailDao;

    @Resource
    private PassagesDao passagesDao;
    @Resource
    private CourseszsdDao courseszsdDao;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Questions selectById(Integer id) {
        Questions obj = this.questionsDao.selectById(id);
        QuestionsDetail questionsDetail = new QuestionsDetail();
        questionsDetail.setQuestionid(obj.getId());
        List<QuestionsDetail> questionsDetailList = questionsDetailDao.selectList(questionsDetail);
        //选择题
        if(obj.getType() == 1 || obj.getType() ==2){
            for(QuestionsDetail questionsDetail1:questionsDetailList){
                if(questionsDetail1.getOptions().equals("A")){
                    obj.setAnswera(questionsDetail1.getContent());
                    obj.setOptionsA(questionsDetail1.getIstrue());
                }
                if(questionsDetail1.getOptions().equals("B")){
                    obj.setAnswerb(questionsDetail1.getContent());
                    obj.setOptionsB(questionsDetail1.getIstrue());
                }
                if(questionsDetail1.getOptions().equals("C")){
                    obj.setAnswerc(questionsDetail1.getContent());
                    obj.setOptionsC(questionsDetail1.getIstrue());
                }
                if(questionsDetail1.getOptions().equals("D")){
                    obj.setAnswerd(questionsDetail1.getContent());
                    obj.setOptionsD(questionsDetail1.getIstrue());
                }
            }
        }else if(obj.getType() == 3){
            for(QuestionsDetail questionsDetail1:questionsDetailList){
                if(questionsDetail1.getOptions().equals("正确")){
                    obj.setAnswera(questionsDetail1.getContent());
                    obj.setOptionsA(questionsDetail1.getIstrue());
                }
                if(questionsDetail1.getOptions().equals("错误")){
                    obj.setAnswerb(questionsDetail1.getContent());
                    obj.setOptionsB(questionsDetail1.getIstrue());
                }

            }
        }

        return obj;
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Questions questions) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, questions));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Questions> getPageInfo(PageRequest pageRequest, Questions questions) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Questions> questionss = this.questionsDao.selectList(questions);

        for(Questions obj:questionss){
            obj.setCourses(coursesDao.selectById(obj.getCourseid()));
            if(obj.getTeacherid() > 0){
                obj.setTeacher(sysuserDao.selectById(obj.getTeacherid()));
            }
            obj.setPassages(passagesDao.selectById(Integer.valueOf(obj.getPassagesid())));
            obj.setCourseszsd(courseszsdDao.selectById(Integer.valueOf(obj.getZsdid())));

            QuestionsDetail questionsDetailP = new QuestionsDetail();
            questionsDetailP.setQuestionid(obj.getId());
            List<QuestionsDetail> questionsDetailList = questionsDetailDao.selectList(questionsDetailP);
            obj.setQuestionsDetailList(questionsDetailList);

        }
        return new PageInfo<>(questionss);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Questions> selectAll() {
        return this.questionsDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Questions> selectList(Questions questions) {
        List<Questions> questionss =  this.questionsDao.selectList(questions);
        for(Questions obj:questionss){
            obj.setCourses(coursesDao.selectById(obj.getCourseid()));
            obj.setTeacher(sysuserDao.selectById(obj.getTeacherid()));
            obj.setPassages(passagesDao.selectById(Integer.valueOf(obj.getPassagesid())));
        }
        return questionss;
    }

    /**
     * 新增数据
     *
     * @param questions 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Questions questions) {
        String answer = "";
        if(questions.getOptionsA().equals("true")){
            answer +="A";
        }
        if(questions.getOptionsB().equals("true")){
            answer +="B";
        }
        if(questions.getOptionsC().equals("true")){
            answer +="C";
        }
        if(questions.getOptionsD().equals("true")){
            answer +="D";
        }
        questions.setAnswer(answer);
        int ret = this.questionsDao.insert(questions);
        QuestionsDetail qdA = new QuestionsDetail();
        QuestionsDetail qdB = new QuestionsDetail();
        QuestionsDetail qdC = new QuestionsDetail();
        QuestionsDetail qdD = new QuestionsDetail();
        qdA.setQuestionid(questions.getId());
        qdA.setOptions("A");
        qdA.setContent(questions.getAnswera());
        qdA.setIstrue(questions.getOptionsA().equals("true")?"true":"");
        questionsDetailDao.insert(qdA);

        qdB.setQuestionid(questions.getId());
        qdB.setOptions("B");
        qdB.setContent(questions.getAnswerb());
        qdB.setIstrue(questions.getOptionsB().equals("true")?"true":"");
        questionsDetailDao.insert(qdB);

        qdC.setQuestionid(questions.getId());
        qdC.setOptions("C");
        qdC.setContent(questions.getAnswerc());
        qdC.setIstrue(questions.getOptionsC().equals("true")?"true":"");
        questionsDetailDao.insert(qdC);

        qdD.setQuestionid(questions.getId());
        qdD.setOptions("D");
        qdD.setContent(questions.getAnswerd());
        qdD.setIstrue(questions.getOptionsD().equals("true")?"true":"");
        questionsDetailDao.insert(qdD);

        return ret;
    }

    @Override
    public int insertPDT(Questions questions) {
        String answer = "";
        if(questions.getOptionsA().equals("true")){
            answer +="正确";
        }
        if(questions.getOptionsB().equals("true")){
            answer +="错误";
        }

        questions.setAnswer(answer);
        int ret = this.questionsDao.insert(questions);
        QuestionsDetail qdA = new QuestionsDetail();
        QuestionsDetail qdB = new QuestionsDetail();
        qdA.setQuestionid(questions.getId());
        qdA.setOptions("正确");
        qdA.setContent(questions.getAnswera());
        qdA.setIstrue(questions.getOptionsA().equals("true")?"true":"");
        questionsDetailDao.insert(qdA);

        qdB.setQuestionid(questions.getId());
        qdB.setOptions("错误");
        qdB.setContent(questions.getAnswerb());
        qdB.setIstrue(questions.getOptionsB().equals("true")?"true":"");
        questionsDetailDao.insert(qdB);

        return ret;
    }

    @Override
    public int insertJDT(Questions questions) {
        return this.questionsDao.insert(questions);
    }

    /**
     * 批量新增
     *
     * @param questionss 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Questions> questionss) {
        return this.questionsDao.batchInsert(questionss);
    }

    /**
     * 修改数据
     *
     * @param questions 实例对象
     * @return 实例对象
     */
    @Override
    public Questions update(Questions questions) {

        String answer = "";
        if(questions.getOptionsA().equals("true")){
            answer +="A";
        }
        if(questions.getOptionsB().equals("true")){
            answer +="B";
        }
        if(questions.getOptionsC().equals("true")){
            answer +="C";
        }
        if(questions.getOptionsD().equals("true")){
            answer +="D";
        }
        questions.setAnswer(answer);
        this.questionsDao.update(questions);
        QuestionsDetail questionsDetailP = new QuestionsDetail();
        questionsDetailP.setQuestionid(questions.getId());
        List<QuestionsDetail> questionsDetailList = this.questionsDetailDao.selectList(questionsDetailP);
        for(QuestionsDetail del:questionsDetailList){
            this.questionsDetailDao.deleteById(del.getId());
        }
        QuestionsDetail qdA = new QuestionsDetail();
        QuestionsDetail qdB = new QuestionsDetail();
        QuestionsDetail qdC = new QuestionsDetail();
        QuestionsDetail qdD = new QuestionsDetail();
        qdA.setQuestionid(questions.getId());
        qdA.setOptions("A");
        qdA.setContent(questions.getAnswera());
        qdA.setIstrue(questions.getOptionsA().equals("true")?"true":"");
        questionsDetailDao.insert(qdA);

        qdB.setQuestionid(questions.getId());
        qdB.setOptions("B");
        qdB.setContent(questions.getAnswerb());
        qdB.setIstrue(questions.getOptionsB().equals("true")?"true":"");
        questionsDetailDao.insert(qdB);

        qdC.setQuestionid(questions.getId());
        qdC.setOptions("C");
        qdC.setContent(questions.getAnswerc());
        qdC.setIstrue(questions.getOptionsC().equals("true")?"true":"");
        questionsDetailDao.insert(qdC);

        qdD.setQuestionid(questions.getId());
        qdD.setOptions("D");
        qdD.setContent(questions.getAnswerd());
        qdD.setIstrue(questions.getOptionsD().equals("true")?"true":"");
        questionsDetailDao.insert(qdD);


        return this.selectById(questions.getId());
    }

    @Override
    public Questions updatePDT(Questions questions) {
        String answer = "";
        if(questions.getOptionsA().equals("true")){
            answer +="正确";
        }
        if(questions.getOptionsB().equals("true")){
            answer +="错误";
        }
        questions.setAnswer(answer);
        this.questionsDao.update(questions);
        QuestionsDetail questionsDetailP = new QuestionsDetail();
        questionsDetailP.setQuestionid(questions.getId());
        List<QuestionsDetail> questionsDetailList = this.questionsDetailDao.selectList(questionsDetailP);
        for(QuestionsDetail del:questionsDetailList){
            this.questionsDetailDao.deleteById(del.getId());
        }
        QuestionsDetail qdA = new QuestionsDetail();
        QuestionsDetail qdB = new QuestionsDetail();
        qdA.setQuestionid(questions.getId());
        qdA.setOptions("正确");
        qdA.setContent(questions.getAnswera());
        qdA.setIstrue(questions.getOptionsA().equals("true")?"true":"");
        questionsDetailDao.insert(qdA);

        qdB.setQuestionid(questions.getId());
        qdB.setOptions("错误");
        qdB.setContent(questions.getAnswerb());
        qdB.setIstrue(questions.getOptionsB().equals("true")?"true":"");
        questionsDetailDao.insert(qdB);

        return this.selectById(questions.getId());
    }
    @Override
    public Questions updateJDT(Questions questions) {
        this.questionsDao.update(questions);
        return questions;
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.questionsDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.questionsDao.count();
    }

    @Override
    public List<Questions> selectByPaper(Questions questions) {
        return this.questionsDao.selectByPaper(questions);
    }
}


