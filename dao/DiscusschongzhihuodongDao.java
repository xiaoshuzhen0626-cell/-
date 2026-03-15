package com.dao;

import com.entity.DiscusschongzhihuodongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscusschongzhihuodongVO;
import com.entity.view.DiscusschongzhihuodongView;


/**
 * 充值活动评论表
 * 
 * @author 
 * @email 
 * @date 2026-03-02 23:21:32
 */
public interface DiscusschongzhihuodongDao extends BaseMapper<DiscusschongzhihuodongEntity> {
	
	List<DiscusschongzhihuodongVO> selectListVO(@Param("ew") Wrapper<DiscusschongzhihuodongEntity> wrapper);
	
	DiscusschongzhihuodongVO selectVO(@Param("ew") Wrapper<DiscusschongzhihuodongEntity> wrapper);
	
	List<DiscusschongzhihuodongView> selectListView(@Param("ew") Wrapper<DiscusschongzhihuodongEntity> wrapper);

	List<DiscusschongzhihuodongView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusschongzhihuodongEntity> wrapper);

	
	DiscusschongzhihuodongView selectView(@Param("ew") Wrapper<DiscusschongzhihuodongEntity> wrapper);
	

}
