package com.aliexpress.android.aer_shopcart;

import ag.AbstractC0213e;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.InterfaceC2143d0;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.NewAerMixerView;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.aliexpress.android.aer_shopcart.C7661a;
import com.aliexpress.android.aer_shopcart.events.C7663a;
import com.aliexpress.android.aer_shopcart.events.OnShopcartUpdateEventHandler;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p548r9.AbstractC20694c;
import p716wo.C22809s;
import p716wo.C22811u;
import ru.aliexpress.mobile.performance.InterfaceC21004l;
import va0.AbstractC22453h;
import va0.C22471z;
import zd0.C23396b;
import zd0.InterfaceC23395a;

@Metadata(m57990d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u001b\u0010\u0017\u001a\u00020\u00128VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010!R\u001b\u0010%\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010!R\u001b\u0010(\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0014\u001a\u0004\b'\u0010!R\u001b\u0010+\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0014\u001a\u0004\b*\u0010!R\u001b\u0010.\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0014\u001a\u0004\b-\u0010!R'\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u0014\u001a\u0004\b3\u00104¨\u00068"}, m57991d2 = {"Lcom/aliexpress/android/aer_shopcart/a;", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerFragment;", "<init>", "()V", "", "b7", "X6", "Landroid/view/View;", "view", "Y6", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "Lwo/s;", "U0", "Lkotlin/Lazy;", "W6", "()Lwo/s;", "viewModel", "Landroidx/lifecycle/d0;", "", "V0", "V6", "()Landroidx/lifecycle/d0;", "resetScrollObserver", "Lru/aliexpress/mobile/performance/l;", "W0", "S6", "()Lru/aliexpress/mobile/performance/l;", "cartSelectionMeasurer", "X0", "R6", "cartSelectionAllMeasurer", "Y0", "Q6", "cartQuantityChangeMeasurer", "Z0", "P6", "cartDeletionMeasurer", "a1", "T6", "cartSortChangeMeasurer", "", "Lzd0/a;", "", "b1", "U6", "()Ljava/util/List;", "eventHandlers", "c1", "a", "module-aer-shopcart_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerShopcartFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerShopcartFragment.kt\ncom/aliexpress/android/aer_shopcart/AerShopcartFragment\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n29#2,3:149\n1869#3,2:152\n1869#3,2:154\n1321#4,2:156\n1#5:158\n*S KotlinDebug\n*F\n+ 1 AerShopcartFragment.kt\ncom/aliexpress/android/aer_shopcart/AerShopcartFragment\n*L\n96#1:149,3\n116#1:152,2\n123#1:154,2\n133#1:156,2\n*E\n"})
/* renamed from: com.aliexpress.android.aer_shopcart.a */
/* loaded from: classes4.dex */
public final class C7661a extends AerMixerFragment {

    /* renamed from: c1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d1 */
    public static final String f23693d1 = C7661a.class.getSimpleName();

