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


import com.cl.dao.SaishileixingDao;
import com.cl.entity.SaishileixingEntity;
import com.cl.service.SaishileixingService;
import com.cl.entity.view.SaishileixingView;

@Service("saishileixingService")
public class SaishileixingServiceImpl extends ServiceImpl<SaishileixingDao, SaishileixingEntity> implements SaishileixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SaishileixingEntity> page = this.selectPage(
                new Query<SaishileixingEntity>(params).getPage(),
                new EntityWrapper<SaishileixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SaishileixingEntity> wrapper) {
		  Page<SaishileixingView> page =new Query<SaishileixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<SaishileixingView> selectListView(Wrapper<SaishileixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SaishileixingView selectView(Wrapper<SaishileixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
