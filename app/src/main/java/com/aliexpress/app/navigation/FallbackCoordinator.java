package com.aliexpress.app.navigation;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.service.nav.C8174c;
import com.aliexpress.service.nav.Nav;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;
import p518qg.AbstractC20474b;
import p518qg.InterfaceC20473a;
import p554rg.InterfaceC20813e;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002%\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J!\u0010\u0016\u001a\u00020\u0015*\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u00020\u001a*\u00020\u00152\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/app/navigation/FallbackCoordinator;", "Lqg/a;", "webviewCoordinator", "<init>", "(Lqg/a;)V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "screenCloseCallback", "", "b", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "f", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;)Z", "e", "Landroid/os/Bundle;", "h", "(Ljava/util/Map;)Landroid/os/Bundle;", "", "entry", "", "g", "(Landroid/os/Bundle;Ljava/util/Map$Entry;)V", "c", "Lqg/a;", "Lrg/d;", "d", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "UnknownValueTypeException", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nFallbackCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackCoordinator.kt\ncom/aliexpress/app/navigation/FallbackCoordinator\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,120:1\n216#2,2:121\n*S KotlinDebug\n*F\n+ 1 FallbackCoordinator.kt\ncom/aliexpress/app/navigation/FallbackCoordinator\n*L\n44#1:121,2\n*E\n"})
/* loaded from: classes.dex */
public final class FallbackCoordinator implements InterfaceC20473a {

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC20473a webviewCoordinator;

    /* renamed from: d, reason: from kotlin metadata */
    public final List filters;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/app/navigation/FallbackCoordinator$UnknownValueTypeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class UnknownValueTypeException extends Exception {
        public UnknownValueTypeException(@Nullable String str) {
            super(str);
        }
    }

    public FallbackCoordinator(InterfaceC20473a webviewCoordinator) {
        Intrinsics.checkNotNullParameter(webviewCoordinator, "webviewCoordinator");
        this.webviewCoordinator = webviewCoordinator;
        this.filters = AbstractC20474b.m65471a(this, new Function1() { // from class: com.aliexpress.app.navigation.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FallbackCoordinator.m29348d((InterfaceC20813e) obj);
            }
        });
    }

    /* renamed from: d */
    public static final Unit m29348d(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: b */
    public boolean mo17443b(Uri uri, Map params, InterfaceC5141d presenter, InterfaceC5178m screenCloseCallback) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        C8174c.m30779a("No coordinator found for " + uri);
        return m29350f(uri, params, presenter) || m29349e(uri, params, presenter, screenCloseCallback);
    }

    /* renamed from: e */
    public final boolean m29349e(Uri uri, Map params, InterfaceC5141d presenter, InterfaceC5178m screenCloseCallback) {
        String scheme = uri.getScheme();
        if (scheme != null && scheme.hashCode() == 99617003 && scheme.equals("https")) {
            C8174c.m30779a("Webview fallback for " + uri);
            return this.webviewCoordinator.mo17443b(uri, params, presenter, screenCloseCallback);
        }
        C8174c.m30779a("Webview fallback for " + uri + " is not possible");
        return false;
    }

    /* renamed from: f */
    public final boolean m29350f(Uri uri, Map params, InterfaceC5141d presenter) {
        C8174c.m30779a("Trying Nav fallback for " + uri + "...");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (Map.Entry entry : params.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return Nav.m30740h(PresenterExtensionsKt.m20984j(presenter)).m30755I(m29352h(params)).m30761e().m30760d(IntentDispatcherActivity.class).m30772w(false).m30751E(string, true);
    }

    /* renamed from: g */
    public final void m29351g(Bundle bundle, Map.Entry entry) {
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) value).booleanValue());
            return;
        }
        if (value instanceof Byte) {
            bundle.putByte(str, ((Number) value).byteValue());
            return;
        }
        if (value instanceof Character) {
            bundle.putChar(str, ((Character) value).charValue());
            return;
        }
        if (value instanceof Short) {
            bundle.putShort(str, ((Number) value).shortValue());
            return;
        }
        if (value instanceof Integer) {
            bundle.putInt(str, ((Number) value).intValue());
            return;
        }
        if (value instanceof Long) {
            bundle.putLong(str, ((Number) value).longValue());
            return;
        }
        if (value instanceof Float) {
            bundle.putFloat(str, ((Number) value).floatValue());
            return;
        }
        if (value instanceof Double) {
            bundle.putDouble(str, ((Number) value).doubleValue());
            return;
        }
        if (value instanceof String) {
            bundle.putString(str, (String) value);
            return;
        }
        if (value instanceof CharSequence) {
            bundle.putCharSequence(str, (CharSequence) value);
            return;
        }
        if (value instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) value);
            return;
        }
        if (value instanceof Parcelable) {
            bundle.putParcelable(str, (Parcelable) value);
            return;
        }
        if (value != null) {
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new UnknownValueTypeException("Unknown type " + value.getClass().getName() + " for key " + str), null, 2, null);
        }
    }

    /* renamed from: h */
    public final Bundle m29352h(Map map) {
        Bundle bundle = new Bundle();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            m29351g(bundle, (Map.Entry) it.next());
        }
        return bundle;
    }
}
