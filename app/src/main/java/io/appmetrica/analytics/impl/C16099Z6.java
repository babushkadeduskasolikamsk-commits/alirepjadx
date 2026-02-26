package io.appmetrica.analytics.impl;

import android.content.Context;
import com.alibaba.wireless.security.SecExceptionCode;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.p302db.DatabaseScript;
import io.appmetrica.analytics.modulesapi.internal.common.TableDescription;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Z6 */
/* loaded from: classes6.dex */
public final class C16099Z6 {

    /* renamed from: r */
    public static volatile C16099Z6 f47216r;

    /* renamed from: e */
    public final Context f47221e;

    /* renamed from: f */
    public C16075Y6 f47222f;

    /* renamed from: g */
    public C16075Y6 f47223g;

    /* renamed from: h */
    public C16571s3 f47224h;

    /* renamed from: i */
    public C16596t3 f47225i;

    /* renamed from: j */
    public C16571s3 f47226j;

    /* renamed from: k */
    public C16596t3 f47227k;

    /* renamed from: l */
    public C16304hb f47228l;

    /* renamed from: m */
    public C16329ib f47229m;

    /* renamed from: n */
    public C16304hb f47230n;

    /* renamed from: o */
    public C16329ib f47231o;

    /* renamed from: p */
    public C15769Lb f47232p;

    /* renamed from: a */
    public final HashMap f47217a = new HashMap();

    /* renamed from: b */
    public final HashMap f47218b = new HashMap();

    /* renamed from: c */
    public final HashMap f47219c = new HashMap();

    /* renamed from: d */
    public final C15788M6 f47220d = AbstractC15540C5.m53701a();

    /* renamed from: q */
    public final C16150b7 f47233q = new C16150b7();

    public C16099Z6(Context context) {
        this.f47221e = context;
    }

