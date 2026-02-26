package com.aliexpress.aer.reviews.list.p083ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.Lifecycle;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel;
import com.aliexpress.aer.core.mixer.experimental.view.C5089n0;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5097r0;
import com.aliexpress.aer.core.mixer.experimental.view.NewAerMixerView;
import com.aliexpress.aer.core.mixer.experimental.view.delegates.SystemBarSavedState;
import com.aliexpress.aer.core.mixer.experimental.view.functions.system.C5063i;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import ge0.C14821c;
import ge0.C14823e;
import kd0.InterfaceC17746e;
import kd0.InterfaceC17752k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import org.jetbrains.annotations.NotNull;
import p219fg.AbstractC14488g;
import p651um.AbstractC22267e;
import p680vm.C22548d;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.viewModel.InterfaceC20943a;
import va0.AbstractC22453h;
import va0.C22471z;
import zm.C23428b;

@Metadata(m57990d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f*\u0001@\b\u0000\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001QB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010*\u001a\u00020'8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u001e\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u001bR\u0014\u0010I\u001a\u00020F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010)R\u0014\u0010M\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010)R\u0016\u0010O\u001a\u0004\u0018\u00010'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010)¨\u0006R"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/list/ui/ReviewsListFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "Lkd0/k;", "Lcom/aliexpress/aer/core/mixer/experimental/view/r0;", "Lcom/aliexpress/aer/core/navigation/presenter/j;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "K3", "L3", "t3", "Lcom/aliexpress/aer/core/mixer/experimental/view/NewAerMixerView;", "h1", "()Lcom/aliexpress/aer/core/mixer/experimental/view/NewAerMixerView;", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "A0", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/analytics/h;", "B0", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "U4", "()Ljava/lang/String;", "localTrackerPageName", "Lcom/aliexpress/aer/core/mixer/experimental/presentation/NewAerMixerViewModel;", "D0", "w5", "()Lcom/aliexpress/aer/core/mixer/experimental/presentation/NewAerMixerViewModel;", "viewModel", "Lvm/d;", "E0", "Lby/kirich1409/viewbindingdelegate/f;", "p5", "()Lvm/d;", "binding", "Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/i;", "F0", "v5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/functions/system/i;", "systemBarChanger", "Lcom/aliexpress/aer/core/mixer/experimental/view/delegates/SystemBarSavedState;", "G0", "u5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/delegates/SystemBarSavedState;", "statusBarState", "com/aliexpress/aer/reviews/list/ui/ReviewsListFragment$c", "H0", "Lcom/aliexpress/aer/reviews/list/ui/ReviewsListFragment$c;", "templateObserver", "q5", "mixerView", "Lkd0/e;", "A1", "()Lkd0/e;", "performanceAnalytics", "s5", "productId", "t5", "productSource", "r5", "previousMixerId", "I0", "a", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nReviewsListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewsListFragment.kt\ncom/aliexpress/aer/reviews/list/ui/ReviewsListFragment\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 3 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 4 FusionMixerViewModel.kt\nru/aliexpress/mixer/experimental/components/fusion/FusionMixerViewModelKt\n+ 5 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,194:1\n15#2,11:195\n68#3,3:206\n130#4,2:209\n29#5,3:211\n*S KotlinDebug\n*F\n+ 1 ReviewsListFragment.kt\ncom/aliexpress/aer/reviews/list/ui/ReviewsListFragment\n*L\n45#1:195,11\n62#1:206,3\n107#1:209,2\n117#1:211,3\n*E\n"})
/* loaded from: classes4.dex */
public final class ReviewsListFragment extends AbstractC4774e implements InterfaceC17752k, InterfaceC5097r0, InterfaceC5175j {

    /* renamed from: A0, reason: from kotlin metadata */
    public final Lazy presenter;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy analytics;

    /* renamed from: C0, reason: from kotlin metadata */
    public final Lazy localTrackerPageName;

    /* renamed from: D0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: E0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy systemBarChanger;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Lazy statusBarState;

    /* renamed from: H0, reason: from kotlin metadata */
    public final C7259c templateObserver;

