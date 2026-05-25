package com.personal_project.anime_chatbot.manga.dtos.mangaListed;

import java.util.List;
import lombok.Data;

@Data
public class Media {
    private long id;
    private Title title;
    private String status;
    private long chapters;
    private long volumes;
    private CoverImage coverImage;
    private String bannerImage;
    private List<String> genres;
    private List<String> synonyms;
    private long averageScore;
    private long popularity;
    private List<Ranking> rankings;
}
