package com.cl.dao;

import com.cl.entity.SaishileixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SaishileixingView;


/**
 * 赛事类型
 * 
 * @author 
 * @email 
 * @date 2025-12-28 16:45:03
 */
public interface SaishileixingDao extends BaseMapper<SaishileixingEntity> {
	
	List<SaishileixingView> selectListView(@Param("ew") Wrapper<SaishileixingEntity> wrapper);

	List<SaishileixingView> selectListView(Pagination page,@Param("ew") Wrapper<SaishileixingEntity> wrapper);
	
	SaishileixingView selectView(@Param("ew") Wrapper<SaishileixingEntity> wrapper);
	

}
