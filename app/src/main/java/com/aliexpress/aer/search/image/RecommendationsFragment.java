package com.aliexpress.aer.search.image;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.InterfaceC2770e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.AbstractC4960b;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.search.image.mixer.events.UploadImageResponse;
import com.aliexpress.aer.search.image.result.InterfaceC7445a;
import com.aliexpress.aer.search.image.result.InterfaceC7462r;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonObject;
import p364kf.C17759a;
import p466on.C19836a;
import p466on.C19839d;
import rd0.C20766f;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse;
import ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a;
import va0.AbstractC22443a;
import zd0.C23396b;
import zd0.InterfaceC23395a;

@Metadata(m57990d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0007*\u0001)\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u001b\u0010\u001b\u001a\u00020\u00168VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR'\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010!R\u001a\u0010(\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/RecommendationsFragment;", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment;", "<init>", "()V", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "r6", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder;", "Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;", "region", "", "s6", "(Lcom/aliexpress/aer/search/image/mixer/events/UploadImageResponse$Region;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "t3", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "U0", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "", "Lzd0/a;", "", "V0", "p6", "()Ljava/util/List;", "handlers", "Lcom/aliexpress/aer/core/analytics/h;", "W0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "com/aliexpress/aer/search/image/RecommendationsFragment$d", "X0", "Lcom/aliexpress/aer/search/image/RecommendationsFragment$d;", "templateObserver", "Y0", "a", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRecommendationsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendationsFragment.kt\ncom/aliexpress/aer/search/image/RecommendationsFragment\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,115:1\n23#2,3:116\n1869#3,2:119\n1869#3,2:121\n*S KotlinDebug\n*F\n+ 1 RecommendationsFragment.kt\ncom/aliexpress/aer/search/image/RecommendationsFragment\n*L\n23#1:116,3\n80#1:119,2\n88#1:121,2\n*E\n"})
/* loaded from: classes4.dex */
public final class RecommendationsFragment extends AerMixerFragment {

    /* renamed from: Y0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: U0, reason: from kotlin metadata */
    public final Lazy presenter = LazyKt.lazy(new C7400c(this, this, this));

