package org.example.resfullapiite.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.tagdto.TagRequest;
import org.example.resfullapiite.dto.tagdto.TagResponse;
import org.example.resfullapiite.service.TagService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @GetMapping
    public Page<TagResponse> getAllTags(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return tagService.findAll(pageable);
    }

    @PostMapping
    public TagResponse createTag(
            @Valid @RequestBody TagRequest request
    ) {

        return tagService.createTag(request);
    }
}
