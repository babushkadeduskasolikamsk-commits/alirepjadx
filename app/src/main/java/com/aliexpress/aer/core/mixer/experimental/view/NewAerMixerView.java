package com.aliexpress.aer.core.mixer.experimental.view;

import ag.C0211c;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import be0.C3375a;
import com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel;
import com.aliexpress.aer.core.mixer.experimental.view.components.fusion.C5005a;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.fusion.FusionContext;
import com.google.android.material.bottomsheet.C10826b;
import eg.C14240d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mg.C19166a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p269hg.C15121d;
import p271hi.AbstractC15139c;
import p271hi.AbstractC15144h;
import p271hi.InterfaceC15141e;
import p364kf.C17759a;
import ru.aliexpress.mixer.experimental.MixerView;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/NewAerMixerView;", "Lru/aliexpress/mixer/experimental/MixerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "s", "()Z", "Landroid/view/ViewGroup;", "parent", "g", "(Landroid/view/ViewGroup;)V", "Lcom/aliexpress/aer/core/mixer/experimental/presentation/NewAerMixerViewModel;", "j", "Lcom/aliexpress/aer/core/mixer/experimental/presentation/NewAerMixerViewModel;", "getViewModel", "()Lcom/aliexpress/aer/core/mixer/experimental/presentation/NewAerMixerViewModel;", "setViewModel", "(Lcom/aliexpress/aer/core/mixer/experimental/presentation/NewAerMixerViewModel;)V", "viewModel", "k", "a", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class NewAerMixerView extends MixerView {

    /* renamed from: j, reason: from kotlin metadata */
    public NewAerMixerViewModel viewModel;

    static {
        C3375a c3375a = C3375a.f11905a;
        c3375a.m15186e(new C5005a());
        c3375a.m15185d(new C15121d());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NewAerMixerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public static final boolean m20770t(FragmentActivity fragmentActivity, Fragment fragment) {
        if (C17759a.m57808F0()) {
            List listM9705F0 = fragmentActivity.m9661l1().m9705F0();
            Intrinsics.checkNotNullExpressionValue(listM9705F0, "getFragments(...)");
            boolean zAreEqual = Intrinsics.areEqual(fragment, (Fragment) CollectionsKt.first(listM9705F0));
            InterfaceC5175j interfaceC5175j = fragment instanceof InterfaceC5175j ? (InterfaceC5175j) fragment : null;
            int iM9817z0 = (zAreEqual || interfaceC5175j == null) ? fragmentActivity.m9661l1().m9817z0() : interfaceC5175j.mo20627C0().mo20999h().m20989a().size();
            return iM9817z0 > 1;
        }
        if (!(fragmentActivity instanceof InterfaceC15141e)) {
            return true;
        }
        if (fragment == 0) {
            return false;
        }
        FragmentManager fragmentManagerM9502A2 = fragment.m9502A2();
        return fragmentManagerM9502A2.m9817z0() != 0 || fragmentManagerM9502A2.m9705F0().size() > 1;
    }

    @Override // ru.aliexpress.mixer.experimental.MixerView
    /* renamed from: g */
    public void mo20771g(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C14240d c14240dM50307c = C14240d.m50307c(LayoutInflater.from(parent.getContext()), parent, true);
        Intrinsics.checkNotNullExpressionValue(c14240dM50307c, "inflate(...)");
        FusionContext fusionContextM20919b = AbstractC5099s0.m20919b(this, null, 1, null);
        if (fusionContextM20919b != null) {
            c14240dM50307c.f42065b.setTestIdsGenerationEnabled(C19166a.m61459a());
            c14240dM50307c.f42065b.m32569j(C0211c.f508a.m694a(), fusionContextM20919b);
            c14240dM50307c.f42065b.setVisibility(0);
        }
    }

    @Override // ru.aliexpress.mixer.experimental.MixerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewModel().m20569z1();
    }

    @Override // ru.aliexpress.mixer.experimental.MixerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        getViewModel().m20568y1();
        super.onDetachedFromWindow();
    }

    /* renamed from: s */
    public final boolean m20772s() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityM52870a = AbstractC15139c.m52870a(context);
        FragmentActivity fragmentActivity = activityM52870a instanceof FragmentActivity ? (FragmentActivity) activityM52870a : null;
        if (fragmentActivity == null) {
            return false;
        }
        Fragment fragmentM52881d = AbstractC15144h.m52881d(this);
        if (!C17759a.m57808F0()) {
            return m20770t(fragmentActivity, fragmentM52881d);
        }
        if (fragmentM52881d instanceof C10826b) {
            return true;
        }
        if ((fragmentM52881d != null ? fragmentM52881d.m9640z2() : null) instanceof C10826b) {
            return true;
        }
        return m20770t(fragmentActivity, fragmentM52881d);
    }

    public void setViewModel(@NotNull NewAerMixerViewModel newAerMixerViewModel) {
        Intrinsics.checkNotNullParameter(newAerMixerViewModel, "<set-?>");
        this.viewModel = newAerMixerViewModel;
    }

    public /* synthetic */ NewAerMixerView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    @Override // ru.aliexpress.mixer.experimental.MixerView
    @NotNull
    public NewAerMixerViewModel getViewModel() {
        NewAerMixerViewModel newAerMixerViewModel = this.viewModel;
        if (newAerMixerViewModel != null) {
            return newAerMixerViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NewAerMixerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
