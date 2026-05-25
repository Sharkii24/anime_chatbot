package com.personal_project.anime_chatbot.anime.dtos.animeDetailed;

import lombok.Data;

@Data
public class AiringScheduleNode {
    private long id;
    private long airingAt;
    private long timeUntilAiring;
}
