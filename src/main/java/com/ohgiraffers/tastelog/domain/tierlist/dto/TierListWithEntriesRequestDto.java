package com.ohgiraffers.tastelog.domain.tierlist.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class TierListWithEntriesRequestDto {

    @NotBlank(message = "제목은 필수입니다.")
    @Size(max = 100, message = "제목은 100자 이하여야 합니다.")
    private String title;

    @Size(max = 1000, message = "설명은 1000자 이하여야 합니다.")
    private String description;

    @Size(max = 50, message = "테마는 50자 이하여야 합니다.")
    private String theme;

    @Valid
    private List<TierEntryCreateRequestDto> tierEntries;

    public TierListWithEntriesRequestDto(String title, String description, String theme, 
                                       List<TierEntryCreateRequestDto> tierEntries) {
        this.title = title;
        this.description = description;
        this.theme = theme;
        this.tierEntries = tierEntries;
    }
}