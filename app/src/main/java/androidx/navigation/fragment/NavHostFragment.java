package androidx.navigation.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.AbstractC2268w;
import androidx.navigation.C2256k;
import androidx.navigation.C2264s;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.Navigator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(m57990d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0015¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0016H\u0015¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\"\u0010#J)\u0010&\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\nH\u0017¢\u0006\u0004\b)\u0010\rJ\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004R\u001b\u0010\u000f\u001a\u00020\u000e8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, m57991d2 = {"Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/fragment/app/Fragment;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "l3", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroidx/navigation/k;", "navHostController", "S4", "(Landroidx/navigation/k;)V", "Landroidx/navigation/NavController;", "navController", "R4", "(Landroidx/navigation/NavController;)V", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/FragmentNavigator$c;", "O4", "()Landroidx/navigation/Navigator;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/util/AttributeSet;", "attrs", "A3", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V", "outState", "J3", "v3", "t0", "Lkotlin/Lazy;", "Q4", "()Landroidx/navigation/k;", "u0", "Landroid/view/View;", "viewParent", "", "v0", "I", "graphId", "", "w0", "Z", "defaultNavHost", "P4", "()I", "containerId", "x0", "a", "navigation-fragment_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNavHostFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavHostFragment.kt\nandroidx/navigation/fragment/NavHostFragment\n+ 2 NavigatorProvider.kt\nandroidx/navigation/NavigatorProviderKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n*L\n1#1,407:1\n181#2,2:408\n1#3:410\n232#4,3:411\n232#4,3:414\n*S KotlinDebug\n*F\n+ 1 NavHostFragment.kt\nandroidx/navigation/fragment/NavHostFragment\n*L\n210#1:408,2\n283#1:411,3\n291#1:414,3\n*E\n"})
/* loaded from: classes3.dex */
public class NavHostFragment extends Fragment {

    /* renamed from: x0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: t0, reason: from kotlin metadata */
    public final Lazy navHostController = LazyKt.lazy(new NavHostFragment$navHostController$2(this));

    /* renamed from: u0, reason: from kotlin metadata */
    public View viewParent;

    /* renamed from: v0, reason: from kotlin metadata */
    public int graphId;

    /* renamed from: w0, reason: from kotlin metadata */
    public boolean defaultNavHost;

    /* renamed from: androidx.navigation.fragment.NavHostFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final NavController m10789a(Fragment fragment) {
            Dialog dialogM9958S4;
            Window window;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            for (Fragment fragmentM9640z2 = fragment; fragmentM9640z2 != null; fragmentM9640z2 = fragmentM9640z2.m9640z2()) {
                if (fragmentM9640z2 instanceof NavHostFragment) {
                    return ((NavHostFragment) fragmentM9640z2).m10786Q4();
                }
                Fragment fragmentM9720K0 = fragmentM9640z2.m9502A2().m9720K0();
                if (fragmentM9720K0 instanceof NavHostFragment) {
                    return ((NavHostFragment) fragmentM9720K0).m10786Q4();
                }
            }
            View viewM9549S2 = fragment.m9549S2();
            if (viewM9549S2 != null) {
                return Navigation.m10720b(viewM9549S2);
            }
            View decorView = null;
            DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k = fragment instanceof DialogInterfaceOnCancelListenerC2066k ? (DialogInterfaceOnCancelListenerC2066k) fragment : null;
            if (dialogInterfaceOnCancelListenerC2066k != null && (dialogM9958S4 = dialogInterfaceOnCancelListenerC2066k.m9958S4()) != null && (window = dialogM9958S4.getWindow()) != null) {
                decorView = window.getDecorView();
            }
            if (decorView != null) {
                return Navigation.m10720b(decorView);
            }
            throw new IllegalStateException("Fragment " + fragment + " does not have a NavController set");
        }

        public Companion() {
        }
    }

    /* renamed from: P4 */
    private final int m10784P4() {
        int iM9623t2 = m9623t2();
        return (iM9623t2 == 0 || iM9623t2 == -1) ? AbstractC2250h.f8188a : iM9623t2;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: A3 */
    public void mo9503A3(Context context, AttributeSet attrs, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        super.mo9503A3(context, attrs, savedInstanceState);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, AbstractC2268w.f8274g);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…yleable.NavHost\n        )");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC2268w.f8275h, 0);
        if (resourceId != 0) {
            this.graphId = resourceId;
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, AbstractC2251i.f8193e);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "context.obtainStyledAttr…tyleable.NavHostFragment)");
        if (typedArrayObtainStyledAttributes2.getBoolean(AbstractC2251i.f8194f, false)) {
            this.defaultNavHost = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.mo9530J3(outState);
        if (this.defaultNavHost) {
            outState.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        Navigation.m10721e(view, m10786Q4());
        if (view.getParent() != null) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            this.viewParent = view2;
            Intrinsics.checkNotNull(view2);
            if (view2.getId() == m9623t2()) {
                View view3 = this.viewParent;
                Intrinsics.checkNotNull(view3);
                Navigation.m10721e(view3, m10786Q4());
            }
        }
    }

    /* renamed from: O4 */
    public Navigator m10785O4() {
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext()");
        FragmentManager childFragmentManager = m9591i2();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        return new FragmentNavigator(contextM9619r4, childFragmentManager, m10784P4());
    }

    /* renamed from: Q4 */
    public final C2256k m10786Q4() {
        return (C2256k) this.navHostController.getValue();
    }

    /* renamed from: R4 */
    public void m10787R4(NavController navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        C2264s c2264sM10587H = navController.m10587H();
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext()");
        FragmentManager childFragmentManager = m9591i2();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        c2264sM10587H.m10910b(new DialogFragmentNavigator(contextM9619r4, childFragmentManager));
        navController.m10587H().m10910b(m10785O4());
    }

    /* renamed from: S4 */
    public void m10788S4(C2256k navHostController) {
        Intrinsics.checkNotNullParameter(navHostController, "navHostController");
        m10787R4(navHostController);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        if (this.defaultNavHost) {
            m9502A2().m9794r().mo9926t(this).mo9919h();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        m10786Q4();
        if (savedInstanceState != null && savedInstanceState.getBoolean("android-support-nav:fragment:defaultHost", false)) {
            this.defaultNavHost = true;
            m9502A2().m9794r().mo9926t(this).mo9919h();
        }
        super.mo791o3(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "inflater.context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(m10784P4());
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        View view = this.viewParent;
        if (view != null && Navigation.m10720b(view) == m10786Q4()) {
            Navigation.m10721e(view, null);
        }
        this.viewParent = null;
    }
}
