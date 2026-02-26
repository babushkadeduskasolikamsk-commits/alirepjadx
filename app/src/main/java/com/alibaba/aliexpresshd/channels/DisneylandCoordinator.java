package com.alibaba.aliexpresshd.channels;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpresshd.channels.DisneylandCoordinator;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.core.utils.C5294f;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nd0.InterfaceC19430a;
import p518qg.AbstractC20474b;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R(\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00170\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001c¨\u0006!"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/channels/DisneylandCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "Lnd0/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "e", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "defaultOpenType", "h", "defaultBackstackTag", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "g", "Ljava/util/List;", "c", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "a", "filters", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class DisneylandCoordinator extends SimpleScreenCoordinator implements InterfaceC19430a {

    /* renamed from: e, reason: from kotlin metadata */
    public final String defaultOpenType = "fullscreen_migration";

    /* renamed from: f, reason: from kotlin metadata */
    public final String defaultBackstackTag = "disneyland";

    /* renamed from: g, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(RealMainActivity.class);

    /* renamed from: n */
    public static final Unit m17423n(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: o8.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneylandCoordinator.m17424o((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: o */
    public static final Unit m17424o(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("aliexpress.ru");
        filter.mo66657b("/sales");
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: a */
    public List getFilters() {
        return AbstractC20474b.m65471a(this, new Function1() { // from class: o8.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneylandCoordinator.m17423n((InterfaceC20813e) obj);
            }
        });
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
        AerMixerFragment.Companion companion = AerMixerFragment.INSTANCE;
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21551d().m21517b());
        builder.m20727h(new MixerArgs.Builder.C4989a("Disneyland", true));
        builder.m20732m("https://aliexpress.ru/sales");
        return AerMixerFragment.Companion.m20700b(companion, builder.m20722b(), false, false, 6, null);
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: h, reason: from getter */
    public String getDefaultBackstackTag() {
        return this.defaultBackstackTag;
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: j, reason: from getter */
    public String getDefaultOpenType() {
        return this.defaultOpenType;
    }
}
