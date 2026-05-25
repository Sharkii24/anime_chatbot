package com.personal_project.anime_chatbot.anime.dtos.animeDetailed;

import lombok.Data;

import java.util.List;

@Data
public class AiringSchedule {
    private List<AiringScheduleNode> nodes;
}
