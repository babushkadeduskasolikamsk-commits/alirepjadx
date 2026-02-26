package com.aliexpress.aer.core.analytics;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import ck.AbstractC3706a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import summer.C21609c;
import summer.DidSetNotNull;
import summer.InterfaceC21610d;

/* renamed from: com.aliexpress.aer.core.analytics.u */
/* loaded from: classes4.dex */
public abstract class AbstractC4830u extends AbstractC4774e {

    /* renamed from: D0 */
    public static final a f17300D0 = new a(null);

    /* renamed from: A0 */
    public final int f17301A0;

    /* renamed from: B0 */
    public boolean f17302B0;

    /* renamed from: C0 */
    public boolean f17303C0;

    /* renamed from: com.aliexpress.aer.core.analytics.u$a */
    public static final class a implements InterfaceC21610d {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public C21609c m20175a(Function1 function1) {
            return InterfaceC21610d.a.m69333a(this, function1);
        }

        /* renamed from: b */
        public DidSetNotNull m20176b(Function1 function1) {
            return InterfaceC21610d.a.m69334b(this, function1);
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.u$b */
    public static final class b implements Function0 {

        /* renamed from: a */
        public static final b f17304a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    public AbstractC4830u(int i11) {
        super(i11);
        this.f17301A0 = i11;
    }

    /* renamed from: k5 */
    public static final Object m20174k5(AbstractC4830u abstractC4830u) {
        return abstractC4830u;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.mo9530J3(outState);
        AbstractC3706a abstractC3706aMo19403j5 = mo19403j5();
        if (abstractC3706aMo19403j5 != null) {
            abstractC3706aMo19403j5.mo69311v();
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        AbstractC3706a abstractC3706aMo19403j5;
        super.mo788K3();
        try {
            if (this.f17302B0) {
                AbstractC3706a abstractC3706aMo19403j52 = mo19403j5();
                if (abstractC3706aMo19403j52 != null) {
                    abstractC3706aMo19403j52.m69328Z(new Function0() { // from class: com.aliexpress.aer.core.analytics.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AbstractC4830u.m20174k5(this.f17299a);
                        }
                    });
                }
                AbstractC3706a abstractC3706aMo19403j53 = mo19403j5();
                if (abstractC3706aMo19403j53 != null) {
                    abstractC3706aMo19403j53.mo19573w();
                }
                this.f17302B0 = false;
                this.f17303C0 = true;
            }
            if (!this.f17303C0 || (abstractC3706aMo19403j5 = mo19403j5()) == null) {
                return;
            }
            abstractC3706aMo19403j5.mo69297H();
        } catch (Throwable th2) {
            Log.e("Summer", "Cannot initialize viewmodel", th2);
            throw th2;
        }
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        super.mo9535L3();
        AbstractC3706a abstractC3706aMo19403j5 = mo19403j5();
        if (abstractC3706aMo19403j5 != null) {
            abstractC3706aMo19403j5.mo69311v();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, bundle);
        this.f17302B0 = true;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4 */
    public String getLocalTrackerPageName() {
        return getAnalytics().m19967x();
    }

    /* renamed from: j5 */
    public abstract AbstractC3706a mo19403j5();

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        AbstractC3706a abstractC3706aMo19403j5 = mo19403j5();
        if (abstractC3706aMo19403j5 != null) {
            abstractC3706aMo19403j5.mo69304g(b.f17304a);
        }
        this.f17302B0 = false;
        this.f17303C0 = false;
    }
}
