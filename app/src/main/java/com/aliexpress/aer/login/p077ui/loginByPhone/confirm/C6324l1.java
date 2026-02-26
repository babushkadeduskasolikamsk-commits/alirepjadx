package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aliexpress.aer.login.p077ui.OfferSpannableKt;
import com.aliexpress.aer.login.p077ui.loginByPhone.C6358h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p493pi.C20217o;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;
import p777yc.AbstractC23182d;
import sj.C21572q;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003R\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/loginByPhone/confirm/l1;", "Lsj/q;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "", "Z0", "Z", "getShowAnchor", "()Z", "showAnchor", "Lpi/o;", "a1", "Lpi/o;", "binding", "Lcom/aliexpress/aer/login/ui/loginByPhone/h;", "b1", "Lkotlin/Lazy;", "H5", "()Lcom/aliexpress/aer/login/ui/loginByPhone/h;", "listener", "c1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.l1 */
/* loaded from: classes4.dex */
public final class C6324l1 extends C21572q {

    /* renamed from: c1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: Z0, reason: from kotlin metadata */
    public final boolean showAnchor;

    /* renamed from: a1, reason: from kotlin metadata */
    public C20217o binding;

    /* renamed from: b1, reason: from kotlin metadata */
    public final Lazy listener;

    /* renamed from: com.aliexpress.aer.login.ui.loginByPhone.confirm.l1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C6324l1 m24912a() {
            return new C6324l1();
        }

        public Companion() {
        }
    }

    public C6324l1() {
        super(Integer.valueOf(AbstractC23181c.f69017r), false, 2, null);
        this.showAnchor = true;
        this.listener = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.k1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6324l1.m24910I5(this.f20857a);
            }
        });
    }

    /* renamed from: I5 */
    public static final C6358h m24910I5(C6324l1 c6324l1) {
        Context contextM9619r4 = c6324l1.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        return new C6358h(contextM9619r4);
    }

    /* renamed from: H5 */
    public final C6358h m24911H5() {
        return (C6358h) this.listener.getValue();
    }

    @Override // sj.C21572q, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(AbstractC23180b.f68916c0);
        String string = m9619r4().getString(AbstractC23182d.f69110v);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C20217o c20217oM64732a = C20217o.m64732a(linearLayout);
        this.binding = c20217oM64732a;
        if (c20217oM64732a != null && (textView2 = c20217oM64732a.f59377c) != null) {
            Context contextM9619r4 = m9619r4();
            Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
            textView2.setText(OfferSpannableKt.m23370a(contextM9619r4, m24911H5(), string));
        }
        C20217o c20217o = this.binding;
        if (c20217o == null || (textView = c20217o.f59377c) == null) {
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // sj.C21572q, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        this.binding = null;
    }
}
