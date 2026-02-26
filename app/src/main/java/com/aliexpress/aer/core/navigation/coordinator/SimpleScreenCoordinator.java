package com.aliexpress.aer.core.navigation.coordinator;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.core.navigation.presenter.C5138a;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5177l;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p518qg.InterfaceC20473a;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H$¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\u00020\u00078\u0016X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001f¨\u0006$"}, m57991d2 = {"Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "Lqg/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/a;", "e", "(Landroid/net/Uri;Ljava/util/Map;)Lcom/aliexpress/aer/core/navigation/presenter/a;", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "screenCloseCallback", "", "b", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "g", "(Ljava/util/Map;)Ljava/util/Map;", "i", "(Ljava/util/Map;)Ljava/lang/String;", "c", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "defaultOpenType", "d", "h", "defaultBackstackTag", "core-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSimpleScreenCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleScreenCoordinator.kt\ncom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* loaded from: classes.dex */
public abstract class SimpleScreenCoordinator implements InterfaceC20473a {

    /* renamed from: c, reason: from kotlin metadata */
    public final String defaultOpenType = Constants.PUSH;

    /* renamed from: d, reason: from kotlin metadata */
    public final String defaultBackstackTag;

    /* renamed from: k */
    public static final Unit m20971k(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, InterfaceC5177l pushRootScreen) {
        Intrinsics.checkNotNullParameter(pushRootScreen, "pushRootScreen");
        pushRootScreen.mo21067a(fragment, str, interfaceC5178m);
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: b */
    public boolean mo17443b(Uri uri, Map params, InterfaceC5141d presenter, final InterfaceC5178m screenCloseCallback) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Map mapM20973g = m20973g(params);
        final Fragment fragmentMo17403f = mo17403f(uri, MapsKt.plus(params, mapM20973g));
        Object obj = mapM20973g.get("tag");
        final String str = obj instanceof String ? (String) obj : null;
        Object obj2 = mapM20973g.get("openType");
        if (Intrinsics.areEqual(obj2, "switchBackstack")) {
            Object obj3 = mapM20973g.get("backstackTag");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
            presenter.mo21003l((String) obj3, new Function1() { // from class: qg.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return SimpleScreenCoordinator.m20971k(fragmentMo17403f, str, screenCloseCallback, (InterfaceC5177l) obj4);
                }
            });
            if (!Intrinsics.areEqual(mapM20973g.get("switchStrategy"), "root")) {
                return true;
            }
            presenter.mo20997f();
            return true;
        }
        if (Intrinsics.areEqual(obj2, "activity")) {
            presenter.mo20992a(fragmentMo17403f, str, screenCloseCallback, m20972e(uri, params));
            return true;
        }
        if (Intrinsics.areEqual(obj2, "replace")) {
            presenter.mo21006o(fragmentMo17403f, str, screenCloseCallback);
            return true;
        }
        if (Intrinsics.areEqual(obj2, Constants.PUSH)) {
            presenter.mo21002k(fragmentMo17403f, str, screenCloseCallback);
            return true;
        }
        if (Intrinsics.areEqual(obj2, "fullscreen_migration")) {
            presenter.mo20993b(fragmentMo17403f, str, screenCloseCallback);
            return true;
        }
        if (Intrinsics.areEqual(obj2, "bottomsheet")) {
            InterfaceC5141d.b.m21008b(presenter, fragmentMo17403f, str, screenCloseCallback, null, null, 24, null);
            return true;
        }
        if (!Intrinsics.areEqual(obj2, "dialog")) {
            return false;
        }
        InterfaceC5141d.b.m21009c(presenter, fragmentMo17403f, str, screenCloseCallback, null, null, 24, null);
        return true;
    }

    /* renamed from: e */
    public C5138a m20972e(Uri uri, Map params) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        return new C5138a(null, null, 3, null);
    }

    /* renamed from: f */
    public abstract Fragment mo17403f(Uri uri, Map params);

    /* renamed from: g */
    public final Map m20973g(Map params) {
        Object objM20974i = m20974i(params);
        Object obj = params.get("backstackTag");
        Object obj2 = obj == null ? objM20974i : obj;
        String defaultOpenType = (objM20974i == null || obj != null) ? null : "switchBackstack";
        if (defaultOpenType == null && (defaultOpenType = params.get("openType")) == null) {
            defaultOpenType = getDefaultOpenType();
        }
        Object obj3 = params.get("tag");
        Object obj4 = params.get("switchStrategy");
        if (obj4 == null) {
            obj4 = "root";
        }
        return MapsKt.mapOf(TuplesKt.m57998to("openType", defaultOpenType), TuplesKt.m57998to("backstackTag", obj2), TuplesKt.m57998to("tag", obj3), TuplesKt.m57998to("switchStrategy", obj4));
    }

    /* renamed from: h, reason: from getter */
    public String getDefaultBackstackTag() {
        return this.defaultBackstackTag;
    }

    /* renamed from: i */
    public final String m20974i(Map params) {
        String defaultBackstackTag = getDefaultBackstackTag();
        if (defaultBackstackTag != null) {
            Object obj = params.get("availableBackstacks");
            List list = obj instanceof List ? (List) obj : null;
            if (list != null && list.contains(defaultBackstackTag)) {
                return defaultBackstackTag;
            }
        }
        return null;
    }

    /* renamed from: j, reason: from getter */
    public String getDefaultOpenType() {
        return this.defaultOpenType;
    }
}
