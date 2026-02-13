package com.cl.service.impl;

import com.cl.entity.YadongwenhuaEntity;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.YadongwenhuaDao;
import com.cl.service.YadongwenhuaService;
import com.cl.entity.view.YadongwenhuaView;

@Service("yadongwenhuaService")
public class YadongwenhuaServiceImpl extends ServiceImpl<YadongwenhuaDao, YadongwenhuaEntity> implements YadongwenhuaService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YadongwenhuaEntity> page = this.selectPage(
                new Query<YadongwenhuaEntity>(params).getPage(),
                new EntityWrapper<YadongwenhuaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YadongwenhuaEntity> wrapper) {
		  Page<YadongwenhuaView> page =new Query<YadongwenhuaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YadongwenhuaView> selectListView(Wrapper<YadongwenhuaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YadongwenhuaView selectView(Wrapper<YadongwenhuaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
