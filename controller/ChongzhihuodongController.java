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

import com.entity.ChongzhihuodongEntity;
import com.entity.view.ChongzhihuodongView;

import com.service.ChongzhihuodongService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 充值活动
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-02 23:21:31
 */
@RestController
@RequestMapping("/chongzhihuodong")
public class ChongzhihuodongController {
    @Autowired
    private ChongzhihuodongService chongzhihuodongService;

    @Autowired
    private StoreupService storeupService;



    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChongzhihuodongEntity chongzhihuodong,
		HttpServletRequest request){
        EntityWrapper<ChongzhihuodongEntity> ew = new EntityWrapper<ChongzhihuodongEntity>();

		PageUtils page = chongzhihuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongzhihuodong), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChongzhihuodongEntity chongzhihuodong, 
		HttpServletRequest request){
        EntityWrapper<ChongzhihuodongEntity> ew = new EntityWrapper<ChongzhihuodongEntity>();

		PageUtils page = chongzhihuodongService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chongzhihuodong), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChongzhihuodongEntity chongzhihuodong){
       	EntityWrapper<ChongzhihuodongEntity> ew = new EntityWrapper<ChongzhihuodongEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chongzhihuodong, "chongzhihuodong")); 
        return R.ok().put("data", chongzhihuodongService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChongzhihuodongEntity chongzhihuodong){
        EntityWrapper< ChongzhihuodongEntity> ew = new EntityWrapper< ChongzhihuodongEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chongzhihuodong, "chongzhihuodong")); 
		ChongzhihuodongView chongzhihuodongView =  chongzhihuodongService.selectView(ew);
		return R.ok("查询充值活动成功").put("data", chongzhihuodongView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChongzhihuodongEntity chongzhihuodong = chongzhihuodongService.selectById(id);
        return R.ok().put("data", chongzhihuodong);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChongzhihuodongEntity chongzhihuodong = chongzhihuodongService.selectById(id);
        return R.ok().put("data", chongzhihuodong);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChongzhihuodongEntity chongzhihuodong, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chongzhihuodong);
        chongzhihuodongService.insert(chongzhihuodong);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChongzhihuodongEntity chongzhihuodong, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chongzhihuodong);
        chongzhihuodongService.insert(chongzhihuodong);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChongzhihuodongEntity chongzhihuodong, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chongzhihuodong);
        chongzhihuodongService.updateById(chongzhihuodong);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chongzhihuodongService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
