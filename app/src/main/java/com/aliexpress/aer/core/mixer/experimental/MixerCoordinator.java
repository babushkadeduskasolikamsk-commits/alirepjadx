package com.aliexpress.aer.core.mixer.experimental;

import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.mixer.experimental.MixerCoordinator;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.mixer.experimental.view.MixerBottomSheetSettings;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.common.util.AbstractC7863e;
import com.google.android.material.bottomsheet.C10826b;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import p518qg.AbstractC20474b;
import p518qg.InterfaceC20473a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 .2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0011\u001a\u00020\u000e2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\u000e2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0016\u001a\u00020\u000e2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J7\u0010\u0017\u001a\u00020\u000e2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J-\u0010\u0019\u001a\u00020\u000e2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u001b\u0010\u001d\u001a\n \u001c*\u0004\u0018\u00010\u00070\u0007*\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\u00020\u001f2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0002¢\u0006\u0004\b \u0010!J%\u0010#\u001a\u00020\"2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0002¢\u0006\u0004\b#\u0010$R\u001a\u0010*\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R(\u0010-\u001a\u0004\u0018\u00010\u0007*\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006/"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/MixerCoordinator;", "Lqg/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "screenCloseCallback", "", "b", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "r", "(Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "p", "h", "(Lcom/aliexpress/aer/core/navigation/presenter/d;)Z", "s", "t", "i", "g", "(Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;)Z", "f", "kotlin.jvm.PlatformType", "l", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "j", "(Ljava/util/Map;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment;", "k", "(Ljava/util/Map;)Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment;", "Lrg/d;", "c", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "o", "(Ljava/util/Map;)Ljava/lang/String;", "tag", "d", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMixerCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixerCoordinator.kt\ncom/aliexpress/aer/core/mixer/experimental/MixerCoordinator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n1#2:184\n465#3:185\n415#3:186\n1252#4,4:187\n*S KotlinDebug\n*F\n+ 1 MixerCoordinator.kt\ncom/aliexpress/aer/core/mixer/experimental/MixerCoordinator\n*L\n52#1:185\n52#1:186\n52#1:187,4\n*E\n"})
/* loaded from: classes.dex */
public final class MixerCoordinator implements InterfaceC20473a {

    /* renamed from: c, reason: from kotlin metadata */
    public final List filters = AbstractC20474b.m65471a(this, new Function1() { // from class: fg.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return MixerCoordinator.m20497m((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static final Unit m20497m(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: fg.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MixerCoordinator.m20498n((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static final Unit m20498n(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress");
        filter.mo66656a("mixer");
        filter.mo66657b("/open/flow/fullscreen", "/open/flow/bottom-sheet", "/close/flow", "/open/screen/add", "/open/screen/replace", "/close/screen", "/backTo/screen", "/backTo/root");
        return Unit.INSTANCE;
    }

    /* renamed from: q */
    public static final C10826b m20499q(Map map, MixerCoordinator mixerCoordinator, Bundle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AerMixerBottomSheetFragment.INSTANCE.m20637b(mixerCoordinator.m20504j(map), MixerBottomSheetSettings.INSTANCE.m20749a(map));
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
        String path = uri.getPath();
        if (path == null) {
            throw new IllegalArgumentException("Path must not be null");
        }
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.putAll(params);
        HashMap mapM29441c = AbstractC7863e.m29441c(uri.toString());
        if (mapM29441c != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapM29441c.size()));
            for (Map.Entry entry : mapM29441c.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                linkedHashMap.put(key, m20506l((String) value));
            }
            mapCreateMapBuilder.putAll(linkedHashMap);
        }
        Map mapBuild = MapsKt.build(mapCreateMapBuilder);
        switch (path.hashCode()) {
            case -1869277814:
                if (path.equals("/backTo/screen")) {
                    return m20501g(mapBuild, presenter);
                }
                return false;
            case -1764504046:
                if (path.equals("/close/screen")) {
                    return m20503i(presenter);
                }
                return false;
            case -1614145304:
                if (path.equals("/open/flow/bottom-sheet")) {
                    return m20508p(mapBuild, presenter, screenCloseCallback);
                }
                return false;
            case -871594970:
                if (path.equals("/open/flow/fullscreen")) {
                    return m20509r(mapBuild, presenter, screenCloseCallback);
                }
                return false;
            case -704318124:
                if (path.equals("/open/screen/add")) {
                    return m20510s(mapBuild, presenter, screenCloseCallback);
                }
                return false;
            case -699169408:
                if (path.equals("/backTo/root")) {
                    return m20500f(presenter);
                }
                return false;
            case -663666604:
                if (path.equals("/close/flow")) {
                    return m20502h(presenter);
                }
                return false;
            case 989634023:
                if (path.equals("/open/screen/replace")) {
                    return m20511t(mapBuild, presenter, screenCloseCallback);
                }
                return false;
            default:
                return false;
        }
    }

    /* renamed from: f */
    public final boolean m20500f(InterfaceC5141d presenter) {
        presenter.mo20997f();
        return true;
    }

    /* renamed from: g */
    public final boolean m20501g(Map params, InterfaceC5141d presenter) {
        String strM20507o = m20507o(params);
        if (strM20507o == null) {
            return false;
        }
        presenter.mo20994c(strM20507o);
        return true;
    }

    /* renamed from: h */
    public final boolean m20502h(InterfaceC5141d presenter) {
        if (presenter.mo21004m()) {
            return true;
        }
        presenter.mo21005n();
        return true;
    }

    /* renamed from: i */
    public final boolean m20503i(InterfaceC5141d presenter) {
        presenter.mo20995d();
        return true;
    }

    /* renamed from: j */
    public final MixerArgs m20504j(Map params) {
        return MixerArgs.INSTANCE.m20740d(null, params);
    }

    /* renamed from: k */
    public final AerMixerFragment m20505k(Map params) {
        return AerMixerFragment.Companion.m20700b(AerMixerFragment.INSTANCE, m20504j(params), false, false, 6, null);
    }

    /* renamed from: l */
    public final String m20506l(String str) {
        return URLDecoder.decode(str, Constants.ENCODING);
    }

    /* renamed from: o */
    public final String m20507o(Map map) {
        Object obj = map.get("tag");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            return str;
        }
        Object obj2 = map.get("path");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 != null) {
            return new Regex("^/?mobile-layout/").replace(str2, "");
        }
        return null;
    }

    /* renamed from: p */
    public final boolean m20508p(final Map params, InterfaceC5141d presenter, InterfaceC5178m screenCloseCallback) {
        InterfaceC5141d.b.m21008b(presenter, null, m20507o(params), screenCloseCallback, null, new Function1() { // from class: fg.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MixerCoordinator.m20499q(params, this, (Bundle) obj);
            }
        }, 8, null);
        return true;
    }

    /* renamed from: r */
    public final boolean m20509r(Map params, InterfaceC5141d presenter, InterfaceC5178m screenCloseCallback) {
        presenter.mo20993b(m20505k(params), m20507o(params), screenCloseCallback);
        return true;
    }

    /* renamed from: s */
    public final boolean m20510s(Map params, InterfaceC5141d presenter, InterfaceC5178m screenCloseCallback) {
        presenter.mo21002k(m20505k(params), m20507o(params), screenCloseCallback);
        return true;
    }

    /* renamed from: t */
    public final boolean m20511t(Map params, InterfaceC5141d presenter, InterfaceC5178m screenCloseCallback) {
        presenter.mo21006o(m20505k(params), m20507o(params), screenCloseCallback);
        return true;
    }
}
