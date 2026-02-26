package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.S8 */
/* loaded from: classes6.dex */
public final class C15933S8 {

    /* renamed from: h */
    public static final Map f46798h;

    /* renamed from: i */
    public static final C15933S8 f46799i;

    /* renamed from: a */
    public final InterfaceC16130ad f46800a;

    /* renamed from: b */
    public final InterfaceC16591sn f46801b;

    /* renamed from: c */
    public final InterfaceC16651v8 f46802c;

    /* renamed from: d */
    public final InterfaceC16502p9 f46803d;

    /* renamed from: e */
    public final InterfaceC15671Hb f46804e;

    /* renamed from: f */
    public final InterfaceC16556rd f46805f;

    /* renamed from: g */
    public final InterfaceC15669H9 f46806g;

    static {
        HashMap map = new HashMap();
        map.put(EnumC16030W9.FIRST_OCCURRENCE, 1);
        map.put(EnumC16030W9.NON_FIRST_OCCURENCE, 0);
        map.put(EnumC16030W9.UNKNOWN, -1);
        f46798h = Collections.unmodifiableMap(map);
        f46799i = new C15933S8(new C16486oi(), new C16340im(), new C16756zd(), new C16461ni(), new C16178ca(), new C16203da(), new C16153ba());
    }

    public C15933S8(C15909R8 c15909r8) {
        this(c15909r8.f46772a, c15909r8.f46773b, c15909r8.f46774c, c15909r8.f46775d, c15909r8.f46776e, c15909r8.f46777f, c15909r8.f46778g);
    }

    /* renamed from: a */
    public final C16177c9 m54222a(C15718J8 c15718j8, C15798Mg c15798Mg) {
        C16177c9 c16177c9 = new C16177c9();
        C16152b9 c16152b9Mo54344a = this.f46805f.mo54344a(c15718j8.f46329l, c15718j8.f46330m);
        C16053X8 c16053x8Mo53851a = this.f46804e.mo53851a(c15718j8.f46324g);
        if (c16152b9Mo54344a != null) {
            c16177c9.f47458g = c16152b9Mo54344a;
        }
        if (c16053x8Mo53851a != null) {
            c16177c9.f47457f = c16053x8Mo53851a;
        }
        String strMo54578a = this.f46800a.mo54578a(c15718j8.f46318a);
        if (strMo54578a != null) {
            c16177c9.f47455d = strMo54578a;
        }
        c16177c9.f47456e = this.f46801b.mo53700a(c15718j8, c15798Mg);
        String str = c15718j8.f46327j;
        if (str != null) {
            c16177c9.f47459h = str;
        }
        Integer numMo55021a = this.f46803d.mo55021a(c15718j8);
        if (numMo55021a != null) {
            c16177c9.f47454c = numMo55021a.intValue();
        }
        Long l11 = c15718j8.f46320c;
        if (l11 != null) {
            c16177c9.f47452a = l11.longValue();
        }
        Long l12 = c15718j8.f46321d;
        if (l12 != null) {
            c16177c9.f47465n = l12.longValue();
        }
        Long l13 = c15718j8.f46322e;
        if (l13 != null) {
            c16177c9.f47466o = l13.longValue();
        }
        Long l14 = c15718j8.f46323f;
        if (l14 != null) {
            c16177c9.f47453b = l14.longValue();
        }
        Integer num = c15718j8.f46328k;
        if (num != null) {
            c16177c9.f47460i = num.intValue();
        }
        c16177c9.f47461j = this.f46802c.mo54884a(c15718j8.f46332o);
        C16350j7 c16350j7 = c15718j8.f46324g;
        c16177c9.f47462k = c16350j7 != null ? new C16374k6().m53924a(c16350j7.f47975a) : -1;
        String str2 = c15718j8.f46331n;
        if (str2 != null) {
            c16177c9.f47463l = str2.getBytes();
        }
        EnumC16030W9 enumC16030W9 = c15718j8.f46333p;
        Integer num2 = enumC16030W9 != null ? (Integer) f46798h.get(enumC16030W9) : null;
        if (num2 != null) {
            c16177c9.f47464m = num2.intValue();
        }
        EnumC16377k9 enumC16377k9 = c15718j8.f46334q;
        if (enumC16377k9 != null) {
            c16177c9.f47467p = enumC16377k9.f48045a;
        }
        Boolean bool = c15718j8.f46335r;
        if (bool != null) {
            c16177c9.f47468q = bool.booleanValue();
        }
        if (c15718j8.f46336s != null) {
            c16177c9.f47469r = r6.intValue();
        }
        c16177c9.f47470s = ((C16153ba) this.f46806g).m54625a(c15718j8.f46337t);
        return c16177c9;
    }

    public C15933S8(InterfaceC16130ad interfaceC16130ad, InterfaceC16591sn interfaceC16591sn, InterfaceC16651v8 interfaceC16651v8, InterfaceC16502p9 interfaceC16502p9, InterfaceC15671Hb interfaceC15671Hb, InterfaceC16556rd interfaceC16556rd, InterfaceC15669H9 interfaceC15669H9) {
        this.f46800a = interfaceC16130ad;
        this.f46801b = interfaceC16591sn;
        this.f46802c = interfaceC16651v8;
        this.f46803d = interfaceC16502p9;
        this.f46804e = interfaceC15671Hb;
        this.f46805f = interfaceC16556rd;
        this.f46806g = interfaceC15669H9;
    }

    /* renamed from: a */
    public static C15909R8 m54214a() {
        return new C15909R8(f46799i);
    }
}
