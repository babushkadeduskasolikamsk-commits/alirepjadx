package androidx.work;

import android.net.Uri;
import android.os.Build;
import androidx.paging.AbstractC2394o;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.KotlinVersion;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.work.c */
/* loaded from: classes.dex */
public final class C2924c {

    /* renamed from: i */
    public static final b f10592i = new b(null);

    /* renamed from: j */
    public static final C2924c f10593j = new C2924c(null, false, false, false, false, 0, 0, null, KotlinVersion.MAX_COMPONENT_VALUE, null);

    /* renamed from: a */
    public final NetworkType f10594a;

    /* renamed from: b */
    public final boolean f10595b;

    /* renamed from: c */
    public final boolean f10596c;

    /* renamed from: d */
    public final boolean f10597d;

    /* renamed from: e */
    public final boolean f10598e;

    /* renamed from: f */
    public final long f10599f;

    /* renamed from: g */
    public final long f10600g;

    /* renamed from: h */
    public final Set f10601h;

    /* renamed from: androidx.work.c$a */
    public static final class a {

        /* renamed from: a */
        public boolean f10602a;

        /* renamed from: b */
        public boolean f10603b;

        /* renamed from: d */
        public boolean f10605d;

        /* renamed from: e */
        public boolean f10606e;

        /* renamed from: c */
        public NetworkType f10604c = NetworkType.NOT_REQUIRED;

        /* renamed from: f */
        public long f10607f = -1;

        /* renamed from: g */
        public long f10608g = -1;

        /* renamed from: h */
        public Set f10609h = new LinkedHashSet();

        /* renamed from: a */
        public final C2924c m13764a() {
            Set setEmptySet;
            long j11;
            long j12;
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 24) {
                setEmptySet = CollectionsKt.toSet(this.f10609h);
                j11 = this.f10607f;
                j12 = this.f10608g;
            } else {
                setEmptySet = SetsKt.emptySet();
                j11 = -1;
                j12 = -1;
            }
            return new C2924c(this.f10604c, this.f10602a, i11 >= 23 && this.f10603b, this.f10605d, this.f10606e, j11, j12, setEmptySet);
        }

        /* renamed from: b */
        public final a m13765b(NetworkType networkType) {
            Intrinsics.checkNotNullParameter(networkType, "networkType");
            this.f10604c = networkType;
            return this;
        }

        /* renamed from: c */
        public final a m13766c(boolean z11) {
            this.f10605d = z11;
            return this;
        }

        /* renamed from: d */
        public final a m13767d(boolean z11) {
            this.f10602a = z11;
            return this;
        }

        /* renamed from: e */
        public final a m13768e(boolean z11) {
            this.f10603b = z11;
            return this;
        }

        /* renamed from: f */
        public final a m13769f(boolean z11) {
            this.f10606e = z11;
            return this;
        }
    }

    /* renamed from: androidx.work.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    /* renamed from: androidx.work.c$c */
    /* loaded from: classes3.dex */
    public static final class c {

        /* renamed from: a */
        public final Uri f10610a;

        /* renamed from: b */
        public final boolean f10611b;

        public c(Uri uri, boolean z11) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f10610a = uri;
            this.f10611b = z11;
        }

        /* renamed from: a */
        public final Uri m13770a() {
            return this.f10610a;
        }

        /* renamed from: b */
        public final boolean m13771b() {
            return this.f10611b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.areEqual(c.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            c cVar = (c) obj;
            return Intrinsics.areEqual(this.f10610a, cVar.f10610a) && this.f10611b == cVar.f10611b;
        }

        public int hashCode() {
            return (this.f10610a.hashCode() * 31) + AbstractC2394o.m11299a(this.f10611b);
        }
    }

    public C2924c(NetworkType requiredNetworkType, boolean z11, boolean z12, boolean z13, boolean z14, long j11, long j12, Set contentUriTriggers) {
        Intrinsics.checkNotNullParameter(requiredNetworkType, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(contentUriTriggers, "contentUriTriggers");
        this.f10594a = requiredNetworkType;
        this.f10595b = z11;
        this.f10596c = z12;
        this.f10597d = z13;
        this.f10598e = z14;
        this.f10599f = j11;
        this.f10600g = j12;
        this.f10601h = contentUriTriggers;
    }

    /* renamed from: a */
    public final long m13755a() {
        return this.f10600g;
    }

    /* renamed from: b */
    public final long m13756b() {
        return this.f10599f;
    }

    /* renamed from: c */
    public final Set m13757c() {
        return this.f10601h;
    }

    /* renamed from: d */
    public final NetworkType m13758d() {
        return this.f10594a;
    }

    /* renamed from: e */
    public final boolean m13759e() {
        return !this.f10601h.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C2924c.class, obj.getClass())) {
            return false;
        }
        C2924c c2924c = (C2924c) obj;
        if (this.f10595b == c2924c.f10595b && this.f10596c == c2924c.f10596c && this.f10597d == c2924c.f10597d && this.f10598e == c2924c.f10598e && this.f10599f == c2924c.f10599f && this.f10600g == c2924c.f10600g && this.f10594a == c2924c.f10594a) {
            return Intrinsics.areEqual(this.f10601h, c2924c.f10601h);
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m13760f() {
        return this.f10597d;
    }

    /* renamed from: g */
    public final boolean m13761g() {
        return this.f10595b;
    }

    /* renamed from: h */
    public final boolean m13762h() {
        return this.f10596c;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f10594a.hashCode() * 31) + (this.f10595b ? 1 : 0)) * 31) + (this.f10596c ? 1 : 0)) * 31) + (this.f10597d ? 1 : 0)) * 31) + (this.f10598e ? 1 : 0)) * 31;
        long j11 = this.f10599f;
        int i11 = (iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f10600g;
        return ((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f10601h.hashCode();
    }

    /* renamed from: i */
    public final boolean m13763i() {
        return this.f10598e;
    }

    public /* synthetic */ C2924c(NetworkType networkType, boolean z11, boolean z12, boolean z13, boolean z14, long j11, long j12, Set set, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? NetworkType.NOT_REQUIRED : networkType, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12, (i11 & 8) != 0 ? false : z13, (i11 & 16) != 0 ? false : z14, (i11 & 32) != 0 ? -1L : j11, (i11 & 64) != 0 ? -1L : j12, (i11 & 128) != 0 ? SetsKt.emptySet() : set);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2924c(C2924c other) {
        Intrinsics.checkNotNullParameter(other, "other");
        boolean z11 = other.f10595b;
        boolean z12 = other.f10596c;
        this(other.f10594a, z11, z12, other.f10597d, other.f10598e, other.f10599f, other.f10600g, other.f10601h);
    }
}
