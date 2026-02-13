package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussyundongchangguanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussyundongchangguanView;


/**
 * 运动场馆评论表
 *
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface DiscussyundongchangguanService extends IService<DiscussyundongchangguanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussyundongchangguanView> selectListView(Wrapper<DiscussyundongchangguanEntity> wrapper);
   	
   	DiscussyundongchangguanView selectView(@Param("ew") Wrapper<DiscussyundongchangguanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussyundongchangguanEntity> wrapper);
   	

}

