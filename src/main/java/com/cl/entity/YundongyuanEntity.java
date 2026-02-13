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
 * 运动员
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@TableName("yundongyuan")
public class YundongyuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YundongyuanEntity() {
		
	}
	
	public YundongyuanEntity(T t) {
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
	 * 项目
	 */
					
	private String xiangmu;
	
	/**
	 * 运动员类型
	 */
					
	private String yundongyuanleixing;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 领队人
	 */
					
	private String lingduiren;
	
	/**
	 * 教练
	 */
					
	private String jiaolian;
	
	/**
	 * 医生
	 */
					
	private String yisheng;
	
	/**
	 * 翻译
	 */
					
	private String fanyi;
	
	/**
	 * 男运动员
	 */
					
	private String nanyundongyuan;
	
	/**
	 * 女运动员
	 */
					
	private String nvyundongyuan;
	
	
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
	 * 设置：项目
	 */
	public void setXiangmu(String xiangmu) {
		this.xiangmu = xiangmu;
	}
	/**
	 * 获取：项目
	 */
	public String getXiangmu() {
		return xiangmu;
	}
	/**
	 * 设置：运动员类型
	 */
	public void setYundongyuanleixing(String yundongyuanleixing) {
		this.yundongyuanleixing = yundongyuanleixing;
	}
	/**
	 * 获取：运动员类型
	 */
	public String getYundongyuanleixing() {
		return yundongyuanleixing;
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
	 * 设置：领队人
	 */
	public void setLingduiren(String lingduiren) {
		this.lingduiren = lingduiren;
	}
	/**
	 * 获取：领队人
	 */
	public String getLingduiren() {
		return lingduiren;
	}
	/**
	 * 设置：教练
	 */
	public void setJiaolian(String jiaolian) {
		this.jiaolian = jiaolian;
	}
	/**
	 * 获取：教练
	 */
	public String getJiaolian() {
		return jiaolian;
	}
	/**
	 * 设置：医生
	 */
	public void setYisheng(String yisheng) {
		this.yisheng = yisheng;
	}
	/**
	 * 获取：医生
	 */
	public String getYisheng() {
		return yisheng;
	}
	/**
	 * 设置：翻译
	 */
	public void setFanyi(String fanyi) {
		this.fanyi = fanyi;
	}
	/**
	 * 获取：翻译
	 */
	public String getFanyi() {
		return fanyi;
	}
	/**
	 * 设置：男运动员
	 */
	public void setNanyundongyuan(String nanyundongyuan) {
		this.nanyundongyuan = nanyundongyuan;
	}
	/**
	 * 获取：男运动员
	 */
	public String getNanyundongyuan() {
		return nanyundongyuan;
	}
	/**
	 * 设置：女运动员
	 */
	public void setNvyundongyuan(String nvyundongyuan) {
		this.nvyundongyuan = nvyundongyuan;
	}
	/**
	 * 获取：女运动员
	 */
	public String getNvyundongyuan() {
		return nvyundongyuan;
	}

}