    /* renamed from: U0, reason: from kotlin metadata */
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: wo.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7661a.m29058c7(this.f67690a);
        }
    });

    /* renamed from: V0, reason: from kotlin metadata */
    public final Lazy resetScrollObserver = LazyKt.lazy(new Function0() { // from class: wo.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7661a.m29056Z6(this.f67696a);
        }
    });

    /* renamed from: W0, reason: from kotlin metadata */
    public final Lazy cartSelectionMeasurer = LazyKt.lazy(new Function0() { // from class: wo.i
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7661a.m29047G6(this.f67697a);
        }
    });

    /* renamed from: X0, reason: from kotlin metadata */
    public final Lazy cartSelectionAllMeasurer = LazyKt.lazy(new Function0() { // from class: wo.j
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7661a.m29046F6(this.f67698a);
        }
    });

    /* renamed from: Y0, reason: from kotlin metadata */
    public final Lazy cartQuantityChangeMeasurer = LazyKt.lazy(new Function0() { // from class: wo.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7661a.m29045E6(this.f67699a);
        }
    });

    /* renamed from: Z0, reason: from kotlin metadata */
    public final Lazy cartDeletionMeasurer = LazyKt.lazy(new Function0() { // from class: wo.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7661a.m29044D6(this.f67700a);
        }
    });

    /* renamed from: a1, reason: from kotlin metadata */
    public final Lazy cartSortChangeMeasurer = LazyKt.lazy(new Function0() { // from class: wo.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7661a.m29048H6(this.f67701a);
        }
    });

    /* renamed from: b1, reason: from kotlin metadata */
    public final Lazy eventHandlers = LazyKt.lazy(new Function0() { // from class: wo.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7661a.m29049I6(this.f67702a);
        }
    });

    /* renamed from: com.aliexpress.android.aer_shopcart.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C7661a m29082a(Bundle args) {
            Intrinsics.checkNotNullParameter(args, "args");
            C7661a c7661a = new C7661a();
            c7661a.m9642z4(args);
            return c7661a;
        }

        public Companion() {
        }
    }

    /* renamed from: D6 */
    public static final InterfaceC21004l m29044D6(C7661a c7661a) {
        return c7661a.mo20682Q5().mo20556c().m57774d().mo67238j("cart_deletion");
    }

    /* renamed from: E6 */
    public static final InterfaceC21004l m29045E6(C7661a c7661a) {
        return c7661a.mo20682Q5().mo20556c().m57774d().mo67238j("cart_quantity_change");
    }

    /* renamed from: F6 */
    public static final InterfaceC21004l m29046F6(C7661a c7661a) {
        return c7661a.mo20682Q5().mo20556c().m57774d().mo67238j("cart_selection_all");
    }

    /* renamed from: G6 */
    public static final InterfaceC21004l m29047G6(C7661a c7661a) {
        return c7661a.mo20682Q5().mo20556c().m57774d().mo67238j("cart_selection");
    }

    /* renamed from: H6 */
    public static final InterfaceC21004l m29048H6(C7661a c7661a) {
        return c7661a.mo20682Q5().mo20556c().m57774d().mo67238j("cart_sort_change");
    }

    /* renamed from: I6 */
    public static final List m29049I6(final C7661a c7661a) {
        AbstractC20694c serviceInstance = AbstractC20694c.getServiceInstance(AerShopcartService.class);
        Intrinsics.checkNotNullExpressionValue(serviceInstance, "getServiceInstance(...)");
        return CollectionsKt.listOf((Object[]) new InterfaceC23395a[]{new OnShopcartUpdateEventHandler((AerShopcartService) serviceInstance, AbstractC2180w.m10425a(c7661a), null, 4, null), new C7663a(c7661a, c7661a.mo20682Q5().m67121z0()), AbstractC0213e.m697b("onShopcartSelection", null, new Function0() { // from class: wo.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7661a.m29055O6(this.f67704a);
            }
        }, 2, null), AbstractC0213e.m697b("onShopcartSelectionAll", null, new Function0() { // from class: wo.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7661a.m29050J6(this.f67691a);
            }
        }, 2, null), AbstractC0213e.m697b("onShopcartQuantityChange", null, new Function0() { // from class: wo.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7661a.m29051K6(this.f67692a);
            }
        }, 2, null), AbstractC0213e.m697b("deletionEvent", null, new Function0() { // from class: wo.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7661a.m29052L6(this.f67693a);
            }
        }, 2, null), AbstractC0213e.m697b("onSortChange", null, new Function0() { // from class: wo.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7661a.m29053M6(this.f67694a);
            }
        }, 2, null), AbstractC0213e.m697b("onShopcartStateUpdated", null, new Function0() { // from class: wo.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7661a.m29054N6(this.f67695a);
            }
        }, 2, null)});
    }

    /* renamed from: J6 */
    public static final Unit m29050J6(C7661a c7661a) {
        c7661a.m29073R6().mo67316b();
        return Unit.INSTANCE;
    }

    /* renamed from: K6 */
    public static final Unit m29051K6(C7661a c7661a) {
        c7661a.m29072Q6().mo67316b();
        return Unit.INSTANCE;
    }

    /* renamed from: L6 */
    public static final Unit m29052L6(C7661a c7661a) {
        c7661a.m29071P6().mo67316b();
        return Unit.INSTANCE;
    }

    /* renamed from: M6 */
    public static final Unit m29053M6(C7661a c7661a) {
        c7661a.m29075T6().mo67316b();
        return Unit.INSTANCE;
    }

    /* renamed from: N6 */
    public static final Unit m29054N6(C7661a c7661a) {
        c7661a.m29074S6().mo67315a();
        c7661a.m29073R6().mo67315a();
        c7661a.m29072Q6().mo67315a();
        c7661a.m29071P6().mo67315a();
        c7661a.m29075T6().mo67315a();
        return Unit.INSTANCE;
    }

    /* renamed from: O6 */
    public static final Unit m29055O6(C7661a c7661a) {
        c7661a.m29074S6().mo67316b();
        return Unit.INSTANCE;
    }

    /* renamed from: Z6 */
    public static final InterfaceC2143d0 m29056Z6(final C7661a c7661a) {
        return new InterfaceC2143d0() { // from class: wo.o
            @Override // androidx.view.InterfaceC2143d0
            /* renamed from: a */
            public final void mo3238a(Object obj) {
                C7661a.m29057a7(this.f67703a, ((Long) obj).longValue());
            }
        };
    }

    /* renamed from: a7 */
    public static final void m29057a7(C7661a c7661a, long j11) {
        AbstractC8190i.m30863a(f23693d1, "Reset scroll and reload cart", new Object[0]);
        NewAerMixerView mixerView = c7661a.getMixerView();
        if (mixerView != null) {
            c7661a.m29080Y6(mixerView);
        }
        c7661a.mo20682Q5().m72451D1(j11);
    }

    /* renamed from: c7 */
    public static final C22809s m29058c7(C7661a c7661a) {
        return (C22809s) new C2169q0(c7661a, new C22811u()).m10405a(C22809s.class);
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m29081b7();
    }

    /* renamed from: P6 */
    public final InterfaceC21004l m29071P6() {
        return (InterfaceC21004l) this.cartDeletionMeasurer.getValue();
    }

    /* renamed from: Q6 */
    public final InterfaceC21004l m29072Q6() {
        return (InterfaceC21004l) this.cartQuantityChangeMeasurer.getValue();
    }

    /* renamed from: R6 */
    public final InterfaceC21004l m29073R6() {
        return (InterfaceC21004l) this.cartSelectionAllMeasurer.getValue();
    }

    /* renamed from: S6 */
    public final InterfaceC21004l m29074S6() {
        return (InterfaceC21004l) this.cartSelectionMeasurer.getValue();
    }

    /* renamed from: T6 */
    public final InterfaceC21004l m29075T6() {
        return (InterfaceC21004l) this.cartSortChangeMeasurer.getValue();
    }

    /* renamed from: U6 */
    public final List m29076U6() {
        return (List) this.eventHandlers.getValue();
    }

    /* renamed from: V6 */
    public final InterfaceC2143d0 m29077V6() {
        return (InterfaceC2143d0) this.resetScrollObserver.getValue();
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment
    /* renamed from: W6, reason: merged with bridge method [inline-methods] */
    public C22809s mo20682Q5() {
        return (C22809s) this.viewModel.getValue();
    }

    /* renamed from: X6 */
    public final void m29079X6() {
        mo20682Q5().m72450C1().mo10282n(m29077V6());
        Iterator it = m29076U6().iterator();
        while (it.hasNext()) {
            mo20682Q5().m67121z0().m74053j((InterfaceC23395a) it.next());
        }
    }

    /* renamed from: Y6 */
    public final void m29080Y6(View view) {
        if (view instanceof RecyclerView) {
            ((RecyclerView) view).m11860t1(0);
        }
        if (view instanceof ViewGroup) {
            Iterator it = ViewGroupKt.m7411a((ViewGroup) view).iterator();
            while (it.hasNext()) {
                m29080Y6((View) it.next());
            }
        }
    }

    /* renamed from: b7 */
    public final void m29081b7() {
        mo20682Q5().m72450C1().m10277i(m9551T2(), m29077V6());
        Iterator it = m29076U6().iterator();
        while (it.hasNext()) {
            C23396b.m74046i(mo20682Q5().m67121z0(), (InterfaceC23395a) it.next(), true, false, 4, null);
        }
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        C22809s c22809sMo20682Q5 = mo20682Q5();
        C22471z c22471z = new C22471z();
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 != null) {
            AbstractC22453h.m71695a(c22471z, "shouldNavigateBack", Boolean.valueOf(!bundleM9588h2.getBoolean("enterShopCartFromHomeTab", false)));
            AbstractC22453h.m71697c(c22471z, "fromWhere", bundleM9588h2.getString("from", ""));
        }
        c22809sMo20682Q5.m67105X0(c22471z.m71745a());
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment, com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        m29079X6();
    }
}
