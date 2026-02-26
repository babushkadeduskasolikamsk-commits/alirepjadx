package com.aliexpress.aer.core.mixer.experimental.view;

import ag.AbstractC0214f;
import ag.AbstractC0215g;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Outline;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.AbstractC1585c;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC2180w;
import androidx.view.InterfaceC2178v;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.DialogC10825a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18431j;
import p364kf.C17759a;
import p365kj.AbstractC17780d;
import p365kj.AbstractC17782f;
import p598s2.C21374c;
import p649uj.AbstractC22255g;
import rd0.InterfaceC20767g;
import ru.aliexpress.mixer.experimental.MixerView;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;
import sj.C21572q;
import zd0.C23396b;

@Metadata(m57990d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 `2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001aB\u001b\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010#J!\u0010%\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0010H\u0016¢\u0006\u0004\b1\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010?\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010B\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b@\u0010<\u001a\u0004\bA\u0010>R\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020G8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bH\u00107\u001a\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0016\u0010R\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010<R\u001b\u0010U\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u00107\u001a\u0004\bT\u0010>R\u001d\u0010Z\u001a\u0004\u0018\u00010V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u00107\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u00107\u001a\u0004\b]\u0010^¨\u0006b"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetFragment;", "Lsj/q;", "Lcom/aliexpress/aer/core/mixer/experimental/view/q0;", "Lrd0/g;", "", "bottomSheetLayout", "", "isScrollable", "<init>", "(IZ)V", "Landroid/view/View;", "view", "Landroidx/fragment/app/FragmentContainerView;", "fragmentContainer", "", "heightRatio", "", "W5", "(Landroid/view/View;Landroidx/fragment/app/FragmentContainerView;D)V", "j6", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "V4", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onCancel", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lru/aliexpress/mixer/experimental/MixerView;", "mixerView", "f6", "(Lru/aliexpress/mixer/experimental/MixerView;)V", "e6", "isHandled", "G", "(Z)V", "i3", "(Landroid/os/Bundle;)V", "v3", "()V", "Z0", "I", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "a1", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "b1", "Z", "p5", "()Z", "openExpanded", "c1", "getShowAnchor", "showAnchor", "Lru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel;", "d1", "Lru/aliexpress/mixer/experimental/viewModel/NewMixerViewModel;", "childMixerViewModel", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "e1", "z0", "()Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "mixerNavigationController", "f1", "Landroid/view/View;", "spacer", "g1", "root", "h1", "isInsetsHandled", "i1", "T5", "hasToolbar", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "j1", "U5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "mixerArgs", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerBottomSheetSettings;", "k1", "V5", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerBottomSheetSettings;", "settings", "l1", "a", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerMixerBottomSheetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerMixerBottomSheetFragment.kt\ncom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetFragment\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,304:1\n274#1:330\n274#1:332\n18#2,8:305\n329#3,4:313\n315#3:317\n329#3,4:318\n316#3:322\n315#3:323\n329#3,4:324\n316#3:328\n162#3,8:334\n162#3,8:342\n1#4:329\n1#4:331\n1#4:333\n*S KotlinDebug\n*F\n+ 1 AerMixerBottomSheetFragment.kt\ncom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetFragment\n*L\n78#1:330\n82#1:332\n44#1:305,8\n228#1:313,4\n232#1:317\n232#1:318,4\n232#1:322\n235#1:323\n235#1:324,4\n235#1:328\n250#1:334,8\n254#1:342,8\n78#1:331\n82#1:333\n*E\n"})
/* loaded from: classes.dex */
public class AerMixerBottomSheetFragment extends C21572q implements InterfaceC5095q0, InterfaceC20767g {

    /* renamed from: l1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: Z0, reason: from kotlin metadata */
    public final int bottomSheetLayout;

    /* renamed from: a1, reason: from kotlin metadata */
    public final Lazy presenter;

    /* renamed from: b1, reason: from kotlin metadata */
    public final boolean openExpanded;

    /* renamed from: c1, reason: from kotlin metadata */
    public final boolean showAnchor;

    /* renamed from: d1, reason: from kotlin metadata */
    public NewMixerViewModel childMixerViewModel;

    /* renamed from: e1, reason: from kotlin metadata */
    public final Lazy mixerNavigationController;

    /* renamed from: f1, reason: from kotlin metadata */
    public View spacer;

    /* renamed from: g1, reason: from kotlin metadata */
    public View root;

    /* renamed from: h1, reason: from kotlin metadata */
    public boolean isInsetsHandled;

    /* renamed from: i1, reason: from kotlin metadata */
    public final Lazy hasToolbar;

    /* renamed from: j1, reason: from kotlin metadata */
    public final Lazy mixerArgs;

    /* renamed from: k1, reason: from kotlin metadata */
    public final Lazy settings;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Bundle m20636a(MixerArgs mixerArgs, MixerBottomSheetSettings mixerBottomSheetSettings) {
            Bundle bundle = new Bundle();
            if (mixerArgs != null) {
                bundle.putParcelable("args_key", mixerArgs);
            }
            if (mixerBottomSheetSettings != null) {
                bundle.putParcelable("settings_key", mixerBottomSheetSettings);
            }
            return bundle;
        }

        /* renamed from: b */
        public final AerMixerBottomSheetFragment m20637b(MixerArgs mixerArgs, MixerBottomSheetSettings mixerBottomSheetSettings) {
            AerMixerBottomSheetFragment aerMixerBottomSheetFragment = new AerMixerBottomSheetFragment(0, 0 == true ? 1 : 0, 3, null);
            aerMixerBottomSheetFragment.m9642z4(m20636a(mixerArgs, mixerBottomSheetSettings));
            return aerMixerBottomSheetFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment$b */
    public static final class C4977b extends ViewOutlineProvider {

        /* renamed from: a */
        public final /* synthetic */ int f17608a;

        public C4977b(int i11) {
            this.f17608a = i11;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (outline != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                int i11 = this.f17608a;
                outline.setRoundRect(0, 0, width, height + i11, i11);
            }
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment$c */
    /* loaded from: classes4.dex */
    public static final class C4978c implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f17609a;

        /* renamed from: b */
        public final /* synthetic */ int f17610b;

        /* renamed from: c */
        public final /* synthetic */ AerMixerBottomSheetFragment f17611c;

        public C4978c(Fragment fragment, int i11, AerMixerBottomSheetFragment aerMixerBottomSheetFragment) {
            this.f17609a = fragment;
            this.f17610b = i11;
            this.f17611c = aerMixerBottomSheetFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            InterfaceC5141d.a aVar = InterfaceC5141d.f17912a;
            Fragment fragment = this.f17609a;
            FragmentManager fragmentManagerM9591i2 = this.f17611c.m9591i2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9591i2, "getChildFragmentManager(...)");
            return PresenterExtensionsKt.m20978d(aVar, fragment, fragmentManagerM9591i2, this.f17610b);
        }
    }

    public AerMixerBottomSheetFragment() {
        this(0, 0 == true ? 1 : 0, 3, null);
    }

    /* renamed from: V5 */
    private final MixerBottomSheetSettings m20615V5() {
        return (MixerBottomSheetSettings) this.settings.getValue();
    }

    /* renamed from: X5 */
    public static final boolean m20616X5(AerMixerBottomSheetFragment aerMixerBottomSheetFragment) {
        return aerMixerBottomSheetFragment.m20615V5().getHasToolbar();
    }

    /* renamed from: Y5 */
    public static final MixerArgs m20617Y5(AerMixerBottomSheetFragment aerMixerBottomSheetFragment) {
        Bundle bundleM9588h2 = aerMixerBottomSheetFragment.m9588h2();
        if (bundleM9588h2 != null) {
            return (MixerArgs) AbstractC1585c.m7062b(bundleM9588h2, "args_key", MixerArgs.class);
        }
        return null;
    }

    /* renamed from: Z5 */
    public static final MixerNavigationControllerImpl m20618Z5(final AerMixerBottomSheetFragment aerMixerBottomSheetFragment) {
        FragmentActivity fragmentActivityM9613p4 = aerMixerBottomSheetFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return new MixerNavigationControllerImpl(fragmentActivityM9613p4, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerBottomSheetFragment.m20619a6(this.f17837a);
            }
        }, new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.view.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerMixerBottomSheetFragment.m20620b6((MixerArgs) obj);
            }
        }, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerBottomSheetFragment.m20621c6(this.f17838a);
            }
        }, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerBottomSheetFragment.m20622d6();
            }
        });
    }

    /* renamed from: a6 */
    public static final FragmentManager m20619a6(AerMixerBottomSheetFragment aerMixerBottomSheetFragment) {
        return aerMixerBottomSheetFragment.m9591i2();
    }

    /* renamed from: b6 */
    public static final AerMixerFragment m20620b6(MixerArgs args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return AerMixerFragment.INSTANCE.m20701a(args, true, true);
    }

    /* renamed from: c6 */
    public static final C23396b m20621c6(AerMixerBottomSheetFragment aerMixerBottomSheetFragment) {
        NewMixerViewModel newMixerViewModel = aerMixerBottomSheetFragment.childMixerViewModel;
        if (newMixerViewModel != null) {
            return newMixerViewModel.m67121z0();
        }
        return null;
    }

    /* renamed from: d6 */
    public static final Integer m20622d6() {
        return Integer.valueOf(AbstractC0214f.f516a);
    }

    /* renamed from: g6 */
    public static final void m20623g6(AerMixerBottomSheetFragment aerMixerBottomSheetFragment, View view) {
        if (C17759a.m57808F0()) {
            aerMixerBottomSheetFragment.mo20627C0().mo20995d();
        } else {
            aerMixerBottomSheetFragment.mo17727z0().mo20761g();
        }
    }

    /* renamed from: h6 */
    public static final void m20624h6(AerMixerBottomSheetFragment aerMixerBottomSheetFragment, View view) {
        if (C17759a.m57808F0()) {
            aerMixerBottomSheetFragment.mo20627C0().mo20995d();
        } else {
            aerMixerBottomSheetFragment.mo17727z0().mo20760f();
        }
    }

    /* renamed from: i6 */
    public static final MixerBottomSheetSettings m20625i6(AerMixerBottomSheetFragment aerMixerBottomSheetFragment) {
        MixerBottomSheetSettings mixerBottomSheetSettings;
        Bundle bundleM9588h2 = aerMixerBottomSheetFragment.m9588h2();
        return (bundleM9588h2 == null || (mixerBottomSheetSettings = (MixerBottomSheetSettings) AbstractC1585c.m7062b(bundleM9588h2, "settings_key", MixerBottomSheetSettings.class)) == null) ? new MixerBottomSheetSettings(null, null, false, 7, null) : mixerBottomSheetSettings;
    }

    /* renamed from: k6 */
    public static final WindowInsetsCompat m20626k6(AerMixerBottomSheetFragment aerMixerBottomSheetFragment, View v11, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v11, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        if (aerMixerBottomSheetFragment.isInsetsHandled) {
            v11.setPadding(v11.getPaddingLeft(), v11.getPaddingTop(), v11.getPaddingRight(), 0);
            return insets;
        }
        C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7483g());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        v11.setPadding(v11.getPaddingLeft(), v11.getPaddingTop(), v11.getPaddingRight(), c21374cM7460f.f63319d);
        return new WindowInsetsCompat.C1653b(insets).m7486b(WindowInsetsCompat.Type.m7483g(), C21374c.f63315e).m7485a();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.impl.C5163h, com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j
    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    @Override // rd0.InterfaceC20767g
    /* renamed from: G */
    public void mo20628G(boolean isHandled) {
        this.isInsetsHandled = isHandled;
        ViewCompat.m7296v0(m9628u4());
    }

    @Override // sj.C21572q, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view.findViewById(AbstractC0214f.f516a);
        MixerArgs mixerArgsM20630U5 = m20630U5();
        if (mixerArgsM20630U5 == null) {
            mo9955P4();
            return;
        }
        if (C17759a.m57808F0()) {
            InterfaceC5141d.b.m21010d(mo20627C0(), AerMixerFragment.INSTANCE.m20701a(mixerArgsM20630U5, true, true), null, null, 6, null);
        } else {
            mo17727z0().mo20755a(mixerArgsM20630U5);
        }
        TextView textViewM69196B5 = m69196B5();
        if (textViewM69196B5 != null) {
            textViewM69196B5.setText(m20615V5().getTitle());
        }
        Intrinsics.checkNotNull(fragmentContainerView);
        m20634j6(fragmentContainerView);
        fragmentContainerView.setOutlineProvider(new C4977b(fragmentContainerView.getResources().getDimensionPixelSize(AbstractC17780d.f52800a)));
        fragmentContainerView.setClipToOutline(true);
        Double dM20747b = m20615V5().getHeightRatio();
        if (dM20747b != null) {
            m20631W5(view, fragmentContainerView, dM20747b.doubleValue());
        }
        View view2 = this.spacer;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.mixer.experimental.view.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    AerMixerBottomSheetFragment.m20623g6(this.f17735a, view3);
                }
            });
        }
        ImageView imageViewM69198x5 = m69198x5();
        if (imageViewM69198x5 != null) {
            imageViewM69198x5.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.mixer.experimental.view.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    AerMixerBottomSheetFragment.m20624h6(this.f17741a, view3);
                }
            });
        }
        ImageView imageViewM69199y5 = m69199y5();
        if (imageViewM69199y5 != null) {
            AbstractC22255g.m70903c(imageViewM69199y5, m20629T5());
        }
        ImageView imageViewM69198x52 = m69198x5();
        if (imageViewM69198x52 != null) {
            AbstractC22255g.m70903c(imageViewM69198x52, m20629T5());
        }
        TextView textViewM69196B52 = m69196B5();
        if (textViewM69196B52 != null) {
            AbstractC22255g.m70903c(textViewM69196B52, m20629T5());
        }
        View viewM69200z5 = m69200z5();
        if (viewM69200z5 != null) {
            AbstractC22255g.m70903c(viewM69200z5, m20629T5());
        }
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new AerMixerBottomSheetFragment$onViewCreated$4(this, null), 3, null);
    }

    /* renamed from: T5 */
    public final boolean m20629T5() {
        return ((Boolean) this.hasToolbar.getValue()).booleanValue();
    }

    /* renamed from: U5 */
    public final MixerArgs m20630U5() {
        return (MixerArgs) this.mixerArgs.getValue();
    }

    @Override // sj.AbstractC21559d, com.aliexpress.aer.core.navigation.presenter.impl.C5163h, com.google.android.material.bottomsheet.C10826b, androidx.appcompat.app.C0527n, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle savedInstanceState) {
        DialogC10825a dialogC10825a = new DialogC10825a(m9619r4(), mo9960U4());
        m69165q5(dialogC10825a);
        return dialogC10825a;
    }

    /* renamed from: W5 */
    public final void m20631W5(View view, FragmentContainerView fragmentContainer, double heightRatio) {
        View viewFindViewById = view.findViewById(AbstractC17782f.f52929t);
        Intrinsics.checkNotNull(viewFindViewById);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.C1493b c1493b = (ConstraintLayout.C1493b) layoutParams;
        ((ViewGroup.MarginLayoutParams) c1493b).height = 0;
        c1493b.f5739k = 0;
        viewFindViewById.setLayoutParams(c1493b);
        if (fragmentContainer != null) {
            ViewGroup.LayoutParams layoutParams2 = fragmentContainer.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams2.height = -1;
            fragmentContainer.setLayoutParams(layoutParams2);
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
            if (layoutParams3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams3.height = -1;
            viewGroup.setLayoutParams(layoutParams3);
        }
        View view2 = this.spacer;
        ViewGroup.LayoutParams layoutParams4 = view2 != null ? view2.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams5 = layoutParams4 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams4 : null;
        if (layoutParams5 != null) {
            layoutParams5.weight = (float) (1.0f - heightRatio);
        }
        View view3 = this.root;
        Object layoutParams6 = view3 != null ? view3.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams7 = layoutParams6 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams6 : null;
        if (layoutParams7 != null) {
            layoutParams7.weight = (float) heightRatio;
        }
    }

    /* renamed from: e6 */
    public void m20632e6(MixerView mixerView) {
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
    }

    /* renamed from: f6 */
    public void m20633f6(MixerView mixerView) {
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        this.childMixerViewModel = mixerView.getViewModel();
    }

    @Override // sj.AbstractC21559d, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        super.mo9592i3(savedInstanceState);
        BottomSheetBehavior bottomSheetBehaviorM69163n5 = getBehavior();
        if (bottomSheetBehaviorM69163n5 != null) {
            bottomSheetBehaviorM69163n5.m38179Y0(true);
        }
    }

    /* renamed from: j6 */
    public final void m20634j6(View view) {
        ViewCompat.m7230R0(view, new InterfaceC1706u() { // from class: com.aliexpress.aer.core.mixer.experimental.view.e
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view2, WindowInsetsCompat windowInsetsCompat) {
                return AerMixerBottomSheetFragment.m20626k6(this.f17740a, view2, windowInsetsCompat);
            }
        });
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        if (C17759a.m57808F0()) {
            return;
        }
        mo17727z0().mo20761g();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogC10825a dialogC10825a = dialog instanceof DialogC10825a ? (DialogC10825a) dialog : null;
        if (dialogC10825a == null || dialogC10825a.m38241p().m38212u0() != 5 || C17759a.m57808F0()) {
            return;
        }
        mo17727z0().mo20761g();
    }

    @Override // sj.AbstractC21559d
    /* renamed from: p5, reason: from getter */
    public boolean getOpenExpanded() {
        return this.openExpanded;
    }

    @Override // sj.C21572q, sj.AbstractC21559d, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (m20615V5().getHeightRatio() == null) {
            View viewMo9621s3 = super.mo9621s3(inflater, container, savedInstanceState);
            Intrinsics.checkNotNull(viewMo9621s3);
            return viewMo9621s3;
        }
        LinearLayout linearLayout = new LinearLayout(m9594j2());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View view = new View(linearLayout.getContext());
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, 0));
        this.spacer = view;
        linearLayout.addView(view);
        View viewMo9621s32 = super.mo9621s3(inflater, container, savedInstanceState);
        this.root = viewMo9621s32;
        linearLayout.addView(viewMo9621s32);
        return linearLayout;
    }

    @Override // sj.C21572q, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        this.spacer = null;
        this.root = null;
        super.mo792v3();
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0
    /* renamed from: z0 */
    public InterfaceC5091o0 mo17727z0() {
        return (InterfaceC5091o0) this.mixerNavigationController.getValue();
    }

    public /* synthetic */ AerMixerBottomSheetFragment(int i11, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? AbstractC0215g.f520b : i11, (i12 & 2) != 0 ? false : z11);
    }

    public AerMixerBottomSheetFragment(int i11, boolean z11) {
        super(Integer.valueOf(i11), z11);
        this.bottomSheetLayout = i11;
        this.presenter = LazyKt.lazy(new C4978c(this, AbstractC0214f.f516a, this));
        this.openExpanded = true;
        this.showAnchor = true;
        this.mixerNavigationController = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerBottomSheetFragment.m20618Z5(this.f17833a);
            }
        });
        this.hasToolbar = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AerMixerBottomSheetFragment.m20616X5(this.f17834a));
            }
        });
        this.mixerArgs = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerBottomSheetFragment.m20617Y5(this.f17835a);
            }
        });
        this.settings = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerBottomSheetFragment.m20625i6(this.f17836a);
            }
        });
    }
}
