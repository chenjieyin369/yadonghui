package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.JiangpaibangEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.JiangpaibangView;


/**
 * 奖牌榜
 *
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface JiangpaibangService extends IService<JiangpaibangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiangpaibangView> selectListView(Wrapper<JiangpaibangEntity> wrapper);
   	
   	JiangpaibangView selectView(@Param("ew") Wrapper<JiangpaibangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiangpaibangEntity> wrapper);
   	

}

