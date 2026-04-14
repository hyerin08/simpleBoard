package com.example.board.controller;

import com.example.board.dto.BoardDTO;
import com.example.board.service.BoardService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor  // 생성자 주입 방식
@RequestMapping("/board")
public class BoardController {

    // 클래스 객체 선언
    private final BoardService boardService;

    @GetMapping("/save")
    public String saveForm() {
        return "save";
    }

   // @RequestMapping(value = "/save", method = {RequestMethod.POST}, produces = {"application/xml; charset=utf-8"})
    @PostMapping("/save")
     public String save(BoardDTO boardDTO) {
        System.out.println("boardDTO: " + boardDTO);
        boardService.save(boardDTO);
        return "redirect:/board/"; // 주소 요청
    }

    // 글 목록,  DB의 목록 데이터를 화면에 보여줌
    // DTOList 객체를 가져와서, 이 객체를 ListHTML로 가져간다
    @GetMapping("/")
    public String findAll(Model model) {
        List<BoardDTO> boardDTOList = boardService.findAll();
        model.addAttribute("boardList", boardDTOList);
        return "list";
    }

    // 조회 수(f5 시 올라감) 쿠키를 이용해서 동일한 pc에서 24시간 이내에 접근 시 처리 안하게 하는 방법 찾아봐
    @GetMapping("/{id}")
    public String findById(@PathVariable Long id, Model model){
        boardService.updateHits(id);
        BoardDTO boardDTO = boardService.findById(id);
        model.addAttribute("board", boardDTO);
        return "detail";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        boardService.delete(id);
        return "redirect:/board/";
    }

    @GetMapping("/update/{id}")
    public String updateForm(@PathVariable Long id, Model model) {
        BoardDTO boardDTO = boardService.findById(id);
        model.addAttribute("board", boardDTO);
        return "update";
    }

    @PostMapping("/update")
    public String update(BoardDTO boardDTO, RedirectAttributes redirectAttributes) {
        try{
            boardService.update(boardDTO);
            return "redirect:/board/" + boardDTO.getId();
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/board/update/" + boardDTO.getId();
        }
    }
}
