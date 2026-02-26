package com.aliexpress.aer.reviews.product.p084ui;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.core.mediapicker.ExtensionsKt;
import com.aliexpress.aer.core.mediapicker.InterfaceC4891d;
import com.aliexpress.aer.core.mixer.notifications.AerMixerNotificationManager;
import com.aliexpress.aer.core.mixer.notifications.MixerNotification;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.reviews.delivery.presentation.viewmodel.InterfaceC7194e;
import com.aliexpress.aer.reviews.product.p084ui.InterfaceC7312h;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.AbstractC11154b;
import com.google.android.play.core.review.InterfaceC11153a;
import com.google.android.play.core.review.ReviewInfo;
import i10.InterfaceC15260e;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import p193en.InterfaceC14274a;
import p222fn.AbstractC14517f;
import p818zj.C23423c;

/* renamed from: com.aliexpress.aer.reviews.product.ui.i0 */
/* loaded from: classes4.dex */
public final class C7315i0 {

    /* renamed from: a */
    public final Fragment f22860a;

    /* renamed from: b */
    public final InterfaceC4891d f22861b;

    /* JADX WARN: Multi-variable type inference failed */
    public C7315i0(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f22860a = fragment;
        this.f22861b = fragment instanceof InterfaceC4891d ? (InterfaceC4891d) fragment : null;
    }

    /* renamed from: C */
    public static /* synthetic */ Unit m27832C(C7315i0 c7315i0, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return c7315i0.m27838B(str, z11);
    }

