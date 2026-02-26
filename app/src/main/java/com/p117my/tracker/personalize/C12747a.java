package com.p117my.tracker.personalize;

import java.util.List;

/* renamed from: com.my.tracker.personalize.a */
/* loaded from: classes5.dex */
final class C12747a {

    /* renamed from: a */
    final String f38445a;

    /* renamed from: b */
    final String f38446b;

    public C12747a(String str, String str2, List<String> list) {
        this.f38445a = str;
        this.f38446b = (list == null || str2 == null || !list.contains(str2)) ? "https://mlapi.tracker.my.com" : "https://beta.ml.tracker.my.com";
    }
}
