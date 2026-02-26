package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.ql */
/* loaded from: classes6.dex */
public final class C16539ql {

    /* renamed from: A */
    public final C15827Nl f48413A;

    /* renamed from: B */
    public final Map f48414B;

    /* renamed from: C */
    public final C16727y9 f48415C;

    /* renamed from: a */
    public final String f48416a;

    /* renamed from: b */
    public final String f48417b;

    /* renamed from: c */
    public final C16639ul f48418c;

    /* renamed from: d */
    public final String f48419d;

    /* renamed from: e */
    public final List f48420e;

    /* renamed from: f */
    public final List f48421f;

    /* renamed from: g */
    public final List f48422g;

    /* renamed from: h */
    public final Map f48423h;

    /* renamed from: i */
    public final String f48424i;

    /* renamed from: j */
    public final String f48425j;

    /* renamed from: k */
    public final String f48426k;

    /* renamed from: l */
    public final String f48427l;

    /* renamed from: m */
    public final String f48428m;

    /* renamed from: n */
    public final C15539C4 f48429n;

    /* renamed from: o */
    public final long f48430o;

    /* renamed from: p */
    public final boolean f48431p;

    /* renamed from: q */
    public final boolean f48432q;

    /* renamed from: r */
    public final String f48433r;

    /* renamed from: s */
    public final C15938Sd f48434s;

    /* renamed from: t */
    public final RetryPolicyConfig f48435t;

    /* renamed from: u */
    public final long f48436u;

    /* renamed from: v */
    public final long f48437v;

    /* renamed from: w */
    public final boolean f48438w;

    /* renamed from: x */
    public final BillingConfig f48439x;

    /* renamed from: y */
    public final C15563D3 f48440y;

    /* renamed from: z */
    public final C16595t2 f48441z;

    public C16539ql(String str, String str2, C16639ul c16639ul) {
        this.f48416a = str;
        this.f48417b = str2;
        this.f48418c = c16639ul;
        this.f48419d = c16639ul.f48715a;
        this.f48420e = c16639ul.f48716b;
        this.f48421f = c16639ul.f48720f;
        this.f48422g = c16639ul.f48721g;
        this.f48423h = c16639ul.f48723i;
        this.f48424i = c16639ul.f48717c;
        this.f48425j = c16639ul.f48718d;
        this.f48426k = c16639ul.f48724j;
        this.f48427l = c16639ul.f48725k;
        this.f48428m = c16639ul.f48726l;
        this.f48429n = c16639ul.f48727m;
        this.f48430o = c16639ul.f48728n;
        this.f48431p = c16639ul.f48729o;
        this.f48432q = c16639ul.f48730p;
        this.f48433r = c16639ul.f48731q;
        this.f48434s = c16639ul.f48733s;
        this.f48435t = c16639ul.f48734t;
        this.f48436u = c16639ul.f48735u;
        this.f48437v = c16639ul.f48736v;
        this.f48438w = c16639ul.f48737w;
        this.f48439x = c16639ul.f48738x;
        this.f48440y = c16639ul.f48739y;
        this.f48441z = c16639ul.f48740z;
        this.f48413A = c16639ul.f48712A;
        this.f48414B = c16639ul.f48713B;
        this.f48415C = c16639ul.f48714C;
    }

    /* renamed from: a */
    public final C16489ol m55269a() {
        C16639ul c16639ul = this.f48418c;
        C16614tl c16614tl = new C16614tl(c16639ul.f48727m);
        c16614tl.f48627a = c16639ul.f48715a;
        c16614tl.f48632f = c16639ul.f48720f;
        c16614tl.f48633g = c16639ul.f48721g;
        c16614tl.f48636j = c16639ul.f48724j;
        c16614tl.f48628b = c16639ul.f48716b;
        c16614tl.f48629c = c16639ul.f48717c;
        c16614tl.f48630d = c16639ul.f48718d;
        c16614tl.f48631e = c16639ul.f48719e;
        c16614tl.f48634h = c16639ul.f48722h;
        c16614tl.f48635i = c16639ul.f48723i;
        c16614tl.f48637k = c16639ul.f48725k;
        c16614tl.f48638l = c16639ul.f48726l;
        c16614tl.f48643q = c16639ul.f48730p;
        c16614tl.f48641o = c16639ul.f48728n;
        c16614tl.f48642p = c16639ul.f48729o;
        c16614tl.f48644r = c16639ul.f48731q;
        c16614tl.f48640n = c16639ul.f48733s;
        c16614tl.f48646t = c16639ul.f48735u;
        c16614tl.f48647u = c16639ul.f48736v;
        c16614tl.f48645s = c16639ul.f48732r;
        c16614tl.f48648v = c16639ul.f48737w;
        c16614tl.f48649w = c16639ul.f48734t;
        c16614tl.f48651y = c16639ul.f48739y;
        c16614tl.f48650x = c16639ul.f48738x;
        c16614tl.f48652z = c16639ul.f48740z;
        c16614tl.f48624A = c16639ul.f48712A;
        c16614tl.f48625B = c16639ul.f48713B;
        c16614tl.f48626C = c16639ul.f48714C;
        C16489ol c16489ol = new C16489ol(c16614tl);
        c16489ol.f48306b = this.f48416a;
        c16489ol.f48307c = this.f48417b;
        return c16489ol;
    }

    /* renamed from: b */
    public final String m55270b() {
        return this.f48416a;
    }

    /* renamed from: c */
    public final String m55271c() {
        return this.f48417b;
    }

    /* renamed from: d */
    public final long m55272d() {
        return this.f48437v;
    }

    /* renamed from: e */
    public final long m55273e() {
        return this.f48436u;
    }

    /* renamed from: f */
    public final String m55274f() {
        return this.f48419d;
    }

    public final String toString() {
        return "StartupState(deviceId=" + this.f48416a + ", deviceIdHash=" + this.f48417b + ", startupStateModel=" + this.f48418c + ')';
    }
}
