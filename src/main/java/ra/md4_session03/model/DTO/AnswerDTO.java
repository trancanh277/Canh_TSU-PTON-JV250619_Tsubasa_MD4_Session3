package ra.md4_session03.model.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class AnswerDTO {
    @NotBlank(message = "Content is required")
    private String content;
    @NotNull(message = "Correct is required")
    private Boolean correct;
}
