package kr.or.kapanet.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 게시판 데이터 전달 객체 (DTO)
 * <br>
 *  * =====================================================
 *  * [불편한 점]
 *  * =====================================================
 * 필드가 6개인데 Getter/Setter 를 모두 수동으로 작성해야 한다.
 * 필드가 추가될 때마다 Getter/Setter 도 함께 추가해야 한다.
 * equals(), hashCode(), toString() 도 별도로 작성해야 한다.
 * <br>
 * Spring Boot + Lombok 에서는?
 *   @Data 어노테이션 하나로 아래 코드 전체가 자동 생성됩니다.
 * <br>
 *   @Data
 *   public class BoardDto {
 *       private Long id;
 *       private String title;
 *       // ...
 *   }
 * <br>
 * =====================================================
 * [날짜 포맷팅]
 * =====================================================
 * JSTL <fmt:formatDate>는 java.util.Date만 지원합니다.
 * LocalDateTime을 쓰려면 직접 포맷팅 메서드를 만들어야 합니다.
 * <br>
 * Spring Boot + Thymeleaf 에서는?
 *   th:text="${#temporals.format(board.createdAt, 'yyyy-MM-dd HH:mm')}"
 *   별도의 메서드 없이 자동 포맷팅 됩니다.
 * =====================================================
 */
public class BoardDto {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private Long id;
    private String title;
    private String content;
    private String author;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // -----------------------------------------------
    // 기본 생성자
    // -----------------------------------------------
    public BoardDto() {}

    // -----------------------------------------------
    // Getter / Setter (수동 작성 - 반복 작업!)
    // -----------------------------------------------
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getFormattedCreatedAt() {
        return createdAt != null ? createdAt.format(FORMATTER) : "";
    }

    public String getFormattedUpdatedAt() {
        return updatedAt != null ? updatedAt.format(FORMATTER) : "";
    }

    @Override
    public String toString() {
        return "BoardDto{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                '}';
    }
}
