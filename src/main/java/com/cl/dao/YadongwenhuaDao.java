package com.cl.dao;

import com.cl.entity.YadongwenhuaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YadongwenhuaView;


/**
 * 亚冬会
 * 
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface YadongwenhuaDao extends BaseMapper<YadongwenhuaEntity> {
	
	List<YadongwenhuaView> selectListView(@Param("ew") Wrapper<YadongwenhuaEntity> wrapper);

	List<YadongwenhuaView> selectListView(Pagination page,@Param("ew") Wrapper<YadongwenhuaEntity> wrapper);
	
	YadongwenhuaView selectView(@Param("ew") Wrapper<YadongwenhuaEntity> wrapper);
	

}
