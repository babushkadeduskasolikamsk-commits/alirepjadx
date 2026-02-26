package com.aliexpress.aer.core.mixer.experimental.view.functions;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import com.fusion.functions.InterfaceC8684c;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kw.C18797g;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.q */
/* loaded from: classes.dex */
public final class C5046q implements InterfaceC8684c {

    /* renamed from: a */
    public final WeakReference f17797a;

    /* renamed from: b */
    public final String f17798b;

    public C5046q(WeakReference fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f17797a = fragment;
        this.f17798b = "changeDisplayBrightness";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18797g c18797g = interfaceC18801kM32886e instanceof C18797g ? (C18797g) interfaceC18801kM32886e : null;
        if (c18797g != null) {
            long jM60486c = c18797g.m60486c();
            Fragment fragment = (Fragment) this.f17797a.get();
            if (fragment == null) {
                return null;
            }
            Lifecycle lifecycleMo1133U1 = fragment.mo1133U1();
            long jCoerceIn = RangesKt.coerceIn(jM60486c, 0L, 100L);
            FragmentActivity fragmentActivityM9613p4 = fragment.m9613p4();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
            lifecycleMo1133U1.mo10257a(new DisplayBrightnessChanger(jCoerceIn, fragmentActivityM9613p4));
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17798b;
    }
}
