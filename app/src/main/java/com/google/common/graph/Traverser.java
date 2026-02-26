package com.google.common.graph;

import java.util.Deque;

/* loaded from: classes5.dex */
public abstract class Traverser {

    public enum InsertionOrder {
        FRONT { // from class: com.google.common.graph.Traverser.InsertionOrder.1
            @Override // com.google.common.graph.Traverser.InsertionOrder
            public <T> void insertInto(Deque<T> deque, T t11) {
                deque.addFirst(t11);
            }
        },
        BACK { // from class: com.google.common.graph.Traverser.InsertionOrder.2
            @Override // com.google.common.graph.Traverser.InsertionOrder
            public <T> void insertInto(Deque<T> deque, T t11) {
                deque.addLast(t11);
            }
        };

        public abstract <T> void insertInto(Deque<T> deque, T t11);

        /* synthetic */ InsertionOrder(AbstractC11639a abstractC11639a) {
            this();
        }
    }
}
