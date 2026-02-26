package com.google.gson;

/* loaded from: classes.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public AbstractC12373i serialize(Long l11) {
            return l11 == null ? C12444j.f37409a : new C12446l(l11);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public AbstractC12373i serialize(Long l11) {
            return l11 == null ? C12444j.f37409a : new C12446l(l11.toString());
        }
    };

    public abstract AbstractC12373i serialize(Long l11);
}
