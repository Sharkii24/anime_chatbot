package com.personal_project.anime_chatbot.anime.dtos.animeDetailed;

import java.util.List;

import lombok.Data;

@Data
public class Media {
    private long id;
    private Title title;
    private String status;
    private String description;
    private DateClass startDate;
    private DateClass endDate;
    private AiringSchedule airingSchedule;
    private Relations relations;
    private long episodes;
    private Trailer trailer;
    private CoverImage coverImage;
    private String bannerImage;
    private List<String> genres;
    private List<String> synonyms;
    private long averageScore;
    private long popularity;
    private List<ExternalLink> externalLinks;
    private List<Ranking> rankings;
}
