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


import com.cl.dao.YundongyuanDao;
import com.cl.entity.YundongyuanEntity;
import com.cl.service.YundongyuanService;
import com.cl.entity.view.YundongyuanView;

@Service("yundongyuanService")
public class YundongyuanServiceImpl extends ServiceImpl<YundongyuanDao, YundongyuanEntity> implements YundongyuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YundongyuanEntity> page = this.selectPage(
                new Query<YundongyuanEntity>(params).getPage(),
                new EntityWrapper<YundongyuanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YundongyuanEntity> wrapper) {
		  Page<YundongyuanView> page =new Query<YundongyuanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YundongyuanView> selectListView(Wrapper<YundongyuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YundongyuanView selectView(Wrapper<YundongyuanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
