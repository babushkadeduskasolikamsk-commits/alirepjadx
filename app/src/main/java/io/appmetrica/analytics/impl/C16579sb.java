package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.sb */
/* loaded from: classes6.dex */
public final class C16579sb implements InterfaceC16545r2 {

    /* renamed from: a */
    public final C15564D4 f48555a;

    public C16579sb(@NonNull C15564D4 c15564d4) {
        this.f48555a = c15564d4;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16545r2
    @Nullable
    /* renamed from: a */
    public final C16241en mo53868a(@NonNull C16191cn c16191cn, @NonNull C16241en c16241en) {
        int i11 = c16191cn.f47496b;
        int i12 = this.f48555a.f45985a;
        if (i11 == i12) {
            if (((C16241en) ((HashMap) c16191cn.f47495a.get(c16241en.f47626b)).get(new String(c16241en.f47625a))) != null) {
                ((HashMap) c16191cn.f47495a.get(c16241en.f47626b)).put(new String(c16241en.f47625a), c16241en);
                return c16241en;
            }
        } else if (i11 < i12) {
            ((HashMap) c16191cn.f47495a.get(c16241en.f47626b)).put(new String(c16241en.f47625a), c16241en);
            c16191cn.f47496b++;
        }
        return c16241en;
    }
}
