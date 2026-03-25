package com.adacho.board.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;

import com.adacho.board.model.NoticeBoardVO;

@Mapper
@Repository("boardDao")
public interface BoardDao {
	public List<NoticeBoardVO> selectAllArticles() throws DataAccessException;
	public void insertArticle(NoticeBoardVO noticeBoardVO) throws DataAccessException;
	public NoticeBoardVO selectArticle(int article_no) throws DataAccessException;
	public void deleteArticle(int article_no) throws DataAccessException;
	public void updateArticle(NoticeBoardVO noticeBoardVO) throws DataAccessException;
	
}
