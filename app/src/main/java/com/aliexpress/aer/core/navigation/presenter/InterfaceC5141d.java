package com.aliexpress.aer.core.navigation.presenter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.InterfaceC18308h1;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.d */
/* loaded from: classes.dex */
public interface InterfaceC5141d {

    /* renamed from: a */
    public static final a f17912a = a.f17913a;

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.d$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f17913a = new a();
    }

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.d$b */
    /* loaded from: classes4.dex */
    public static final class b {
        /* renamed from: a */
        public static C5139b m21007a(InterfaceC5141d interfaceC5141d) {
            return (C5139b) interfaceC5141d.mo20998g().getValue();
        }

        /* renamed from: b */
        public static /* synthetic */ void m21008b(InterfaceC5141d interfaceC5141d, Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle bundle, Function1 function1, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openBottomSheet");
            }
            if ((i11 & 4) != 0) {
                interfaceC5178m = null;
            }
            InterfaceC5178m interfaceC5178m2 = interfaceC5178m;
            if ((i11 & 8) != 0) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            if ((i11 & 16) != 0) {
                function1 = C5144g.f17914a.m21017e();
            }
            interfaceC5141d.mo20996e(fragment, str, interfaceC5178m2, bundle2, function1);
        }

        /* renamed from: c */
        public static /* synthetic */ void m21009c(InterfaceC5141d interfaceC5141d, Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle bundle, Function1 function1, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openDialog");
            }
            if ((i11 & 4) != 0) {
                interfaceC5178m = null;
            }
            InterfaceC5178m interfaceC5178m2 = interfaceC5178m;
            if ((i11 & 8) != 0) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            if ((i11 & 16) != 0) {
                function1 = C5144g.f17914a.m21018f();
            }
            interfaceC5141d.mo21000i(fragment, str, interfaceC5178m2, bundle2, function1);
        }

        /* renamed from: d */
        public static /* synthetic */ void m21010d(InterfaceC5141d interfaceC5141d, Fragment fragment, String str, InterfaceC5178m interfaceC5178m, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pushScreen");
            }
            if ((i11 & 2) != 0) {
                str = null;
            }
            if ((i11 & 4) != 0) {
                interfaceC5178m = null;
            }
            interfaceC5141d.mo21002k(fragment, str, interfaceC5178m);
        }
    }

    /* renamed from: a */
    void mo20992a(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, C5138a c5138a);

    /* renamed from: b */
    void mo20993b(Fragment fragment, String str, InterfaceC5178m interfaceC5178m);

    /* renamed from: c */
    void mo20994c(String str);

    /* renamed from: d */
    void mo20995d();

    /* renamed from: e */
    void mo20996e(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle bundle, Function1 function1);

    /* renamed from: f */
    void mo20997f();

    /* renamed from: g */
    InterfaceC18308h1 mo20998g();

    /* renamed from: h */
    C5139b mo20999h();

    /* renamed from: i */
    void mo21000i(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle bundle, Function1 function1);

    boolean isActive();

    /* renamed from: j */
    Fragment mo21001j();

    /* renamed from: k */
    void mo21002k(Fragment fragment, String str, InterfaceC5178m interfaceC5178m);

    /* renamed from: l */
    void mo21003l(String str, Function1 function1);

    /* renamed from: m */
    boolean mo21004m();

    /* renamed from: n */
    boolean mo21005n();

    /* renamed from: o */
    void mo21006o(Fragment fragment, String str, InterfaceC5178m interfaceC5178m);
}
