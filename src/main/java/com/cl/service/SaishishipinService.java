package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.SaishishipinEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.SaishishipinView;


/**
 * 赛事视频
 *
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface SaishishipinService extends IService<SaishishipinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SaishishipinView> selectListView(Wrapper<SaishishipinEntity> wrapper);
   	
   	SaishishipinView selectView(@Param("ew") Wrapper<SaishishipinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SaishishipinEntity> wrapper);
   	

}

