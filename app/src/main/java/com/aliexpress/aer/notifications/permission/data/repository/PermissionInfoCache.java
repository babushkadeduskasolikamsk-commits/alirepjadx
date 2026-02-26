package com.aliexpress.aer.notifications.permission.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.content.ContextCompat;
import com.aliexpress.aer.notifications.general.domain.model.BaseNotificationsInfo;
import com.aliexpress.aer.notifications.permission.domain.model.NotificationsPermissionInfo;
import com.aliexpress.service.app.AbstractC8160a;
import dm.AbstractC14066a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import p546r7.AbstractC20679a;
import p713wl.InterfaceC22780a;
import va0.AbstractC22443a;

/* loaded from: classes.dex */
public final class PermissionInfoCache implements InterfaceC22780a {

    /* renamed from: e */
    public static final Companion f22512e = new Companion(null);

    /* renamed from: a */
    public final Context f22513a;

    /* renamed from: b */
    public final SharedPreferences f22514b;

    /* renamed from: c */
    public final String f22515c;

    /* renamed from: d */
    public NotificationsPermissionInfo f22516d;

    public static final class Companion extends AbstractC14066a {

        @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
        /* renamed from: com.aliexpress.aer.notifications.permission.data.repository.PermissionInfoCache$Companion$1 */
        public /* synthetic */ class C71501 extends FunctionReferenceImpl implements Function1<Context, PermissionInfoCache> {
            public static final C71501 INSTANCE = new C71501();

            public C71501() {
                super(1, PermissionInfoCache.class, "<init>", "<init>(Landroid/content/Context;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final PermissionInfoCache invoke(Context p02) {
                Intrinsics.checkNotNullParameter(p02, "p0");
                return new PermissionInfoCache(p02, null);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
            super(C71501.INSTANCE);
        }
    }

    public /* synthetic */ PermissionInfoCache(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @Override // p713wl.InterfaceC22782c
    /* renamed from: a */
    public boolean mo27195a() {
        if (ContextCompat.m6897a(this.f22513a, "android.permission.POST_NOTIFICATIONS") == 0) {
            return false;
        }
        String str = this.f22515c;
        return str == null || System.currentTimeMillis() - this.f22514b.getLong(m27281h(str), 0L) > 604800000;
    }

    @Override // p713wl.InterfaceC22780a
    /* renamed from: b */
    public void mo27196b(BaseNotificationsInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.f22516d = (NotificationsPermissionInfo) info;
        this.f22514b.edit().putString("permission_info", AbstractC22443a.f66721d.mo65388b(NotificationsPermissionInfo.INSTANCE.serializer(), info)).apply();
    }

    @Override // p713wl.InterfaceC22780a
    /* renamed from: c */
    public boolean mo27197c() {
        return m27280g() != null;
    }

    @Override // p713wl.InterfaceC22780a
    public void clear() {
        this.f22516d = null;
        this.f22514b.edit().remove("permission_info").apply();
    }

    @Override // p713wl.InterfaceC22782c
    /* renamed from: e */
    public void mo27199e() {
        String str = this.f22515c;
        if (str == null) {
            return;
        }
        this.f22514b.edit().putLong(m27281h(str), System.currentTimeMillis()).apply();
    }

    @Override // p713wl.InterfaceC22781b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public NotificationsPermissionInfo mo27198d() {
        return m27280g();
    }

    /* renamed from: g */
    public final NotificationsPermissionInfo m27280g() {
        NotificationsPermissionInfo notificationsPermissionInfo = this.f22516d;
        if (notificationsPermissionInfo != null) {
            return notificationsPermissionInfo;
        }
        NotificationsPermissionInfo notificationsPermissionInfo2 = null;
        String string = this.f22514b.getString("permission_info", null);
        if (string != null && !StringsKt.isBlank(string)) {
            try {
                notificationsPermissionInfo2 = (NotificationsPermissionInfo) AbstractC22443a.f66721d.mo65389c(NotificationsPermissionInfo.INSTANCE.serializer(), string);
            } catch (SerializationException unused) {
            }
            this.f22516d = notificationsPermissionInfo2;
        }
        return notificationsPermissionInfo2;
    }

    /* renamed from: h */
    public final String m27281h(String str) {
        return "was_shown_for_" + str;
    }

    public PermissionInfoCache(Context context) {
        this.f22513a = context;
        this.f22514b = context.getSharedPreferences("permission_info_prefs", 0);
        this.f22515c = AbstractC20679a.m66169c(AbstractC8160a.m30717b());
    }
}
