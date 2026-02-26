package okio;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.j */
/* loaded from: classes6.dex */
public final class C19799j {

    /* renamed from: a */
    public final boolean f58507a;

    /* renamed from: b */
    public final boolean f58508b;

    /* renamed from: c */
    public final C19778c0 f58509c;

    /* renamed from: d */
    public final Long f58510d;

    /* renamed from: e */
    public final Long f58511e;

    /* renamed from: f */
    public final Long f58512f;

    /* renamed from: g */
    public final Long f58513g;

    /* renamed from: h */
    public final Map f58514h;

    public C19799j(boolean z11, boolean z12, C19778c0 c19778c0, Long l11, Long l12, Long l13, Long l14, Map extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.f58507a = z11;
        this.f58508b = z12;
        this.f58509c = c19778c0;
        this.f58510d = l11;
        this.f58511e = l12;
        this.f58512f = l13;
        this.f58513g = l14;
        this.f58514h = MapsKt.toMap(extras);
    }

    /* renamed from: b */
    public static /* synthetic */ C19799j m63957b(C19799j c19799j, boolean z11, boolean z12, C19778c0 c19778c0, Long l11, Long l12, Long l13, Long l14, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = c19799j.f58507a;
        }
        if ((i11 & 2) != 0) {
            z12 = c19799j.f58508b;
        }
        if ((i11 & 4) != 0) {
            c19778c0 = c19799j.f58509c;
        }
        if ((i11 & 8) != 0) {
            l11 = c19799j.f58510d;
        }
        if ((i11 & 16) != 0) {
            l12 = c19799j.f58511e;
        }
        if ((i11 & 32) != 0) {
            l13 = c19799j.f58512f;
        }
        if ((i11 & 64) != 0) {
            l14 = c19799j.f58513g;
        }
        if ((i11 & 128) != 0) {
            map = c19799j.f58514h;
        }
        Long l15 = l14;
        Map map2 = map;
        Long l16 = l12;
        Long l17 = l13;
        return c19799j.m63958a(z11, z12, c19778c0, l11, l16, l17, l15, map2);
    }

    /* renamed from: a */
    public final C19799j m63958a(boolean z11, boolean z12, C19778c0 c19778c0, Long l11, Long l12, Long l13, Long l14, Map extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new C19799j(z11, z12, c19778c0, l11, l12, l13, l14, extras);
    }

    /* renamed from: c */
    public final Long m63959c() {
        return this.f58512f;
    }

    /* renamed from: d */
    public final Long m63960d() {
        return this.f58510d;
    }

    /* renamed from: e */
    public final C19778c0 m63961e() {
        return this.f58509c;
    }

    /* renamed from: f */
    public final boolean m63962f() {
        return this.f58508b;
    }

    /* renamed from: g */
    public final boolean m63963g() {
        return this.f58507a;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f58507a) {
            arrayList.add("isRegularFile");
        }
        if (this.f58508b) {
            arrayList.add("isDirectory");
        }
        if (this.f58510d != null) {
            arrayList.add("byteCount=" + this.f58510d);
        }
        if (this.f58511e != null) {
            arrayList.add("createdAt=" + this.f58511e);
        }
        if (this.f58512f != null) {
            arrayList.add("lastModifiedAt=" + this.f58512f);
        }
        if (this.f58513g != null) {
            arrayList.add("lastAccessedAt=" + this.f58513g);
        }
        if (!this.f58514h.isEmpty()) {
            arrayList.add("extras=" + this.f58514h);
        }
        return CollectionsKt.joinToString$default(arrayList, AVFSCacheConstants.COMMA_SEP, "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public /* synthetic */ C19799j(boolean z11, boolean z12, C19778c0 c19778c0, Long l11, Long l12, Long l13, Long l14, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? null : c19778c0, (i11 & 8) != 0 ? null : l11, (i11 & 16) != 0 ? null : l12, (i11 & 32) != 0 ? null : l13, (i11 & 64) != 0 ? null : l14, (i11 & 128) != 0 ? MapsKt.emptyMap() : map);
    }
}
