package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Pm */
/* loaded from: classes6.dex */
public final class C15876Pm {

    /* renamed from: a */
    public final C15632Fm f46693a;

    /* renamed from: b */
    public final C16020W f46694b;

    /* renamed from: c */
    public final List f46695c;

    /* renamed from: d */
    public final String f46696d;

    /* renamed from: e */
    public final String f46697e;

    /* renamed from: f */
    public final Map f46698f;

    /* renamed from: g */
    public final String f46699g;

    /* renamed from: h */
    public final Boolean f46700h;

    public C15876Pm(C15632Fm c15632Fm, C16020W c16020w, ArrayList arrayList, String str, String str2, Map map, String str3, Boolean bool) {
        this.f46693a = c15632Fm;
        this.f46694b = c16020w;
        this.f46695c = arrayList;
        this.f46696d = str;
        this.f46697e = str2;
        this.f46698f = map;
        this.f46699g = str3;
        this.f46700h = bool;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        C15632Fm c15632Fm = this.f46693a;
        if (c15632Fm != null) {
            for (C15802Mk c15802Mk : c15632Fm.f46123c) {
                sb2.append("at " + c15802Mk.f46552a + "." + c15802Mk.f46556e + "(" + c15802Mk.f46553b + StringUtils.PROCESS_POSTFIX_DELIMITER + c15802Mk.f46554c + StringUtils.PROCESS_POSTFIX_DELIMITER + c15802Mk.f46555d + ")\n");
            }
        }
        return "UnhandledException{exception=" + this.f46693a + "\n" + sb2.toString() + '}';
    }
}
