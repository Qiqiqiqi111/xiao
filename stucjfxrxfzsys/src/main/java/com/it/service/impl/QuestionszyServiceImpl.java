package com.it.service.impl;

import com.it.dao.MemberDao;
import com.it.dao.QuestionsDao;
import com.it.dao.SysuserDao;
import com.it.entity.Questionszy;
import com.it.dao.QuestionszyDao;
import com.it.service.QuestionszyService;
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
 * (Questionszy表)服务实现类
 *
 * @author makejava
 * @since
 */
@Service("questionszyService")
public class QuestionszyServiceImpl implements QuestionszyService {
    @Resource
    private QuestionszyDao questionszyDao;
    @Resource
    private QuestionsDao questionsDao;
    @Resource
    private MemberDao memberDao;
    @Resource
    private SysuserDao sysuserDao;
    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public Questionszy selectById(Integer id) {
        return this.questionszyDao.selectById(id);
    }

    /**
     * 分页查询
     *
     * @param start 查询起始位置
     * @param limit 查询条数
     * @return 对象列表
     */
    @Override
    public PageResult selectPage(int start, int limit, Questionszy questionszy) {
        PageRequest pageRequest = new PageRequest(start, limit);
        return PageUtils.getPageResult(pageRequest, getPageInfo(pageRequest, questionszy));
    }

    /**
     * 调用分页插件完成分页
     *
     * @param pageRequest
     * @return
     */
    private PageInfo<Questionszy> getPageInfo(PageRequest pageRequest, Questionszy questionszy) {
        int pageNum = pageRequest.getPageNum();
        int pageSize = pageRequest.getPageSize();
        PageHelper.startPage(pageNum, pageSize);
        List<Questionszy> questionszys = this.questionszyDao.selectList(questionszy);
        for(Questionszy obj:questionszys){
            obj.setMember(memberDao.selectById(obj.getStudentid()));
            obj.setQuestions(questionsDao.selectById(obj.getQuestionsid()));
            obj.setTeacher(sysuserDao.selectById(obj.getTeacherid()));
        }
        return new PageInfo<>(questionszys);
    }

    /**
     * 查询所有
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Questionszy> selectAll() {
        return this.questionszyDao.selectAll();
    }

    /**
     * 根据条件查询
     *
     * @return 实例对象的集合
     */
    @Override
    public List<Questionszy> selectList(Questionszy questionszy) {
        return this.questionszyDao.selectList(questionszy);
    }

    /**
     * 新增数据
     *
     * @param questionszy 实例对象
     * @return 实例对象
     */
    @Override
    public int insert(Questionszy questionszy) {
        return this.questionszyDao.insert(questionszy);
    }

    /**
     * 批量新增
     *
     * @param questionszys 实例对象的集合
     * @return 生效的条数
     */
    @Override
    public int batchInsert(List<Questionszy> questionszys) {
        return this.questionszyDao.batchInsert(questionszys);
    }

    /**
     * 修改数据
     *
     * @param questionszy 实例对象
     * @return 实例对象
     */
    @Override
    public Questionszy update(Questionszy questionszy) {
        this.questionszyDao.update(questionszy);
        return this.selectById(questionszy.getId());
    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public int deleteById(Integer id) {
        return this.questionszyDao.deleteById(id);
    }

    /**
     * 查询总数据数
     *
     * @return 数据总数
     */
    @Override
    public int count() {
        return this.questionszyDao.count();
    }
}


