package com.aliexpress.aer.notifications.settings.platform.presentation.p081ui;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.C19103a;
import nd0.InterfaceC19430a;
import p518qg.AbstractC20474b;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00170\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u001c¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/settings/platform/presentation/ui/NotificationSettingsCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "Lnd0/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "screenCloseCallback", "", "b", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "e", "Ljava/util/List;", "c", "()Ljava/util/List;", "activitiesClassList", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "defaultOpenType", "Lrg/d;", "g", "a", "filters", "settings_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNotificationSettingsCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationSettingsCoordinator.kt\ncom/aliexpress/aer/notifications/settings/platform/presentation/ui/NotificationSettingsCoordinator\n+ 2 LoginUtils.kt\nru/aliexpress/buyer/aer/navigation/LoginUtilsKt\n*L\n1#1,53:1\n12#2,16:54\n*S KotlinDebug\n*F\n+ 1 NotificationSettingsCoordinator.kt\ncom/aliexpress/aer/notifications/settings/platform/presentation/ui/NotificationSettingsCoordinator\n*L\n46#1:54,16\n*E\n"})
/* loaded from: classes.dex */
public final class NotificationSettingsCoordinator extends SimpleScreenCoordinator implements InterfaceC19430a {

    /* renamed from: e, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(NotificationSettingsActivity.class);

    /* renamed from: f, reason: from kotlin metadata */
    public final String defaultOpenType = "fullscreen_migration";

    /* renamed from: g, reason: from kotlin metadata */
    public final List filters = AbstractC20474b.m65471a(this, new Function1() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return NotificationSettingsCoordinator.m27324o((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static final Unit m27324o(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationSettingsCoordinator.m27325p((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.ui.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationSettingsCoordinator.m27326q((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static final Unit m27325p(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress");
        filter.mo66656a("function");
        filter.mo66657b("notification/settings");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static final Unit m27326q(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("m\\.aliexpress\\.ru");
        filter.mo66657b("/app/notification_setting\\.html");
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator, p518qg.InterfaceC20473a
    /* renamed from: b */
    public boolean mo17443b(Uri uri, Map params, InterfaceC5141d presenter, InterfaceC5178m screenCloseCallback) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Object obj = params.get("loginData");
        C19103a c19103a = obj instanceof C19103a ? (C19103a) obj : null;
        if (c19103a != null) {
            c19103a.m61436b(true);
            return false;
        }
        Map mutableMap = MapsKt.toMutableMap(params);
        mutableMap.put("tag", Reflection.getOrCreateKotlinClass(NotificationSettingsFragment.class).getQualifiedName());
        return super.mo17443b(uri, mutableMap, presenter, screenCloseCallback);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: f */
    public Fragment mo17403f(Uri uri, Map params) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        return NotificationSettingsFragment.INSTANCE.m27349a(uri.getQueryParameter("notificationCode"));
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: j, reason: from getter */
    public String getDefaultOpenType() {
        return this.defaultOpenType;
    }
}
