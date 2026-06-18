package com.bookat.readings_manager.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public  class BookApiDTO {
    private List<ItemDTO> items;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ItemDTO{
        VolumeInfoDTO volumeInfo;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class VolumeInfoDTO{
        private String title;
        private List<String> authors;
        private String publisher;
        private String publishedDate;
        private String description;
        private List<Identifier> industryIdentifiers;
        private Integer pageCount;
        private List<String> categories;
        private ImgLinksDTO imageLinks;

    }
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ImgLinksDTO{
        private String thumbnail;
    }
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Identifier{
        private String type;
        private String identifier;
    }
}

