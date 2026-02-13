package com.cl.dao;

import com.cl.entity.DiscussyundongchangguanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussyundongchangguanView;


/**
 * 运动场馆评论表
 * 
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface DiscussyundongchangguanDao extends BaseMapper<DiscussyundongchangguanEntity> {
	
	List<DiscussyundongchangguanView> selectListView(@Param("ew") Wrapper<DiscussyundongchangguanEntity> wrapper);

	List<DiscussyundongchangguanView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussyundongchangguanEntity> wrapper);
	
	DiscussyundongchangguanView selectView(@Param("ew") Wrapper<DiscussyundongchangguanEntity> wrapper);
	

}
