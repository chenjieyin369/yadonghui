package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YadongwenhuaEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YadongwenhuaView;


/**
 * 亚冬会
 *
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface YadongwenhuaService extends IService<YadongwenhuaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YadongwenhuaView> selectListView(Wrapper<YadongwenhuaEntity> wrapper);
   	
   	YadongwenhuaView selectView(@Param("ew") Wrapper<YadongwenhuaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YadongwenhuaEntity> wrapper);
   	

}

