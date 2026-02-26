package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.aliexpress.module.share.service.ShareConstants;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.j5 */
/* loaded from: classes6.dex */
public class C16348j5 implements InterfaceC15695Ia, InterfaceC16703xa, InterfaceC16552r9, InterfaceC15774Lg {

    /* renamed from: a */
    public final Context f47952a;

    /* renamed from: b */
    public final C16173c5 f47953b;

    /* renamed from: c */
    public final C16582se f47954c;

    /* renamed from: d */
    public final C16657ve f47955d;

    /* renamed from: e */
    public final C15966Th f47956e;

    /* renamed from: f */
    public final C15764L6 f47957f;

    /* renamed from: g */
    public final C15918Rh f47958g;

    /* renamed from: h */
    public final C16005V8 f47959h;

    /* renamed from: i */
    public final C16218e0 f47960i;

    /* renamed from: j */
    public final C16243f0 f47961j;

    /* renamed from: k */
    public final C16064Xj f47962k;

    /* renamed from: l */
    public final C16509pg f47963l;

    /* renamed from: m */
    public final C15693I8 f47964m;

    /* renamed from: n */
    public final C16408lf f47965n;

    /* renamed from: o */
    public final C16327i9 f47966o;

    /* renamed from: p */
    public final C16223e5 f47967p;

    /* renamed from: q */
    public final C16477o9 f47968q;

    /* renamed from: r */
    public final C15565D5 f47969r;

    /* renamed from: s */
    public final C15785M3 f47970s;

    /* renamed from: t */
    public final TimePassedChecker f47971t;

    /* renamed from: u */
    public final C15868Pe f47972u;

    /* renamed from: v */
    public final C16741yn f47973v;

    /* renamed from: w */
    public final C15873Pj f47974w;

    public C16348j5(@NonNull Context context, @NonNull C16539ql c16539ql, @NonNull C16173c5 c16173c5, @NonNull C15614F4 c15614f4, @NonNull InterfaceC15726Jg interfaceC15726Jg, @NonNull AbstractC16298h5 abstractC16298h5) {
        this(context, c16173c5, new C16243f0(), new TimePassedChecker(), new C16473o5(context, c16173c5, c15614f4, abstractC16298h5, c16539ql, interfaceC15726Jg, C16278ga.m54855h().m54876u().m53644d(), PackageManagerUtils.getAppVersionCodeInt(context), C16278ga.m54855h().m54864i()));
    }

    /* renamed from: A */
    public final boolean m54987A() {
        C15798Mg c15798Mg = (C15798Mg) this.f47963l.m55468a();
        return c15798Mg.f46532o && this.f47971t.didTimePassSeconds(this.f47966o.f47902l, c15798Mg.f46538u, "should force send permissions");
    }

    /* renamed from: B */
    public final boolean m54988B() {
        C16539ql c16539ql;
        C15868Pe c15868Pe = this.f47972u;
        c15868Pe.f46500h.mo53630a(c15868Pe.f46493a);
        boolean z11 = ((C15796Me) c15868Pe.m54008c()).f46515d;
        C16509pg c16509pg = this.f47963l;
        synchronized (c16509pg) {
            c16539ql = c16509pg.f48687c.f46628a;
        }
        return !(z11 && c16539ql.f48432q);
    }

