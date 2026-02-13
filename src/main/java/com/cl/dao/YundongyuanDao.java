package com.cl.dao;

import com.cl.entity.YundongyuanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongyuanView;


/**
 * 运动员
 * 
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface YundongyuanDao extends BaseMapper<YundongyuanEntity> {
	
	List<YundongyuanView> selectListView(@Param("ew") Wrapper<YundongyuanEntity> wrapper);

	List<YundongyuanView> selectListView(Pagination page,@Param("ew") Wrapper<YundongyuanEntity> wrapper);
	
	YundongyuanView selectView(@Param("ew") Wrapper<YundongyuanEntity> wrapper);
	

}
