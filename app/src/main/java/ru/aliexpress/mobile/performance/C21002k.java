package ru.aliexpress.mobile.performance;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;

/* renamed from: ru.aliexpress.mobile.performance.k */
/* loaded from: classes3.dex */
public final class C21002k implements InterfaceC19694f {
    @Override // okhttp3.InterfaceC19694f
    /* renamed from: a */
    public void mo15947a(InterfaceC19693e call, IOException e11) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(e11, "e");
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: b */
    public void mo15948b(InterfaceC19693e call, C19687a0 response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
    }
}
