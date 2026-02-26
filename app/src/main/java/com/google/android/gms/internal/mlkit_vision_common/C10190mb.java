package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.core.os.AbstractC1588f;
import androidx.core.os.C1591i;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.AbstractC12458c;
import com.google.mlkit.common.sdkinternal.C12461f;
import com.google.mlkit.common.sdkinternal.C12465j;
import d00.C13901j;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.mb */
/* loaded from: classes5.dex */
public final class C10190mb {

    /* renamed from: k */
    public static zzp f30783k;

    /* renamed from: l */
    public static final zzr f30784l = zzr.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a */
    public final String f30785a;

    /* renamed from: b */
    public final String f30786b;

    /* renamed from: c */
    public final InterfaceC10099fb f30787c;

    /* renamed from: d */
    public final C12465j f30788d;

    /* renamed from: e */
    public final Task f30789e;

    /* renamed from: f */
    public final Task f30790f;

    /* renamed from: g */
    public final String f30791g;

    /* renamed from: h */
    public final int f30792h;

    /* renamed from: i */
    public final Map f30793i = new HashMap();

    /* renamed from: j */
    public final Map f30794j = new HashMap();

    public C10190mb(Context context, final C12465j c12465j, InterfaceC10099fb interfaceC10099fb, String str) {
        this.f30785a = context.getPackageName();
        this.f30786b = AbstractC12458c.m44881a(context);
        this.f30788d = c12465j;
        this.f30787c = interfaceC10099fb;
        C10346yb.m36599a();
        this.f30791g = str;
        this.f30789e = C12461f.m44884b().m44888c(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_common.jb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f30705a.m36567a();
            }
        });
        C12461f c12461fM44884b = C12461f.m44884b();
        c12465j.getClass();
        this.f30790f = c12461fM44884b.m44888c(new Callable() { // from class: com.google.android.gms.internal.mlkit_vision_common.kb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return c12465j.m44903f();
            }
        });
        zzr zzrVar = f30784l;
        this.f30792h = zzrVar.containsKey(str) ? DynamiteModule.m34208b(context, (String) zzrVar.get(str)) : -1;
    }

    /* renamed from: d */
    public static synchronized zzp m36566d() {
        try {
            zzp zzpVar = f30783k;
            if (zzpVar != null) {
                return zzpVar;
            }
            C1591i c1591iM7075a = AbstractC1588f.m7075a(Resources.getSystem().getConfiguration());
            C10060cb c10060cb = new C10060cb();
            for (int i11 = 0; i11 < c1591iM7075a.m7089g(); i11++) {
                c10060cb.m36493c(AbstractC12458c.m44882b(c1591iM7075a.m7087d(i11)));
            }
            zzp zzpVarM36494d = c10060cb.m36494d();
            f30783k = zzpVarM36494d;
            return zzpVarM36494d;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public final /* synthetic */ String m36567a() {
        return C13901j.m49311a().m49312b(this.f30791g);
    }

    /* renamed from: b */
    public final /* synthetic */ void m36568b(InterfaceC10086eb interfaceC10086eb, zziv zzivVar, String str) {
        interfaceC10086eb.mo36528a(zzivVar);
        String strMo36530c = interfaceC10086eb.mo36530c();
        C10072da c10072da = new C10072da();
        c10072da.m36510b(this.f30785a);
        c10072da.m36511c(this.f30786b);
        c10072da.m36516h(m36566d());
        c10072da.m36515g(Boolean.TRUE);
        c10072da.m36520l(strMo36530c);
        c10072da.m36518j(str);
        c10072da.m36517i(this.f30790f.mo37733q() ? (String) this.f30790f.mo37729m() : this.f30788d.m44903f());
        c10072da.m36512d(10);
        c10072da.m36519k(Integer.valueOf(this.f30792h));
        interfaceC10086eb.mo36531d(c10072da);
        this.f30787c.mo36545a(interfaceC10086eb);
    }

    /* renamed from: c */
    public final void m36569c(C10320wb c10320wb, final zziv zzivVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f30793i.get(zzivVar) != null && jElapsedRealtime - ((Long) this.f30793i.get(zzivVar)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.f30793i.put(zzivVar, Long.valueOf(jElapsedRealtime));
        int i11 = c10320wb.f31171a;
        int i12 = c10320wb.f31172b;
        int i13 = c10320wb.f31173c;
        int i14 = c10320wb.f31174d;
        int i15 = c10320wb.f31175e;
        long j11 = c10320wb.f31176f;
        int i16 = c10320wb.f31177g;
        C10264s7 c10264s7 = new C10264s7();
        c10264s7.m36580d(i11 != -1 ? i11 != 35 ? i11 != 842094169 ? i11 != 16 ? i11 != 17 ? zzii.UNKNOWN_FORMAT : zzii.NV21 : zzii.NV16 : zzii.YV12 : zzii.YUV_420_888 : zzii.BITMAP);
        c10264s7.m36582f(i12 != 1 ? i12 != 2 ? i12 != 3 ? i12 != 4 ? zzio.ANDROID_MEDIA_IMAGE : zzio.FILEPATH : zzio.BYTEBUFFER : zzio.BYTEARRAY : zzio.BITMAP);
        c10264s7.m36579c(Integer.valueOf(i13));
        c10264s7.m36581e(Integer.valueOf(i14));
        c10264s7.m36583g(Integer.valueOf(i15));
        c10264s7.m36578b(Long.valueOf(j11));
        c10264s7.m36584h(Integer.valueOf(i16));
        C10290u7 c10290u7M36585j = c10264s7.m36585j();
        C10355z7 c10355z7 = new C10355z7();
        c10355z7.m36604d(c10290u7M36585j);
        final InterfaceC10086eb interfaceC10086ebM36570e = C10203nb.m36570e(c10355z7);
        final String strM49312b = this.f30789e.mo37733q() ? (String) this.f30789e.mo37729m() : C13901j.m49311a().m49312b(this.f30791g);
        C12461f.m44885e().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_vision_common.lb
            @Override // java.lang.Runnable
            public final void run() {
                this.f30758a.m36568b(interfaceC10086ebM36570e, zzivVar, strM49312b);
            }
        });
    }
}
