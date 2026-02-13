package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;

import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;


/**
 * 亚冬会
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@TableName("yadongwenhua")
public class YadongwenhuaEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YadongwenhuaEntity() {
		
	}
	
	public YadongwenhuaEntity(T t) {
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
	 * 会徽
	 */
					
	private String huihui;
	
	/**
	 * 潮涌
	 */
					
	private String chaoyong;
	
	/**
	 * 核心图形
	 */
					
	private String hexintuxing;
	
	/**
	 * 吉祥物
	 */
					
	private String jixiangwu;
	
	/**
	 * 火炬
	 */
					
	private String huoju;
	
	/**
	 * 奖牌
	 */
					
	private String jiangpai;
	
	/**
	 * 色差系统
	 */
					
	private String sechaxitong;
	
	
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
	 * 设置：会徽
	 */
	public void setHuihui(String huihui) {
		this.huihui = huihui;
	}
	/**
	 * 获取：会徽
	 */
	public String getHuihui() {
		return huihui;
	}
	/**
	 * 设置：潮涌
	 */
	public void setChaoyong(String chaoyong) {
		this.chaoyong = chaoyong;
	}
	/**
	 * 获取：潮涌
	 */
	public String getChaoyong() {
		return chaoyong;
	}
	/**
	 * 设置：核心图形
	 */
	public void setHexintuxing(String hexintuxing) {
		this.hexintuxing = hexintuxing;
	}
	/**
	 * 获取：核心图形
	 */
	public String getHexintuxing() {
		return hexintuxing;
	}
	/**
	 * 设置：吉祥物
	 */
	public void setJixiangwu(String jixiangwu) {
		this.jixiangwu = jixiangwu;
	}
	/**
	 * 获取：吉祥物
	 */
	public String getJixiangwu() {
		return jixiangwu;
	}
	/**
	 * 设置：火炬
	 */
	public void setHuoju(String huoju) {
		this.huoju = huoju;
	}
	/**
	 * 获取：火炬
	 */
	public String getHuoju() {
		return huoju;
	}
	/**
	 * 设置：奖牌
	 */
	public void setJiangpai(String jiangpai) {
		this.jiangpai = jiangpai;
	}
	/**
	 * 获取：奖牌
	 */
	public String getJiangpai() {
		return jiangpai;
	}
	/**
	 * 设置：色差系统
	 */
	public void setSechaxitong(String sechaxitong) {
		this.sechaxitong = sechaxitong;
	}
	/**
	 * 获取：色差系统
	 */
	public String getSechaxitong() {
		return sechaxitong;
	}

}
