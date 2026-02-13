package com.cl.controller;

import java.util.Arrays;
import java.util.Map;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;

import com.cl.entity.view.YadongwenhuaView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.YadongwenhuaEntity;

import com.cl.service.YadongwenhuaService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

/**
 * 亚冬会
 * 后端接口
 * @author 
 * @email 
 * @date 2025-12-28 16:45:04
 */
@RestController
@RequestMapping("/yadongwenhua")
public class YadongwenhuaController {
    @Autowired
    private YadongwenhuaService yadongwenhuaService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YadongwenhuaEntity yadongwenhua,
		HttpServletRequest request){
        EntityWrapper<YadongwenhuaEntity> ew = new EntityWrapper<YadongwenhuaEntity>();

		PageUtils page = yadongwenhuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yadongwenhua), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YadongwenhuaEntity yadongwenhua, 
		HttpServletRequest request){
        EntityWrapper<YadongwenhuaEntity> ew = new EntityWrapper<YadongwenhuaEntity>();

		PageUtils page = yadongwenhuaService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yadongwenhua), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YadongwenhuaEntity yadongwenhua){
       	EntityWrapper<YadongwenhuaEntity> ew = new EntityWrapper<YadongwenhuaEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yadongwenhua, "yadongwenhua")); 
        return R.ok().put("data", yadongwenhuaService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YadongwenhuaEntity yadongwenhua){
        EntityWrapper< YadongwenhuaEntity> ew = new EntityWrapper< YadongwenhuaEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yadongwenhua, "yadongwenhua")); 
		YadongwenhuaView yadongwenhuaView =  yadongwenhuaService.selectView(ew);
		return R.ok("查询亚冬会成功").put("data", yadongwenhuaView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YadongwenhuaEntity yadongwenhua = yadongwenhuaService.selectById(id);
		yadongwenhua = yadongwenhuaService.selectView(new EntityWrapper<YadongwenhuaEntity>().eq("id", id));
        return R.ok().put("data", yadongwenhua);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YadongwenhuaEntity yadongwenhua = yadongwenhuaService.selectById(id);
		yadongwenhua = yadongwenhuaService.selectView(new EntityWrapper<YadongwenhuaEntity>().eq("id", id));
        return R.ok().put("data", yadongwenhua);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YadongwenhuaEntity yadongwenhua, HttpServletRequest request){
    	yadongwenhua.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yadongwenhua);
        yadongwenhuaService.insert(yadongwenhua);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YadongwenhuaEntity yadongwenhua, HttpServletRequest request){
    	yadongwenhua.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yadongwenhua);
        yadongwenhuaService.insert(yadongwenhua);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YadongwenhuaEntity yadongwenhua, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yadongwenhua);
        yadongwenhuaService.updateById(yadongwenhua);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        yadongwenhuaService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
