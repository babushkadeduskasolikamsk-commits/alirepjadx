package com.aliexpress.aer.login.p077ui.snsList;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C2169q0;
import com.aliexpress.aer.login.p077ui.snsList.SummerFrameLayout;
import com.aliexpress.aer.login.p077ui.social.InterfaceC6767n;
import com.aliexpress.aer.login.tools.LoginMethod;
import com.p125uc.webview.export.extension.UCCore;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p301ik.InterfaceC15406a;
import p417mj.AbstractC19185b;
import p649uj.AbstractC22255g;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010'RA\u00102\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00100)¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00100)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u0010;\u001a\u0002032\u0006\u00104\u001a\u0002038V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R7\u0010A\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b<\u00106\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006B"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/snsList/SnsListHorizontalView;", "Lcom/aliexpress/aer/login/ui/snsList/SummerFrameLayout;", "Lcom/aliexpress/aer/login/ui/snsList/k;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/aliexpress/aer/login/tools/LoginMethod$Social;", "snsConfig", "Lcom/aliexpress/aer/login/ui/social/n;", "listener", "", "G", "(Ljava/util/List;Lcom/aliexpress/aer/login/ui/social/n;)V", "social", "L", "(Lcom/aliexpress/aer/login/tools/LoginMethod$Social;)V", "Lik/b;", "c", "Lkotlin/Lazy;", "getNavigator", "()Lik/b;", "navigator", "Landroidx/recyclerview/widget/RecyclerView;", "d", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Landroid/view/View;", "e", "Landroid/view/View;", UCCore.EVENT_PROGRESS, "Lcom/aliexpress/aer/login/ui/snsList/SnsListHorizontalViewModel;", "f", "getViewModel", "()Lcom/aliexpress/aer/login/ui/snsList/SnsListHorizontalViewModel;", "viewModel", "Lkotlin/Function1;", "Lik/a;", "Lkotlin/ParameterName;", "name", "command", "g", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "", "<set-?>", "h", "Lsummer/c;", "p", "()Z", "setLoading", "(Z)V", "isLoading", "i", "getSnsList", "()Ljava/util/List;", "setSnsList", "(Ljava/util/List;)V", "snsList", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nSnsListHorizontalView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnsListHorizontalView.kt\ncom/aliexpress/aer/login/ui/snsList/SnsListHorizontalView\n+ 2 ViewViewModelLazy.kt\ncom/aliexpress/aer/login/ui/snsList/ViewViewModelLazyKt\n*L\n1#1,69:1\n13#2,11:70\n*S KotlinDebug\n*F\n+ 1 SnsListHorizontalView.kt\ncom/aliexpress/aer/login/ui/snsList/SnsListHorizontalView\n*L\n39#1:70,11\n*E\n"})
/* loaded from: classes4.dex */
public final class SnsListHorizontalView extends SummerFrameLayout implements InterfaceC6686k {

