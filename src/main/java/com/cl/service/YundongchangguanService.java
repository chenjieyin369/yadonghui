package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YundongchangguanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongchangguanView;


/**
 * 运动场馆
 *
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface YundongchangguanService extends IService<YundongchangguanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YundongchangguanView> selectListView(Wrapper<YundongchangguanEntity> wrapper);
   	
   	YundongchangguanView selectView(@Param("ew") Wrapper<YundongchangguanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YundongchangguanEntity> wrapper);
   	

}

