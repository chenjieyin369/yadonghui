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

import com.cl.entity.JiangpaibangEntity;
import com.cl.entity.view.JiangpaibangView;

import com.cl.service.JiangpaibangService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 奖牌榜
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@RestController
@RequestMapping("/jiangpaibang")
public class JiangpaibangController {
    @Autowired
    private JiangpaibangService jiangpaibangService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiangpaibangEntity jiangpaibang,
                @RequestParam(required = false) Double zongpaimingstart,
                @RequestParam(required = false) Double zongpaimingend,
		HttpServletRequest request){
        EntityWrapper<JiangpaibangEntity> ew = new EntityWrapper<JiangpaibangEntity>();
                if(zongpaimingstart!=null) ew.ge("zongpaiming", zongpaimingstart);
                if(zongpaimingend!=null) ew.le("zongpaiming", zongpaimingend);

		PageUtils page = jiangpaibangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiangpaibang), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JiangpaibangEntity jiangpaibang, 
                @RequestParam(required = false) Double zongpaimingstart,
                @RequestParam(required = false) Double zongpaimingend,
		HttpServletRequest request){
        EntityWrapper<JiangpaibangEntity> ew = new EntityWrapper<JiangpaibangEntity>();
                if(zongpaimingstart!=null) ew.ge("zongpaiming", zongpaimingstart);
                if(zongpaimingend!=null) ew.le("zongpaiming", zongpaimingend);

		PageUtils page = jiangpaibangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiangpaibang), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiangpaibangEntity jiangpaibang){
       	EntityWrapper<JiangpaibangEntity> ew = new EntityWrapper<JiangpaibangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiangpaibang, "jiangpaibang")); 
        return R.ok().put("data", jiangpaibangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiangpaibangEntity jiangpaibang){
        EntityWrapper< JiangpaibangEntity> ew = new EntityWrapper< JiangpaibangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiangpaibang, "jiangpaibang")); 
		JiangpaibangView jiangpaibangView =  jiangpaibangService.selectView(ew);
		return R.ok("查询奖牌榜成功").put("data", jiangpaibangView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiangpaibangEntity jiangpaibang = jiangpaibangService.selectById(id);
		jiangpaibang = jiangpaibangService.selectView(new EntityWrapper<JiangpaibangEntity>().eq("id", id));
        return R.ok().put("data", jiangpaibang);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiangpaibangEntity jiangpaibang = jiangpaibangService.selectById(id);
		jiangpaibang = jiangpaibangService.selectView(new EntityWrapper<JiangpaibangEntity>().eq("id", id));
        return R.ok().put("data", jiangpaibang);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JiangpaibangEntity jiangpaibang, HttpServletRequest request){
    	jiangpaibang.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(jiangpaibang);
        jiangpaibangService.insert(jiangpaibang);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JiangpaibangEntity jiangpaibang, HttpServletRequest request){
    	jiangpaibang.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(jiangpaibang);
        jiangpaibangService.insert(jiangpaibang);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JiangpaibangEntity jiangpaibang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiangpaibang);
        jiangpaibangService.updateById(jiangpaibang);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jiangpaibangService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
