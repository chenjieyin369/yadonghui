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
 * 赛事信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-12-28 16:45:03
 */
@TableName("saishixinxi")
public class SaishixinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public SaishixinxiEntity() {
		
	}
	
	public SaishixinxiEntity(T t) {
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
	 * 封面
	 */
					
	private String fengmian;
	
	/**
	 * 赛事类型
	 */
					
	private String saishileixing;
	
	/**
	 * 举办日期
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date jubanriqi;
	
	/**
	 * 进场时间
	 */
					
	private String jinchangshijian;
	
	/**
	 * 举办地点
	 */
					
	private String jubandidian;
	
	/**
	 * 票价类型
	 */
					
	private String piaojialeixing;
	
	/**
	 * 门票价格
	 */
					
	private Double menpiaojiage;
	
	/**
	 * 赛事简介
	 */
					
	private String saishijianjie;
	
	/**
	 * 发布时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date fabushijian;
	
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
	 * 设置：封面
	 */
	public void setFengmian(String fengmian) {
		this.fengmian = fengmian;
	}
	/**
	 * 获取：封面
	 */
	public String getFengmian() {
		return fengmian;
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
	 * 设置：举办日期
	 */
	public void setJubanriqi(Date jubanriqi) {
		this.jubanriqi = jubanriqi;
	}
	/**
	 * 获取：举办日期
	 */
	public Date getJubanriqi() {
		return jubanriqi;
	}
	/**
	 * 设置：进场时间
	 */
	public void setJinchangshijian(String jinchangshijian) {
		this.jinchangshijian = jinchangshijian;
	}
	/**
	 * 获取：进场时间
	 */
	public String getJinchangshijian() {
		return jinchangshijian;
	}
	/**
	 * 设置：举办地点
	 */
	public void setJubandidian(String jubandidian) {
		this.jubandidian = jubandidian;
	}
	/**
	 * 获取：举办地点
	 */
	public String getJubandidian() {
		return jubandidian;
	}
	/**
	 * 设置：票价类型
	 */
	public void setPiaojialeixing(String piaojialeixing) {
		this.piaojialeixing = piaojialeixing;
	}
	/**
	 * 获取：票价类型
	 */
	public String getPiaojialeixing() {
		return piaojialeixing;
	}
	/**
	 * 设置：门票价格
	 */
	public void setMenpiaojiage(Double menpiaojiage) {
		this.menpiaojiage = menpiaojiage;
	}
	/**
	 * 获取：门票价格
	 */
	public Double getMenpiaojiage() {
		return menpiaojiage;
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
