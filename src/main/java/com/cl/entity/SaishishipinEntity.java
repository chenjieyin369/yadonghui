package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 赛事视频
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@TableName("saishishipin")
public class SaishishipinEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public SaishishipinEntity() {
		
	}
	
	public SaishishipinEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 赛事名称
	 */
					
	private String saishimingcheng;
	
	/**
	 * 赛事类型
	 */
					
	private String saishileixing;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 赛事简介
	 */
					
	private String saishijianjie;
	
	/**
	 * 赛事视频
	 */
					
	private String saishishipin;
	
	/**
	 * 赛事详情
	 */
					
	private String saishixiangqing;
	
	/**
	 * 发布时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date fabushijian;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：赛事名称
	 */
	public void setSaishimingcheng(String saishimingcheng) {
		this.saishimingcheng = saishimingcheng;
	}
	/**
	 * 获取：赛事名称
	 */
	public String getSaishimingcheng() {
		return saishimingcheng;
	}
	/**
	 * 设置：赛事类型
	 */
	public void setSaishileixing(String saishileixing) {
		this.saishileixing = saishileixing;
	}
	/**
	 * 获取：赛事类型
	 */
	public String getSaishileixing() {
		return saishileixing;
	}
	/**
	 * 设置：图片
	 */
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
	/**
	 * 设置：赛事简介
	 */
	public void setSaishijianjie(String saishijianjie) {
		this.saishijianjie = saishijianjie;
	}
	/**
	 * 获取：赛事简介
	 */
	public String getSaishijianjie() {
		return saishijianjie;
	}
	/**
	 * 设置：赛事视频
	 */
	public void setSaishishipin(String saishishipin) {
		this.saishishipin = saishishipin;
	}
	/**
	 * 获取：赛事视频
	 */
	public String getSaishishipin() {
		return saishishipin;
	}
	/**
	 * 设置：赛事详情
	 */
	public void setSaishixiangqing(String saishixiangqing) {
		this.saishixiangqing = saishixiangqing;
	}
	/**
	 * 获取：赛事详情
	 */
	public String getSaishixiangqing() {
		return saishixiangqing;
	}
	/**
	 * 设置：发布时间
	 */
	public void setFabushijian(Date fabushijian) {
		this.fabushijian = fabushijian;
	}
	/**
	 * 获取：发布时间
	 */
	public Date getFabushijian() {
		return fabushijian;
	}

}
