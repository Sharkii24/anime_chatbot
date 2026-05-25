package com.personal_project.anime_chatbot.manga.dtos.mangaDetailed;

import java.util.List;
import lombok.Data;

@Data
public class Media {
    private long id;
    private MediaTitle title;
    private String status;
    private String description;
    private DateClass startDate;
    private DateClass endDate;
    private long chapters;
    private long volumes;
    private CoverImage coverImage;
    private String bannerImage;
    private List<String> genres;
    private List<String> synonyms;
    private long averageScore;
    private long popularity;
    private AiringSchedule relations;
    private AiringSchedule airingSchedule;
    private List<ExternalLink> externalLinks;
    private List<Ranking> rankings;
}
