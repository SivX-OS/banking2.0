package com.bank.banking2;

import java.util.ArrayDeque;
import java.util.Deque;

public class TransactionContext {

    private final Deque<Runnable> rollbackActions = new ArrayDeque<>();

    public void addRollback(Runnable action) {
        rollbackActions.push(action);
    }

    public void rollback() {
        while (!rollbackActions.isEmpty()) {
            rollbackActions.pop().run();
        }
    }

    public void commit() {
        rollbackActions.clear();
    }
}