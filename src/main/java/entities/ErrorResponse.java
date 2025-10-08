package entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Класс описывает стандартную структуру ошибок в GoRest API.
 * Пример ошибки:
 * [
 *   {
 *     "field": "email",
 *     "message": "has already been taken"
 *   }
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
public class ErrorResponse {
    private String field;
    private String message;
}
