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

import com.entity.BaoyeshenqingEntity;
import com.entity.view.BaoyeshenqingView;

import com.service.BaoyeshenqingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 包夜申请
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-02 23:21:31
 */
@RestController
@RequestMapping("/baoyeshenqing")
public class BaoyeshenqingController {
    @Autowired
    private BaoyeshenqingService baoyeshenqingService;




    



    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,BaoyeshenqingEntity baoyeshenqing,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			baoyeshenqing.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<BaoyeshenqingEntity> ew = new EntityWrapper<BaoyeshenqingEntity>();

		PageUtils page = baoyeshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baoyeshenqing), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,BaoyeshenqingEntity baoyeshenqing, 
		HttpServletRequest request){
        EntityWrapper<BaoyeshenqingEntity> ew = new EntityWrapper<BaoyeshenqingEntity>();

		PageUtils page = baoyeshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, baoyeshenqing), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( BaoyeshenqingEntity baoyeshenqing){
       	EntityWrapper<BaoyeshenqingEntity> ew = new EntityWrapper<BaoyeshenqingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( baoyeshenqing, "baoyeshenqing")); 
        return R.ok().put("data", baoyeshenqingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(BaoyeshenqingEntity baoyeshenqing){
        EntityWrapper< BaoyeshenqingEntity> ew = new EntityWrapper< BaoyeshenqingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( baoyeshenqing, "baoyeshenqing")); 
		BaoyeshenqingView baoyeshenqingView =  baoyeshenqingService.selectView(ew);
		return R.ok("查询包夜申请成功").put("data", baoyeshenqingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        BaoyeshenqingEntity baoyeshenqing = baoyeshenqingService.selectById(id);
        return R.ok().put("data", baoyeshenqing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        BaoyeshenqingEntity baoyeshenqing = baoyeshenqingService.selectById(id);
        return R.ok().put("data", baoyeshenqing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody BaoyeshenqingEntity baoyeshenqing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(baoyeshenqing);
        baoyeshenqingService.insert(baoyeshenqing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody BaoyeshenqingEntity baoyeshenqing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(baoyeshenqing);
        baoyeshenqingService.insert(baoyeshenqing);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody BaoyeshenqingEntity baoyeshenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(baoyeshenqing);
        baoyeshenqingService.updateById(baoyeshenqing);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<BaoyeshenqingEntity> list = new ArrayList<BaoyeshenqingEntity>();
        for(Long id : ids) {
            BaoyeshenqingEntity baoyeshenqing = baoyeshenqingService.selectById(id);
            baoyeshenqing.setSfsh(sfsh);
            baoyeshenqing.setShhf(shhf);
            list.add(baoyeshenqing);
        }
        baoyeshenqingService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        baoyeshenqingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
