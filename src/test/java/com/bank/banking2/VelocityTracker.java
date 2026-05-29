package com.bank.banking2;

import java.time.Instant;
import java.util.*;

public class VelocityTracker {

    private final Map<String, Deque<Instant>> transfers = new HashMap<>();

    private static final int MAX_TX = 5;
    private static final long WINDOW_SECONDS = 10;

    public int record(String accountId) {

        transfers.putIfAbsent(accountId, new ArrayDeque<>());

        Deque<Instant> queue = transfers.get(accountId);

        Instant now = Instant.now();
        queue.addLast(now);

        while (!queue.isEmpty()
                && queue.peekFirst().isBefore(now.minusSeconds(WINDOW_SECONDS))) {
            queue.removeFirst();
        }

        return queue.size();
    }
}