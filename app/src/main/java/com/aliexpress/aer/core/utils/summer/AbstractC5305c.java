package com.aliexpress.aer.core.utils.summer;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import ck.AbstractC3706a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sj.C21572q;
import summer.InterfaceC21610d;

/* renamed from: com.aliexpress.aer.core.utils.summer.c */
/* loaded from: classes4.dex */
public abstract class AbstractC5305c extends C21572q {

    /* renamed from: b1 */
    public static final a f18366b1 = new a(null);

    /* renamed from: Z0 */
    public boolean f18367Z0;

    /* renamed from: a1 */
    public boolean f18368a1;

    /* renamed from: com.aliexpress.aer.core.utils.summer.c$a */
    public static final class a implements InterfaceC21610d {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.utils.summer.c$b */
    public static final class b implements Function0 {

        /* renamed from: a */
        public static final b f18369a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    public AbstractC5305c(int i11) {
        super(Integer.valueOf(i11), false, 2, null);
    }

    /* renamed from: I5 */
    public static final Object m21595I5(AbstractC5305c abstractC5305c) {
        return abstractC5305c;
    }

    /* renamed from: H5 */
    public abstract AbstractC3706a mo21596H5();

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.mo9530J3(outState);
        AbstractC3706a abstractC3706aMo21596H5 = mo21596H5();
        if (abstractC3706aMo21596H5 != null) {
            abstractC3706aMo21596H5.mo69311v();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        AbstractC3706a abstractC3706aMo21596H5;
        super.mo788K3();
        try {
            if (this.f18367Z0) {
                AbstractC3706a abstractC3706aMo21596H52 = mo21596H5();
                if (abstractC3706aMo21596H52 != null) {
                    abstractC3706aMo21596H52.m69328Z(new Function0() { // from class: com.aliexpress.aer.core.utils.summer.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AbstractC5305c.m21595I5(this.f18365a);
                        }
                    });
                }
                AbstractC3706a abstractC3706aMo21596H53 = mo21596H5();
                if (abstractC3706aMo21596H53 != null) {
                    abstractC3706aMo21596H53.mo19573w();
                }
                this.f18367Z0 = false;
                this.f18368a1 = true;
            }
            if (!this.f18368a1 || (abstractC3706aMo21596H5 = mo21596H5()) == null) {
                return;
            }
            abstractC3706aMo21596H5.mo69297H();
        } catch (Throwable th2) {
            Log.e("Summer", "Cannot initialize viewmodel", th2);
            throw th2;
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        super.mo9535L3();
        AbstractC3706a abstractC3706aMo21596H5 = mo21596H5();
        if (abstractC3706aMo21596H5 != null) {
            abstractC3706aMo21596H5.mo69311v();
        }
    }

    @Override // sj.C21572q, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, bundle);
        this.f18367Z0 = true;
    }

    @Override // sj.C21572q, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        AbstractC3706a abstractC3706aMo21596H5 = mo21596H5();
        if (abstractC3706aMo21596H5 != null) {
            abstractC3706aMo21596H5.mo69304g(b.f18369a);
        }
        this.f18367Z0 = false;
        this.f18368a1 = false;
    }
}
