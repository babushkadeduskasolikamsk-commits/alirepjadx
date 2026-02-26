package com.p117my.tracker.personalize;

/* loaded from: classes5.dex */
public final class PersonalizeResponse<T> {
    public final String error;
    public final String rawData;
    public final T result;

    public PersonalizeResponse(T t11, String str, String str2) {
        this.result = t11;
        this.error = str;
        this.rawData = str2;
    }
}
