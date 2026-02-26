package coil.network;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import okhttp3.C19687a0;
import okhttp3.C19692d;
import okhttp3.C19729s;
import okhttp3.C19767v;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class CacheResponse {

    /* renamed from: a */
    public final Lazy f12900a;

    /* renamed from: b */
    public final Lazy f12901b;

    /* renamed from: c */
    public final long f12902c;

    /* renamed from: d */
    public final long f12903d;

    /* renamed from: e */
    public final boolean f12904e;

    /* renamed from: f */
    public final C19729s f12905f;

    public CacheResponse(InterfaceC19785g interfaceC19785g) throws NumberFormatException {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f12900a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<C19692d>() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C19692d invoke() {
                return C19692d.f57768p.m62951b(this.this$0.m16323d());
            }
        });
        this.f12901b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<C19767v>() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final C19767v invoke() {
                String strM63262b = this.this$0.m16323d().m63262b("Content-Type");
                if (strM63262b != null) {
                    return C19767v.f58299g.m63553b(strM63262b);
                }
                return null;
            }
        });
        this.f12902c = Long.parseLong(interfaceC19785g.mo63839y0());
        this.f12903d = Long.parseLong(interfaceC19785g.mo63839y0());
        this.f12904e = Integer.parseInt(interfaceC19785g.mo63839y0()) > 0;
        int i11 = Integer.parseInt(interfaceC19785g.mo63839y0());
        C19729s.a aVar = new C19729s.a();
        for (int i12 = 0; i12 < i11; i12++) {
            aVar.m63270a(interfaceC19785g.mo63839y0());
        }
        this.f12905f = aVar.m63276g();
    }

    /* renamed from: a */
    public final C19692d m16320a() {
        return (C19692d) this.f12900a.getValue();
    }

    /* renamed from: b */
    public final C19767v m16321b() {
        return (C19767v) this.f12901b.getValue();
    }

    /* renamed from: c */
    public final long m16322c() {
        return this.f12903d;
    }

    /* renamed from: d */
    public final C19729s m16323d() {
        return this.f12905f;
    }

    /* renamed from: e */
    public final long m16324e() {
        return this.f12902c;
    }

    /* renamed from: f */
    public final boolean m16325f() {
        return this.f12904e;
    }

    /* renamed from: g */
    public final void m16326g(InterfaceC19783f interfaceC19783f) {
        interfaceC19783f.mo63788J0(this.f12902c).writeByte(10);
        interfaceC19783f.mo63788J0(this.f12903d).writeByte(10);
        interfaceC19783f.mo63788J0(this.f12904e ? 1L : 0L).writeByte(10);
        interfaceC19783f.mo63788J0(this.f12905f.size()).writeByte(10);
        int size = this.f12905f.size();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC19783f.mo63816f0(this.f12905f.m63264f(i11)).mo63816f0(": ").mo63816f0(this.f12905f.m63268p(i11)).writeByte(10);
        }
    }

    public CacheResponse(C19687a0 c19687a0) {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f12900a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<C19692d>() { // from class: coil.network.CacheResponse$cacheControl$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C19692d invoke() {
                return C19692d.f57768p.m62951b(this.this$0.m16323d());
            }
        });
        this.f12901b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<C19767v>() { // from class: coil.network.CacheResponse$contentType$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final C19767v invoke() {
                String strM63262b = this.this$0.m16323d().m63262b("Content-Type");
                if (strM63262b != null) {
                    return C19767v.f58299g.m63553b(strM63262b);
                }
                return null;
            }
        });
        this.f12902c = c19687a0.m62858U();
        this.f12903d = c19687a0.m62856N();
        this.f12904e = c19687a0.m62865i() != null;
        this.f12905f = c19687a0.m62868n();
    }
}
