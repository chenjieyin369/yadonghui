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


import com.cl.dao.YouqinglianjieDao;
import com.cl.entity.YouqinglianjieEntity;
import com.cl.service.YouqinglianjieService;
import com.cl.entity.view.YouqinglianjieView;

@Service("youqinglianjieService")
public class YouqinglianjieServiceImpl extends ServiceImpl<YouqinglianjieDao, YouqinglianjieEntity> implements YouqinglianjieService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YouqinglianjieEntity> page = this.selectPage(
                new Query<YouqinglianjieEntity>(params).getPage(),
                new EntityWrapper<YouqinglianjieEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YouqinglianjieEntity> wrapper) {
		  Page<YouqinglianjieView> page =new Query<YouqinglianjieView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YouqinglianjieView> selectListView(Wrapper<YouqinglianjieEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YouqinglianjieView selectView(Wrapper<YouqinglianjieEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
