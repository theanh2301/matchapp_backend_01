package com.example.demo.model.respone;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LessonResponse {
    Integer id;
    String lessonName;
    String lessonType;
    Integer lessonOrder;
    Integer xpReward;
}
