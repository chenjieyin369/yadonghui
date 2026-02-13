package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.SaishileixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SaishileixingView;


/**
 * 赛事类型
 *
 * @author 
 * @email 
 * @date 2025-12-28 16:45:03
 */
public interface SaishileixingService extends IService<SaishileixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SaishileixingView> selectListView(Wrapper<SaishileixingEntity> wrapper);
   	
   	SaishileixingView selectView(@Param("ew") Wrapper<SaishileixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SaishileixingEntity> wrapper);
   	

}

