package com.cl.dao;

import com.cl.entity.SaishixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SaishixinxiView;


/**
 * 赛事信息
 * 
 * @author 
 * @email 
 * @date 2025-12-28 16:45:03
 */
public interface SaishixinxiDao extends BaseMapper<SaishixinxiEntity> {
	
	List<SaishixinxiView> selectListView(@Param("ew") Wrapper<SaishixinxiEntity> wrapper);

	List<SaishixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<SaishixinxiEntity> wrapper);
	
	SaishixinxiView selectView(@Param("ew") Wrapper<SaishixinxiEntity> wrapper);
	

}
