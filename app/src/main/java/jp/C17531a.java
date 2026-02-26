package jp;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mobile.performance.AbstractC20985b0;
import ru.aliexpress.mobile.performance.InterfaceC20983a0;
import s30.C21415i;

/* renamed from: jp.a */
/* loaded from: classes.dex */
public final class C17531a {

    /* renamed from: a */
    public static final C17531a f50659a = new C17531a();

    /* renamed from: jp.a$a */
    public static final class a implements InterfaceC20983a0 {
        @Override // ru.aliexpress.mobile.performance.InterfaceC20983a0
        /* renamed from: a */
        public void mo57274a(String name, double d11, List label, Throwable throwable) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            C21415i c21415iM68740b = C21415i.m68740b();
            c21415iM68740b.m68742d("Performance event:\nname: " + name + "\nvalue: " + d11 + "\nlabels: " + CollectionsKt.joinToString$default(label, null, null, null, 0, null, null, 63, null));
            c21415iM68740b.m68743e(throwable);
        }
    }

    /* renamed from: a */
    public static final void m57273a() {
        AbstractC20985b0.m67291b(new a());
    }
}
