package p204f1;

import android.taobao.windvane.jsbridge.api.BlowSensor;
import android.util.Size;
import androidx.camera.core.AbstractC1190v;
import androidx.camera.core.AbstractC1199y;
import androidx.camera.core.CameraEffect;
import androidx.camera.core.impl.C1029f1;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.InterfaceC1037h1;
import androidx.camera.core.impl.InterfaceC1048k0;
import androidx.camera.core.impl.InterfaceC1056m0;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.utils.AbstractC1116o;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.C1610e;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p204f1.C14384u;
import p204f1.C14393y0;
import p315j$.util.Objects;
import p379l1.C18829b;

/* renamed from: f1.y */
/* loaded from: classes3.dex */
public class C14392y {

    /* renamed from: f */
    public static int f42580f;

    /* renamed from: g */
    public static final C18829b f42581g = new C18829b();

    /* renamed from: a */
    public final C1029f1 f42582a;

    /* renamed from: b */
    public final C1052l0 f42583b;

    /* renamed from: c */
    public final C14384u f42584c;

    /* renamed from: d */
    public final C14373o0 f42585d;

    /* renamed from: e */
    public final C14384u.c f42586e;

    public C14392y(C1029f1 c1029f1, Size size, CameraEffect cameraEffect, boolean z11, Size size2, int i11) {
        AbstractC1116o.m4401a();
        this.f42582a = c1029f1;
        this.f42583b = C1052l0.a.m4172j(c1029f1).m4181h();
        C14384u c14384u = new C14384u();
        this.f42584c = c14384u;
        Executor executorM4090X = c1029f1.m4090X(AbstractC1101a.m4332c());
        Objects.requireNonNull(executorM4090X);
        C14373o0 c14373o0 = new C14373o0(executorM4090X, null);
        this.f42585d = c14373o0;
        int iMo2770i = c1029f1.mo2770i();
        int iM50750i = m50750i();
        c1029f1.m4089W();
        C14384u.c cVarM50729m = C14384u.c.m50729m(size, iMo2770i, iM50750i, z11, null, size2, i11);
        this.f42586e = cVarM50729m;
        c14373o0.m50667p(c14384u.m50726q(cVarM50729m));
    }

    /* renamed from: a */
    public void m50742a() {
        AbstractC1116o.m4401a();
        this.f42584c.m50722m();
        this.f42585d.m50666n();
    }

    /* renamed from: b */
    public final C14366l m50743b(int i11, InterfaceC1048k0 interfaceC1048k0, AbstractC14353e1 abstractC14353e1, InterfaceC14385u0 interfaceC14385u0) {
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(interfaceC1048k0.hashCode());
        List<InterfaceC1056m0> listMo4158a = interfaceC1048k0.mo4158a();
        Objects.requireNonNull(listMo4158a);
        for (InterfaceC1056m0 interfaceC1056m0 : listMo4158a) {
            C1052l0.a aVar = new C1052l0.a();
            aVar.m4193v(this.f42583b.m4169k());
            aVar.m4178e(this.f42583b.m4165g());
            aVar.m4174a(abstractC14353e1.mo50627p());
            aVar.m4179f(this.f42586e.m50732k());
            aVar.m4191t(m50753l());
            if (ImageUtil.m4574i(this.f42586e.mo50592d())) {
                if (f42581g.m60526a()) {
                    aVar.m4177d(C1052l0.f3748i, Integer.valueOf(abstractC14353e1.mo50625n()));
                }
                aVar.m4177d(C1052l0.f3749j, Integer.valueOf(m50748g(abstractC14353e1)));
            }
            aVar.m4178e(interfaceC1056m0.mo4205a().m4165g());
            aVar.m4180g(strValueOf, Integer.valueOf(interfaceC1056m0.getId()));
            aVar.m4189r(i11);
            aVar.m4176c(this.f42586e.m50730a());
            arrayList.add(aVar.m4181h());
        }
        return new C14366l(arrayList, interfaceC14385u0);
    }

    /* renamed from: c */
    public final InterfaceC1048k0 m50744c() {
        InterfaceC1048k0 interfaceC1048k0M4085S = this.f42582a.m4085S(AbstractC1190v.m4723b());
        Objects.requireNonNull(interfaceC1048k0M4085S);
        return interfaceC1048k0M4085S;
    }

    /* renamed from: d */
    public final C14375p0 m50745d(int i11, InterfaceC1048k0 interfaceC1048k0, AbstractC14353e1 abstractC14353e1, InterfaceC14385u0 interfaceC14385u0, InterfaceFutureC11769o interfaceFutureC11769o) {
        return new C14375p0(interfaceC1048k0, abstractC14353e1.mo50624m(), abstractC14353e1.mo50620i(), abstractC14353e1.mo50625n(), abstractC14353e1.mo50622k(), abstractC14353e1.mo50626o(), interfaceC14385u0, interfaceFutureC11769o, i11);
    }

    /* renamed from: e */
    public C1610e m50746e(AbstractC14353e1 abstractC14353e1, InterfaceC14385u0 interfaceC14385u0, InterfaceFutureC11769o interfaceFutureC11769o) {
        AbstractC1116o.m4401a();
        InterfaceC1048k0 interfaceC1048k0M50744c = m50744c();
        int i11 = f42580f;
        f42580f = i11 + 1;
        return new C1610e(m50743b(i11, interfaceC1048k0M50744c, abstractC14353e1, interfaceC14385u0), m50745d(i11, interfaceC1048k0M50744c, abstractC14353e1, interfaceC14385u0, interfaceFutureC11769o));
    }

    /* renamed from: f */
    public SessionConfig.C0998b m50747f(Size size) {
        SessionConfig.C0998b c0998bM3979q = SessionConfig.C0998b.m3979q(this.f42582a, size);
        c0998bM3979q.m3988h(this.f42586e.m50732k());
        if (this.f42586e.m50731h() != null) {
            c0998bM3979q.m4003x(this.f42586e.m50731h());
        }
        return c0998bM3979q;
    }

    /* renamed from: g */
    public int m50748g(AbstractC14353e1 abstractC14353e1) {
        return ((abstractC14353e1.mo50623l() != null) && AbstractC1117p.m4412h(abstractC14353e1.mo50620i(), this.f42586e.mo50597j())) ? abstractC14353e1.mo50619h() == 0 ? 100 : 95 : abstractC14353e1.mo50622k();
    }

    /* renamed from: h */
    public int m50749h() {
        AbstractC1116o.m4401a();
        return this.f42584c.m50717h();
    }

    /* renamed from: i */
    public final int m50750i() {
        Integer num = (Integer) this.f42582a.mo2769d(C1029f1.f3683M, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.f42582a.mo2769d(InterfaceC1037h1.f3708h, null);
        if (num2 == null || num2.intValue() != 4101) {
            return 256;
        }
        return BlowSensor.BLOW_HANDLER_BLOWING;
    }

    /* renamed from: j */
    public void m50751j(C14393y0.b bVar) {
        AbstractC1116o.m4401a();
        this.f42586e.mo50590b().accept(bVar);
    }

    /* renamed from: k */
    public void m50752k(AbstractC1199y.a aVar) {
        AbstractC1116o.m4401a();
        this.f42584c.m50725p(aVar);
    }

    /* renamed from: l */
    public final boolean m50753l() {
        return this.f42586e.m50731h() != null;
    }

    /* renamed from: m */
    public void m50754m(C14375p0 c14375p0) {
        AbstractC1116o.m4401a();
        this.f42586e.mo50596i().accept(c14375p0);
    }
}
