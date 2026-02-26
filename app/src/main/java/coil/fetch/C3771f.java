package coil.fetch;

import android.graphics.drawable.Drawable;
import androidx.paging.AbstractC2394o;
import coil.decode.DataSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.fetch.f */
/* loaded from: classes3.dex */
public final class C3771f extends AbstractC3772g {

    /* renamed from: a */
    public final Drawable f12865a;

    /* renamed from: b */
    public final boolean f12866b;

    /* renamed from: c */
    public final DataSource f12867c;

    public C3771f(Drawable drawable, boolean z11, DataSource dataSource) {
        super(null);
        this.f12865a = drawable;
        this.f12866b = z11;
        this.f12867c = dataSource;
    }

    /* renamed from: a */
    public final DataSource m16275a() {
        return this.f12867c;
    }

    /* renamed from: b */
    public final Drawable m16276b() {
        return this.f12865a;
    }

    /* renamed from: c */
    public final boolean m16277c() {
        return this.f12866b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3771f)) {
            return false;
        }
        C3771f c3771f = (C3771f) obj;
        return Intrinsics.areEqual(this.f12865a, c3771f.f12865a) && this.f12866b == c3771f.f12866b && this.f12867c == c3771f.f12867c;
    }

    public int hashCode() {
        return (((this.f12865a.hashCode() * 31) + AbstractC2394o.m11299a(this.f12866b)) * 31) + this.f12867c.hashCode();
    }
}
