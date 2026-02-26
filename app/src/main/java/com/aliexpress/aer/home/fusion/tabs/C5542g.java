package com.aliexpress.aer.home.fusion.tabs;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.AbstractC1576a;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC2770e;
import androidx.viewpager2.widget.ViewPager2;
import com.aliexpress.aer.home.fusion.AbstractC5504b;
import com.aliexpress.aer.home.fusion.InterfaceC5505c;
import com.aliexpress.aer.home.fusion.column.HomeVerticalScrollView;
import com.aliexpress.aer.home.fusion.column.InterfaceC5532y;
import com.fusion.functions.InterfaceC8684c;
import com.google.android.material.tabs.C11066b;
import com.google.android.material.tabs.TabLayout;
import com.p125uc.webview.export.extension.UCExtension;
import fj.AbstractC14504b;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kw.C18797g;
import kw.InterfaceC18801k;
import l90.C18899c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ak.AbstractC0247a;
import p189ej.AbstractC14266a;
import p271hi.AbstractC15144h;
import p271hi.AbstractC15145i;
import p310iw.C16874b;

/* renamed from: com.aliexpress.aer.home.fusion.tabs.g */
/* loaded from: classes.dex */
public final class C5542g extends LinearLayout implements InterfaceC5532y {

    /* renamed from: j */
    public static final a f18958j = new a(null);

    /* renamed from: a */
    public final Lazy f18959a;

    /* renamed from: b */
    public final ViewPager2 f18960b;

    /* renamed from: c */
    public final c f18961c;

    /* renamed from: d */
    public final b f18962d;

    /* renamed from: e */
    public C18899c f18963e;

    /* renamed from: f */
    public Function0 f18964f;

    /* renamed from: g */
    public Function2 f18965g;

    /* renamed from: h */
    public C11066b f18966h;

    /* renamed from: i */
    public C16874b f18967i;

    /* renamed from: com.aliexpress.aer.home.fusion.tabs.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.home.fusion.tabs.g$b */
    public static final class b implements InterfaceC8684c {

        /* renamed from: a */
        public final String f18968a = "currentTabAtHomePage";

        public b() {
        }

        @Override // com.fusion.functions.InterfaceC8684c
        /* renamed from: a */
        public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(uiController, "uiController");
            InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
            C18797g c18797g = interfaceC18801kM32886e instanceof C18797g ? (C18797g) interfaceC18801kM32886e : null;
            if (c18797g == null) {
                return null;
            }
            C5542g.this.f18960b.m13491j((int) c18797g.m60486c(), true);
            return null;
        }

