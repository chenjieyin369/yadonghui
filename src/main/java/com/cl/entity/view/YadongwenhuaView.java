package com.cl.entity.view;

import com.cl.entity.YadongwenhuaEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;


/**
 * 亚冬会
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@TableName("yadongwenhua")
public class YadongwenhuaView  extends YadongwenhuaEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public YadongwenhuaView(){
	}
 
 	public YadongwenhuaView(YadongwenhuaEntity yadongwenhuaEntity){
 	try {
			BeanUtils.copyProperties(this, yadongwenhuaEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
