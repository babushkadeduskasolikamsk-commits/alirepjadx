package com.aliexpress.aer.module.onboarding;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.module.onboarding.InterfaceC7046a;
import com.aliexpress.aer.module.onboarding.OnboardingQueueInsertCoordinator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p465ol.AbstractC19821a;
import p465ol.AbstractC19824d;
import p465ol.C19823c;
import p518qg.AbstractC20474b;
import p518qg.InterfaceC20473a;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;

@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/module/onboarding/OnboardingQueueInsertCoordinator;", "Lqg/a;", "Lcom/aliexpress/aer/module/onboarding/a;", "source", "<init>", "(Lcom/aliexpress/aer/module/onboarding/a;)V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "screenCloseCallback", "", "b", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "c", "Lcom/aliexpress/aer/module/onboarding/a;", "Lrg/d;", "d", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "e", "module-onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class OnboardingQueueInsertCoordinator implements InterfaceC20473a {

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC7046a source;

    /* renamed from: d, reason: from kotlin metadata */
    public final List filters;

    public OnboardingQueueInsertCoordinator(InterfaceC7046a source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.filters = AbstractC20474b.m65471a(this, new Function1() { // from class: ol.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OnboardingQueueInsertCoordinator.m26878e((InterfaceC20813e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final Unit m26878e(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: ol.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OnboardingQueueInsertCoordinator.m26879f((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final Unit m26879f(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress");
        filter.mo66656a("onboardingQueue");
        filter.mo66657b("insert");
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
        String strM64031a = AbstractC19821a.m64031a(uri, params, "stepKey");
        if (strM64031a == null) {
            return false;
        }
        String strM64031a2 = AbstractC19821a.m64031a(uri, params, "index");
        Integer intOrNull = strM64031a2 != null ? StringsKt.toIntOrNull(strM64031a2) : null;
        AbstractC19824d abstractC19824dM26881a = InterfaceC7046a.a.m26881a(this.source, strM64031a, presenter, null, 4, null);
        if (abstractC19824dM26881a == null) {
            return false;
        }
        if (intOrNull != null) {
            C19823c.f58553a.m64035b(intOrNull.intValue(), abstractC19824dM26881a);
            return true;
        }
        C19823c.f58553a.m64036c(abstractC19824dM26881a);
        return true;
    }
}
