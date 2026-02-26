package com.aliexpress.aer.notifications.onboarding.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.aer.notifications.general.domain.model.BaseNotificationsInfo;
import com.aliexpress.aer.notifications.onboarding.domain.model.NotificationsOnboardingInfo;
import dm.AbstractC14066a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import p713wl.InterfaceC22780a;
import va0.AbstractC22443a;

/* loaded from: classes4.dex */
public final class AgreementInfoRepository implements InterfaceC22780a {

    /* renamed from: c */
    public static final Companion f22453c = new Companion(null);

    /* renamed from: a */
    public final SharedPreferences f22454a;

    /* renamed from: b */
    public NotificationsOnboardingInfo f22455b;

    public static final class Companion extends AbstractC14066a {

        @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
        /* renamed from: com.aliexpress.aer.notifications.onboarding.data.repository.AgreementInfoRepository$Companion$1 */
        public /* synthetic */ class C71271 extends FunctionReferenceImpl implements Function1<Context, AgreementInfoRepository> {
            public static final C71271 INSTANCE = new C71271();

            public C71271() {
                super(1, AgreementInfoRepository.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final AgreementInfoRepository invoke(Context p02) {
                Intrinsics.checkNotNullParameter(p02, "p0");
                return new AgreementInfoRepository(p02, null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
            super(C71271.INSTANCE);
        }
    }

    public /* synthetic */ AgreementInfoRepository(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @Override // p713wl.InterfaceC22782c
    /* renamed from: a */
    public boolean mo27195a() {
        String strM27203i = m27203i();
        return strM27203i == null || System.currentTimeMillis() - this.f22454a.getLong(m27202h(strM27203i), 0L) > 86400000;
    }

    @Override // p713wl.InterfaceC22780a
    /* renamed from: b */
    public void mo27196b(BaseNotificationsInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.f22455b = (NotificationsOnboardingInfo) info;
        this.f22454a.edit().putString("onboarding_info", AbstractC22443a.f66721d.mo65388b(NotificationsOnboardingInfo.INSTANCE.serializer(), info)).apply();
    }

    @Override // p713wl.InterfaceC22780a
    /* renamed from: c */
    public boolean mo27197c() {
        return m27201g() != null;
    }

    @Override // p713wl.InterfaceC22780a
    public void clear() {
        this.f22455b = null;
        this.f22454a.edit().remove("onboarding_info").apply();
    }

    @Override // p713wl.InterfaceC22782c
    /* renamed from: e */
    public void mo27199e() {
        String strM27203i = m27203i();
        if (strM27203i == null) {
            return;
        }
        this.f22454a.edit().putLong(m27202h(strM27203i), System.currentTimeMillis()).apply();
    }

    @Override // p713wl.InterfaceC22781b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public NotificationsOnboardingInfo mo27198d() {
        return m27201g();
    }

    /* renamed from: g */
    public final NotificationsOnboardingInfo m27201g() {
        NotificationsOnboardingInfo notificationsOnboardingInfo = this.f22455b;
        if (notificationsOnboardingInfo != null) {
            return notificationsOnboardingInfo;
        }
        NotificationsOnboardingInfo notificationsOnboardingInfo2 = null;
        String string = this.f22454a.getString("onboarding_info", null);
        if (string != null && !StringsKt.isBlank(string)) {
            try {
                notificationsOnboardingInfo2 = (NotificationsOnboardingInfo) AbstractC22443a.f66721d.mo65389c(NotificationsOnboardingInfo.INSTANCE.serializer(), string);
            } catch (SerializationException unused) {
            }
            this.f22455b = notificationsOnboardingInfo2;
        }
        return notificationsOnboardingInfo2;
    }

    /* renamed from: h */
    public final String m27202h(String str) {
        return "was_shown_for_" + str;
    }

    /* renamed from: i */
    public final String m27203i() {
        C7039f c7039f = C7039f.f22165a;
        if (c7039f.mo26839a()) {
            return String.valueOf(c7039f.m26850i().memberSeq);
        }
        return null;
    }

    public AgreementInfoRepository(Context context) {
        this.f22454a = context.getSharedPreferences("onboarding_info_prefs", 0);
    }
}
