package com.medibook.dto.dtoRequest;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SlotGenerationRequestDTO {
	private int providerId;
	private String recurrence; // "DAILY" or "WEEKLY"
    private LocalDate startDate;
    private LocalDate endDate;
}
