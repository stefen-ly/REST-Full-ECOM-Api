package org.example.resfullapiite.mapper;

import org.example.resfullapiite.dto.tagdto.TagRequest;
import org.example.resfullapiite.dto.tagdto.TagResponse;
import org.example.resfullapiite.entity.Tag;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TagMapper {
    TagResponse toResponse(Tag tag);
    Tag toEntity(TagRequest tagRequest);
}
