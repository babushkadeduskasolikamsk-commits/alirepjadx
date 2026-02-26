package com.aliexpress.aer.search.image.gallery;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.C1529c;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC2770e;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.search.image.AbstractC7414f0;
import com.aliexpress.aer.search.image.gallery.GalleryFragment;
import java.util.List;
import java.util.Map;
import kn.C17802b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p350k0.C17623f;
import p396ln.C18961b;
import p396ln.InterfaceC18960a;
import p525qn.C20503g;
import p525qn.C20505i;

@Metadata(m57990d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R.\u0010/\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020+ ,*\n\u0012\u0004\u0012\u00020+\u0018\u00010*0*0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0004\u0018\u0001008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0016\u00107\u001a\u0004\u0018\u0001048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u0006:"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/gallery/GalleryFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "r5", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "K3", "v3", "t5", "s5", "", "q5", "()Ljava/lang/Boolean;", "C5", "hasImages", "u5", "(Z)V", "B5", "A5", "Lcom/aliexpress/aer/core/analytics/h;", "A0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lkn/b;", "B0", "Lby/kirich1409/viewbindingdelegate/f;", "p5", "()Lkn/b;", "binding", "Lqn/i;", "C0", "Lqn/i;", "permissionsUtils", "Landroidx/activity/result/d;", "", "", "kotlin.jvm.PlatformType", "D0", "Landroidx/activity/result/d;", "permissionRequestResultLauncher", "Lln/b;", "o5", "()Lln/b;", "adapter", "Lln/a;", "n5", "()Lln/a;", "actionsProvider", "E0", "a", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nGalleryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryFragment.kt\ncom/aliexpress/aer/search/image/gallery/GalleryFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,126:1\n68#2,3:127\n262#3,2:130\n262#3,2:132\n262#3,2:134\n262#3,2:136\n262#3,2:138\n262#3,2:140\n*S KotlinDebug\n*F\n+ 1 GalleryFragment.kt\ncom/aliexpress/aer/search/image/gallery/GalleryFragment\n*L\n23#1:127,3\n77#1:130,2\n78#1:132,2\n82#1:134,2\n83#1:136,2\n89#1:138,2\n90#1:140,2\n*E\n"})
/* loaded from: classes4.dex */
public final class GalleryFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: B0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: C0, reason: from kotlin metadata */
    public C20505i permissionsUtils;

    /* renamed from: D0, reason: from kotlin metadata */
    public final AbstractC0467d permissionRequestResultLauncher;

    /* renamed from: F0 */
    public static final /* synthetic */ KProperty[] f23144F0 = {Reflection.property1(new PropertyReference1Impl(GalleryFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/search/image/databinding/GalleryFragmentBinding;", 0))};

    /* renamed from: E0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.search.image.gallery.GalleryFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final GalleryFragment m28245a() {
            return new GalleryFragment();
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.search.image.gallery.GalleryFragment$b */
    public static final class C7418b extends C4777h {

        /* renamed from: l */
        public boolean f23149l;

        public C7418b() {
            super("gallery");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f23149l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f23149l;
        }
    }

    public GalleryFragment() {
        super(AbstractC7414f0.f23132b);
        this.analytics = new C7418b();
        this.binding = AbstractC3468e.m15365a(this, new Function1<GalleryFragment, C17802b>() { // from class: com.aliexpress.aer.search.image.gallery.GalleryFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C17802b invoke(@NotNull GalleryFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C17802b.m57976a(fragment.m9628u4());
            }
        });
        AbstractC0467d abstractC0467dMo1131M0 = mo1131M0(new C17623f(), new InterfaceC0464a() { // from class: ln.f
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                GalleryFragment.m28232x5(this.f55306a, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.permissionRequestResultLauncher = abstractC0467dMo1131M0;
    }

    /* renamed from: r5 */
    private final void m28229r5() {
        C20503g c20503g = C20503g.f60286a;
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        List listM65525c = C20503g.m65525c(c20503g, contextM9619r4, 0, 2, null);
        C18961b c18961bM28239o5 = m28239o5();
        if (c18961bM28239o5 != null) {
            c18961bM28239o5.m60864S(listM65525c);
        }
        m28244u5(!listM65525c.isEmpty());
        if (!listM65525c.isEmpty()) {
            m28236B5();
            return;
        }
        InterfaceC18960a interfaceC18960aM28238n5 = m28238n5();
        if (interfaceC18960aM28238n5 != null) {
            interfaceC18960aM28238n5.mo28194u1();
        }
    }

    /* renamed from: v5 */
    public static final Unit m28230v5(GalleryFragment galleryFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC18960a interfaceC18960aM28238n5 = galleryFragment.m28238n5();
        if (interfaceC18960aM28238n5 != null) {
            interfaceC18960aM28238n5.mo28188g1(it);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: w5 */
    public static final void m28231w5(GalleryFragment galleryFragment, View view) {
        InterfaceC18960a interfaceC18960aM28238n5 = galleryFragment.m28238n5();
        if (interfaceC18960aM28238n5 != null) {
            interfaceC18960aM28238n5.mo28185R1();
        }
    }

    /* renamed from: x5 */
    public static final void m28232x5(final GalleryFragment galleryFragment, Map map) {
        C20505i c20505i = galleryFragment.permissionsUtils;
        if (c20505i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i = null;
        }
        Intrinsics.checkNotNull(map);
        c20505i.m65537e(map, new Function0() { // from class: ln.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryFragment.m28233y5(this.f55307a);
            }
        }, new Function0() { // from class: ln.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GalleryFragment.m28234z5(this.f55308a);
            }
        });
    }

    /* renamed from: y5 */
    public static final Unit m28233y5(GalleryFragment galleryFragment) {
        galleryFragment.m28229r5();
        galleryFragment.m28236B5();
        return Unit.INSTANCE;
    }

    /* renamed from: z5 */
    public static final Unit m28234z5(GalleryFragment galleryFragment) {
        InterfaceC18960a interfaceC18960aM28238n5 = galleryFragment.m28238n5();
        if (interfaceC18960aM28238n5 != null) {
            interfaceC18960aM28238n5.mo28194u1();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: A5 */
    public final void m28235A5() {
        C20505i c20505i = this.permissionsUtils;
        if (c20505i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i = null;
        }
        c20505i.m65545m(C20505i.f60287f.m65548b(), C1529c.m6742a());
    }

    /* renamed from: B5 */
    public final void m28236B5() {
        InterfaceC18960a interfaceC18960aM28238n5 = m28238n5();
        if (interfaceC18960aM28238n5 != null) {
            interfaceC18960aM28238n5.mo28183Q1();
        }
    }

    /* renamed from: C5 */
    public final void m28237C5() {
        m28235A5();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        super.mo788K3();
        C20505i c20505i = this.permissionsUtils;
        if (c20505i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
            c20505i = null;
        }
        if (c20505i.m65535c()) {
            m28229r5();
        } else {
            m28235A5();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        RecyclerView recyclerView = m28240p5().f53131g;
        C18961b c18961b = new C18961b();
        c18961b.m60865T(new Function1() { // from class: ln.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GalleryFragment.m28230v5(this.f55304a, (String) obj);
            }
        });
        recyclerView.setAdapter(c18961b);
        m28240p5().f53126b.setOnClickListener(new View.OnClickListener() { // from class: ln.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GalleryFragment.m28231w5(this.f55305a, view2);
            }
        });
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        this.permissionsUtils = new C20505i(contextM9619r4, getAnalytics(), this.permissionRequestResultLauncher);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    /* renamed from: n5 */
    public final InterfaceC18960a m28238n5() {
        InterfaceC2770e interfaceC2770eM9640z2 = m9640z2();
        if (interfaceC2770eM9640z2 instanceof InterfaceC18960a) {
            return (InterfaceC18960a) interfaceC2770eM9640z2;
        }
        return null;
    }

    /* renamed from: o5 */
    public final C18961b m28239o5() {
        RecyclerView.Adapter adapter = m28240p5().f53131g.getAdapter();
        if (adapter instanceof C18961b) {
            return (C18961b) adapter;
        }
        return null;
    }

    /* renamed from: p5 */
    public final C17802b m28240p5() {
        return (C17802b) this.binding.getValue(this, f23144F0[0]);
    }

    /* renamed from: q5 */
    public final Boolean m28241q5() {
        List listM60860O;
        C18961b c18961bM28239o5 = m28239o5();
        if (c18961bM28239o5 == null || (listM60860O = c18961bM28239o5.m60860O()) == null) {
            return null;
        }
        return Boolean.valueOf(!listM60860O.isEmpty());
    }

    /* renamed from: s5 */
    public final void m28242s5() {
        FrameLayout recentPhotosTitleContainer = m28240p5().f53130f;
        Intrinsics.checkNotNullExpressionValue(recentPhotosTitleContainer, "recentPhotosTitleContainer");
        recentPhotosTitleContainer.setVisibility(8);
        View grabber = m28240p5().f53128d;
        Intrinsics.checkNotNullExpressionValue(grabber, "grabber");
        grabber.setVisibility(0);
    }

    /* renamed from: t5 */
    public final void m28243t5() {
        FrameLayout recentPhotosTitleContainer = m28240p5().f53130f;
        Intrinsics.checkNotNullExpressionValue(recentPhotosTitleContainer, "recentPhotosTitleContainer");
        recentPhotosTitleContainer.setVisibility(0);
        View grabber = m28240p5().f53128d;
        Intrinsics.checkNotNullExpressionValue(grabber, "grabber");
        grabber.setVisibility(8);
    }

    /* renamed from: u5 */
    public final void m28244u5(boolean hasImages) {
        FrameLayout recentPhotosHolder = m28240p5().f53129e;
        Intrinsics.checkNotNullExpressionValue(recentPhotosHolder, "recentPhotosHolder");
        recentPhotosHolder.setVisibility(hasImages ? 0 : 8);
        RecyclerView recyclerView = m28240p5().f53131g;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        recyclerView.setVisibility(hasImages ? 0 : 8);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        C18961b c18961bM28239o5 = m28239o5();
        if (c18961bM28239o5 != null) {
            c18961bM28239o5.m60865T(null);
        }
        super.mo792v3();
    }
}
