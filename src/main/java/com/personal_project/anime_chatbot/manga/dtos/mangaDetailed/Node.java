package com.personal_project.anime_chatbot.manga.dtos.mangaDetailed;

import lombok.Data;

@Data
public class Node {
    private long id;
    private Title title;
    private String type;
    private Long duration;
}
