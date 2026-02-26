package com.aliexpress.aer.module.onboarding;

import android.net.Uri;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.module.onboarding.OnboardingQueueAppendCoordinator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import p465ol.AbstractC19821a;
import p465ol.AbstractC19824d;
import p465ol.C19823c;
import p518qg.AbstractC20474b;
import p518qg.InterfaceC20473a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;
import s30.C21415i;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/module/onboarding/OnboardingQueueAppendCoordinator;", "Lqg/a;", "Lcom/aliexpress/aer/module/onboarding/a;", "source", "<init>", "(Lcom/aliexpress/aer/module/onboarding/a;)V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "screenCloseCallback", "", "b", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "c", "Lcom/aliexpress/aer/module/onboarding/a;", "Lrg/d;", "d", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "e", "module-onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingQueueAppendCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingQueueAppendCoordinator.kt\ncom/aliexpress/aer/module/onboarding/OnboardingQueueAppendCoordinator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,62:1\n1617#2,9:63\n1869#2:72\n1870#2:74\n1626#2:75\n1252#2,4:78\n1617#2,9:82\n1869#2:91\n1870#2:93\n1626#2:94\n1#3:73\n1#3:92\n1#3:95\n465#4:76\n415#4:77\n*S KotlinDebug\n*F\n+ 1 OnboardingQueueAppendCoordinator.kt\ncom/aliexpress/aer/module/onboarding/OnboardingQueueAppendCoordinator\n*L\n34#1:63,9\n34#1:72\n34#1:74\n34#1:75\n40#1:78,4\n49#1:82,9\n49#1:91\n49#1:93\n49#1:94\n34#1:73\n49#1:92\n40#1:76\n40#1:77\n*E\n"})
/* loaded from: classes4.dex */
public final class OnboardingQueueAppendCoordinator implements InterfaceC20473a {

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC7046a source;

    /* renamed from: d, reason: from kotlin metadata */
    public final List filters;

    public OnboardingQueueAppendCoordinator(InterfaceC7046a source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.filters = AbstractC20474b.m65471a(this, new Function1() { // from class: ol.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OnboardingQueueAppendCoordinator.m26870e((InterfaceC20813e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final Unit m26870e(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: ol.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OnboardingQueueAppendCoordinator.m26871f((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m26871f(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress");
        filter.mo66656a("onboardingQueue");
        filter.mo66657b("append");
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
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        String strM64031a = AbstractC19821a.m64031a(uri, params, "steps");
        if (strM64031a == null) {
            return false;
        }
        JsonArray jsonArrayM71708k = AbstractC22454i.m71708k(AbstractC22443a.f66721d.m71661h(strM64031a));
        ArrayList<String> arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArrayM71708k.iterator();
        while (it.hasNext()) {
            String strMo59971b = AbstractC22454i.m71710m(it.next()).mo59971b();
            if (strMo59971b != null) {
                arrayList.add(strMo59971b);
            }
        }
        String strM64031a2 = AbstractC19821a.m64031a(uri, params, "stepsParams");
        if (strM64031a2 == null || StringsKt.isBlank(strM64031a2)) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            try {
                JsonObject jsonObjectM71709l = AbstractC22454i.m71709l(AbstractC22443a.f66721d.m71661h(strM64031a2));
                mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObjectM71709l.size()));
                for (Object obj : jsonObjectM71709l.entrySet()) {
                    mapEmptyMap.put(((Map.Entry) obj).getKey(), (JsonElement) ((Map.Entry) obj).getValue());
                }
            } catch (Exception e11) {
                C21415i c21415iM68740b = C21415i.m68740b();
                Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
                AbstractC4882b.m20318f(c21415iM68740b, e11, null, 2, null);
                mapEmptyMap = MapsKt.emptyMap();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            AbstractC19824d abstractC19824dMo26880a = this.source.mo26880a(str, presenter, mapEmptyMap.get(str));
            if (abstractC19824dMo26880a != null) {
                arrayList2.add(abstractC19824dMo26880a);
            }
        }
        ArrayList arrayList3 = arrayList2.isEmpty() ? null : arrayList2;
        if (arrayList3 == null) {
            return false;
        }
        C19823c.f58553a.m64037d(arrayList3);
        return true;
    }
}
