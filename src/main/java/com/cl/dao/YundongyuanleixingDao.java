package com.cl.dao;

import com.cl.entity.YundongyuanleixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongyuanleixingView;


/**
 * 运动员类型
 * 
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface YundongyuanleixingDao extends BaseMapper<YundongyuanleixingEntity> {
	
	List<YundongyuanleixingView> selectListView(@Param("ew") Wrapper<YundongyuanleixingEntity> wrapper);

	List<YundongyuanleixingView> selectListView(Pagination page,@Param("ew") Wrapper<YundongyuanleixingEntity> wrapper);
	
	YundongyuanleixingView selectView(@Param("ew") Wrapper<YundongyuanleixingEntity> wrapper);
	

}
