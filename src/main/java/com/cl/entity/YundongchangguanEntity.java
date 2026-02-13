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
 * 运动场馆
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@TableName("yundongchangguan")
public class YundongchangguanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YundongchangguanEntity() {
		
	}
	
	public YundongchangguanEntity(T t) {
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
	 * 场馆名称
	 */
					
	private String changguanmingcheng;
	
	/**
	 * 场馆类型
	 */
					
	private String changguanleixing;
	
	/**
	 * 场馆图片
	 */
					
	private String changguantupian;
	
	/**
	 * 日程安排
	 */
					
	private String richenganpai;
	
	/**
	 * 场馆设备
	 */
					
	private String changguanshebei;
	
	/**
	 * 场馆设施
	 */
					
	private String changguansheshi;
	
	/**
	 * 场馆位置
	 */
					
	private String changguanweizhi;
	
	/**
	 * 场馆详情
	 */
					
	private String changguanxiangqing;
	
	/**
	 * 收藏数量
	 */
					
	private Integer storeupnum;
	
	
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
	 * 设置：场馆名称
	 */
	public void setChangguanmingcheng(String changguanmingcheng) {
		this.changguanmingcheng = changguanmingcheng;
	}
	/**
	 * 获取：场馆名称
	 */
	public String getChangguanmingcheng() {
		return changguanmingcheng;
	}
	/**
	 * 设置：场馆类型
	 */
	public void setChangguanleixing(String changguanleixing) {
		this.changguanleixing = changguanleixing;
	}
	/**
	 * 获取：场馆类型
	 */
	public String getChangguanleixing() {
		return changguanleixing;
	}
	/**
	 * 设置：场馆图片
	 */
	public void setChangguantupian(String changguantupian) {
		this.changguantupian = changguantupian;
	}
	/**
	 * 获取：场馆图片
	 */
	public String getChangguantupian() {
		return changguantupian;
	}
	/**
	 * 设置：日程安排
	 */
	public void setRichenganpai(String richenganpai) {
		this.richenganpai = richenganpai;
	}
	/**
	 * 获取：日程安排
	 */
	public String getRichenganpai() {
		return richenganpai;
	}
	/**
	 * 设置：场馆设备
	 */
	public void setChangguanshebei(String changguanshebei) {
		this.changguanshebei = changguanshebei;
	}
	/**
	 * 获取：场馆设备
	 */
	public String getChangguanshebei() {
		return changguanshebei;
	}
	/**
	 * 设置：场馆设施
	 */
	public void setChangguansheshi(String changguansheshi) {
		this.changguansheshi = changguansheshi;
	}
	/**
	 * 获取：场馆设施
	 */
	public String getChangguansheshi() {
		return changguansheshi;
	}
	/**
	 * 设置：场馆位置
	 */
	public void setChangguanweizhi(String changguanweizhi) {
		this.changguanweizhi = changguanweizhi;
	}
	/**
	 * 获取：场馆位置
	 */
	public String getChangguanweizhi() {
		return changguanweizhi;
	}
	/**
	 * 设置：场馆详情
	 */
	public void setChangguanxiangqing(String changguanxiangqing) {
		this.changguanxiangqing = changguanxiangqing;
	}
	/**
	 * 获取：场馆详情
	 */
	public String getChangguanxiangqing() {
		return changguanxiangqing;
	}
	/**
	 * 设置：收藏数量
	 */
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	/**
	 * 获取：收藏数量
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}

}
