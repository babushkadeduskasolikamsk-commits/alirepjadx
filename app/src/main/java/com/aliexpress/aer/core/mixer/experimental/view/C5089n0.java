package com.aliexpress.aer.core.mixer.experimental.view;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC2167p0;
import ca0.InterfaceC3638b;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.core.analytics.UnifiedBusinessAnalytics;
import com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel;
import com.aliexpress.aer.core.mixer.experimental.view.components.fusion.FusionDeepLinkHandlerImpl;
import com.aliexpress.aer.core.mixer.experimental.view.functions.AuthorizationServiceImpl;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5034i;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5039n;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5041p;
import com.aliexpress.aer.core.mixer.experimental.view.functions.C5070z;
import com.aliexpress.aer.core.mixer.experimental.view.modules.Debounce;
import com.fusion.FusionContext;
import com.fusion.functions.InterfaceC8684c;
import fusion.biz.common.InterfaceC14551a;
import fusion.biz.common.authorization.InterfaceC14552a;
import java.util.List;
import k90.AbstractC17708a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import n90.InterfaceC19408a;
import ne0.AbstractC19433b;
import p157dg.C14035a;
import p269hg.C15118a;
import ru.aliexpress.mixer.experimental.InterfaceC20927e;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.n0 */
/* loaded from: classes.dex */
public final class C5089n0 implements InterfaceC20927e {

    /* renamed from: a */
    public final Fragment f17844a;

    /* renamed from: b */
    public final NewAerMixerViewModel f17845b;

    /* renamed from: c */
    public final C4777h f17846c;

    /* renamed from: d */
    public final List f17847d;

    public C5089n0(Fragment fragment, NewAerMixerViewModel viewModel, C4777h analytics, List nativeFunctions) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(nativeFunctions, "nativeFunctions");
        this.f17844a = fragment;
        this.f17845b = viewModel;
        this.f17846c = analytics;
        this.f17847d = nativeFunctions;
    }

    @Override // ru.aliexpress.mixer.experimental.InterfaceC20927e
    /* renamed from: a */
    public void mo20570a(FusionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.mo32420l().clearAll();
        context.mo32420l().mo32891c(this.f17847d);
        AbstractC17708a.m57666b(context, new C15118a(new UnifiedBusinessAnalytics(this.f17846c)));
        Object objMo32426r = context.mo32426r(Reflection.getOrCreateKotlinClass(Debounce.class));
        Debounce debounce = objMo32426r != null ? (Debounce) objMo32426r : null;
        if (debounce == null) {
            debounce = new Debounce();
            context.mo32423o(Reflection.getOrCreateKotlinClass(Debounce.class), debounce);
        }
        context.mo32420l().mo32891c(CollectionsKt.listOf((Object[]) new InterfaceC8684c[]{new C5041p(AbstractC2167p0.m10401a(this.f17845b), debounce), new C5039n(debounce)}));
        FragmentActivity fragmentActivityM9613p4 = this.f17844a.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        context.mo32413d(Reflection.getOrCreateKotlinClass(InterfaceC14551a.class), new C5034i(fragmentActivityM9613p4));
        FragmentActivity fragmentActivityM9613p42 = this.f17844a.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p42, "requireActivity(...)");
        context.mo32413d(Reflection.getOrCreateKotlinClass(InterfaceC14552a.class), new AuthorizationServiceImpl(fragmentActivityM9613p42));
        FragmentActivity fragmentActivityM9613p43 = this.f17844a.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p43, "requireActivity(...)");
        context.mo32413d(Reflection.getOrCreateKotlinClass(InterfaceC3638b.class), new C5070z(fragmentActivityM9613p43));
        AbstractC19433b.m62335d(context, new FusionDeepLinkHandlerImpl(this.f17844a, this.f17845b.getPageName(), context.mo32416g()));
        context.mo32413d(Reflection.getOrCreateKotlinClass(InterfaceC19408a.class), C14035a.f41579a);
    }

    public /* synthetic */ C5089n0(Fragment fragment, NewAerMixerViewModel newAerMixerViewModel, C4777h c4777h, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragment, newAerMixerViewModel, c4777h, (i11 & 8) != 0 ? CollectionsKt.emptyList() : list);
    }
}
