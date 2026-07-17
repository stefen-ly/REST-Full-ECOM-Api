package org.example.resfullapiite.service;

import org.example.resfullapiite.dto.productdto.ProductResponse;
import org.example.resfullapiite.dto.tagdto.TagRequest;
import org.example.resfullapiite.dto.tagdto.TagResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TagService {
    TagResponse createTag(TagRequest request);
    Page<TagResponse> findAll(Pageable pageable);

}