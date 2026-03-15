package com.dao;

import com.entity.BaoyeshenqingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.BaoyeshenqingVO;
import com.entity.view.BaoyeshenqingView;


/**
 * 包夜申请
 * 
 * @author 
 * @email 
 * @date 2026-03-02 23:21:31
 */
public interface BaoyeshenqingDao extends BaseMapper<BaoyeshenqingEntity> {
	
	List<BaoyeshenqingVO> selectListVO(@Param("ew") Wrapper<BaoyeshenqingEntity> wrapper);
	
	BaoyeshenqingVO selectVO(@Param("ew") Wrapper<BaoyeshenqingEntity> wrapper);
	
	List<BaoyeshenqingView> selectListView(@Param("ew") Wrapper<BaoyeshenqingEntity> wrapper);

	List<BaoyeshenqingView> selectListView(Pagination page,@Param("ew") Wrapper<BaoyeshenqingEntity> wrapper);

	
	BaoyeshenqingView selectView(@Param("ew") Wrapper<BaoyeshenqingEntity> wrapper);
	

}
