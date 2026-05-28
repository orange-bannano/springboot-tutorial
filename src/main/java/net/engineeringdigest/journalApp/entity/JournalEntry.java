package net.engineeringdigest.journalApp.entity;

import lombok.*;
import net.engineeringdigest.journalApp.enums.Sentiment;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.Date;

@Document(collection = "journal_entries")
//MADE IT A COMPONENT OF COLLECTION OF DB
@Data
//LOMBAK, MAKES METHODS
@NoArgsConstructor
//REQUIRED FOR DESERIALIZATION JACKSON'S OBJECT MAPPER CREATE BLANK INSTANCE THEN POPULATE FIELDS
public class JournalEntry {
    @Id //ASSIGNING id AS KEY TO DOC
    private ObjectId id;
    @NonNull
    private String title;
    private String content;
    private LocalDateTime date;
    private Sentiment sentiment;
}