    /* renamed from: p */
    public static final void m27835p(InterfaceC11153a interfaceC11153a, FragmentActivity fragmentActivity, final Function0 function0, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.mo37733q()) {
            function0.invoke();
            return;
        }
        Task taskMo40426b = interfaceC11153a.mo40426b(fragmentActivity, (ReviewInfo) task.mo37729m());
        Intrinsics.checkNotNullExpressionValue(taskMo40426b, "launchReviewFlow(...)");
        taskMo40426b.mo37719c(new InterfaceC15260e() { // from class: com.aliexpress.aer.reviews.product.ui.h0
            @Override // i10.InterfaceC15260e
            public final void onComplete(Task task2) {
                C7315i0.m27836q(function0, task2);
            }
        });
    }

    /* renamed from: q */
    public static final void m27836q(Function0 function0, Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
    }

    /* renamed from: A */
    public final void m27837A(InterfaceC14274a.g.d event) {
        Context contextM27843g;
        Intrinsics.checkNotNullParameter(event, "event");
        if (m27850n(event.m50392b()) && (contextM27843g = m27843g()) != null) {
            String strM50391a = Intrinsics.areEqual(m27844h(), "orderReviews") ? event.m50391a() : null;
            String[] strArrM27845i = m27845i();
            if (strArrM27845i == null) {
                strArrM27845i = new String[0];
            }
            AbstractC14517f.m51085e(contextM27843g, strM50391a, strArrM27845i);
        }
        m27840d();
    }

    /* renamed from: B */
    public final Unit m27838B(String str, boolean z11) {
        Context contextM27843g = m27843g();
        if (contextM27843g == null) {
            return null;
        }
        if (str != null) {
            if (z11) {
                C23423c.m74134f(C23423c.f69808a, contextM27843g, str, false, 4, null);
            } else {
                C23423c.m74136k(C23423c.f69808a, contextM27843g, str, 0, false, 12, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: c */
    public final void m27839c() {
        Context applicationContext;
        Context contextM27843g = m27843g();
        if (contextM27843g != null && (applicationContext = contextM27843g.getApplicationContext()) != null && this.f22861b != null) {
            ExtensionsKt.m20346c(applicationContext, C18457p1.f53675a, C18527z0.m59437b());
        }
        FragmentActivity fragmentActivityM27841e = m27841e();
        if (fragmentActivityM27841e != null) {
            fragmentActivityM27841e.finish();
        }
    }

    /* renamed from: d */
    public final void m27840d() {
        m27852r();
        m27839c();
    }

    /* renamed from: e */
    public final FragmentActivity m27841e() {
        return this.f22860a.m9576d2();
    }

    /* renamed from: f */
    public final Bundle m27842f() {
        return this.f22860a.m9588h2();
    }

    /* renamed from: g */
    public final Context m27843g() {
        return this.f22860a.m9594j2();
    }

    /* renamed from: h */
    public final String m27844h() {
        Bundle bundleM27842f = m27842f();
        if (bundleM27842f != null) {
            return bundleM27842f.getString("from");
        }
        return null;
    }

    /* renamed from: i */
    public final String[] m27845i() {
        Bundle bundleM27842f = m27842f();
        if (bundleM27842f != null) {
            return bundleM27842f.getStringArray("mixerId");
        }
        return null;
    }

    /* renamed from: j */
    public final Long m27846j() {
        Bundle bundleM27842f = m27842f();
        if (bundleM27842f != null) {
            return Long.valueOf(bundleM27842f.getLong("order_line_id"));
        }
        return null;
    }

    /* renamed from: k */
    public final Float m27847k() {
        String string;
        Bundle bundleM27842f = m27842f();
        if (bundleM27842f == null || (string = bundleM27842f.getString("rating")) == null) {
            return null;
        }
        return StringsKt.toFloatOrNull(string);
    }

    /* renamed from: l */
    public final boolean m27848l() {
        Bundle bundleM27842f = m27842f();
        if (bundleM27842f != null) {
            return bundleM27842f.getBoolean("additional");
        }
        return false;
    }

    /* renamed from: m */
    public final boolean m27849m() {
        Bundle bundleM27842f = m27842f();
        if (bundleM27842f != null) {
            return bundleM27842f.getBoolean("fromPush");
        }
        return false;
    }

    /* renamed from: n */
    public final boolean m27850n(boolean z11) {
        return (!C5291c.m21530m().m21498c() || m27844h() == null || Intrinsics.areEqual(m27844h(), "rateMoreProducts") || z11 || m27848l()) ? false : true;
    }

    /* renamed from: o */
    public final void m27851o(final Function0 onUserCompleteDialog) {
        Intrinsics.checkNotNullParameter(onUserCompleteDialog, "onUserCompleteDialog");
        final FragmentActivity fragmentActivityM27841e = m27841e();
        if (fragmentActivityM27841e != null) {
            final InterfaceC11153a interfaceC11153aM40427a = AbstractC11154b.m40427a(fragmentActivityM27841e);
            Intrinsics.checkNotNullExpressionValue(interfaceC11153aM40427a, "create(...)");
            Task taskMo40425a = interfaceC11153aM40427a.mo40425a();
            Intrinsics.checkNotNullExpressionValue(taskMo40425a, "requestReviewFlow(...)");
            taskMo40425a.mo37719c(new InterfaceC15260e() { // from class: com.aliexpress.aer.reviews.product.ui.g0
                @Override // i10.InterfaceC15260e
                public final void onComplete(Task task) {
                    C7315i0.m27835p(interfaceC11153aM40427a, fragmentActivityM27841e, onUserCompleteDialog, task);
                }
            });
        }
    }

    /* renamed from: r */
    public final void m27852r() {
        String[] strArrM27845i = m27845i();
        if (strArrM27845i != null) {
            for (String str : strArrM27845i) {
                AerMixerNotificationManager.f17877a.m20950b(new MixerNotification.ReloadTemplateNotification(str));
            }
        }
    }

    /* renamed from: s */
    public final Unit m27853s() {
        InterfaceC4891d interfaceC4891d;
        Context contextM27843g = m27843g();
        if (contextM27843g == null || (interfaceC4891d = this.f22861b) == null) {
            return null;
        }
        ExtensionsKt.m20351h(interfaceC4891d, contextM27843g);
        return Unit.INSTANCE;
    }

    /* renamed from: t */
    public final void m27854t(InterfaceC14274a.g.a event) {
        Context contextM27843g;
        Intrinsics.checkNotNullParameter(event, "event");
        String strM27844h = m27844h();
        if (strM27844h != null && (contextM27843g = m27843g()) != null) {
            boolean zM27848l = m27848l();
            Long lM50386d = event.m50386d();
            long jM50384b = event.m50384b();
            int iM50385c = event.m50385c();
            String strM50383a = event.m50383a();
            String[] strArrM27845i = m27845i();
            if (strArrM27845i == null) {
                strArrM27845i = new String[0];
            }
            AbstractC14517f.m51081a(contextM27843g, zM27848l, strM27844h, lM50386d, jM50384b, iM50385c, strM50383a, strArrM27845i);
        }
        m27840d();
    }

    /* renamed from: u */
    public final void m27855u(InterfaceC7194e.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Context contextM27843g = m27843g();
        if (contextM27843g != null) {
            AbstractC14517f.m51083c(contextM27843g, event.m27434d(), event.m27433c(), MapsKt.mapOf(TuplesKt.m57998to(event.m27431a(), InterfaceC7312h.f.f22857b), TuplesKt.m57998to(event.m27432b(), InterfaceC7312h.c.f22854b)), null, 8, null);
        }
    }

    /* renamed from: v */
    public final void m27856v(InterfaceC14274a.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Context contextM27843g = m27843g();
        if (contextM27843g != null) {
            AbstractC14517f.m51083c(contextM27843g, event.m50375d(), event.m50374c(), MapsKt.mapOf(TuplesKt.m57998to(event.m50372a(), InterfaceC7312h.f.f22857b), TuplesKt.m57998to(event.m50373b(), InterfaceC7312h.c.f22854b)), null, 8, null);
        }
    }

    /* renamed from: w */
    public final void m27857w(InterfaceC14274a.e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Context contextM27843g = m27843g();
        if (contextM27843g != null) {
            AbstractC14517f.m51083c(contextM27843g, event.m50379d(), event.m50377b(), MapsKt.mapOf(TuplesKt.m57998to(event.m50378c(), InterfaceC7312h.d.f22855b), TuplesKt.m57998to(event.m50376a(), InterfaceC7312h.e.f22856b)), null, 8, null);
        }
    }

    /* renamed from: x */
    public final void m27858x(InterfaceC14274a.g.b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Context contextM27843g = m27843g();
        if (contextM27843g != null) {
            AbstractC14517f.m51084d(contextM27843g, event.m50390d(), event.m50388b(), event.m50389c(), event.m50387a());
        }
    }

    /* renamed from: y */
    public final Unit m27859y() {
        InterfaceC4891d interfaceC4891d = this.f22861b;
        if (interfaceC4891d == null) {
            return null;
        }
        ExtensionsKt.m20352i(interfaceC4891d, true);
        return Unit.INSTANCE;
    }

    /* renamed from: z */
    public final void m27860z(InterfaceC14274a.f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Context contextM27843g = m27843g();
        if (contextM27843g != null) {
            AbstractC14517f.m51083c(contextM27843g, event.m50382c(), event.m50381b(), MapsKt.mapOf(TuplesKt.m57998to(event.m50380a(), InterfaceC7312h.b.f22853b)), null, 8, null);
        }
    }
}
