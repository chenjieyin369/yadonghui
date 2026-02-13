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


import com.cl.dao.ChangguanleixingDao;
import com.cl.entity.ChangguanleixingEntity;
import com.cl.service.ChangguanleixingService;
import com.cl.entity.view.ChangguanleixingView;

@Service("changguanleixingService")
public class ChangguanleixingServiceImpl extends ServiceImpl<ChangguanleixingDao, ChangguanleixingEntity> implements ChangguanleixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangguanleixingEntity> page = this.selectPage(
                new Query<ChangguanleixingEntity>(params).getPage(),
                new EntityWrapper<ChangguanleixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChangguanleixingEntity> wrapper) {
		  Page<ChangguanleixingView> page =new Query<ChangguanleixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ChangguanleixingView> selectListView(Wrapper<ChangguanleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangguanleixingView selectView(Wrapper<ChangguanleixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
