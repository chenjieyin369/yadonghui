package com.cl.dao;

import com.cl.entity.YundongchangguanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongchangguanView;


/**
 * 运动场馆
 * 
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface YundongchangguanDao extends BaseMapper<YundongchangguanEntity> {
	
	List<YundongchangguanView> selectListView(@Param("ew") Wrapper<YundongchangguanEntity> wrapper);

	List<YundongchangguanView> selectListView(Pagination page,@Param("ew") Wrapper<YundongchangguanEntity> wrapper);
	
	YundongchangguanView selectView(@Param("ew") Wrapper<YundongchangguanEntity> wrapper);
	

}
