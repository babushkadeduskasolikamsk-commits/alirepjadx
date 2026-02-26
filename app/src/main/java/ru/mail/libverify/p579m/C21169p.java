package ru.mail.libverify.p579m;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.m.p */
/* loaded from: classes6.dex */
public final class C21169p implements Gsonable {

    @NotNull
    private final String extracted;

    @NotNull
    private final String from;
    private final long timestamp;

    public C21169p(long j11, @NotNull String str, @NotNull String str2) {
        this.timestamp = j11;
        this.from = str;
        this.extracted = str2;
    }

    /* renamed from: a */
    public final String m68088a() {
        return this.extracted;
    }

    /* renamed from: b */
    public final String m68089b() {
        return this.from;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21169p)) {
            return false;
        }
        C21169p c21169p = (C21169p) obj;
        return this.timestamp == c21169p.timestamp && Intrinsics.areEqual(this.from, c21169p.from) && Intrinsics.areEqual(this.extracted, c21169p.extracted);
    }

    public final int hashCode() {
        return this.extracted.hashCode() + ((this.from.hashCode() + (AbstractC0051k.m126a(this.timestamp) * 31)) * 31);
    }

    public final String toString() {
        return "";
    }

    public C21169p() {
        this(0L, "", "");
    }
}
