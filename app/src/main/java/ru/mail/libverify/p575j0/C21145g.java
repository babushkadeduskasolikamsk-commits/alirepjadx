package ru.mail.libverify.p575j0;

import androidx.annotation.Nullable;
import hh0.AbstractC15131a;
import java.util.Locale;
import java.util.TreeMap;

/* renamed from: ru.mail.libverify.j0.g */
/* loaded from: classes6.dex */
public final class C21145g extends TreeMap<String, String> {

    /* renamed from: a */
    private int f62843a = 0;

    public C21145g() {
    }

    /* renamed from: a */
    public final int m67992a() {
        return this.f62843a;
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    @Nullable
    public final String put(String str, String str2) {
        if (str != null && str2 != null) {
            this.f62843a = str2.length() + str.length() + 2 + this.f62843a;
            return (String) super.put((C21145g) str, str2);
        }
        Locale locale = Locale.US;
        AbstractC15131a.m52857f("ApiRequestParams", "Wrong request params key = " + str + ", value = " + str2);
        throw new IllegalArgumentException("Wrong request params");
    }

    public C21145g(String str) {
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            put(strArrSplit[0], strArrSplit[1]);
        }
    }
}