        @Override // com.fusion.functions.InterfaceC8684c
        public String getName() {
            return this.f18968a;
        }
    }

    /* renamed from: com.aliexpress.aer.home.fusion.tabs.g$c */
    public static final class c extends ViewPager2.AbstractC2861i {
        public c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
        /* renamed from: b */
        public void mo13522b(int i11, float f11, int i12) {
            super.mo13522b(i11, f11, i12);
            Function2<Integer, Float, Unit> onPageScrolled = C5542g.this.getOnPageScrolled();
            if (onPageScrolled != null) {
                onPageScrolled.invoke(Integer.valueOf(i11), Float.valueOf(f11));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5542g(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18959a = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.aliexpress.aer.home.fusion.tabs.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5542g.m22330g(context);
            }
        });
        ViewPager2 viewPager2 = new ViewPager2(context);
        viewPager2.setId(AbstractC5504b.f18898a);
        viewPager2.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        viewPager2.setOrientation(0);
        viewPager2.setOffscreenPageLimit(10);
        AbstractC15145i.m52884b(viewPager2, 0, 1, null);
        this.f18960b = viewPager2;
        this.f18961c = new c();
        this.f18962d = new b();
        setOrientation(1);
        setClipChildren(false);
    }

    /* renamed from: f */
    public static final void m22329f(List list, C5542g c5542g, TabLayout.C11061g tab, int i11) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        String str = (String) CollectionsKt.getOrNull(list, i11);
        if (str == null) {
            str = "NoName";
        }
        TextView textView = new TextView(c5542g.getContext());
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setTypeface(AbstractC1576a.m7006h(textView.getContext(), AbstractC0247a.f607b));
        textView.setText(str);
        textView.setTextSize(15.0f);
        textView.setTextColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
        float f11 = 12;
        float f12 = 8;
        textView.setPadding((int) (Resources.getSystem().getDisplayMetrics().density * f11), (int) (Resources.getSystem().getDisplayMetrics().density * f12), (int) (f11 * Resources.getSystem().getDisplayMetrics().density), (int) (f12 * Resources.getSystem().getDisplayMetrics().density));
        tab.m39947m(textView);
        View viewM39939e = tab.m39939e();
        if (viewM39939e != null) {
            Function0 function0 = c5542g.f18964f;
            viewM39939e.setBackground(function0 != null ? (StateListDrawable) function0.invoke() : null);
        }
    }

    /* renamed from: g */
    public static final TabLayout m22330g(Context context) {
        TabLayout tabLayout = new TabLayout(context);
        tabLayout.setTabRippleColor(ColorStateList.valueOf(0));
        tabLayout.setBackgroundColor(-1);
        tabLayout.setSelectedTabIndicatorColor(0);
        tabLayout.setTabGravity(0);
        tabLayout.setTabMode(0);
        tabLayout.m39894P(UCExtension.EXTEND_INPUT_TYPE_MASK, UCExtension.EXTEND_INPUT_TYPE_MASK);
        float f11 = 4;
        AbstractC14266a.m50346b(tabLayout, (int) (Resources.getSystem().getDisplayMetrics().density * f11));
        AbstractC14266a.m50345a(tabLayout, (int) (f11 * Resources.getSystem().getDisplayMetrics().density));
        tabLayout.setClipToPadding(false);
        float f12 = 8;
        tabLayout.setPadding((int) (Resources.getSystem().getDisplayMetrics().density * f12), 0, (int) (f12 * Resources.getSystem().getDisplayMetrics().density), 0);
        return tabLayout;
    }

    private final TabLayout getTabLayout() {
        return (TabLayout) this.f18959a.getValue();
    }

    private static /* synthetic */ void getViewPager$annotations() {
    }

    @Override // com.aliexpress.aer.home.fusion.column.InterfaceC5532y
    /* renamed from: a */
    public void mo22309a() {
        RecyclerView.Adapter adapter;
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        int iMo11122g = adapter.mo11122g();
        for (int i11 = 0; i11 < iMo11122g; i11++) {
            RecyclerView.AbstractC2584z abstractC2584zM11827g0 = recyclerView.m11827g0(i11);
            View view = abstractC2584zM11827g0 != null ? abstractC2584zM11827g0.f9228a : null;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                ViewGroup viewGroupM51049a = AbstractC14504b.m51049a(viewGroup);
                RecyclerView recyclerView2 = viewGroupM51049a instanceof RecyclerView ? (RecyclerView) viewGroupM51049a : null;
                if (recyclerView2 != null && recyclerView2.canScrollVertically(HomeVerticalScrollView.ScrollDirection.TOP.getValue()) && (layoutManager = recyclerView2.getLayoutManager()) != null) {
                    layoutManager.scrollToPosition(0);
                }
            }
        }
    }

    /* renamed from: e */
    public final void m22331e() {
        addView(this.f18960b);
    }

    @Nullable
    public final RecyclerView.Adapter getAdapter() {
        return this.f18960b.getAdapter();
    }

    @Nullable
    public final C16874b getAtomStateController() {
        return this.f18967i;
    }

    @Nullable
    public final C18899c getHomeTabsNode() {
        return this.f18963e;
    }

    @Nullable
    public final Function2<Integer, Float, Unit> getOnPageScrolled() {
        return this.f18965g;
    }

    @Nullable
    public final RecyclerView getRecyclerView() {
        Object objFirstOrNull = SequencesKt.firstOrNull(ViewGroupKt.m7411a(this.f18960b));
        if (objFirstOrNull instanceof RecyclerView) {
            return (RecyclerView) objFirstOrNull;
        }
        return null;
    }

    @Nullable
    public final Function0<StateListDrawable> getTabBackground() {
        return this.f18964f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC2770e interfaceC2770eM52881d = AbstractC15144h.m52881d(this);
        InterfaceC5505c interfaceC5505c = interfaceC2770eM52881d instanceof InterfaceC5505c ? (InterfaceC5505c) interfaceC2770eM52881d : null;
        if (interfaceC5505c != null && !interfaceC5505c.getNeedSaveState()) {
            this.f18960b.setCurrentItem(0);
        }
        this.f18960b.m13488g(this.f18961c);
        C18899c c18899c = this.f18963e;
        if (c18899c != null) {
            c18899c.m33360h().mo32420l().mo32889a(this.f18962d);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C11066b c11066b = this.f18966h;
        if (c11066b != null) {
            c11066b.m39979b();
        }
        this.f18964f = null;
        this.f18965g = null;
        this.f18960b.m13495n(this.f18961c);
        C18899c c18899c = this.f18963e;
        if (c18899c != null) {
            c18899c.m33360h().mo32420l().mo32890b(this.f18962d);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = parcelable instanceof Bundle ? (Bundle) parcelable : null;
        if (bundle == null) {
            return;
        }
        InterfaceC2770e interfaceC2770eM52881d = AbstractC15144h.m52881d(this);
        InterfaceC5505c interfaceC5505c = interfaceC2770eM52881d instanceof InterfaceC5505c ? (InterfaceC5505c) interfaceC2770eM52881d : null;
        if (interfaceC5505c != null && !interfaceC5505c.getNeedSaveState()) {
            super.onRestoreInstanceState(null);
        } else {
            this.f18960b.setCurrentItem(bundle.getInt("current_item"));
            super.onRestoreInstanceState(bundle.getParcelable("view_state"));
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("view_state", parcelableOnSaveInstanceState);
        bundle.putInt("current_item", this.f18960b.getCurrentItem());
        return bundle;
    }

    public final void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.f18960b.setAdapter(adapter);
    }

    public final void setAtomStateController(@Nullable C16874b c16874b) {
        this.f18967i = c16874b;
    }

    public final void setHomeTabsNode(@Nullable C18899c c18899c) {
        this.f18963e = c18899c;
    }

    public final void setOnPageScrolled(@Nullable Function2<? super Integer, ? super Float, Unit> function2) {
        this.f18965g = function2;
    }

    public final void setTabBackground(@Nullable Function0<? extends StateListDrawable> function0) {
        this.f18964f = function0;
    }

    public final void setTabs(@NotNull final List<String> tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        C11066b c11066b = new C11066b(getTabLayout(), this.f18960b, new C11066b.b() { // from class: com.aliexpress.aer.home.fusion.tabs.e
            @Override // com.google.android.material.tabs.C11066b.b
            /* renamed from: a */
            public final void mo22325a(TabLayout.C11061g c11061g, int i11) {
                C5542g.m22329f(tabs, this, c11061g, i11);
            }
        });
        c11066b.m39978a();
        this.f18966h = c11066b;
        TabLayout tabLayout = getTabLayout();
        Function0 function0 = this.f18964f;
        tabLayout.setSelectedTabIndicator(function0 != null ? (StateListDrawable) function0.invoke() : null);
    }
}
