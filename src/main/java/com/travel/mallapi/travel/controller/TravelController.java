package com.travel.mallapi.travel.controller;

import com.travel.mallapi.common.dto.PageRequestDTO;
import com.travel.mallapi.common.dto.PageResponseDTO;
import com.travel.mallapi.travel.dto.TravelDTO;
import com.travel.mallapi.travel.service.TravelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/travels")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class TravelController {
    private final TravelService travelService;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Travel 조회",
            description = "번호에 해당하는 Travel을 조회한다."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "조회 성공"),
            @ApiResponse(responseCode = "404", description = "Travel 없음")
    })
    public ResponseEntity<TravelDTO> get(@PathVariable(name = "id") Long id) {
        TravelDTO travelDTO = travelService.get(id);
        return ResponseEntity.ok(travelDTO);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Travel 목록 조회",
            description = "Travel 목록을 페이지 단위로 조회한다."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "조회 성공")
    })
    public PageResponseDTO<TravelDTO> getList(PageRequestDTO pageRequestDTO) {
        return travelService.getList(pageRequestDTO);
    }

    @PostMapping
    @Operation(hidden = true)
    public ResponseEntity<Map<String, Long>> register(@RequestBody TravelDTO travelDTO) {
        Long id = travelService.register(travelDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id));
    }

    @PutMapping("/{id}")
    @Operation(hidden = true)
    public ResponseEntity<Map<String, String>> modify(@PathVariable(name = "id") Long id, @RequestBody TravelDTO travelDTO) {
        travelDTO.setId(id);
        travelService.modify(travelDTO);
        return ResponseEntity.ok(Map.of("result", "success"));
    }

    @DeleteMapping("/{id}")
    @Operation(hidden = true)
    public ResponseEntity<Map<String, String>> remove(@PathVariable(name = "id") Long id) {
        travelService.remove(id);
        return ResponseEntity.ok(Map.of("result", "success"));
    }
}