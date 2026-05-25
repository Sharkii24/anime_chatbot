package com.personal_project.anime_chatbot.anime.dtos.animeDetailed;

import lombok.Data;

@Data
public class RelationsNode {
    private long id;
    private Title title;
    private String type;
    private Long duration;
}
