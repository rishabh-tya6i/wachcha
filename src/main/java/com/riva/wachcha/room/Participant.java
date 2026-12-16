package com.riva.wachcha.room;

import java.time.Instant;

public record Participant(String id, String displayName, Instant joinedAt) {}
