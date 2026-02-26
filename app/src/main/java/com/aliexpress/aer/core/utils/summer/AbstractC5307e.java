package com.aliexpress.aer.core.utils.summer;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ck.AbstractC3706a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p754xq.AbstractC23029c;
import summer.C21609c;
import summer.DidSetNotNull;
import summer.InterfaceC21610d;

/* renamed from: com.aliexpress.aer.core.utils.summer.e */
/* loaded from: classes4.dex */
public abstract class AbstractC5307e extends AbstractC23029c {

    /* renamed from: M0 */
    public static final a f18371M0 = new a(null);

    /* renamed from: J0 */
    public final int f18372J0;

    /* renamed from: K0 */
    public boolean f18373K0;

    /* renamed from: L0 */
    public boolean f18374L0;

    /* renamed from: com.aliexpress.aer.core.utils.summer.e$a */
    public static final class a implements InterfaceC21610d {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public C21609c m21601a(Function1 function1) {
            return InterfaceC21610d.a.m69333a(this, function1);
        }

        /* renamed from: b */
        public DidSetNotNull m21602b(Function1 function1) {
            return InterfaceC21610d.a.m69334b(this, function1);
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.utils.summer.e$b */
    public static final class b implements Function0 {

        /* renamed from: a */
        public static final b f18375a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    public AbstractC5307e(int i11) {
        this.f18372J0 = i11;
    }

    /* renamed from: d5 */
    public static final Object m21599d5(AbstractC5307e abstractC5307e) {
        return abstractC5307e;
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.mo9530J3(outState);
        AbstractC3706a abstractC3706aMo21600c5 = mo23788k5();
        if (abstractC3706aMo21600c5 != null) {
            abstractC3706aMo21600c5.mo69311v();
        }
    }

    @Override // com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        AbstractC3706a abstractC3706aMo21600c5;
        super.mo788K3();
        try {
            if (this.f18373K0) {
                AbstractC3706a abstractC3706aMo21600c52 = mo23788k5();
                if (abstractC3706aMo21600c52 != null) {
                    abstractC3706aMo21600c52.m69328Z(new Function0() { // from class: com.aliexpress.aer.core.utils.summer.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AbstractC5307e.m21599d5(this.f18370a);
                        }
                    });
                }
                AbstractC3706a abstractC3706aMo21600c53 = mo23788k5();
                if (abstractC3706aMo21600c53 != null) {
                    abstractC3706aMo21600c53.mo19573w();
                }
                this.f18373K0 = false;
                this.f18374L0 = true;
            }
            if (!this.f18374L0 || (abstractC3706aMo21600c5 = mo23788k5()) == null) {
                return;
            }
            abstractC3706aMo21600c5.mo69297H();
        } catch (Throwable th2) {
            Log.e("Summer", "Cannot initialize viewmodel", th2);
            throw th2;
        }
    }

    @Override // com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        super.mo9535L3();
        AbstractC3706a abstractC3706aMo21600c5 = mo23788k5();
        if (abstractC3706aMo21600c5 != null) {
            abstractC3706aMo21600c5.mo69311v();
        }
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, bundle);
        this.f18373K0 = true;
    }

    /* renamed from: c5 */
    public abstract AbstractC3706a mo23788k5();

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(this.f18372J0, viewGroup, false);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        AbstractC3706a abstractC3706aMo21600c5 = mo23788k5();
        if (abstractC3706aMo21600c5 != null) {
            abstractC3706aMo21600c5.mo69304g(b.f18375a);
        }
        this.f18373K0 = false;
        this.f18374L0 = false;
    }
}
