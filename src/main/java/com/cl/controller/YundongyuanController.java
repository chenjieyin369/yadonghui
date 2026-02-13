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

import com.cl.entity.YundongyuanEntity;
import com.cl.entity.view.YundongyuanView;

import com.cl.service.YundongyuanService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 运动员
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@RestController
@RequestMapping("/yundongyuan")
public class YundongyuanController {
    @Autowired
    private YundongyuanService yundongyuanService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YundongyuanEntity yundongyuan,
		HttpServletRequest request){
        EntityWrapper<YundongyuanEntity> ew = new EntityWrapper<YundongyuanEntity>();

		PageUtils page = yundongyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongyuan), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YundongyuanEntity yundongyuan, 
		HttpServletRequest request){
        EntityWrapper<YundongyuanEntity> ew = new EntityWrapper<YundongyuanEntity>();

		PageUtils page = yundongyuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yundongyuan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YundongyuanEntity yundongyuan){
       	EntityWrapper<YundongyuanEntity> ew = new EntityWrapper<YundongyuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yundongyuan, "yundongyuan")); 
        return R.ok().put("data", yundongyuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YundongyuanEntity yundongyuan){
        EntityWrapper< YundongyuanEntity> ew = new EntityWrapper< YundongyuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yundongyuan, "yundongyuan")); 
		YundongyuanView yundongyuanView =  yundongyuanService.selectView(ew);
		return R.ok("查询运动员成功").put("data", yundongyuanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YundongyuanEntity yundongyuan = yundongyuanService.selectById(id);
		yundongyuan = yundongyuanService.selectView(new EntityWrapper<YundongyuanEntity>().eq("id", id));
        return R.ok().put("data", yundongyuan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YundongyuanEntity yundongyuan = yundongyuanService.selectById(id);
		yundongyuan = yundongyuanService.selectView(new EntityWrapper<YundongyuanEntity>().eq("id", id));
        return R.ok().put("data", yundongyuan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YundongyuanEntity yundongyuan, HttpServletRequest request){
    	yundongyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yundongyuan);
        yundongyuanService.insert(yundongyuan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YundongyuanEntity yundongyuan, HttpServletRequest request){
    	yundongyuan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yundongyuan);
        yundongyuanService.insert(yundongyuan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YundongyuanEntity yundongyuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yundongyuan);
        yundongyuanService.updateById(yundongyuan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yundongyuanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
