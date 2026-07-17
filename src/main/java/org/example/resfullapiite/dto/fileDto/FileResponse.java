package org.example.resfullapiite.dto.fileDto;

public record FileResponse(
       String name,
       String caption,
       String extension,
       Long size,
       String url
) {
}
