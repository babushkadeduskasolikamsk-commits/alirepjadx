package ru.mail.libverify.p579m;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import ru.mail.libverify.p579m.C21166m;

/* renamed from: ru.mail.libverify.m.b */
/* loaded from: classes6.dex */
public final class C21155b {

    /* renamed from: a */
    public final long f62876a;

    /* renamed from: b */
    public final C21166m.c f62877b;

    /* renamed from: c */
    public final String f62878c;

    /* renamed from: d */
    public final String f62879d;

    public C21155b(long j11, C21166m.c cVar, String str, String str2) {
        this.f62876a = j11;
        this.f62877b = cVar;
        this.f62878c = str;
        this.f62879d = str2;
    }

    /* renamed from: a */
    public final long m68033a() {
        return this.f62876a;
    }

    /* renamed from: b */
    public final String m68034b() {
        return this.f62878c;
    }

    /* renamed from: c */
    public final String m68035c() {
        return this.f62879d;
    }

    /* renamed from: d */
    public final C21166m.c m68036d() {
        return this.f62877b;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("{");
        sb2.append(this.f62877b);
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        String str2 = this.f62878c;
        String str3 = "null";
        if (str2 == null) {
            str = "null";
        } else {
            str = "[" + str2.length() + "]";
        }
        sb2.append(str);
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        String str4 = this.f62879d;
        if (str4 != null) {
            str3 = "[" + str4.length() + "]";
        }
        sb2.append(str3);
        sb2.append("}");
        return sb2.toString();
    }
}
