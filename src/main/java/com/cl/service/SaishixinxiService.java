package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.SaishixinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SaishixinxiView;


/**
 * 赛事信息
 *
 * @author 
 * @email 
 * @date 2025-12-28 16:45:03
 */
public interface SaishixinxiService extends IService<SaishixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SaishixinxiView> selectListView(Wrapper<SaishixinxiEntity> wrapper);
   	
   	SaishixinxiView selectView(@Param("ew") Wrapper<SaishixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SaishixinxiEntity> wrapper);
   	

}

