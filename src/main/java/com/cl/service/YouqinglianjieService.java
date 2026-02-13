package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YouqinglianjieEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YouqinglianjieView;


/**
 * 友情链接
 *
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
public interface YouqinglianjieService extends IService<YouqinglianjieEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YouqinglianjieView> selectListView(Wrapper<YouqinglianjieEntity> wrapper);
   	
   	YouqinglianjieView selectView(@Param("ew") Wrapper<YouqinglianjieEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YouqinglianjieEntity> wrapper);
   	

}

