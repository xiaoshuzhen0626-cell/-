package com.dao;

import com.entity.ChongzhihuodongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ChongzhihuodongVO;
import com.entity.view.ChongzhihuodongView;


/**
 * 充值活动
 * 
 * @author 
 * @email 
 * @date 2026-03-02 23:21:31
 */
public interface ChongzhihuodongDao extends BaseMapper<ChongzhihuodongEntity> {
	
	List<ChongzhihuodongVO> selectListVO(@Param("ew") Wrapper<ChongzhihuodongEntity> wrapper);
	
	ChongzhihuodongVO selectVO(@Param("ew") Wrapper<ChongzhihuodongEntity> wrapper);
	
	List<ChongzhihuodongView> selectListView(@Param("ew") Wrapper<ChongzhihuodongEntity> wrapper);

	List<ChongzhihuodongView> selectListView(Pagination page,@Param("ew") Wrapper<ChongzhihuodongEntity> wrapper);

	
	ChongzhihuodongView selectView(@Param("ew") Wrapper<ChongzhihuodongEntity> wrapper);
	

}
