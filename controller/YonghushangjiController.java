package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.YonghushangjiEntity;
import com.entity.view.YonghushangjiView;

import com.service.YonghushangjiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 用户上机
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-02 23:21:31
 */
@RestController
@RequestMapping("/yonghushangji")
public class YonghushangjiController {
    @Autowired
    private YonghushangjiService yonghushangjiService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YonghushangjiEntity yonghushangji,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			yonghushangji.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<YonghushangjiEntity> ew = new EntityWrapper<YonghushangjiEntity>();

		PageUtils page = yonghushangjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yonghushangji), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YonghushangjiEntity yonghushangji, 
		HttpServletRequest request){
        EntityWrapper<YonghushangjiEntity> ew = new EntityWrapper<YonghushangjiEntity>();

		PageUtils page = yonghushangjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yonghushangji), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YonghushangjiEntity yonghushangji){
       	EntityWrapper<YonghushangjiEntity> ew = new EntityWrapper<YonghushangjiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yonghushangji, "yonghushangji")); 
        return R.ok().put("data", yonghushangjiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YonghushangjiEntity yonghushangji){
        EntityWrapper< YonghushangjiEntity> ew = new EntityWrapper< YonghushangjiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yonghushangji, "yonghushangji")); 
		YonghushangjiView yonghushangjiView =  yonghushangjiService.selectView(ew);
		return R.ok("查询用户上机成功").put("data", yonghushangjiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YonghushangjiEntity yonghushangji = yonghushangjiService.selectById(id);
        return R.ok().put("data", yonghushangji);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YonghushangjiEntity yonghushangji = yonghushangjiService.selectById(id);
        return R.ok().put("data", yonghushangji);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YonghushangjiEntity yonghushangji, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yonghushangji);
        yonghushangjiService.insert(yonghushangji);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YonghushangjiEntity yonghushangji, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(yonghushangji);
        yonghushangjiService.insert(yonghushangji);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YonghushangjiEntity yonghushangji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yonghushangji);
        yonghushangjiService.updateById(yonghushangji);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yonghushangjiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
