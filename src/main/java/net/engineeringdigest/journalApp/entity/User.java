package net.engineeringdigest.journalApp.entity;


import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    private ObjectId id;
    @Indexed(unique = true)
    @NonNull
    private String userName;
    private String email;
    private boolean sentimentAnalysis;
    @NonNull
    private String password;
    @DBRef //TO INDICATE FOLLOWING COLLECTION CONTAINS REFERENCE TO DOCUMENTS IN A COLLECTION IN DB
    //IF DOC DOES NOT EXIST IN TARGET DB, THEN QUERY RETURNS NULL. //CASCADE DELETION NEEDED!, FIXES WHEN NEW ENTRY IS ADDED
    private List<JournalEntry> journalEntries = new ArrayList<>();
    private List<String> roles;
}
/*
{
_id: ObjectId("65197b3ea33ac23elda7lbef"),
userName: 'ram',
password: '$2a$10$0RJY6d70f1DdK/NPBmGAY .xCS@aQuvm. SHANG. JLLXE@1azB13HpC',
journalEntries: [
DBRef("journal_entries"”, ObjectId("65197b6ba33ac23el4a716f1")),
DBRef("journal_entries", ObjectId("65197b71a33ac23el4a716f2"))
]
_class: 'net.engineeringdigest.journalApp.entity.User'
}
*/