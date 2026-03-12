package com.example.demo.model.respone;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChapterResponse {

    Integer id;
    String chapterName;
    Integer chapterOrder;

}