    /* renamed from: J0 */
    public static final /* synthetic */ KProperty[] f22726J0 = {Reflection.property1(new PropertyReference1Impl(ReviewsListFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/reviews/databinding/FragmentReviewsListBinding;", 0))};

    /* renamed from: I0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.reviews.list.ui.ReviewsListFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ReviewsListFragment m27606a(String productId, String productSource, String str) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(productSource, "productSource");
            ReviewsListFragment reviewsListFragment = new ReviewsListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("productId", productId);
            bundle.putString("productSource", productSource);
            bundle.putString("mixerId", str);
            reviewsListFragment.m9642z4(bundle);
            return reviewsListFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.list.ui.ReviewsListFragment$b */
    public static final class C7258b implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f22735a;

        /* renamed from: b */
        public final /* synthetic */ int f22736b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f22737c;

        public C7258b(Fragment fragment, int i11, Fragment fragment2) {
            this.f22735a = fragment;
            this.f22736b = i11;
            this.f22737c = fragment2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            return PresenterExtensionsKt.m20978d(InterfaceC5141d.f17912a, this.f22735a, this.f22737c.m9502A2(), this.f22736b);
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.list.ui.ReviewsListFragment$c */
    public static final class C7259c implements InterfaceC20943a {
        public C7259c() {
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
            AbstractC4774e.m19931g5(ReviewsListFragment.this, AbstractC14488g.m50989b(new C14823e(source)), false, false, 2, null);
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
            AbstractC4774e.m19931g5(ReviewsListFragment.this, AbstractC14488g.m50989b(new C14821c(num, str)), false, false, 2, null);
        }
    }

    public ReviewsListFragment() {
        super(AbstractC22267e.f66094i);
        this.presenter = LazyKt.lazy(new C7258b(this, 0, this));
        this.analytics = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.list.ui.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewsListFragment.m27594o5();
            }
        });
        this.localTrackerPageName = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.list.ui.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewsListFragment.m27599x5(this.f22741a);
            }
        });
        this.viewModel = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.list.ui.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewsListFragment.m27587A5(this.f22742a);
            }
        });
        this.binding = AbstractC3468e.m15365a(this, new Function1<ReviewsListFragment, C22548d>() { // from class: com.aliexpress.aer.reviews.list.ui.ReviewsListFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22548d invoke(@NotNull ReviewsListFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22548d.m71895a(fragment.m9628u4());
            }
        });
        this.systemBarChanger = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.list.ui.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewsListFragment.m27601z5(this.f22743a);
            }
        });
        this.statusBarState = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.reviews.list.ui.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReviewsListFragment.m27600y5(this.f22744a);
            }
        });
        this.templateObserver = new C7259c();
    }

    /* renamed from: A5 */
    public static final NewAerMixerViewModel m27587A5(ReviewsListFragment reviewsListFragment) {
        return (NewAerMixerViewModel) new C2169q0(reviewsListFragment, new C23428b(reviewsListFragment.m27604s5(), reviewsListFragment.m27605t5())).m10405a(NewAerMixerViewModel.class);
    }

    /* renamed from: o5 */
    public static final C4777h m27594o5() {
        return new C4777h("Reviews");
    }

    /* renamed from: q5 */
    private final NewAerMixerView m27595q5() {
        NewAerMixerView mixerView = m27602p5().f67046b;
        Intrinsics.checkNotNullExpressionValue(mixerView, "mixerView");
        return mixerView;
    }

    /* renamed from: u5 */
    private final SystemBarSavedState m27596u5() {
        return (SystemBarSavedState) this.statusBarState.getValue();
    }

    /* renamed from: v5 */
    private final C5063i m27597v5() {
        return (C5063i) this.systemBarChanger.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public final NewAerMixerViewModel m27598w5() {
        return (NewAerMixerViewModel) this.viewModel.getValue();
    }

    /* renamed from: x5 */
    public static final String m27599x5(ReviewsListFragment reviewsListFragment) {
        return reviewsListFragment.getAnalytics().m19967x();
    }

    /* renamed from: y5 */
    public static final SystemBarSavedState m27600y5(ReviewsListFragment reviewsListFragment) {
        Lifecycle lifecycleMo1133U1 = reviewsListFragment.mo1133U1();
        Intrinsics.checkNotNullExpressionValue(lifecycleMo1133U1, "<get-lifecycle>(...)");
        return new SystemBarSavedState(lifecycleMo1133U1, reviewsListFragment.m27597v5(), reviewsListFragment.m27598w5().m20564r1());
    }

    /* renamed from: z5 */
    public static final C5063i m27601z5(ReviewsListFragment reviewsListFragment) {
        return new C5063i(reviewsListFragment);
    }

    @Override // kd0.InterfaceC17752k
    /* renamed from: A1 */
    public InterfaceC17746e mo20666A1() {
        return m27598w5();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j
    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        super.mo788K3();
        m27598w5().m67093K0();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        super.mo9535L3();
        m27598w5().m67094L0();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new ReviewsListFragment$onViewCreated$1(this, null), 3, null);
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new ReviewsListFragment$onViewCreated$2(this, null), 3, null);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4 */
    public C4777h getAnalytics() {
        return (C4777h) this.analytics.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4 */
    public String getLocalTrackerPageName() {
        return (String) this.localTrackerPageName.getValue();
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5097r0
    /* renamed from: h1 */
    public NewAerMixerView mo20695h1() {
        return m27595q5();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        m27598w5().m67115s0(C5089n0.class, new C5089n0(this, m27598w5(), getAnalytics(), null, 8, null));
        m27598w5().m67114r0(this.templateObserver);
        NewAerMixerViewModel newAerMixerViewModelM27598w5 = m27598w5();
        C22471z c22471z = new C22471z();
        AbstractC22453h.m71697c(c22471z, "mixerId", m27603r5());
        newAerMixerViewModelM27598w5.m67105X0(c22471z.m71745a());
        m27596u5().m20840e(getVisibilityLifecycle());
    }

    /* renamed from: p5 */
    public final C22548d m27602p5() {
        return (C22548d) this.binding.getValue(this, f22726J0[0]);
    }

    /* renamed from: r5 */
    public final String m27603r5() {
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getString("mixerId");
        }
        return null;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C22548d c22548dM71896c = C22548d.m71896c(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(c22548dM71896c, "inflate(...)");
        c22548dM71896c.f67046b.setViewModel(m27598w5());
        FrameLayout root = c22548dM71896c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* renamed from: s5 */
    public final String m27604s5() {
        String string = m9616q4().getString("productId");
        Intrinsics.checkNotNull(string);
        return string;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        super.mo9624t3();
        m27598w5().m67099R0(this.templateObserver);
    }

    /* renamed from: t5 */
    public final String m27605t5() {
        String string = m9616q4().getString("productSource");
        Intrinsics.checkNotNull(string);
        return string;
    }
}
