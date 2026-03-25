package com.adacho.board.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.adacho.board.model.NoticeBoardVO;
import com.adacho.board.service.BoardService;

@Controller("boardController")
@RequestMapping("/board")
public class BoardController {
	private final BoardService boardService;
	private NoticeBoardVO noticeBoard;
	
	private List<NoticeBoardVO> articleList;

	Logger logger= LoggerFactory.getLogger("com.adacho.board.controller.BoardController");
	
	public BoardController(BoardService boardService, NoticeBoardVO noticeBoard) {
		super();
		this.boardService = boardService;
		this.noticeBoard = noticeBoard;
	}
	
	@GetMapping({"/list", "/"})
	public String getArticleList(Model model) {
		logger.info("======================> [목록조회]");
		logger.debug("======================> DEBUG[목록조회]");
		articleList = boardService.listArticles();
		model.addAttribute("dataList", articleList);
		return "list";
	}
	
	@GetMapping({"/add"})
	public String writeArticle() {
		return "write";
	}
	
	@PostMapping("/addarticle")
	public String addArticle(@RequestParam(value="i_title")String title,@RequestParam(value="i_content")String content) {
		noticeBoard.setTitle(title);
		noticeBoard.setContent(content);
		noticeBoard.setWrite_id("tom");
		
		boardService.addArticle(noticeBoard);
		logger.info("=====================>["+title+"] 글 저장성공");
		logger.debug("=====================>["+title+"] 글 저장성공");

		return "redirect:list";
	}
	
	@GetMapping("/view")
	public ModelAndView viewArticle(@RequestParam(value="no")String articleNo) {
		logger.info("================================> articleNO: "+ articleNo);
		noticeBoard=boardService.viewArticle(Integer.parseInt(articleNo));
		ModelAndView mv =new ModelAndView();
		mv.setViewName("view");
		mv.addObject("article",noticeBoard);
		return mv;
	}

	@PostMapping("/remove")
	public String removeArticle(@RequestParam String articleNo) {
		boardService.removeArticle(Integer.parseInt(articleNo));
		return "redirect:list";
	}
	
	@PostMapping("/edit")
	public String editArticle(@RequestParam String articleNo, @RequestParam String title, @RequestParam String content, 
			RedirectAttributes redirectAttr) {
		noticeBoard.setArticle_no(Integer.parseInt(articleNo));
		noticeBoard.setTitle(title);
		noticeBoard.setContent(content);
		boardService.editArticle(noticeBoard);
		
		redirectAttr.addAttribute("no",articleNo);
		return "redirect:view";
	}
	
}
