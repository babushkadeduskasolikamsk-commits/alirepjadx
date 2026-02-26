package io;

import androidx.fragment.app.Fragment;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import p194eo.InterfaceC14277b;
import p350k0.C17624g;

/* renamed from: io.d */
/* loaded from: classes4.dex */
public final class C16828d {

    /* renamed from: a */
    public Continuation f49185a;

    /* renamed from: b */
    public final AbstractC0467d f49186b;

    public C16828d(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        AbstractC0467d abstractC0467dMo1131M0 = fragment.mo1131M0(new C17624g(), new InterfaceC0464a() { // from class: io.c
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                C16828d.m55699b(this.f49184a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.f49186b = abstractC0467dMo1131M0;
    }

    /* renamed from: b */
    public static final void m55699b(C16828d c16828d, Boolean bool) {
        if (bool.booleanValue()) {
            Continuation continuation = c16828d.f49185a;
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m74317constructorimpl(InterfaceC14277b.c.f42185a));
            }
        } else {
            Continuation continuation2 = c16828d.f49185a;
            if (continuation2 != null) {
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m74317constructorimpl(InterfaceC14277b.a.f42183a));
            }
        }
        c16828d.f49185a = null;
    }

    /* renamed from: c */
    public final void m55700c(Continuation continuation) {
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        if (this.f49185a == null) {
            this.f49185a = continuation;
            try {
                this.f49186b.m1256a("android.permission.READ_CONTACTS");
            } catch (Exception unused) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m74317constructorimpl(InterfaceC14277b.b.f42184a));
            }
        }
    }
}
