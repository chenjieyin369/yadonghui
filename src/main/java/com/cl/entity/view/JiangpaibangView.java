package com.cl.entity.view;

import com.cl.entity.JiangpaibangEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 奖牌榜
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@TableName("jiangpaibang")
public class JiangpaibangView  extends JiangpaibangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JiangpaibangView(){
	}
 
 	public JiangpaibangView(JiangpaibangEntity jiangpaibangEntity){
 	try {
			BeanUtils.copyProperties(this, jiangpaibangEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
