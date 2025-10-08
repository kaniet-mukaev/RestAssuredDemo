package entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;
/**
 * Класс описывает стандартную структуру ошибок в GoRest API (для 2 и более ошибок).
 * Пример ошибки:
 * [
 *     {
 *         "field": "email",
 *         "message": "can't be blank"
 *     },
 *     {
 *         "field": "name",
 *         "message": "can't be blank"
 *     }
 * ]
 */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
@EqualsAndHashCode(callSuper = false)
public class ErrorListResponse {
    private List<ErrorResponse> errors;
}
