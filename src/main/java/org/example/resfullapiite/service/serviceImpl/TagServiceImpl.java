package org.example.resfullapiite.service.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.example.resfullapiite.dto.productdto.ProductResponse;
import org.example.resfullapiite.dto.tagdto.TagRequest;
import org.example.resfullapiite.dto.tagdto.TagResponse;
import org.example.resfullapiite.exception.ResourceAlreadyExistException;
import org.example.resfullapiite.mapper.TagMapper;
import org.example.resfullapiite.repository.TagRepository;
import org.example.resfullapiite.service.TagService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;
    private final TagMapper tagMapper;


    @Override
    public Page<TagResponse> findAll(Pageable pageable) {
        return  tagRepository
                .findAll(pageable)
                .map(tagMapper::toResponse);
    }

    @Override
    public TagResponse createTag(TagRequest tagRequest) {
        if (tagRepository.existsByName(tagRequest.name())) {
            throw new ResourceAlreadyExistException("Tag name already exists");
        }

        var tag = tagMapper.toEntity(tagRequest);
        tag = tagRepository.save(tag);
        return tagMapper.toResponse(tag);
    }
}