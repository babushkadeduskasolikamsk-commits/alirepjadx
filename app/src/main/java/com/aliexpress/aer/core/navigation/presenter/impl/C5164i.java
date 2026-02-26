package com.aliexpress.aer.core.navigation.presenter.impl;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.view.C2768c;
import androidx.view.InterfaceC2770e;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.core.navigation.presenter.impl.PresenterImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pd0.InterfaceC20157f;
import pd0.InterfaceC20163l;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.i */
/* loaded from: classes.dex */
public final class C5164i {

    /* renamed from: a */
    public final Activity f17968a;

    /* renamed from: b */
    public final Map f17969b;

    /* renamed from: c */
    public final Map f17970c;

    /* renamed from: d */
    public final C5158c f17971d;

    /* renamed from: e */
    public final b f17972e;

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.i$a */
    /* loaded from: classes4.dex */
    public static final class a implements C2768c.a {
        @Override // androidx.view.C2768c.a
        /* renamed from: a */
        public void mo10256a(InterfaceC2770e owner) throws NoSuchMethodException, SecurityException {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Fragment fragment = (Fragment) owner;
            fragment.mo1133U1().mo10257a(new ScreenCloseFragmentLifecycleObserver(null));
            fragment.mo1138e0().m13080i(a.class);
        }
    }

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.i$b */
    /* loaded from: classes4.dex */
    public static final class b implements InterfaceC20163l {
        public b() {
        }

        @Override // pd0.InterfaceC20163l
        /* renamed from: a */
        public void mo21091a(Intent intent) {
            InterfaceC20163l.a.m64615a(this, intent);
        }

        @Override // pd0.InterfaceC20163l
        /* renamed from: b */
        public void mo21092b(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            C5164i c5164i = C5164i.this;
            PresenterImpl.C5149a c5149a = PresenterImpl.f17930k;
            InterfaceC5178m interfaceC5178mM21065a = c5149a.m21065a();
            if (interfaceC5178mM21065a != null) {
                c5149a.m21066b(null);
                int iIdentityHashCode = System.identityHashCode(interfaceC5178mM21065a);
                c5164i.f17969b.put(Integer.valueOf(iIdentityHashCode), interfaceC5178mM21065a);
                intent.putExtra("aer:navigation:callbackId", iIdentityHashCode);
            }
        }
    }

    public C5164i(Activity activity, Map callbacks) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.f17968a = activity;
        this.f17969b = callbacks;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f17970c = linkedHashMap;
        this.f17971d = new C5158c(activity, linkedHashMap, callbacks);
        this.f17972e = new b();
    }

    /* renamed from: b */
    public final void m21083b() {
        ComponentCallbacks2 componentCallbacks2 = this.f17968a;
        if (componentCallbacks2 instanceof InterfaceC20157f) {
            ((InterfaceC20157f) componentCallbacks2).mo29106S(this.f17972e);
        }
    }

    /* renamed from: c */
    public final void m21084c() {
        m21085d();
        m21083b();
    }

    /* renamed from: d */
    public final void m21085d() {
        this.f17968a.getApplication().registerActivityLifecycleCallbacks(this.f17971d);
    }

    /* renamed from: e */
    public final void m21086e() {
        ComponentCallbacks2 componentCallbacks2 = this.f17968a;
        if (componentCallbacks2 instanceof InterfaceC20157f) {
            ((InterfaceC20157f) componentCallbacks2).mo29114f0(this.f17972e);
        }
    }

    /* renamed from: f */
    public final void m21087f(Fragment screen, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        screen.mo1133U1().mo10257a(new ScreenCloseFragmentLifecycleObserver(interfaceC5178m));
        screen.mo1138e0().m13080i(a.class);
    }

    /* renamed from: g */
    public final void m21088g(Class activityClass, Intent intent, Fragment fragment, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (fragment != null) {
            if (!InterfaceC5175j.class.isAssignableFrom(activityClass)) {
                throw new IllegalArgumentException(("Provided activity class should be an inheritor of " + InterfaceC5175j.class.getSimpleName()).toString());
            }
            int iIdentityHashCode = System.identityHashCode(fragment);
            this.f17970c.put(Integer.valueOf(iIdentityHashCode), fragment);
            intent.putExtra("aer:navigation:fragmentId", iIdentityHashCode);
        }
        if (interfaceC5178m != null) {
            PresenterImpl.f17930k.m21066b(null);
            int iIdentityHashCode2 = System.identityHashCode(interfaceC5178m);
            this.f17969b.put(Integer.valueOf(iIdentityHashCode2), interfaceC5178m);
            intent.putExtra("aer:navigation:callbackId", iIdentityHashCode2);
        }
    }

    /* renamed from: h */
    public final void m21089h() {
        m21090i();
        m21086e();
    }

    /* renamed from: i */
    public final void m21090i() {
        this.f17968a.getApplication().unregisterActivityLifecycleCallbacks(this.f17971d);
    }
}
