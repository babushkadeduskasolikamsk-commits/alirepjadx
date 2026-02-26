package com.aliexpress.aer.core.navigation.presenter.impl;

import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.util.List;
import java.util.ListIterator;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.k */
/* loaded from: classes4.dex */
public final class C5166k {

    /* renamed from: c */
    public static final a f17979c = new a(null);

    /* renamed from: a */
    public final FragmentActivity f17980a;

    /* renamed from: b */
    public final int f17981b;

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.k$b */
    public static final class b {

        /* renamed from: a */
        public final int f17982a;

        /* renamed from: b */
        public final String f17983b;

        public b(int i11, String str) {
            this.f17982a = i11;
            this.f17983b = str;
        }

        /* renamed from: a */
        public final int m21100a() {
            return this.f17982a;
        }

        /* renamed from: b */
        public final String m21101b() {
            return this.f17983b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f17982a == bVar.f17982a && Intrinsics.areEqual(this.f17983b, bVar.f17983b);
        }

        public int hashCode() {
            int i11 = this.f17982a * 31;
            String str = this.f17983b;
            return i11 + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "FullscreenInfo(backstackEntryIndex=" + this.f17982a + ", tag=" + this.f17983b + ")";
        }
    }

    public C5166k(FragmentActivity activity, int i11) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f17980a = activity;
        this.f17981b = i11;
    }

    /* renamed from: a */
    public final boolean m21094a() {
        b bVarM21096c = m21096c();
        if (bVarM21096c == null) {
            return false;
        }
        if (bVarM21096c.m21100a() == 0) {
            this.f17980a.finish();
        } else {
            this.f17980a.m9661l1().m9785n1(bVarM21096c.m21101b(), 1);
        }
        return true;
    }

    /* renamed from: b */
    public final String m21095b(String str) {
        String strM21097d;
        String strM21099f = (str == null || (strM21097d = m21097d(str, "core.navigation.fullscreen_", null)) == null) ? null : m21099f(strM21097d, '_', null);
        if (strM21099f == null) {
            return str;
        }
        if (Intrinsics.areEqual(strM21099f, "|||")) {
            return null;
        }
        return strM21099f;
    }

    /* renamed from: c */
    public final b m21096c() {
        for (int iM9817z0 = this.f17980a.m9661l1().m9817z0() - 1; iM9817z0 >= 0; iM9817z0--) {
            FragmentManager.InterfaceC2026j interfaceC2026jM9814y0 = this.f17980a.m9661l1().m9814y0(iM9817z0);
            Intrinsics.checkNotNullExpressionValue(interfaceC2026jM9814y0, "getBackStackEntryAt(...)");
            String name = interfaceC2026jM9814y0.getName();
            if (name != null && StringsKt.startsWith$default(name, "core.navigation.fullscreen_", false, 2, (Object) null)) {
                return new b(iM9817z0, interfaceC2026jM9814y0.getName());
            }
        }
        return null;
    }

    /* renamed from: d */
    public final String m21097d(String str, CharSequence charSequence, String str2) {
        if (!StringsKt.startsWith$default((CharSequence) str, charSequence, false, 2, (Object) null)) {
            return str2;
        }
        String strSubstring = str.substring(charSequence.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Intrinsics.checkNotNull(strSubstring, "null cannot be cast to non-null type T of com.aliexpress.aer.core.navigation.presenter.impl.FullscreenManager.removePrefix");
        return strSubstring;
    }

    /* renamed from: e */
    public final void m21098e(Fragment screen, String str) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(screen, "screen");
        String str2 = str == null ? "|||" : str;
        String str3 = "core.navigation.fullscreen_" + str2 + "_" + UUID.randomUUID();
        List listM9705F0 = this.f17980a.m9661l1().m9705F0();
        Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
        ListIterator listIterator = listM9705F0.listIterator(listM9705F0.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            } else {
                objPrevious = listIterator.previous();
                if (!(((Fragment) objPrevious) instanceof DialogInterfaceOnCancelListenerC2066k)) {
                    break;
                }
            }
        }
        Fragment fragment = (Fragment) objPrevious;
        int iM9623t2 = fragment != null ? fragment.m9623t2() : this.f17981b;
        FragmentManager fragmentManagerM9661l1 = this.f17980a.m9661l1();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9661l1.m9794r();
        abstractC2075o0M9794r.m10025q(iM9623t2, screen, str);
        abstractC2075o0M9794r.m10028u(true);
        abstractC2075o0M9794r.m10022g(str3);
        abstractC2075o0M9794r.mo9919h();
    }

    /* renamed from: f */
    public final String m21099f(String str, char c11, String str2) {
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, c11, 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Intrinsics.checkNotNull(strSubstring, "null cannot be cast to non-null type T of com.aliexpress.aer.core.navigation.presenter.impl.FullscreenManager.substringBeforeLast");
        return strSubstring;
    }
}
