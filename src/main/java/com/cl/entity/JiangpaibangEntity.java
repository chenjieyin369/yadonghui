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
 * 奖牌榜
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@TableName("jiangpaibang")
public class JiangpaibangEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JiangpaibangEntity() {
		
	}
	
	public JiangpaibangEntity(T t) {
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
	 * 参赛队伍/国家
	 */
					
	private String cansaiduiwu;
	
	/**
	 * 金牌
	 */
					
	private Integer jinpai;
	
	/**
	 * 银牌
	 */
					
	private Integer yinpai;
	
	/**
	 * 铜牌
	 */
					
	private Integer tongpai;
	
	/**
	 * 总数
	 */
					
	private Double zongshu;
	
	/**
	 * 总排名
	 */
					
	private Integer zongpaiming;
	
	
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
	 * 设置：参赛队伍/国家
	 */
	public void setCansaiduiwu(String cansaiduiwu) {
		this.cansaiduiwu = cansaiduiwu;
	}
	/**
	 * 获取：参赛队伍/国家
	 */
	public String getCansaiduiwu() {
		return cansaiduiwu;
	}
	/**
	 * 设置：金牌
	 */
	public void setJinpai(Integer jinpai) {
		this.jinpai = jinpai;
	}
	/**
	 * 获取：金牌
	 */
	public Integer getJinpai() {
		return jinpai;
	}
	/**
	 * 设置：银牌
	 */
	public void setYinpai(Integer yinpai) {
		this.yinpai = yinpai;
	}
	/**
	 * 获取：银牌
	 */
	public Integer getYinpai() {
		return yinpai;
	}
	/**
	 * 设置：铜牌
	 */
	public void setTongpai(Integer tongpai) {
		this.tongpai = tongpai;
	}
	/**
	 * 获取：铜牌
	 */
	public Integer getTongpai() {
		return tongpai;
	}
	/**
	 * 设置：总数
	 */
	public void setZongshu(Double zongshu) {
		this.zongshu = zongshu;
	}
	/**
	 * 获取：总数
	 */
	public Double getZongshu() {
		return zongshu;
	}
	/**
	 * 设置：总排名
	 */
	public void setZongpaiming(Integer zongpaiming) {
		this.zongpaiming = zongpaiming;
	}
	/**
	 * 获取：总排名
	 */
	public Integer getZongpaiming() {
		return zongpaiming;
	}

}
