package com.medibook.dto.dtoRequest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecordAttachDocumentDTO {

	private Integer recordId;
	private String url;
}