    /* renamed from: a */
    public static C16099Z6 m54513a(Context context) {
        if (f47216r == null) {
            synchronized (C16099Z6.class) {
                try {
                    if (f47216r == null) {
                        f47216r = new C16099Z6(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f47216r;
    }

    /* renamed from: b */
    public final synchronized InterfaceC15495Aa m54517b(C16173c5 c16173c5) {
        InterfaceC15495Aa c16304hb;
        String str = new C16073Y4(c16173c5).f47125a;
        c16304hb = (InterfaceC15495Aa) this.f47218b.get(str);
        if (c16304hb == null) {
            c16304hb = new C16304hb(new C16763zk(m54519c(c16173c5)));
            this.f47218b.put(str, c16304hb);
        }
        return c16304hb;
    }

    /* renamed from: c */
    public final synchronized C16075Y6 m54519c(C16173c5 c16173c5) {
        C16075Y6 c16075y6;
        try {
            C16073Y4 c16073y4 = new C16073Y4(c16173c5);
            c16075y6 = (C16075Y6) this.f47217a.get(c16073y4.f47125a);
            if (c16075y6 == null) {
                Context context = this.f47221e;
                C16150b7 c16150b7 = this.f47233q;
                String strM54553a = new C16124a7(c16150b7.f47380a, c16150b7.f47381b, false).m54553a(context, c16073y4);
                C15788M6 c15788m6 = this.f47220d;
                C16515pm c16515pm = c15788m6.f46492c;
                String str = c16173c5.f47413b;
                if (str == null) {
                    str = "main";
                }
                String.format("component-%s", str);
                C16027W6 c16027w6 = c15788m6.f46490a;
                C15836O6 c15836o6 = c16027w6.f47004a;
                C15860P6 c15860p6 = c16027w6.f47005b;
                C16328ia c16328ia = new C16328ia(false);
                c16328ia.m54956a(Integer.valueOf(SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED), new C16148b5());
                C16565rm c16565rm = new C16565rm("component-%s", c15788m6.f46491b.f48758a);
                c16515pm.getClass();
                C16540qm c16540qm = new C16540qm(c15836o6, c15860p6, c16328ia, c16565rm);
                HashMap map = AbstractC15793Mb.f46502a;
                c16075y6 = new C16075Y6(context, strM54553a, c16540qm, C16408lf.f48101e);
                this.f47217a.put(c16073y4.f47125a, c16075y6);
            }
        } finally {
        }
        return c16075y6;
    }

    /* renamed from: d */
    public final synchronized InterfaceC15495Aa m54520d() {
        try {
            if (this.f47228l == null) {
                this.f47228l = new C16304hb(new C16763zk(m54524h()));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f47228l;
    }

    /* renamed from: e */
    public final IBinaryDataHelper m54521e() {
        if (this.f47226j == null) {
            if (this.f47223g == null) {
                Context context = this.f47221e;
                C16150b7 c16150b7 = this.f47233q;
                String strM54553a = new C16124a7(c16150b7.f47380a, c16150b7.f47381b, false).m54553a(context, new C15562D2());
                C15788M6 c15788m6 = this.f47220d;
                c15788m6.getClass();
                HashMap map = new HashMap();
                map.put("binary_data", AbstractC16698x5.f48847a);
                C16515pm c16515pm = c15788m6.f46492c;
                C16027W6 c16027w6 = c15788m6.f46490a;
                C15884Q6 c15884q6 = c16027w6.f47010g;
                C15907R6 c15907r6 = c16027w6.f47011h;
                C16328ia c16328ia = new C16328ia(false);
                C16565rm c16565rm = new C16565rm("auto_inapp", map);
                c16515pm.getClass();
                C16540qm c16540qm = new C16540qm(c15884q6, c15907r6, c16328ia, c16565rm);
                HashMap map2 = AbstractC15793Mb.f46502a;
                this.f47223g = new C16075Y6(context, strM54553a, c16540qm, C16408lf.f48101e);
            }
            this.f47226j = new C16571s3(new C16763zk(this.f47223g));
        }
        return this.f47226j;
    }

    /* renamed from: f */
    public final InterfaceC15495Aa m54522f() {
        C15769Lb c15769Lb;
        if (this.f47230n == null) {
            synchronized (this) {
                try {
                    if (this.f47232p == null) {
                        C16150b7 c16150b7 = this.f47233q;
                        String strM54553a = new C16124a7(c16150b7.f47380a, c16150b7.f47381b, true).m54553a(this.f47221e, new C16372k4());
                        Context context = this.f47221e;
                        C15788M6 c15788m6 = this.f47220d;
                        c15788m6.getClass();
                        HashMap map = new HashMap();
                        map.put("preferences", InterfaceC16748z5.f48921a);
                        C16515pm c16515pm = c15788m6.f46492c;
                        C16027W6 c16027w6 = c15788m6.f46490a;
                        C15931S6 c15931s6 = c16027w6.f47006c;
                        C15955T6 c15955t6 = c16027w6.f47007d;
                        C16328ia c16328ia = new C16328ia(false);
                        c16328ia.m54956a(Integer.valueOf(SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED), new C16397l4());
                        C16565rm c16565rm = new C16565rm("service database", map);
                        c16515pm.getClass();
                        this.f47232p = new C15769Lb(context, strM54553a, new C15934S9(strM54553a), new C16540qm(c15931s6, c15955t6, c16328ia, c16565rm));
                    }
                    c15769Lb = this.f47232p;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f47230n = new C16304hb(c15769Lb);
        }
        return this.f47230n;
    }

    /* renamed from: g */
    public final IBinaryDataHelper m54523g() {
        if (this.f47224h == null) {
            this.f47224h = new C16571s3(new C16763zk(m54524h()));
        }
        return this.f47224h;
    }

    /* renamed from: h */
    public final synchronized C16075Y6 m54524h() {
        try {
            if (this.f47222f == null) {
                Context context = this.f47221e;
                C16150b7 c16150b7 = this.f47233q;
                String strM54553a = new C16124a7(c16150b7.f47380a, c16150b7.f47381b, true).m54553a(context, new C16712xj());
                C15788M6 c15788m6 = this.f47220d;
                c15788m6.getClass();
                HashMap map = new HashMap();
                map.put("preferences", InterfaceC16748z5.f48921a);
                map.put("binary_data", AbstractC16698x5.f48847a);
                Iterator<ModuleServicesDatabase> it = C16278ga.f47728C.m54868m().mo54092a().iterator();
                while (it.hasNext()) {
                    for (TableDescription tableDescription : it.next().getTables()) {
                        map.put(tableDescription.getTableName(), tableDescription.getColumnNames());
                    }
                }
                C16515pm c16515pm = c15788m6.f46492c;
                C16027W6 c16027w6 = c15788m6.f46490a;
                C15979U6 c15979u6 = c16027w6.f47008e;
                C16003V6 c16003v6 = c16027w6.f47009f;
                C16328ia c16328ia = new C16328ia(false);
                Iterator<ModuleServicesDatabase> it2 = C16278ga.f47728C.m54868m().mo54092a().iterator();
                while (it2.hasNext()) {
                    Iterator<TableDescription> it3 = it2.next().getTables().iterator();
                    while (it3.hasNext()) {
                        for (Map.Entry<Integer, DatabaseScript> entry : it3.next().getDatabaseProviderUpgradeScript().entrySet()) {
                            c16328ia.m54956a(entry.getKey(), entry.getValue());
                        }
                    }
                }
                C16565rm c16565rm = new C16565rm("service database", map);
                c16515pm.getClass();
                C16540qm c16540qm = new C16540qm(c15979u6, c16003v6, c16328ia, c16565rm);
                HashMap map2 = AbstractC15793Mb.f46502a;
                this.f47222f = new C16075Y6(context, strM54553a, c16540qm, C16408lf.f48101e);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f47222f;
    }

    /* renamed from: a */
    public final synchronized IBinaryDataHelper m54514a(C16173c5 c16173c5) {
        IBinaryDataHelper c16571s3;
        String str = new C16073Y4(c16173c5).f47125a;
        c16571s3 = (IBinaryDataHelper) this.f47219c.get(str);
        if (c16571s3 == null) {
            c16571s3 = new C16571s3(new C16763zk(m54519c(c16173c5)));
            this.f47219c.put(str, c16571s3);
        }
        return c16571s3;
    }

    /* renamed from: b */
    public final synchronized InterfaceC15495Aa m54516b() {
        return m54522f();
    }

    /* renamed from: a */
    public final synchronized InterfaceC15495Aa m54515a() {
        try {
            if (this.f47231o == null) {
                this.f47231o = new C16329ib(m54522f());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f47231o;
    }

    /* renamed from: c */
    public final synchronized InterfaceC15495Aa m54518c() {
        try {
            if (this.f47229m == null) {
                if (this.f47228l == null) {
                    this.f47228l = new C16304hb(new C16763zk(m54524h()));
                }
                this.f47229m = new C16329ib(this.f47228l);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f47229m;
    }
}
