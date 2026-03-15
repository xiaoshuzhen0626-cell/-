package com.entity.vo;

import com.entity.YonghuxiajiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 用户下机
 * @author 
 * @email 
 * @date 2026-03-02 23:21:31
 */
public class YonghuxiajiVO  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 电脑编号
	 */
	
	private String diannaobianhao;
		
	/**
	 * 电脑名称
	 */
	
	private String diannaomingcheng;
		
	/**
	 * 电脑图片
	 */
	
	private String diannaotupian;
		
	/**
	 * 用户账号
	 */
	
	private String yonghuzhanghao;
		
	/**
	 * 用户姓名
	 */
	
	private String yonghuxingming;
		
	/**
	 * 上机时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date shangjishijian;
		
	/**
	 * 下机时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date xiajishijian;
		
	/**
	 * 每时费用
	 */
	
	private Double meishifeiyong;
		
	/**
	 * 用时
	 */
	
	private Double yongshi;
		
	/**
	 * 上机费用
	 */
	
	private Double jine;
		
	/**
	 * 登记日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date dengjiriqi;
		
	/**
	 * 我的金额
	 */
	
	private Double wodejine;
				
	
	/**
	 * 设置：电脑编号
	 */
	 
	public void setDiannaobianhao(String diannaobianhao) {
		this.diannaobianhao = diannaobianhao;
	}
	
	/**
	 * 获取：电脑编号
	 */
	public String getDiannaobianhao() {
		return diannaobianhao;
	}
				
	
	/**
	 * 设置：电脑名称
	 */
	 
	public void setDiannaomingcheng(String diannaomingcheng) {
		this.diannaomingcheng = diannaomingcheng;
	}
	
	/**
	 * 获取：电脑名称
	 */
	public String getDiannaomingcheng() {
		return diannaomingcheng;
	}
				
	
	/**
	 * 设置：电脑图片
	 */
	 
	public void setDiannaotupian(String diannaotupian) {
		this.diannaotupian = diannaotupian;
	}
	
	/**
	 * 获取：电脑图片
	 */
	public String getDiannaotupian() {
		return diannaotupian;
	}
				
	
	/**
	 * 设置：用户账号
	 */
	 
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
				
	
	/**
	 * 设置：用户姓名
	 */
	 
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
	}
				
	
	/**
	 * 设置：上机时间
	 */
	 
	public void setShangjishijian(Date shangjishijian) {
		this.shangjishijian = shangjishijian;
	}
	
	/**
	 * 获取：上机时间
	 */
	public Date getShangjishijian() {
		return shangjishijian;
	}
				
	
	/**
	 * 设置：下机时间
	 */
	 
	public void setXiajishijian(Date xiajishijian) {
		this.xiajishijian = xiajishijian;
	}
	
	/**
	 * 获取：下机时间
	 */
	public Date getXiajishijian() {
		return xiajishijian;
	}
				
	
	/**
	 * 设置：每时费用
	 */
	 
	public void setMeishifeiyong(Double meishifeiyong) {
		this.meishifeiyong = meishifeiyong;
	}
	
	/**
	 * 获取：每时费用
	 */
	public Double getMeishifeiyong() {
		return meishifeiyong;
	}
				
	
	/**
	 * 设置：用时
	 */
	 
	public void setYongshi(Double yongshi) {
		this.yongshi = yongshi;
	}
	
	/**
	 * 获取：用时
	 */
	public Double getYongshi() {
		return yongshi;
	}
				
	
	/**
	 * 设置：上机费用
	 */
	 
	public void setJine(Double jine) {
		this.jine = jine;
	}
	
	/**
	 * 获取：上机费用
	 */
	public Double getJine() {
		return jine;
	}
				
	
	/**
	 * 设置：登记日期
	 */
	 
	public void setDengjiriqi(Date dengjiriqi) {
		this.dengjiriqi = dengjiriqi;
	}
	
	/**
	 * 获取：登记日期
	 */
	public Date getDengjiriqi() {
		return dengjiriqi;
	}
				
	
	/**
	 * 设置：我的金额
	 */
	 
	public void setWodejine(Double wodejine) {
		this.wodejine = wodejine;
	}
	
	/**
	 * 获取：我的金额
	 */
	public Double getWodejine() {
		return wodejine;
	}
			
}
