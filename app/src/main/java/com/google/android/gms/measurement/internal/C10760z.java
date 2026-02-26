package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import d00.AbstractC13910m;
import java.util.Iterator;

/* renamed from: com.google.android.gms.measurement.internal.z */
/* loaded from: classes.dex */
public final class C10760z {

    /* renamed from: a */
    public final String f32505a;

    /* renamed from: b */
    public final String f32506b;

    /* renamed from: c */
    public final String f32507c;

    /* renamed from: d */
    public final long f32508d;

    /* renamed from: e */
    public final long f32509e;

    /* renamed from: f */
    public final zzbe f32510f;

    public C10760z(C10433e7 c10433e7, String str, String str2, String str3, long j11, long j12, Bundle bundle) {
        zzbe zzbeVar;
        AbstractC13910m.m49329f(str2);
        AbstractC13910m.m49329f(str3);
        this.f32505a = str2;
        this.f32506b = str3;
        this.f32507c = true == TextUtils.isEmpty(str) ? null : str;
        this.f32508d = j11;
        this.f32509e = j12;
        if (j12 != 0 && j12 > j11) {
            c10433e7.mo36887a().m37583r().m37557b("Event created with reverse previous/current timestamps. appId", C10687u5.m37575x(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbeVar = new zzbe(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    c10433e7.mo36887a().m37580o().m37556a("Param name can't be null");
                    it.remove();
                } else {
                    Object objM37444s = c10433e7.m36874C().m37444s(next, bundle2.get(next));
                    if (objM37444s == null) {
                        c10433e7.mo36887a().m37583r().m37557b("Param value can't be null", c10433e7.m36875D().m37262b(next));
                        it.remove();
                    } else {
                        c10433e7.m36874C().m37404A(bundle2, next, objM37444s);
                    }
                }
            }
            zzbeVar = new zzbe(bundle2);
        }
        this.f32510f = zzbeVar;
    }

    /* renamed from: a */
    public final C10760z m37697a(C10433e7 c10433e7, long j11) {
        return new C10760z(c10433e7, this.f32507c, this.f32505a, this.f32506b, this.f32508d, j11, this.f32510f);
    }

    public final String toString() {
        String string = this.f32510f.toString();
        String str = this.f32505a;
        int length = String.valueOf(str).length();
        String str2 = this.f32506b;
        StringBuilder sb2 = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        sb2.append("Event{appId='");
        sb2.append(str);
        sb2.append("', name='");
        sb2.append(str2);
        sb2.append("', params=");
        sb2.append(string);
        sb2.append("}");
        return sb2.toString();
    }

    public C10760z(C10433e7 c10433e7, String str, String str2, String str3, long j11, long j12, zzbe zzbeVar) {
        AbstractC13910m.m49329f(str2);
        AbstractC13910m.m49329f(str3);
        AbstractC13910m.m49335l(zzbeVar);
        this.f32505a = str2;
        this.f32506b = str3;
        this.f32507c = true == TextUtils.isEmpty(str) ? null : str;
        this.f32508d = j11;
        this.f32509e = j12;
        if (j12 != 0 && j12 > j11) {
            c10433e7.mo36887a().m37583r().m37558c("Event created with reverse previous/current timestamps. appId, name", C10687u5.m37575x(str2), C10687u5.m37575x(str3));
        }
        this.f32510f = zzbeVar;
    }
}
