package com.lgcns.inspire_restspring.rest.blog.ctrl;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lgcns.inspire_restspring.rest.blog.domain.BlogRequestDTO;
import com.lgcns.inspire_restspring.rest.blog.domain.BlogResponseDTO;
import com.lgcns.inspire_restspring.rest.blog.service.BlogService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

// import java.util.HashMap;
import java.util.List;
// import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

/*
HTTP 통신 client가 웹서버에게(WAS-tomcat) 요청의 목적을 알리는 수단
- GET(읽기), POST(새로운 자원 생성), PUT(수정), PATCH(수정), DELETE(자원 삭제)

요청 - 응답 템플릿 (json)
- RequestEntity, ResponseEntity
*/

@RestController
@RequestMapping("/api/v1/blog")
@Tag(name = "Blog API", description = "블로그 관련 API 명세서")
public class BlogCtrl {

    @Autowired
    private BlogService service;

    @Operation(
        summary = "블로그 전체 조회",
        description = "특정 블로그가 아닌 블로그 전체를 조회"
    )
    @ApiResponses(
        {
            @ApiResponse(responseCode = "200", description = "전체조회성공"),
            @ApiResponse(responseCode = "404", description = "전체조회실패")
        }
    )
    @GetMapping("/blogs")
    public ResponseEntity<List<BlogResponseDTO>> blogs() {
        System.out.println("[debug] >>> blog ctrl path GET : /blogs");
        // Map<String, String> map = new HashMap<>();
        // map.put("id", "hsuncho");
        // map.put("email", "hsuncho@email.com");
        // return new ResponseEntity<Map<String, String>>(map, HttpStatus.OK);

        List<BlogResponseDTO> list = service.select();
        return new ResponseEntity<List<BlogResponseDTO>>(list, HttpStatus.OK);
    }
    
    // @Operation(
    //     summary = "블로그 입력",
    //     description = "타이틀과 컨텐츠를 입력받아서 데이터베이스에 등록합니다."
    // )
    // @PostMapping("/register")
    // public ResponseEntity<Void> register( 
    //         @Parameter(description = "title 입력")
    //         @RequestParam("title") String title,
    //         @Parameter(description = "content 입력")
    //         @RequestParam("content") String content) {
    //     System.out.println("[debug] >>> blog ctrl path POST : /register");
    //     System.out.println("[debug] >>> param title = " + title);
    //     System.out.println("[debug] >>> param content = " + content);
    //     return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    // }

    @Operation(
        summary = "블로그 입력",
        description = "타이틀과 컨텐츠를 입력받아서 데이터베이스에 등록합니다."
    )
    @PostMapping("/register")
    public ResponseEntity<Void> register( 
            @Parameter(description = "title, content 입력")
            @RequestBody(description = "생성할 블로그 정보를 전달 받음") 
            @org.springframework.web.bind.annotation.RequestBody BlogRequestDTO request) {
        System.out.println("[debug] >>> blog ctrl path POST : /register");
        System.out.println("[debug] >>> param dto = " + request);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Operation(
        summary = "블로그 상세 보기",
        description = "블로그 아이디로 특정 블로그를 조회합니다."
    )
    @GetMapping("/read/{id}")
    public ResponseEntity<BlogResponseDTO> read(
            @Parameter(description = "조회할 블로그 id")
            @PathVariable("id") Integer id) {
        System.out.println("[debug] >>> blog ctrl path GET : /read");
        System.out.println("[debug] >>> param id = " + id);
        BlogResponseDTO response = BlogResponseDTO.builder()
                                                    .id(id)
                                                    .title("spring")
                                                    .content("springboot")
                                                    .build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @PutMapping("update/{id}")
    public ResponseEntity<Void> update(
        @PathVariable Integer id, 
        @org.springframework.web.bind.annotation.RequestBody BlogRequestDTO request) {
        System.out.println("[debug] >>> blog ctrl path PUT : /update");
        System.out.println("[debug] >>> param id = " + id);
        System.out.println("[debug] >>> param request = " + request);
        return new ResponseEntity<Void>(HttpStatus.OK);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> delete(
        @PathVariable Integer id
    ) {
        System.out.println("[debug] >>> blog ctrl path DELETE : /delete");
        System.out.println("[debug] >>> param id = " + id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}