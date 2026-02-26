package com.aliexpress.aer.notifications.permission;

import android.content.Context;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC2180w;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.notifications.permission.data.repository.PermissionInfoCache;
import com.aliexpress.aer.notifications.permission.presentation.view.NotificationsPermissionActivity;
import com.aliexpress.service.app.AbstractC8160a;
import jm.InterfaceC17528a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import p465ol.AbstractC19824d;
import p713wl.InterfaceC22780a;
import p713wl.InterfaceC22782c;

/* loaded from: classes4.dex */
public final class NotificationPermissionStep extends AbstractC19824d {

    /* renamed from: h */
    public static final C7143a f22499h = new C7143a(null);

    /* renamed from: d */
    public final FragmentActivity f22500d;

    /* renamed from: e */
    public final InterfaceC17528a f22501e;

    /* renamed from: f */
    public final InterfaceC22780a f22502f;

    /* renamed from: g */
    public final AbstractC0467d f22503g;

    /* renamed from: com.aliexpress.aer.notifications.permission.NotificationPermissionStep$a */
    public static final class C7143a {
        public /* synthetic */ C7143a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7143a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPermissionStep(InterfaceC5141d presenter) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        FragmentActivity fragmentActivityM20984j = PresenterExtensionsKt.m20984j(presenter);
        this.f22500d = fragmentActivityM20984j;
        this.f22501e = InterfaceC17528a.f50644a.m57262a();
        PermissionInfoCache.Companion companion = PermissionInfoCache.f22512e;
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        this.f22502f = (InterfaceC22780a) companion.m49732a(contextM30717b);
        AbstractC0467d abstractC0467dMo1131M0 = fragmentActivityM20984j.mo1131M0(new NotificationsPermissionActivity.C7152b(), new InterfaceC0464a() { // from class: com.aliexpress.aer.notifications.permission.a
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                NotificationPermissionStep.m27261p(this.f22509a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.f22503g = abstractC0467dMo1131M0;
    }

    /* renamed from: p */
    public static final void m27261p(NotificationPermissionStep notificationPermissionStep, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        notificationPermissionStep.mo22134c(bool.booleanValue());
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: d */
    public void mo22135d() {
        if (m27263r()) {
            m64049f(AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f22500d), null, null, new NotificationPermissionStep$prepare$1(this, null), 3, null));
        }
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        if (m27263r()) {
            AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f22500d), null, null, new NotificationPermissionStep$start$1(this, null), 3, null);
        } else {
            mo22134c(false);
        }
    }

    /* renamed from: q */
    public final InterfaceC22782c m27262q() {
        return this.f22502f;
    }

    /* renamed from: r */
    public final boolean m27263r() {
        return m27262q().mo27195a() && Build.VERSION.SDK_INT >= 33;
    }

    /* renamed from: s */
    public final void m27264s(boolean z11) {
        if (z11) {
            return;
        }
        m27262q().mo27199e();
    }
}
