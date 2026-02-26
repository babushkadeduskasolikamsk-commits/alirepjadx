package ru.aliexpress.mixer.experimental.data.dataSources;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mixer.experimental.data.dataSources.c */
/* loaded from: classes3.dex */
public final class C20919c {

    /* renamed from: a */
    public final MixerResponseBody f62038a;

    /* renamed from: b */
    public final Map f62039b;

    public C20919c(MixerResponseBody body, Map headers) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f62038a = body;
        this.f62039b = headers;
    }

    /* renamed from: a */
    public final MixerResponseBody m66998a() {
        return this.f62038a;
    }

    /* renamed from: b */
    public final Map m66999b() {
        return this.f62039b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20919c)) {
            return false;
        }
        C20919c c20919c = (C20919c) obj;
        return Intrinsics.areEqual(this.f62038a, c20919c.f62038a) && Intrinsics.areEqual(this.f62039b, c20919c.f62039b);
    }

    public int hashCode() {
        return (this.f62038a.hashCode() * 31) + this.f62039b.hashCode();
    }

    public String toString() {
        return "MixerResponse(body=" + this.f62038a + ", headers=" + this.f62039b + ")";
    }
}
