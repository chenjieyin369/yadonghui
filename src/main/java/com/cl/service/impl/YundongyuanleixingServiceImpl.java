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


import com.cl.dao.YundongyuanleixingDao;
import com.cl.entity.YundongyuanleixingEntity;
import com.cl.service.YundongyuanleixingService;
import com.cl.entity.view.YundongyuanleixingView;

@Service("yundongyuanleixingService")
public class YundongyuanleixingServiceImpl extends ServiceImpl<YundongyuanleixingDao, YundongyuanleixingEntity> implements YundongyuanleixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YundongyuanleixingEntity> page = this.selectPage(
                new Query<YundongyuanleixingEntity>(params).getPage(),
                new EntityWrapper<YundongyuanleixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YundongyuanleixingEntity> wrapper) {
		  Page<YundongyuanleixingView> page =new Query<YundongyuanleixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YundongyuanleixingView> selectListView(Wrapper<YundongyuanleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YundongyuanleixingView selectView(Wrapper<YundongyuanleixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
