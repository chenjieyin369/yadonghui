package com.cl.controller;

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

import com.cl.utils.ValidatorUtils;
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
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.YundongyuanleixingEntity;
import com.cl.entity.view.YundongyuanleixingView;

import com.cl.service.YundongyuanleixingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 运动员类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@RestController
@RequestMapping("/yundongyuanleixing")
public class YundongyuanleixingController {
    @Autowired
    private YundongyuanleixingService yundongyuanleixingService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YundongyuanleixingEntity yundongyuanleixing,
		HttpServletRequest request){
        EntityWrapper<YundongyuanleixingEntity> ew = new EntityWrapper<YundongyuanleixingEntity>();

		PageUtils page = yundongyuanleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongyuanleixing), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YundongyuanleixingEntity yundongyuanleixing, 
		HttpServletRequest request){
        EntityWrapper<YundongyuanleixingEntity> ew = new EntityWrapper<YundongyuanleixingEntity>();

		PageUtils page = yundongyuanleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongyuanleixing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YundongyuanleixingEntity yundongyuanleixing){
       	EntityWrapper<YundongyuanleixingEntity> ew = new EntityWrapper<YundongyuanleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yundongyuanleixing, "yundongyuanleixing")); 
        return R.ok().put("data", yundongyuanleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YundongyuanleixingEntity yundongyuanleixing){
        EntityWrapper< YundongyuanleixingEntity> ew = new EntityWrapper< YundongyuanleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yundongyuanleixing, "yundongyuanleixing")); 
		YundongyuanleixingView yundongyuanleixingView =  yundongyuanleixingService.selectView(ew);
		return R.ok("查询运动员类型成功").put("data", yundongyuanleixingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YundongyuanleixingEntity yundongyuanleixing = yundongyuanleixingService.selectById(id);
		yundongyuanleixing = yundongyuanleixingService.selectView(new EntityWrapper<YundongyuanleixingEntity>().eq("id", id));
        return R.ok().put("data", yundongyuanleixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YundongyuanleixingEntity yundongyuanleixing = yundongyuanleixingService.selectById(id);
		yundongyuanleixing = yundongyuanleixingService.selectView(new EntityWrapper<YundongyuanleixingEntity>().eq("id", id));
        return R.ok().put("data", yundongyuanleixing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YundongyuanleixingEntity yundongyuanleixing, HttpServletRequest request){
    	yundongyuanleixing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yundongyuanleixing);
        yundongyuanleixingService.insert(yundongyuanleixing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YundongyuanleixingEntity yundongyuanleixing, HttpServletRequest request){
    	yundongyuanleixing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yundongyuanleixing);
        yundongyuanleixingService.insert(yundongyuanleixing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YundongyuanleixingEntity yundongyuanleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yundongyuanleixing);
        yundongyuanleixingService.updateById(yundongyuanleixing);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yundongyuanleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
