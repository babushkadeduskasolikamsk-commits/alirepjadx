package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: io.appmetrica.analytics.impl.o5 */
/* loaded from: classes6.dex */
public class C16473o5 {

    /* renamed from: a */
    public final C16423m5 f48261a;

    /* renamed from: b */
    public final C16448n5 f48262b;

    /* renamed from: c */
    @NonNull
    protected final Context f48263c;

    /* renamed from: d */
    public final C16173c5 f48264d;

    /* renamed from: e */
    public final C15614F4 f48265e;

    /* renamed from: f */
    public final AbstractC16298h5 f48266f;

    /* renamed from: g */
    @NonNull
    protected final C16539ql f48267g;

    /* renamed from: h */
    public final InterfaceC15726Jg f48268h;

    /* renamed from: i */
    public final C15568D8 f48269i;

    /* renamed from: j */
    public final ICommonExecutor f48270j;

    /* renamed from: k */
    public final C16554rb f48271k;

    /* renamed from: l */
    public final int f48272l;

    public C16473o5(Context context, C16173c5 c16173c5, C15614F4 c15614f4, AbstractC16298h5 abstractC16298h5, C16539ql c16539ql, InterfaceC15726Jg interfaceC15726Jg, ICommonExecutor iCommonExecutor, int i11, C16554rb c16554rb) {
        this(context, c16173c5, c15614f4, abstractC16298h5, c16539ql, interfaceC15726Jg, iCommonExecutor, new C15568D8(), i11, new C16423m5(c15614f4.f46084a), new C16448n5(context, c16173c5), c16554rb);
    }

    /* renamed from: c */
    public static C16005V8 m55184c(C16348j5 c16348j5) {
        return new C16005V8(c16348j5);
    }

    /* renamed from: a */
    public final C15693I8 m55185a() {
        Context context = this.f48263c;
        C16173c5 c16173c5 = this.f48264d;
        return new C15693I8(new C15814N8(context, c16173c5), this.f48272l);
    }

    /* renamed from: b */
    public final C15764L6 m55189b(C16348j5 c16348j5) {
        return new C15764L6(c16348j5, C16099Z6.m54513a(this.f48263c).m54519c(this.f48264d), new C15691I6(c16348j5.mo54118c()), new C16275g7());
    }

    /* renamed from: d */
    public final C16423m5 m55192d() {
        return this.f48261a;
    }

    /* renamed from: e */
    public final C16448n5 m55193e() {
        return this.f48262b;
    }

    /* renamed from: f */
    public final C16741yn m55194f() {
        C16741yn c16741yn;
        C15533Bn c15533BnM54881z = C16278ga.f47728C.m54881z();
        C16173c5 c16173c5 = this.f48264d;
        synchronized (c15533BnM54881z) {
            try {
                String strValueOf = String.valueOf(c16173c5.f47413b);
                LinkedHashMap linkedHashMap = c15533BnM54881z.f45939b;
                Object c16741yn2 = linkedHashMap.get(strValueOf);
                if (c16741yn2 == null) {
                    c16741yn2 = new C16741yn(new C16582se(C16099Z6.m54513a(c15533BnM54881z.f45938a).m54517b(c16173c5)), new C16006V9(c15533BnM54881z.f45938a, "appmetrica_vital_" + c16173c5.f47413b + ".dat"), strValueOf);
                    linkedHashMap.put(strValueOf, c16741yn2);
                }
                c16741yn = (C16741yn) c16741yn2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16741yn;
    }

    public C16473o5(Context context, C16173c5 c16173c5, C15614F4 c15614f4, AbstractC16298h5 abstractC16298h5, C16539ql c16539ql, InterfaceC15726Jg interfaceC15726Jg, ICommonExecutor iCommonExecutor, C15568D8 c15568d8, int i11, C16423m5 c16423m5, C16448n5 c16448n5, C16554rb c16554rb) {
        this.f48263c = context;
        this.f48264d = c16173c5;
        this.f48265e = c15614f4;
        this.f48266f = abstractC16298h5;
        this.f48267g = c16539ql;
        this.f48268h = interfaceC15726Jg;
        this.f48270j = iCommonExecutor;
        this.f48269i = c15568d8;
        this.f48272l = i11;
        this.f48261a = c16423m5;
        this.f48262b = c16448n5;
        this.f48271k = c16554rb;
    }

    /* renamed from: c */
    public final C15873Pj m55190c() {
        return new C15873Pj(this.f48263c, this.f48264d);
    }

    /* renamed from: d */
    public final C15966Th m55191d(C16348j5 c16348j5) {
        C15966Th c15966Th = new C15966Th(c16348j5, this.f48266f.mo54763a(), this.f48270j);
        C16554rb c16554rb = this.f48271k;
        synchronized (c16554rb) {
            c16554rb.f48473c.add(c15966Th);
        }
        return c15966Th;
    }

    /* renamed from: a */
    public final C16509pg m55188a(C16348j5 c16348j5) {
        return new C16509pg(new C15750Kg(c16348j5, this.f48268h, new C16172c4()), this.f48267g, new C15676Hg(this.f48265e));
    }

    /* renamed from: a */
    public static C16064Xj m55180a(C16348j5 c16348j5, C16741yn c16741yn, C16323i5 c16323i5) {
        C16040Wj c16040Wj = new C16040Wj(c16741yn);
        return new C16064Xj(c16348j5, c16040Wj, c16323i5, new C16127aa(c16348j5, c16040Wj, new C16137ak(c16348j5.m54994g(), C16127aa.f47294g), AbstractC16494p1.m55214a(), new SystemTimeProvider()), new C15856P2(c16348j5, c16040Wj, new C16137ak(c16348j5.m54994g(), C15856P2.f46649g), AbstractC16494p1.m55214a(), new SystemTimeProvider()), new C15644G9(c16348j5.f47952a));
    }

    /* renamed from: b */
    public static C16223e5 m55183b() {
        return new C16223e5();
    }

    /* renamed from: a */
    public final C16327i9 m55187a(C16582se c16582se, C16741yn c16741yn, C16064Xj c16064Xj, C15764L6 c15764l6, C16218e0 c16218e0, C15873Pj c15873Pj, C15966Th c15966Th) {
        return new C16327i9(c16582se, c16741yn, c16064Xj, c15764l6, c16218e0, this.f48269i, c15873Pj, this.f48272l, new C16398l5(c15966Th), new C15862P8(c16741yn, new C15886Q8(c16741yn)), new SystemTimeProvider());
    }

    /* renamed from: a */
    public static C15918Rh m55179a(C16348j5 c16348j5, C16005V8 c16005v8) {
        return new C15918Rh(c16005v8, c16348j5);
    }

    /* renamed from: a */
    public static C15565D5 m55178a(C15764L6 c15764l6) {
        return new C15565D5(c15764l6);
    }

    /* renamed from: a */
    public static C16505pc m55182a(C15764L6 c15764l6, C16509pg c16509pg) {
        return new C16505pc(c15764l6, c16509pg);
    }

    /* renamed from: a */
    public static C16477o9 m55181a(ArrayList arrayList, InterfaceC16552r9 interfaceC16552r9) {
        return new C16477o9(arrayList, interfaceC16552r9);
    }

    /* renamed from: a */
    public final C15785M3 m55186a(C16582se c16582se) {
        Context context = this.f48263c;
        return new C15785M3(context, c16582se, context.getPackageName(), new SafePackageManager());
    }
}
