package com.cl.dao;

import com.cl.entity.JiangpaibangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiangpaibangView;


/**
 * 奖牌榜
 * 
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface JiangpaibangDao extends BaseMapper<JiangpaibangEntity> {
	
	List<JiangpaibangView> selectListView(@Param("ew") Wrapper<JiangpaibangEntity> wrapper);

	List<JiangpaibangView> selectListView(Pagination page,@Param("ew") Wrapper<JiangpaibangEntity> wrapper);
	
	JiangpaibangView selectView(@Param("ew") Wrapper<JiangpaibangEntity> wrapper);
	

}
