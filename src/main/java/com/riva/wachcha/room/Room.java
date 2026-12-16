package com.riva.wachcha.room;

import java.time.Instant;

public class Room {
    final String id;
    final Instant createdAt;
    String mediaUrl;
    String hostID;

    public Room (String id, Instant createdAt, String mediaUrl, String hostID){
        this.id=id;
        this.createdAt=createdAt;
        this.mediaUrl=mediaUrl;
        this.hostID=hostID;
    }
}
