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

import com.cl.entity.YouqinglianjieEntity;
import com.cl.entity.view.YouqinglianjieView;

import com.cl.service.YouqinglianjieService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 友情链接
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@RestController
@RequestMapping("/youqinglianjie")
public class YouqinglianjieController {
    @Autowired
    private YouqinglianjieService youqinglianjieService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YouqinglianjieEntity youqinglianjie,
		HttpServletRequest request){
        EntityWrapper<YouqinglianjieEntity> ew = new EntityWrapper<YouqinglianjieEntity>();

		PageUtils page = youqinglianjieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youqinglianjie), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YouqinglianjieEntity youqinglianjie, 
		HttpServletRequest request){
        EntityWrapper<YouqinglianjieEntity> ew = new EntityWrapper<YouqinglianjieEntity>();

		PageUtils page = youqinglianjieService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youqinglianjie), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YouqinglianjieEntity youqinglianjie){
       	EntityWrapper<YouqinglianjieEntity> ew = new EntityWrapper<YouqinglianjieEntity>();
      	ew.allEq(MPUtil.allEQMapPre( youqinglianjie, "youqinglianjie")); 
        return R.ok().put("data", youqinglianjieService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YouqinglianjieEntity youqinglianjie){
        EntityWrapper< YouqinglianjieEntity> ew = new EntityWrapper< YouqinglianjieEntity>();
 		ew.allEq(MPUtil.allEQMapPre( youqinglianjie, "youqinglianjie")); 
		YouqinglianjieView youqinglianjieView =  youqinglianjieService.selectView(ew);
		return R.ok("查询友情链接成功").put("data", youqinglianjieView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YouqinglianjieEntity youqinglianjie = youqinglianjieService.selectById(id);
		youqinglianjie = youqinglianjieService.selectView(new EntityWrapper<YouqinglianjieEntity>().eq("id", id));
        return R.ok().put("data", youqinglianjie);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YouqinglianjieEntity youqinglianjie = youqinglianjieService.selectById(id);
		youqinglianjie = youqinglianjieService.selectView(new EntityWrapper<YouqinglianjieEntity>().eq("id", id));
        return R.ok().put("data", youqinglianjie);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YouqinglianjieEntity youqinglianjie, HttpServletRequest request){
    	youqinglianjie.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(youqinglianjie);
        youqinglianjieService.insert(youqinglianjie);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YouqinglianjieEntity youqinglianjie, HttpServletRequest request){
    	youqinglianjie.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(youqinglianjie);
        youqinglianjieService.insert(youqinglianjie);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YouqinglianjieEntity youqinglianjie, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youqinglianjie);
        youqinglianjieService.updateById(youqinglianjie);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        youqinglianjieService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
