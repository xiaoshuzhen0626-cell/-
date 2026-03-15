package com.entity.model;

import com.entity.HujiaowangguanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 呼叫网管
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2026-03-02 23:21:31
 */
public class HujiaowangguanModel  implements Serializable {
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
	 * 呼叫内容
	 */
	
	private String hujiaoneirong;
		
	/**
	 * 呼叫时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date hujiaoshijian;
		
	/**
	 * 用户账号
	 */
	
	private String yonghuzhanghao;
		
	/**
	 * 用户姓名
	 */
	
	private String yonghuxingming;
		
	/**
	 * 回复内容
	 */
	
	private String shhf;
				
	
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
	 * 设置：呼叫内容
	 */
	 
	public void setHujiaoneirong(String hujiaoneirong) {
		this.hujiaoneirong = hujiaoneirong;
	}
	
	/**
	 * 获取：呼叫内容
	 */
	public String getHujiaoneirong() {
		return hujiaoneirong;
	}
				
	
	/**
	 * 设置：呼叫时间
	 */
	 
	public void setHujiaoshijian(Date hujiaoshijian) {
		this.hujiaoshijian = hujiaoshijian;
	}
	
	/**
	 * 获取：呼叫时间
	 */
	public Date getHujiaoshijian() {
		return hujiaoshijian;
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
	 * 设置：回复内容
	 */
	 
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	
	/**
	 * 获取：回复内容
	 */
	public String getShhf() {
		return shhf;
	}
			
}
