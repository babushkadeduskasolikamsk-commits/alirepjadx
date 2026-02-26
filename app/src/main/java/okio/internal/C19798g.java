package okio.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.C19778c0;

/* renamed from: okio.internal.g */
/* loaded from: classes6.dex */
public final class C19798g {

    /* renamed from: a */
    public final C19778c0 f58497a;

    /* renamed from: b */
    public final boolean f58498b;

    /* renamed from: c */
    public final String f58499c;

    /* renamed from: d */
    public final long f58500d;

    /* renamed from: e */
    public final long f58501e;

    /* renamed from: f */
    public final long f58502f;

    /* renamed from: g */
    public final int f58503g;

    /* renamed from: h */
    public final Long f58504h;

    /* renamed from: i */
    public final long f58505i;

    /* renamed from: j */
    public final List f58506j;

    public C19798g(C19778c0 canonicalPath, boolean z11, String comment, long j11, long j12, long j13, int i11, Long l11, long j14) {
        Intrinsics.checkNotNullParameter(canonicalPath, "canonicalPath");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.f58497a = canonicalPath;
        this.f58498b = z11;
        this.f58499c = comment;
        this.f58500d = j11;
        this.f58501e = j12;
        this.f58502f = j13;
        this.f58503g = i11;
        this.f58504h = l11;
        this.f58505i = j14;
        this.f58506j = new ArrayList();
    }

    /* renamed from: a */
    public final C19778c0 m63949a() {
        return this.f58497a;
    }

    /* renamed from: b */
    public final List m63950b() {
        return this.f58506j;
    }

    /* renamed from: c */
    public final long m63951c() {
        return this.f58501e;
    }

    /* renamed from: d */
    public final int m63952d() {
        return this.f58503g;
    }

    /* renamed from: e */
    public final Long m63953e() {
        return this.f58504h;
    }

    /* renamed from: f */
    public final long m63954f() {
        return this.f58505i;
    }

    /* renamed from: g */
    public final long m63955g() {
        return this.f58502f;
    }

    /* renamed from: h */
    public final boolean m63956h() {
        return this.f58498b;
    }

    public /* synthetic */ C19798g(C19778c0 c19778c0, boolean z11, String str, long j11, long j12, long j13, int i11, Long l11, long j14, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(c19778c0, (i12 & 2) != 0 ? false : z11, (i12 & 4) != 0 ? "" : str, (i12 & 8) != 0 ? -1L : j11, (i12 & 16) != 0 ? -1L : j12, (i12 & 32) != 0 ? -1L : j13, (i12 & 64) != 0 ? -1 : i11, (i12 & 128) != 0 ? null : l11, (i12 & 256) != 0 ? -1L : j14);
    }
}
