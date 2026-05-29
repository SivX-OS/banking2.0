package com.bank.banking2;

public class TransactionManager {

    public static void execute(RunnableWithContext action) {

        TransactionContext context = new TransactionContext();

        try {
            action.run(context);
            context.commit();
        } catch (Exception e) {
            context.rollback();
            throw e;
        }
    }

    @FunctionalInterface
    public interface RunnableWithContext {
        void run(TransactionContext context);
    }
}