    /* renamed from: V0, reason: from kotlin metadata */
    public final Lazy handlers = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.search.image.h0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecommendationsFragment.m28199q6(this.f23150a);
        }
    });

    /* renamed from: W0, reason: from kotlin metadata */
    public final C4777h analytics = new C7399b();

    /* renamed from: X0, reason: from kotlin metadata */
    public final C7401d templateObserver = new C7401d();

    /* renamed from: com.aliexpress.aer.search.image.RecommendationsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final RecommendationsFragment m28203a() {
            return new RecommendationsFragment();
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.RecommendationsFragment$b */
    public static final class C7399b extends C4777h {
        public C7399b() {
            super("PhotoSearch");
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.RecommendationsFragment$c */
    public static final class C7400c implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f23073a;

        /* renamed from: b */
        public final /* synthetic */ RecommendationsFragment f23074b;

        public C7400c(Fragment fragment, RecommendationsFragment recommendationsFragment, RecommendationsFragment recommendationsFragment2) {
            this.f23073a = fragment;
            this.f23074b = recommendationsFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            FragmentManager fragmentManagerM9502A2;
            InterfaceC5141d.a aVar = InterfaceC5141d.f17912a;
            Fragment fragment = this.f23073a;
            Fragment fragmentM9640z2 = this.f23074b.m9640z2();
            if (fragmentM9640z2 == null || (fragmentManagerM9502A2 = fragmentM9640z2.m9502A2()) == null) {
                fragmentManagerM9502A2 = this.f23074b.m9502A2();
                Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "getParentFragmentManager(...)");
            }
            Fragment fragmentM9640z22 = this.f23074b.m9640z2();
            return PresenterExtensionsKt.m20978d(aVar, fragment, fragmentManagerM9502A2, fragmentM9640z22 != null ? fragmentM9640z22.m9623t2() : 0);
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.RecommendationsFragment$d */
    public static final class C7401d implements InterfaceC20943a {
        public C7401d() {
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: a */
        public void mo15927a(C20919c c20919c) {
            InterfaceC20943a.a.m67170d(this, c20919c);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: b */
        public void mo15928b(C20919c source) {
            Intrinsics.checkNotNullParameter(source, "source");
            WidgetResponse widgetResponseM67013h = source.m66998a().getLayout().m67013h();
            if (widgetResponseM67013h == null) {
                return;
            }
            if (C17759a.m57808F0()) {
                JsonObject props = widgetResponseM67013h.getProps();
                if (props != null) {
                    InterfaceC2770e interfaceC2770eM9640z2 = RecommendationsFragment.this.m9640z2();
                    Intrinsics.checkNotNull(interfaceC2770eM9640z2, "null cannot be cast to non-null type com.aliexpress.aer.search.image.result.PropsResult");
                    ((InterfaceC7445a) interfaceC2770eM9640z2).mo28285O1(props);
                    return;
                }
                return;
            }
            JsonObject props2 = widgetResponseM67013h.getProps();
            if (props2 != null) {
                LayoutInflater.Factory factoryM9613p4 = RecommendationsFragment.this.m9613p4();
                Intrinsics.checkNotNull(factoryM9613p4, "null cannot be cast to non-null type com.aliexpress.aer.search.image.result.PropsResult");
                ((InterfaceC7445a) factoryM9613p4).mo28285O1(props2);
            }
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: c */
        public void mo15929c(MixerResponseBody mixerResponseBody) {
            InterfaceC20943a.a.m67168b(this, mixerResponseBody);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: d */
        public void mo15930d(Integer num, String str) {
            InterfaceC20943a.a.m67169c(this, num, str);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: e */
        public void mo15931e(C20919c c20919c) {
            InterfaceC20943a.a.m67171e(this, c20919c);
        }

        @Override // ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a
        /* renamed from: f */
        public void mo15932f(Integer num, String str) {
            InterfaceC20943a.a.m67167a(this, num, str);
        }
    }

    public RecommendationsFragment() {
        Bundle bundle = new Bundle();
        AbstractC4960b.m20546c(bundle, m28200r6().m20722b());
        m9642z4(bundle);
    }

    /* renamed from: q6 */
    public static final List m28199q6(RecommendationsFragment recommendationsFragment) {
        if (C17759a.m57808F0()) {
            InterfaceC2770e interfaceC2770eM9640z2 = recommendationsFragment.m9640z2();
            Intrinsics.checkNotNull(interfaceC2770eM9640z2, "null cannot be cast to non-null type com.aliexpress.aer.search.image.result.UploadImageResult");
            C19839d c19839d = new C19839d(new RecommendationsFragment$handlers$2$1((InterfaceC7462r) interfaceC2770eM9640z2), null, 2, null);
            InterfaceC2770e interfaceC2770eM9640z22 = recommendationsFragment.m9640z2();
            Intrinsics.checkNotNull(interfaceC2770eM9640z22, "null cannot be cast to non-null type com.aliexpress.aer.search.image.AdultProductHandler");
            return CollectionsKt.listOf((Object[]) new InterfaceC23395a[]{c19839d, new C19836a(new RecommendationsFragment$handlers$2$2((InterfaceC7419h) interfaceC2770eM9640z22))});
        }
        LayoutInflater.Factory factoryM9613p4 = recommendationsFragment.m9613p4();
        Intrinsics.checkNotNull(factoryM9613p4, "null cannot be cast to non-null type com.aliexpress.aer.search.image.result.UploadImageResult");
        C19839d c19839d2 = new C19839d(new RecommendationsFragment$handlers$2$3((InterfaceC7462r) factoryM9613p4), null, 2, null);
        LayoutInflater.Factory factoryM9613p42 = recommendationsFragment.m9613p4();
        Intrinsics.checkNotNull(factoryM9613p42, "null cannot be cast to non-null type com.aliexpress.aer.search.image.AdultProductHandler");
        return CollectionsKt.listOf((Object[]) new InterfaceC23395a[]{c19839d2, new C19836a(new RecommendationsFragment$handlers$2$4((InterfaceC7419h) factoryM9613p42))});
    }

    /* renamed from: r6 */
    private final MixerArgs.Builder m28200r6() {
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/searchbyphoto/app");
        builder.m20727h(new MixerArgs.Builder.C4989a("SearchByPhoto", false));
        return builder;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j
    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        C23396b c23396bM67121z0 = mo20682Q5().m67121z0();
        Iterator it = m28201p6().iterator();
        while (it.hasNext()) {
            C23396b.m74046i(c23396bM67121z0, (InterfaceC23395a) it.next(), false, false, 6, null);
        }
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        C20766f.f61365a.m66502f(this);
        mo20682Q5().m67114r0(this.templateObserver);
    }

    /* renamed from: p6 */
    public final List m28201p6() {
        return (List) this.handlers.getValue();
    }

    /* renamed from: s6 */
    public final void m28202s6(UploadImageResponse.Region region) {
        Intrinsics.checkNotNullParameter(region, "region");
        C23396b.m74045g(mo20682Q5().m67121z0(), "searchImage.reload", AbstractC22443a.f66721d.m71658e(UploadImageResponse.Region.INSTANCE.serializer(), region), null, 4, null);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        super.mo9624t3();
        mo20682Q5().m67099R0(this.templateObserver);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        C23396b c23396bM67121z0 = mo20682Q5().m67121z0();
        Iterator it = m28201p6().iterator();
        while (it.hasNext()) {
            c23396bM67121z0.m74053j((InterfaceC23395a) it.next());
        }
        super.mo792v3();
    }
}
