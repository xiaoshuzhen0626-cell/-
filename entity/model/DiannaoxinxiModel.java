package com.entity.model;

import com.entity.DiannaoxinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 电脑信息
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-02 23:21:31
 */
public class DiannaoxinxiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 电脑名称
	 */
	
	private String diannaomingcheng;
		
	/**
	 * 电脑图片
	 */
	
	private String diannaotupian;
		
	/**
	 * 区域
	 */
	
	private String quyu;
		
	/**
	 * 电脑配置
	 */
	
	private String diannaopeizhi;
		
	/**
	 * 每时费用
	 */
	
	private Double meishifeiyong;
		
	/**
	 * 包夜价格
	 */
	
	private Double yue;
		
	/**
	 * 包夜时间段
	 */
	
	private String baoyeshijianduan;
		
	/**
	 * 位置
	 */
	
	private String weizhi;
		
	/**
	 * 电脑状态
	 */
	
	private String diannaozhuangtai;
		
	/**
	 * 最近点击时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date clicktime;
		
	/**
	 * 点击次数
	 */
	
	private Integer clicknum;
		
	/**
	 * 评论数
	 */
	
	private Integer discussnum;
		
	/**
	 * 收藏数
	 */
	
	private Integer storeupnum;
				
	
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
	 * 设置：区域
	 */
	 
	public void setQuyu(String quyu) {
		this.quyu = quyu;
	}
	
	/**
	 * 获取：区域
	 */
	public String getQuyu() {
		return quyu;
	}
				
	
	/**
	 * 设置：电脑配置
	 */
	 
	public void setDiannaopeizhi(String diannaopeizhi) {
		this.diannaopeizhi = diannaopeizhi;
	}
	
	/**
	 * 获取：电脑配置
	 */
	public String getDiannaopeizhi() {
		return diannaopeizhi;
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
	 * 设置：包夜价格
	 */
	 
	public void setYue(Double yue) {
		this.yue = yue;
	}
	
	/**
	 * 获取：包夜价格
	 */
	public Double getYue() {
		return yue;
	}
				
	
	/**
	 * 设置：包夜时间段
	 */
	 
	public void setBaoyeshijianduan(String baoyeshijianduan) {
		this.baoyeshijianduan = baoyeshijianduan;
	}
	
	/**
	 * 获取：包夜时间段
	 */
	public String getBaoyeshijianduan() {
		return baoyeshijianduan;
	}
				
	
	/**
	 * 设置：位置
	 */
	 
	public void setWeizhi(String weizhi) {
		this.weizhi = weizhi;
	}
	
	/**
	 * 获取：位置
	 */
	public String getWeizhi() {
		return weizhi;
	}
				
	
	/**
	 * 设置：电脑状态
	 */
	 
	public void setDiannaozhuangtai(String diannaozhuangtai) {
		this.diannaozhuangtai = diannaozhuangtai;
	}
	
	/**
	 * 获取：电脑状态
	 */
	public String getDiannaozhuangtai() {
		return diannaozhuangtai;
	}
				
	
	/**
	 * 设置：最近点击时间
	 */
	 
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
				
	
	/**
	 * 设置：点击次数
	 */
	 
	public void setClicknum(Integer clicknum) {
		this.clicknum = clicknum;
	}
	
	/**
	 * 获取：点击次数
	 */
	public Integer getClicknum() {
		return clicknum;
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
