package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.InterfaceC1757f;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import ia0.InterfaceC15348a;
import k50.AbstractC17681d;
import k50.InterfaceC17679b;

/* renamed from: com.google.firebase.sessions.m */
/* loaded from: classes5.dex */
public final class C12312m implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37041a;

    public C12312m(InterfaceC15348a interfaceC15348a) {
        this.f37041a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C12312m m44477a(InterfaceC15348a interfaceC15348a) {
        return new C12312m(interfaceC15348a);
    }

    /* renamed from: c */
    public static InterfaceC1757f m44478c(Context context) {
        return (InterfaceC1757f) AbstractC17681d.m57606d(FirebaseSessionsComponent.MainModule.f36881a.m44340c(context));
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1757f get() {
        return m44478c((Context) this.f37041a.get());
    }
}
