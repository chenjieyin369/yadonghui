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


import com.cl.dao.SaishixinxiDao;
import com.cl.entity.SaishixinxiEntity;
import com.cl.service.SaishixinxiService;
import com.cl.entity.view.SaishixinxiView;

@Service("saishixinxiService")
public class SaishixinxiServiceImpl extends ServiceImpl<SaishixinxiDao, SaishixinxiEntity> implements SaishixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SaishixinxiEntity> page = this.selectPage(
                new Query<SaishixinxiEntity>(params).getPage(),
                new EntityWrapper<SaishixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SaishixinxiEntity> wrapper) {
		  Page<SaishixinxiView> page =new Query<SaishixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<SaishixinxiView> selectListView(Wrapper<SaishixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SaishixinxiView selectView(Wrapper<SaishixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
