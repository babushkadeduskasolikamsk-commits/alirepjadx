package hk;

import android.content.Context;
import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;

/* renamed from: hk.h */
/* loaded from: classes4.dex */
public final class C15158h implements InterfaceC13997c {

    /* renamed from: a */
    public final C15154d f44847a;

    public C15158h(C15154d c15154d) {
        this.f44847a = c15154d;
    }

    /* renamed from: a */
    public static C15158h m52951a(C15154d c15154d) {
        return new C15158h(c15154d);
    }

    /* renamed from: c */
    public static Context m52952c(C15154d c15154d) {
        return (Context) AbstractC13999e.m49569e(c15154d.m52937d());
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return m52952c(this.f44847a);
    }
}
