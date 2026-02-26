package androidx.room.driver;

import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3284c;
import p050c4.InterfaceC3595e;

/* renamed from: androidx.room.driver.c */
/* loaded from: classes3.dex */
public final class C2669c implements InterfaceC3284c {

    /* renamed from: a */
    public final InterfaceC3595e f9779a;

    public C2669c(InterfaceC3595e openHelper) {
        Intrinsics.checkNotNullParameter(openHelper, "openHelper");
        this.f9779a = openHelper;
    }

    /* renamed from: b */
    public final InterfaceC3595e m12840b() {
        return this.f9779a;
    }

    @Override // p032b4.InterfaceC3284c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C2667a mo12753a(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new C2667a(this.f9779a.mo12932o1());
    }
}
