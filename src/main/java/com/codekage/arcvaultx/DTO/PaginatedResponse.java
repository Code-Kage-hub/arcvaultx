package com.codekage.arcvaultx.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaginatedResponse<T> {

    private List<T> content;

    private Integer currentPage;

    private Integer pageSize;

    private Integer totalPages;

    private Long totalElements;
}