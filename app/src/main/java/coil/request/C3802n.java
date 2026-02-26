package coil.request;

import android.graphics.drawable.Drawable;
import androidx.paging.AbstractC2394o;
import coil.decode.DataSource;
import coil.memory.MemoryCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: coil.request.n */
/* loaded from: classes3.dex */
public final class C3802n extends AbstractC3796h {

    /* renamed from: a */
    public final Drawable f13075a;

    /* renamed from: b */
    public final C3795g f13076b;

    /* renamed from: c */
    public final DataSource f13077c;

    /* renamed from: d */
    public final MemoryCache.Key f13078d;

    /* renamed from: e */
    public final String f13079e;

    /* renamed from: f */
    public final boolean f13080f;

    /* renamed from: g */
    public final boolean f13081g;

    public C3802n(Drawable drawable, C3795g c3795g, DataSource dataSource, MemoryCache.Key key, String str, boolean z11, boolean z12) {
        super(null);
        this.f13075a = drawable;
        this.f13076b = c3795g;
        this.f13077c = dataSource;
        this.f13078d = key;
        this.f13079e = str;
        this.f13080f = z11;
        this.f13081g = z12;
    }

    @Override // coil.request.AbstractC3796h
    /* renamed from: a */
    public Drawable mo16384a() {
        return this.f13075a;
    }

    @Override // coil.request.AbstractC3796h
    /* renamed from: b */
    public C3795g mo16385b() {
        return this.f13076b;
    }

    /* renamed from: c */
    public final DataSource m16471c() {
        return this.f13077c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3802n)) {
            return false;
        }
        C3802n c3802n = (C3802n) obj;
        return Intrinsics.areEqual(mo16384a(), c3802n.mo16384a()) && Intrinsics.areEqual(mo16385b(), c3802n.mo16385b()) && this.f13077c == c3802n.f13077c && Intrinsics.areEqual(this.f13078d, c3802n.f13078d) && Intrinsics.areEqual(this.f13079e, c3802n.f13079e) && this.f13080f == c3802n.f13080f && this.f13081g == c3802n.f13081g;
    }

    public int hashCode() {
        int iHashCode = ((((mo16384a().hashCode() * 31) + mo16385b().hashCode()) * 31) + this.f13077c.hashCode()) * 31;
        MemoryCache.Key key = this.f13078d;
        int iHashCode2 = (iHashCode + (key != null ? key.hashCode() : 0)) * 31;
        String str = this.f13079e;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + AbstractC2394o.m11299a(this.f13080f)) * 31) + AbstractC2394o.m11299a(this.f13081g);
    }
}
