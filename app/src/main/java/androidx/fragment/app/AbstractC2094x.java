package androidx.fragment.app;

import android.os.Bundle;
import kotlin.jvm.functions.Function2;

/* renamed from: androidx.fragment.app.x */
/* loaded from: classes3.dex */
public abstract class AbstractC2094x {
    /* renamed from: b */
    public static final void m10117b(Fragment fragment, String str, Bundle bundle) {
        fragment.m9502A2().m9712H1(str, bundle);
    }

    /* renamed from: c */
    public static final void m10118c(Fragment fragment, String str, final Function2 function2) {
        fragment.m9502A2().m9715I1(str, fragment, new InterfaceC2069l0() { // from class: androidx.fragment.app.w
            @Override // androidx.fragment.app.InterfaceC2069l0
            /* renamed from: a */
            public final void mo9842a(String str2, Bundle bundle) {
                AbstractC2094x.m10119d(function2, str2, bundle);
            }
        });
    }

    /* renamed from: d */
    public static final void m10119d(Function2 function2, String str, Bundle bundle) {
        function2.invoke(str, bundle);
    }
}
