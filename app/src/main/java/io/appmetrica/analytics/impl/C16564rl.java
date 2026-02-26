package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.rl */
/* loaded from: classes6.dex */
public final class C16564rl implements ProtobufConverter {

    /* renamed from: a */
    public final C15962Td f48507a = new C15962Td();

    /* renamed from: b */
    public final C16078Y9 f48508b = new C16078Y9();

    /* renamed from: c */
    public final C15946Sl f48509c = new C15946Sl();

    /* renamed from: d */
    public final C16670w2 f48510d = new C16670w2();

    /* renamed from: e */
    public final C15613F3 f48511e = new C15613F3();

    /* renamed from: f */
    public final C16620u2 f48512f = new C16620u2();

    /* renamed from: g */
    public final C16699x6 f48513g = new C16699x6();

    /* renamed from: h */
    public final C15851Ol f48514h = new C15851Ol();

    /* renamed from: i */
    public final C15961Tc f48515i = new C15961Tc();

    /* renamed from: j */
    public final C16752z9 f48516j = new C16752z9();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15706Il fromModel(@NonNull C16639ul c16639ul) {
        C15706Il c15706Il = new C15706Il();
        c15706Il.f46290s = c16639ul.f48735u;
        c15706Il.f46291t = c16639ul.f48736v;
        String str = c16639ul.f48715a;
        if (str != null) {
            c15706Il.f46272a = str;
        }
        List list = c16639ul.f48720f;
        if (list != null) {
            c15706Il.f46277f = (String[]) list.toArray(new String[list.size()]);
        }
        List list2 = c16639ul.f48721g;
        if (list2 != null) {
            c15706Il.f46278g = (String[]) list2.toArray(new String[list2.size()]);
        }
        List list3 = c16639ul.f48716b;
        if (list3 != null) {
            c15706Il.f46274c = (String[]) list3.toArray(new String[list3.size()]);
        }
        List list4 = c16639ul.f48722h;
        if (list4 != null) {
            c15706Il.f46286o = (String[]) list4.toArray(new String[list4.size()]);
        }
        Map<String, ? extends List<String>> map = c16639ul.f48723i;
        if (map != null) {
            c15706Il.f46279h = this.f48513g.fromModel(map);
        }
        C15938Sd c15938Sd = c16639ul.f48733s;
        if (c15938Sd != null) {
            c15706Il.f46293v = this.f48507a.fromModel(c15938Sd);
        }
        String str2 = c16639ul.f48724j;
        if (str2 != null) {
            c15706Il.f46281j = str2;
        }
        String str3 = c16639ul.f48717c;
        if (str3 != null) {
            c15706Il.f46275d = str3;
        }
        String str4 = c16639ul.f48718d;
        if (str4 != null) {
            c15706Il.f46276e = str4;
        }
        String str5 = c16639ul.f48719e;
        if (str5 != null) {
            c15706Il.f46289r = str5;
        }
        c15706Il.f46280i = this.f48508b.fromModel(c16639ul.f48727m);
        String str6 = c16639ul.f48725k;
        if (str6 != null) {
            c15706Il.f46282k = str6;
        }
        String str7 = c16639ul.f48726l;
        if (str7 != null) {
            c15706Il.f46283l = str7;
        }
        c15706Il.f46284m = c16639ul.f48730p;
        c15706Il.f46273b = c16639ul.f48728n;
        c15706Il.f46288q = c16639ul.f48729o;
        RetryPolicyConfig retryPolicyConfig = c16639ul.f48734t;
        c15706Il.f46294w = retryPolicyConfig.maxIntervalSeconds;
        c15706Il.f46295x = retryPolicyConfig.exponentialMultiplier;
        String str8 = c16639ul.f48731q;
        if (str8 != null) {
            c15706Il.f46285n = str8;
        }
        C15922Rl c15922Rl = c16639ul.f48732r;
        if (c15922Rl != null) {
            this.f48509c.getClass();
            C15681Hl c15681Hl = new C15681Hl();
            c15681Hl.f46223a = c15922Rl.f46788a;
            c15706Il.f46287p = c15681Hl;
        }
        c15706Il.f46292u = c16639ul.f48737w;
        BillingConfig billingConfig = c16639ul.f48738x;
        if (billingConfig != null) {
            c15706Il.f46297z = this.f48510d.fromModel(billingConfig);
        }
        C15563D3 c15563d3 = c16639ul.f48739y;
        if (c15563d3 != null) {
            this.f48511e.getClass();
            C15506Al c15506Al = new C15506Al();
            c15506Al.f45896a = c15563d3.f45984a;
            c15706Il.f46296y = c15506Al;
        }
        C16595t2 c16595t2 = c16639ul.f48740z;
        if (c16595t2 != null) {
            c15706Il.f46268A = this.f48512f.fromModel(c16595t2);
        }
        c15706Il.f46269B = this.f48514h.fromModel(c16639ul.f48712A);
        c15706Il.f46270C = this.f48515i.fromModel(c16639ul.f48713B);
        c15706Il.f46271D = this.f48516j.fromModel(c16639ul.f48714C);
        return c15706Il;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16639ul toModel(@NonNull C15706Il c15706Il) {
        C16614tl c16614tl = new C16614tl(this.f48508b.toModel(c15706Il.f46280i));
        c16614tl.f48627a = c15706Il.f46272a;
        c16614tl.f48636j = c15706Il.f46281j;
        c16614tl.f48629c = c15706Il.f46275d;
        c16614tl.f48628b = Arrays.asList(c15706Il.f46274c);
        c16614tl.f48633g = Arrays.asList(c15706Il.f46278g);
        c16614tl.f48632f = Arrays.asList(c15706Il.f46277f);
        c16614tl.f48630d = c15706Il.f46276e;
        c16614tl.f48631e = c15706Il.f46289r;
        c16614tl.f48634h = Arrays.asList(c15706Il.f46286o);
        c16614tl.f48637k = c15706Il.f46282k;
        c16614tl.f48638l = c15706Il.f46283l;
        c16614tl.f48643q = c15706Il.f46284m;
        c16614tl.f48641o = c15706Il.f46273b;
        c16614tl.f48642p = c15706Il.f46288q;
        c16614tl.f48646t = c15706Il.f46290s;
        c16614tl.f48647u = c15706Il.f46291t;
        c16614tl.f48644r = c15706Il.f46285n;
        c16614tl.f48648v = c15706Il.f46292u;
        c16614tl.f48649w = new RetryPolicyConfig(c15706Il.f46294w, c15706Il.f46295x);
        c16614tl.f48635i = this.f48513g.toModel(c15706Il.f46279h);
        C15631Fl c15631Fl = c15706Il.f46293v;
        if (c15631Fl != null) {
            this.f48507a.getClass();
            c16614tl.f48640n = new C15938Sd(c15631Fl.f46119a, c15631Fl.f46120b);
        }
        C15681Hl c15681Hl = c15706Il.f46287p;
        if (c15681Hl != null) {
            this.f48509c.getClass();
            c16614tl.f48645s = new C15922Rl(c15681Hl.f46223a);
        }
        C16764zl c16764zl = c15706Il.f46297z;
        if (c16764zl != null) {
            this.f48510d.getClass();
            c16614tl.f48650x = new BillingConfig(c16764zl.f48937a, c16764zl.f48938b);
        }
        C15506Al c15506Al = c15706Il.f46296y;
        if (c15506Al != null) {
            this.f48511e.getClass();
            c16614tl.f48651y = new C15563D3(c15506Al.f45896a);
        }
        C16739yl c16739yl = c15706Il.f46268A;
        if (c16739yl != null) {
            c16614tl.f48652z = this.f48512f.toModel(c16739yl);
        }
        C15656Gl c15656Gl = c15706Il.f46269B;
        if (c15656Gl != null) {
            this.f48514h.getClass();
            c16614tl.f48624A = new C15827Nl(c15656Gl.f46161a);
        }
        c16614tl.f48625B = this.f48515i.toModel(c15706Il.f46270C);
        C15556Cl c15556Cl = c15706Il.f46271D;
        if (c15556Cl != null) {
            this.f48516j.getClass();
            c16614tl.f48626C = new C16727y9(c15556Cl.f45973a);
        }
        return new C16639ul(c16614tl);
    }
}