    /* renamed from: C */
    public void mo54760C() {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15695Ia, io.appmetrica.analytics.impl.InterfaceC16113Zk
    /* renamed from: a */
    public final void mo53885a(@NonNull EnumC15945Sk enumC15945Sk, @Nullable C16539ql c16539ql) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16703xa
    @NonNull
    /* renamed from: b */
    public final C16173c5 mo54116b() {
        return this.f47953b;
    }

    @NonNull
    /* renamed from: c */
    public EnumC15906R5 mo54118c() {
        return EnumC15906R5.f46764c;
    }

    /* renamed from: d */
    public final void m54991d() {
        C16218e0 c16218e0 = this.f47960i;
        synchronized (c16218e0) {
            c16218e0.f47550a = new C16530qc();
        }
        this.f47961j.m54780a(this.f47960i.m54723a(), this.f47954c);
    }

    /* renamed from: e */
    public final synchronized void m54992e() {
        this.f47956e.m55402b();
    }

    @NonNull
    /* renamed from: f */
    public final C15785M3 m54993f() {
        return this.f47970s;
    }

    @NonNull
    /* renamed from: g */
    public final C16582se m54994g() {
        return this.f47954c;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16703xa
    @NonNull
    public final Context getContext() {
        return this.f47952a;
    }

    @NonNull
    /* renamed from: h */
    public final C15764L6 m54995h() {
        return this.f47957f;
    }

    @NonNull
    /* renamed from: i */
    public final C15693I8 m54996i() {
        return this.f47964m;
    }

    @NonNull
    /* renamed from: j */
    public final C16005V8 m54997j() {
        return this.f47959h;
    }

    @NonNull
    /* renamed from: k */
    public final C16327i9 m54998k() {
        return this.f47966o;
    }

    @NonNull
    /* renamed from: l */
    public final C16477o9 m54999l() {
        return this.f47968q;
    }

    @NonNull
    /* renamed from: m */
    public final C15798Mg m55000m() {
        return (C15798Mg) this.f47963l.m55468a();
    }

    @Nullable
    /* renamed from: n */
    public final String m55001n() {
        return this.f47954c.m55390i();
    }

    @NonNull
    /* renamed from: o */
    public final C16408lf m55002o() {
        return this.f47965n;
    }

    @NonNull
    /* renamed from: p */
    public final InterfaceC15838O8 m55003p() {
        return this.f47969r;
    }

    @NonNull
    /* renamed from: q */
    public final C16657ve m55004q() {
        return this.f47955d;
    }

    @NonNull
    /* renamed from: r */
    public final C15873Pj m55005r() {
        return this.f47974w;
    }

    @NonNull
    /* renamed from: s */
    public final C16064Xj m55006s() {
        return this.f47962k;
    }

    @NonNull
    /* renamed from: t */
    public final C16539ql m55007t() {
        C16539ql c16539ql;
        C16509pg c16509pg = this.f47963l;
        synchronized (c16509pg) {
            c16539ql = c16509pg.f48687c.f46628a;
        }
        return c16539ql;
    }

    @NonNull
    /* renamed from: u */
    public final C16741yn m55008u() {
        return this.f47973v;
    }

    /* renamed from: v */
    public final void m55009v() {
        C16327i9 c16327i9 = this.f47966o;
        int i11 = c16327i9.f47901k;
        c16327i9.f47903m = i11;
        c16327i9.f47891a.m55376a(i11).m55441b();
    }

    /* renamed from: w */
    public final void m55010w() {
        int iOptInt;
        int libraryApiLevel = AppMetrica.getLibraryApiLevel();
        C16741yn c16741yn = this.f47973v;
        synchronized (c16741yn) {
            iOptInt = c16741yn.f48915a.m55623a().optInt("last_migration_api_level", 0);
        }
        if (iOptInt < libraryApiLevel) {
            this.f47967p.getClass();
            Iterator it = CollectionsKt.listOf(new C16273g5(this)).iterator();
            while (it.hasNext()) {
                ((AbstractC16248f5) it.next()).m54786a(iOptInt);
            }
            this.f47973v.m55600b(libraryApiLevel);
        }
    }

    /* renamed from: x */
    public final boolean m55011x() {
        C15798Mg c15798Mg = (C15798Mg) this.f47963l.m55468a();
        return c15798Mg.f46532o && c15798Mg.isIdentifiersValid() && this.f47971t.didTimePassSeconds(this.f47966o.f47902l, c15798Mg.f46537t, "need to check permissions");
    }

    /* renamed from: y */
    public final boolean m55012y() {
        C16327i9 c16327i9 = this.f47966o;
        return c16327i9.f47903m < c16327i9.f47901k && ((C15798Mg) this.f47963l.m55468a()).f46533p && ((C15798Mg) this.f47963l.m55468a()).isIdentifiersValid();
    }

    /* renamed from: z */
    public final void m55013z() {
        C16509pg c16509pg = this.f47963l;
        synchronized (c16509pg) {
            c16509pg.f48685a = null;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15695Ia
    /* renamed from: a */
    public final void mo53886a(@NonNull C15954T5 c15954t5) {
        if (this.f47965n.f46585b) {
            this.f47965n.m55089a(c15954t5, "Event received on service");
        }
        String str = this.f47953b.f47413b;
        if (TextUtils.isEmpty(str) || ShareConstants.PARAMS_INVALID.equals(str)) {
            return;
        }
        this.f47958g.m54363a(c15954t5, new C15895Qh());
    }

    /* renamed from: b */
    public final void m54990b(C15954T5 c15954t5) {
        this.f47960i.m54724a(c15954t5.f46872f);
        C16193d0 c16193d0M54723a = this.f47960i.m54723a();
        C16243f0 c16243f0 = this.f47961j;
        C16582se c16582se = this.f47954c;
        synchronized (c16243f0) {
            if (c16193d0M54723a.f47498b > c16582se.m55382d().f47498b) {
                c16582se.m55378a(c16193d0M54723a).m55441b();
                if (this.f47965n.f46585b) {
                    this.f47965n.m54081a(4, "Save new app environment for %s. Value: %s", this.f47953b, c16193d0M54723a.f47497a);
                }
            }
        }
    }

    public C16348j5(Context context, C16173c5 c16173c5, C16243f0 c16243f0, TimePassedChecker timePassedChecker, C16473o5 c16473o5) {
        this.f47952a = context.getApplicationContext();
        this.f47953b = c16173c5;
        this.f47961j = c16243f0;
        this.f47971t = timePassedChecker;
        C16741yn c16741ynM55194f = c16473o5.m55194f();
        this.f47973v = c16741ynM55194f;
        this.f47972u = C16278ga.m54855h().m54872q();
        C16509pg c16509pgM55188a = c16473o5.m55188a(this);
        this.f47963l = c16509pgM55188a;
        C16408lf c16408lfM55098a = c16473o5.m55192d().m55098a();
        this.f47965n = c16408lfM55098a;
        C16582se c16582seM55152a = c16473o5.m55193e().m55152a();
        this.f47954c = c16582seM55152a;
        this.f47955d = C16278ga.m54855h().m54878w();
        C16218e0 c16218e0M54779a = c16243f0.m54779a(c16173c5, c16408lfM55098a, c16582seM55152a);
        this.f47960i = c16218e0M54779a;
        this.f47964m = c16473o5.m55185a();
        C15764L6 c15764l6M55189b = c16473o5.m55189b(this);
        this.f47957f = c15764l6M55189b;
        C15966Th c15966ThM55191d = c16473o5.m55191d(this);
        this.f47956e = c15966ThM55191d;
        this.f47967p = C16473o5.m55183b();
        C16505pc c16505pcM55182a = C16473o5.m55182a(c15764l6M55189b, c16509pgM55188a);
        C15565D5 c15565d5M55178a = C16473o5.m55178a(c15764l6M55189b);
        this.f47969r = c15565d5M55178a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c16505pcM55182a);
        arrayList.add(c15565d5M55178a);
        this.f47968q = C16473o5.m55181a(arrayList, this);
        m55010w();
        C16064Xj c16064XjM55180a = C16473o5.m55180a(this, c16741ynM55194f, new C16323i5(this));
        this.f47962k = c16064XjM55180a;
        if (c16408lfM55098a.m54089b()) {
            c16408lfM55098a.m54088b("Read app environment for component %s. Value: %s", c16173c5.toString(), c16218e0M54779a.m54723a().f47497a);
        }
        C15873Pj c15873PjM55190c = c16473o5.m55190c();
        this.f47974w = c15873PjM55190c;
        this.f47966o = c16473o5.m55187a(c16582seM55152a, c16741ynM55194f, c16064XjM55180a, c15764l6M55189b, c16218e0M54779a, c15873PjM55190c, c15966ThM55191d);
        C16005V8 c16005v8M55184c = C16473o5.m55184c(this);
        this.f47959h = c16005v8M55184c;
        this.f47958g = C16473o5.m55179a(this, c16005v8M55184c);
        this.f47970s = c16473o5.m55186a(c16582seM55152a);
        c15764l6M55189b.m53983d();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15695Ia, io.appmetrica.analytics.impl.InterfaceC16703xa
    /* renamed from: a */
    public synchronized void mo53884a(@NonNull C15614F4 c15614f4) {
        try {
            this.f47963l.m54414a(c15614f4);
            if (Boolean.TRUE.equals(c15614f4.f46091h)) {
                this.f47965n.f46585b = true;
            } else {
                if (Boolean.FALSE.equals(c15614f4.f46091h)) {
                    this.f47965n.f46585b = false;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15695Ia, io.appmetrica.analytics.impl.InterfaceC16113Zk
    /* renamed from: a */
    public synchronized void mo53887a(@NonNull C16539ql c16539ql) {
        this.f47963l.m55470a(c16539ql);
        this.f47968q.m55206b();
    }

    /* renamed from: a */
    public final void m54989a(@Nullable String str) {
        this.f47954c.m55391j(str).m55441b();
    }
}
