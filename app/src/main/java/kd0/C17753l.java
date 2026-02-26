package kd0;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.app.BaseApplication;
import id0.InterfaceC15377c;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mobile.performance.InterfaceC21017v;

/* renamed from: kd0.l */
/* loaded from: classes3.dex */
public final class C17753l extends FragmentManager.AbstractC2028l {

    /* renamed from: a */
    public static final C17753l f52637a = new C17753l();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
    /* renamed from: m */
    public void mo9840m(FragmentManager fm2, Fragment f11, View v11, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f11, "f");
        Intrinsics.checkNotNullParameter(v11, "v");
        boolean z11 = f11 instanceof InterfaceC17752k;
        if (z11) {
            C17749h c17749hMo20556c = ((InterfaceC17752k) f11).mo20666A1().mo20556c();
            if (z11) {
                InterfaceC21017v interfaceC21017vM57774d = c17749hMo20556c.m57774d();
                Window window = f11.m9613p4().getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                interfaceC21017vM57774d.mo67234f(v11, window);
                c17749hMo20556c.m57776f().add(AbstractC17745d.m57761h(f11));
                Context contextM30717b = AbstractC8160a.m30717b();
                Intrinsics.checkNotNull(contextM30717b, "null cannot be cast to non-null type com.aliexpress.service.app.BaseApplication");
                ((BaseApplication) contextM30717b).m30712z(c17749hMo20556c.m57777g());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentManager.AbstractC2028l
    /* renamed from: n */
    public void mo9841n(FragmentManager fm2, Fragment f11) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f11, "f");
        if (f11 instanceof InterfaceC17752k) {
            C17749h c17749hMo20556c = ((InterfaceC17752k) f11).mo20666A1().mo20556c();
            Iterator it = c17749hMo20556c.m57776f().iterator();
            while (it.hasNext()) {
                ((InterfaceC15377c) it.next()).mo53417a();
            }
            c17749hMo20556c.m57776f().clear();
            Context contextM30717b = AbstractC8160a.m30717b();
            Intrinsics.checkNotNull(contextM30717b, "null cannot be cast to non-null type com.aliexpress.service.app.BaseApplication");
            ((BaseApplication) contextM30717b).m30691B(c17749hMo20556c.m57777g());
        }
    }
}
