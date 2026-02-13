package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.JiangpaibangDao;
import com.cl.entity.JiangpaibangEntity;
import com.cl.service.JiangpaibangService;
import com.cl.entity.view.JiangpaibangView;

@Service("jiangpaibangService")
public class JiangpaibangServiceImpl extends ServiceImpl<JiangpaibangDao, JiangpaibangEntity> implements JiangpaibangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiangpaibangEntity> page = this.selectPage(
                new Query<JiangpaibangEntity>(params).getPage(),
                new EntityWrapper<JiangpaibangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiangpaibangEntity> wrapper) {
		  Page<JiangpaibangView> page =new Query<JiangpaibangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<JiangpaibangView> selectListView(Wrapper<JiangpaibangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiangpaibangView selectView(Wrapper<JiangpaibangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