    /* renamed from: j */
    public static final /* synthetic */ KProperty[] f21412j = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(SnsListHorizontalView.class, "isLoading", "isLoading()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(SnsListHorizontalView.class, "snsList", "getSnsList()Ljava/util/List;", 0))};

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: d, reason: from kotlin metadata */
    public RecyclerView recycler;

    /* renamed from: e, reason: from kotlin metadata */
    public View progress;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: g, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: h, reason: from kotlin metadata */
    public final C21609c isLoading;

    /* renamed from: i, reason: from kotlin metadata */
    public final C21609c snsList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SnsListHorizontalView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: F */
    public static final Unit m25753F(SnsListHorizontalView snsListHorizontalView, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        command.invoke(snsListHorizontalView.getNavigator());
        return Unit.INSTANCE;
    }

    /* renamed from: H */
    public static final Unit m25754H(SnsListHorizontalView snsListHorizontalView, boolean z11) {
        if (z11) {
            AbstractC22255g.m70901a(snsListHorizontalView.recycler);
            AbstractC22255g.m70904d(snsListHorizontalView.progress);
        } else {
            AbstractC22255g.m70904d(snsListHorizontalView.recycler);
            AbstractC22255g.m70901a(snsListHorizontalView.progress);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: K */
    public static final FragmentActivity m25755K(SnsListHorizontalView snsListHorizontalView) {
        Activity activityM61493a = AbstractC19185b.m61493a(snsListHorizontalView);
        Intrinsics.checkNotNull(activityM61493a, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) activityM61493a;
    }

    /* renamed from: M */
    public static final Unit m25756M(final SnsListHorizontalView snsListHorizontalView, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        snsListHorizontalView.recycler.setAdapter(new C6677b(snsListHorizontalView.getSnsList(), new Function1() { // from class: com.aliexpress.aer.login.ui.snsList.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnsListHorizontalView.m25757N(this.f21439a, (LoginMethod.Social) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    /* renamed from: N */
    public static final Unit m25757N(SnsListHorizontalView snsListHorizontalView, LoginMethod.Social it) {
        Intrinsics.checkNotNullParameter(it, "it");
        snsListHorizontalView.m25763L(it);
        return Unit.INSTANCE;
    }

    /* renamed from: O */
    public static final C2169q0.b m25758O() {
        return new C6689n();
    }

    private final C15407b getNavigator() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: G */
    public final void m25762G(List snsConfig, InterfaceC6767n listener) {
        Intrinsics.checkNotNullParameter(snsConfig, "snsConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        getViewModel().m25767d0(snsConfig, listener);
    }

    /* renamed from: L */
    public final void m25763L(LoginMethod.Social social) {
        getViewModel().m25768e0(social);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    @NotNull
    public Function1<Function1<? super InterfaceC15406a, Unit>, Unit> getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.login.p077ui.snsList.InterfaceC6686k
    @NotNull
    public List<LoginMethod.Social> getSnsList() {
        return (List) this.snsList.getValue(this, f21412j[1]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    /* renamed from: p */
    public boolean mo19547p() {
        return ((Boolean) this.isLoading.getValue(this, f21412j[0])).booleanValue();
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5308f
    public void setLoading(boolean z11) {
        this.isLoading.setValue(this, f21412j[0], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.login.p077ui.snsList.InterfaceC6686k
    public void setSnsList(@NotNull List<? extends LoginMethod.Social> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.snsList.setValue(this, f21412j[1], list);
    }

    public /* synthetic */ SnsListHorizontalView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    @Override // com.aliexpress.aer.login.p077ui.snsList.SummerFrameLayout
    @NotNull
    public SnsListHorizontalViewModel getViewModel() {
        return (SnsListHorizontalViewModel) this.viewModel.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SnsListHorizontalView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.snsList.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SnsListHorizontalView.m25755K(this.f21435a);
            }
        });
        LayoutInflater.from(context).inflate(AbstractC23181c.f68997K, (ViewGroup) this, true);
        View viewFindViewById = findViewById(AbstractC23180b.f68896T0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recycler = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(AbstractC23180b.f68890Q0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.progress = viewFindViewById2;
        this.recycler.setLayoutManager(new GridLayoutManager(context, 4));
        this.viewModel = AbstractC6694s.m25783a(Reflection.getOrCreateKotlinClass(SnsListHorizontalViewModel.class), new C6693r(new C6692q(this)), new Function0() { // from class: com.aliexpress.aer.login.ui.snsList.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SnsListHorizontalView.m25758O();
            }
        });
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.snsList.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnsListHorizontalView.m25753F(this.f21436a, (Function1) obj);
            }
        };
        SummerFrameLayout.Companion c6674a = SummerFrameLayout.INSTANCE;
        this.isLoading = c6674a.m25773a(new Function1() { // from class: com.aliexpress.aer.login.ui.snsList.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnsListHorizontalView.m25754H(this.f21437a, ((Boolean) obj).booleanValue());
            }
        });
        this.snsList = c6674a.m25773a(new Function1() { // from class: com.aliexpress.aer.login.ui.snsList.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnsListHorizontalView.m25756M(this.f21438a, (List) obj);
            }
        });
    }
}
