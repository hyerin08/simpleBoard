package com.example.board.entity;

import com.example.board.dto.BoardDTO;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "board_table_2025") // 테이블 이름
public class BoardEntity extends BaseTimeEntity{
    @Id //pk 정의
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 오토인크리먼트 지정
    private Long id;

    @Column
    private String boardWriter;

    @Column
    private String boardPass;

    @Column
    private String boardTitle;

    @Column
    private String boardContents;

    @Column
    private int boardHits;

    public static BoardEntity toSaveEntity(BoardDTO boardDto) { // DTO에 담긴 값을 ENtity에 매칭
        BoardEntity boardEntity = new BoardEntity();  // 기본 생성자
        boardEntity.boardWriter = boardDto.getBoardWriter();
        boardEntity.boardPass = boardDto.getBoardPass();
        boardEntity.boardContents = boardDto.getBoardContents();
        boardEntity.boardTitle = boardDto.getBoardTitle();
        boardEntity.boardHits = 0;
        return boardEntity;
    }

    public void update(BoardDTO boardDTO) {
        this.boardTitle = boardDTO.getBoardTitle();
        this.boardContents = boardDTO.getBoardContents();
    }
}
