package com.aliexpress.aer.notifications.permission;

import android.content.Context;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC2180w;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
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

/* loaded from: classes.dex */
public final class NotificationPermissionStepOldNav extends AbstractC19824d {

    /* renamed from: h */
    public static final C7145a f22504h = new C7145a(null);

    /* renamed from: d */
    public final FragmentActivity f22505d;

    /* renamed from: e */
    public final InterfaceC17528a f22506e;

    /* renamed from: f */
    public final InterfaceC22780a f22507f;

    /* renamed from: g */
    public final AbstractC0467d f22508g;

    /* renamed from: com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav$a */
    public static final class C7145a {
        public /* synthetic */ C7145a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7145a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPermissionStepOldNav(FragmentActivity hostActivity) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        this.f22505d = hostActivity;
        this.f22506e = InterfaceC17528a.f50644a.m57262a();
        PermissionInfoCache.Companion companion = PermissionInfoCache.f22512e;
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        this.f22507f = (InterfaceC22780a) companion.m49732a(contextM30717b);
        AbstractC0467d abstractC0467dMo1131M0 = hostActivity.mo1131M0(new NotificationsPermissionActivity.C7152b(), new InterfaceC0464a() { // from class: com.aliexpress.aer.notifications.permission.b
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                NotificationPermissionStepOldNav.m27273p(this.f22510a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.f22508g = abstractC0467dMo1131M0;
    }

    /* renamed from: p */
    public static final void m27273p(NotificationPermissionStepOldNav notificationPermissionStepOldNav, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        notificationPermissionStepOldNav.mo22134c(bool.booleanValue());
    }

    /* renamed from: q */
    private final InterfaceC22782c m27274q() {
        return this.f22507f;
    }

    /* renamed from: r */
    private final boolean m27275r() {
        return m27274q().mo27195a() && Build.VERSION.SDK_INT >= 33;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public final void m27276s(boolean z11) {
        if (z11) {
            return;
        }
        m27274q().mo27199e();
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: d */
    public void mo22135d() {
        if (m27275r()) {
            m64049f(AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f22505d), null, null, new NotificationPermissionStepOldNav$prepare$1(this, null), 3, null));
        }
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        if (m27275r()) {
            AbstractC18431j.m59116d(AbstractC2180w.m10425a(this.f22505d), null, null, new NotificationPermissionStepOldNav$start$1(this, null), 3, null);
        } else {
            mo22134c(false);
        }
    }
}
