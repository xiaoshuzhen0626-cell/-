package com.entity.vo;

import com.entity.ShangpinxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 商品信息
 * @author 
 * @email 
 * @date 2026-03-02 23:21:31
 */
public class ShangpinxinxiVO  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 商品类型
	 */
	
	private String shangpinleixing;
		
	/**
	 * 商品封面
	 */
	
	private String shangpinfengmian;
		
	/**
	 * 包装规格
	 */
	
	private String baozhuangguige;
		
	/**
	 * 等级
	 */
	
	private String dengji;
		
	/**
	 * 储存条件
	 */
	
	private String chucuntiaojian;
		
	/**
	 * 总净含量
	 */
	
	private String zongjinghanliang;
		
	/**
	 * 售价
	 */
	
	private Double shoujia;
		
	/**
	 * 余量
	 */
	
	private Integer shuliang;
		
	/**
	 * 简介
	 */
	
	private String jianjie;
		
	/**
	 * 详情
	 */
	
	private String xiangqing;
		
	/**
	 * 产地
	 */
	
	private String chandi;
		
	/**
	 * 生产日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date shengchanriqi;
		
	/**
	 * 保质期
	 */
	
	private Integer baozhiqi;
		
	/**
	 * 评论数
	 */
	
	private Integer discussnum;
		
	/**
	 * 收藏数
	 */
	
	private Integer storeupnum;
				
	
	/**
	 * 设置：商品类型
	 */
	 
	public void setShangpinleixing(String shangpinleixing) {
		this.shangpinleixing = shangpinleixing;
	}
	
	/**
	 * 获取：商品类型
	 */
	public String getShangpinleixing() {
		return shangpinleixing;
	}
				
	
	/**
	 * 设置：商品封面
	 */
	 
	public void setShangpinfengmian(String shangpinfengmian) {
		this.shangpinfengmian = shangpinfengmian;
	}
	
	/**
	 * 获取：商品封面
	 */
	public String getShangpinfengmian() {
		return shangpinfengmian;
	}
				
	
	/**
	 * 设置：包装规格
	 */
	 
	public void setBaozhuangguige(String baozhuangguige) {
		this.baozhuangguige = baozhuangguige;
	}
	
	/**
	 * 获取：包装规格
	 */
	public String getBaozhuangguige() {
		return baozhuangguige;
	}
				
	
	/**
	 * 设置：等级
	 */
	 
	public void setDengji(String dengji) {
		this.dengji = dengji;
	}
	
	/**
	 * 获取：等级
	 */
	public String getDengji() {
		return dengji;
	}
				
	
	/**
	 * 设置：储存条件
	 */
	 
	public void setChucuntiaojian(String chucuntiaojian) {
		this.chucuntiaojian = chucuntiaojian;
	}
	
	/**
	 * 获取：储存条件
	 */
	public String getChucuntiaojian() {
		return chucuntiaojian;
	}
				
	
	/**
	 * 设置：总净含量
	 */
	 
	public void setZongjinghanliang(String zongjinghanliang) {
		this.zongjinghanliang = zongjinghanliang;
	}
	
	/**
	 * 获取：总净含量
	 */
	public String getZongjinghanliang() {
		return zongjinghanliang;
	}
				
	
	/**
	 * 设置：售价
	 */
	 
	public void setShoujia(Double shoujia) {
		this.shoujia = shoujia;
	}
	
	/**
	 * 获取：售价
	 */
	public Double getShoujia() {
		return shoujia;
	}
				
	
	/**
	 * 设置：余量
	 */
	 
	public void setShuliang(Integer shuliang) {
		this.shuliang = shuliang;
	}
	
	/**
	 * 获取：余量
	 */
	public Integer getShuliang() {
		return shuliang;
	}
				
	
	/**
	 * 设置：简介
	 */
	 
	public void setJianjie(String jianjie) {
		this.jianjie = jianjie;
	}
	
	/**
	 * 获取：简介
	 */
	public String getJianjie() {
		return jianjie;
	}
				
	
	/**
	 * 设置：详情
	 */
	 
	public void setXiangqing(String xiangqing) {
		this.xiangqing = xiangqing;
	}
	
	/**
	 * 获取：详情
	 */
	public String getXiangqing() {
		return xiangqing;
	}
				
	
	/**
	 * 设置：产地
	 */
	 
	public void setChandi(String chandi) {
		this.chandi = chandi;
	}
	
	/**
	 * 获取：产地
	 */
	public String getChandi() {
		return chandi;
	}
				
	
	/**
	 * 设置：生产日期
	 */
	 
	public void setShengchanriqi(Date shengchanriqi) {
		this.shengchanriqi = shengchanriqi;
	}
	
	/**
	 * 获取：生产日期
	 */
	public Date getShengchanriqi() {
		return shengchanriqi;
	}
				
	
	/**
	 * 设置：保质期
	 */
	 
	public void setBaozhiqi(Integer baozhiqi) {
		this.baozhiqi = baozhiqi;
	}
	
	/**
	 * 获取：保质期
	 */
	public Integer getBaozhiqi() {
		return baozhiqi;
	}
				
	
	/**
	 * 设置：评论数
	 */
	 
	public void setDiscussnum(Integer discussnum) {
		this.discussnum = discussnum;
	}
	
	/**
	 * 获取：评论数
	 */
	public Integer getDiscussnum() {
		return discussnum;
	}
				
	
	/**
	 * 设置：收藏数
	 */
	 
	public void setStoreupnum(Integer storeupnum) {
		this.storeupnum = storeupnum;
	}
	
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupnum() {
		return storeupnum;
	}
			
}
