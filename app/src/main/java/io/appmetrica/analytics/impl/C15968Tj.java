package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Tj */
/* loaded from: classes6.dex */
public final class C15968Tj {

    /* renamed from: a */
    public final String f46896a;

    /* renamed from: b */
    public final C15849Oj f46897b;

    /* renamed from: c */
    public final C15944Sj f46898c;

    /* renamed from: d */
    public final IBinaryDataHelper f46899d;

    public C15968Tj(Context context, C16173c5 c16173c5) {
        c16173c5.m54652a();
        this.f46896a = "session_extras";
        this.f46897b = new C15849Oj();
        this.f46898c = new C15944Sj();
        this.f46899d = C16099Z6.m54513a(context).m54514a(c16173c5);
    }

    /* renamed from: a */
    public final Map m54298a() {
        try {
            byte[] bArr = this.f46899d.get(this.f46896a);
            if (bArr != null) {
                if (!(bArr.length == 0)) {
                    return this.f46897b.toModel(this.f46898c.toState(bArr));
                }
            }
        } catch (Throwable unused) {
        }
        C15849Oj c15849Oj = this.f46897b;
        this.f46898c.getClass();
        return c15849Oj.toModel(new C15897Qj());
    }
}
