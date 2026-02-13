package com.cl.entity.view;

import com.cl.entity.SaishileixingEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 赛事类型
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-12-28 16:45:03
 */
@TableName("saishileixing")
public class SaishileixingView  extends SaishileixingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public SaishileixingView(){
	}
 
 	public SaishileixingView(SaishileixingEntity saishileixingEntity){
 	try {
			BeanUtils.copyProperties(this, saishileixingEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
