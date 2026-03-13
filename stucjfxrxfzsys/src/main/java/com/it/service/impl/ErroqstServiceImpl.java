package com.it.service.impl;

import com.it.dao.QuestionsDao;
import com.it.dao.QuestionsDetailDao;
import com.it.entity.Erroqst;
import com.it.dao.ErroqstDao;
import com.it.entity.Questions;
import com.it.entity.QuestionsDetail;
import com.it.service.ErroqstService;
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
 * (Erroqst表)服务实现类
 *
 * @author makejava
 * @since -03-07 20:45:31
 */
@Service("erroqstService")
public class ErroqstServiceImpl implements ErroqstService {
    @Resource
    private ErroqstDao erroqstDao;

    @Resource
    private QuestionsDao questionsDao;

    @Resource
    private QuestionsDetailDao questionsDetailDao;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Erroqst selectById(Integer id) {
        return this.erroqstDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Erroqst erroqst) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, erroqst));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Erroqst> getPageInfo(PageRequest pageRequest, Erroqst erroqst) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Erroqst> erroqsts = this.erroqstDao.selectList(erroqst);
        for(Erroqst obj:erroqsts){
            Questions questions = questionsDao.selectById(obj.getQuestionid());
            QuestionsDetail param = new QuestionsDetail();
            param.setQuestionid(obj.getQuestionid());
            List<QuestionsDetail> questionsDetailList = questionsDetailDao.selectList(param);
            questions.setQuestionsDetailList(questionsDetailList);
            obj.setQuestions(questions);
        }
        return new PageInfo<>(erroqsts);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Erroqst> selectAll() {
        return this.erroqstDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Erroqst> selectList(Erroqst erroqst) {
        return this.erroqstDao.selectList(erroqst);
    }

    /**
     * 新增数据
     *
     * @param erroqst 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Erroqst erroqst) {
        return this.erroqstDao.insert(erroqst);
    }

    /**
     * 批量新增
     *
     * @param erroqsts 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Erroqst> erroqsts) {
        return this.erroqstDao.batchInsert(erroqsts);
    }

    /**
     * 修改数据
     *
     * @param erroqst 实例对象
     * @return 实例对象
     */
    @Override
    public Erroqst update(Erroqst erroqst) {
        this.erroqstDao.update(erroqst);
        return this.selectById(erroqst.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.erroqstDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.erroqstDao.count();
    }
}


