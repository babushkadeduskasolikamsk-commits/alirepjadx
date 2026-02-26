package w30;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: w30.c */
/* loaded from: classes5.dex */
public final class C22633c {

    /* renamed from: a */
    public final String f67279a;

    /* renamed from: b */
    public final long f67280b;

    /* renamed from: c */
    public final Map f67281c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C22633c(String sessionId, long j11) {
        this(sessionId, j11, null, 4, null);
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
    }

    /* renamed from: a */
    public final Map m72062a() {
        return this.f67281c;
    }

    /* renamed from: b */
    public final String m72063b() {
        return this.f67279a;
    }

    /* renamed from: c */
    public final long m72064c() {
        return this.f67280b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22633c)) {
            return false;
        }
        C22633c c22633c = (C22633c) obj;
        return Intrinsics.areEqual(this.f67279a, c22633c.f67279a) && this.f67280b == c22633c.f67280b && Intrinsics.areEqual(this.f67281c, c22633c.f67281c);
    }

    public int hashCode() {
        return (((this.f67279a.hashCode() * 31) + AbstractC0051k.m126a(this.f67280b)) * 31) + this.f67281c.hashCode();
    }

    public String toString() {
        return "EventMetadata(sessionId=" + this.f67279a + ", timestamp=" + this.f67280b + ", additionalCustomKeys=" + this.f67281c + ')';
    }

    public C22633c(String sessionId, long j11, Map additionalCustomKeys) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(additionalCustomKeys, "additionalCustomKeys");
        this.f67279a = sessionId;
        this.f67280b = j11;
        this.f67281c = additionalCustomKeys;
    }

    public /* synthetic */ C22633c(String str, long j11, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j11, (i11 & 4) != 0 ? MapsKt.emptyMap() : map);
    }
}
