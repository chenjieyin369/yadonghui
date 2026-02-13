package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YundongyuanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YundongyuanView;


/**
 * 运动员
 *
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface YundongyuanService extends IService<YundongyuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YundongyuanView> selectListView(Wrapper<YundongyuanEntity> wrapper);
   	
   	YundongyuanView selectView(@Param("ew") Wrapper<YundongyuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YundongyuanEntity> wrapper);
   	

}

