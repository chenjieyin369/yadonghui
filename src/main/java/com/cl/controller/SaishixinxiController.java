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

import com.cl.entity.SaishixinxiEntity;
import com.cl.entity.view.SaishixinxiView;

import com.cl.service.SaishixinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;
import com.cl.service.StoreupService;
import com.cl.entity.StoreupEntity;

/**
 * 赛事信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-28 16:45:03
 */
@RestController
@RequestMapping("/saishixinxi")
public class SaishixinxiController {
    @Autowired
    private SaishixinxiService saishixinxiService;

    @Autowired
    private StoreupService storeupService;


    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SaishixinxiEntity saishixinxi,
		HttpServletRequest request){
        EntityWrapper<SaishixinxiEntity> ew = new EntityWrapper<SaishixinxiEntity>();

		PageUtils page = saishixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishixinxi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,SaishixinxiEntity saishixinxi, 
		HttpServletRequest request){
        EntityWrapper<SaishixinxiEntity> ew = new EntityWrapper<SaishixinxiEntity>();

		PageUtils page = saishixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, saishixinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SaishixinxiEntity saishixinxi){
       	EntityWrapper<SaishixinxiEntity> ew = new EntityWrapper<SaishixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( saishixinxi, "saishixinxi")); 
        return R.ok().put("data", saishixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SaishixinxiEntity saishixinxi){
        EntityWrapper< SaishixinxiEntity> ew = new EntityWrapper< SaishixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( saishixinxi, "saishixinxi")); 
		SaishixinxiView saishixinxiView =  saishixinxiService.selectView(ew);
		return R.ok("查询赛事信息成功").put("data", saishixinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SaishixinxiEntity saishixinxi = saishixinxiService.selectById(id);
		saishixinxi = saishixinxiService.selectView(new EntityWrapper<SaishixinxiEntity>().eq("id", id));
        return R.ok().put("data", saishixinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SaishixinxiEntity saishixinxi = saishixinxiService.selectById(id);
		saishixinxi = saishixinxiService.selectView(new EntityWrapper<SaishixinxiEntity>().eq("id", id));
        return R.ok().put("data", saishixinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SaishixinxiEntity saishixinxi, HttpServletRequest request){
    	saishixinxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(saishixinxi);
        saishixinxiService.insert(saishixinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody SaishixinxiEntity saishixinxi, HttpServletRequest request){
    	saishixinxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(saishixinxi);
        saishixinxiService.insert(saishixinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody SaishixinxiEntity saishixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(saishixinxi);
        saishixinxiService.updateById(saishixinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        saishixinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
