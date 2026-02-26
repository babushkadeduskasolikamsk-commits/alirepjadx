package com.yandex.pay.core.widgets.payments;

import android.content.Context;
import android.graphics.Rect;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yandex.pay.core.widgets.plus.card.C13703a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m60.AbstractC19044b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s60.AbstractC21449c;
import u60.AbstractC22049d;
import u70.AbstractC22053c;
import u70.C22054d;
import u70.InterfaceC22052b;
import w70.AbstractC22690e;
import w70.AbstractC22694i;
import w70.AbstractC22698m;
import w70.AbstractC22702q;
import w70.AbstractC22706u;
import y70.AbstractC23152b;
import y70.C23151a;

@Metadata(m57990d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00016B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0013R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR3\u0010#\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R3\u0010%\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001cR5\u0010)\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\"R$\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\"R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001cR\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/payments/CarouselPaymentMethodsView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lu70/c;", "id", "", "U1", "(Lu70/c;)V", "Lu70/d;", "Z1", "(Ljava/lang/String;)V", "V1", "()V", "Lcom/yandex/pay/core/widgets/plus/card/a$d;", "a2", "(Lcom/yandex/pay/core/widgets/plus/card/a$d;)V", "X1", "Y1", "W1", "Lkotlin/Function0;", "Y0", "Lkotlin/jvm/functions/Function0;", "onNewCardClickAction", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Z0", "Lkotlin/jvm/functions/Function1;", "onPlusItemClickAction", "a1", "onCardClickAction", "b1", "onOpenPlusCardAction", "c1", "onRetrySyncCard", "d1", "onSbpTokenClickAction", "e1", "onNewSbpTokenClickAction", "Ly70/a;", "Lu70/b;", "f1", "Ly70/a;", "carouselAdapter", "g1", "I", "recyclerItemOffset", "b", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CarouselPaymentMethodsView extends RecyclerView {

    /* renamed from: Y0, reason: from kotlin metadata */
    public Function0 onNewCardClickAction;

    /* renamed from: Z0, reason: from kotlin metadata */
    public Function1 onPlusItemClickAction;

    /* renamed from: a1, reason: from kotlin metadata */
    public Function1 onCardClickAction;

    /* renamed from: b1, reason: from kotlin metadata */
    public Function0 onOpenPlusCardAction;

    /* renamed from: c1, reason: from kotlin metadata */
    public Function1 onRetrySyncCard;

    /* renamed from: d1, reason: from kotlin metadata */
    public Function1 onSbpTokenClickAction;

    /* renamed from: e1, reason: from kotlin metadata */
    public Function0 onNewSbpTokenClickAction;

    /* renamed from: f1, reason: from kotlin metadata */
    public C23151a carouselAdapter;

    /* renamed from: g1, reason: from kotlin metadata */
    public final int recyclerItemOffset;

    /* renamed from: com.yandex.pay.core.widgets.payments.CarouselPaymentMethodsView$a */
    public static final class C13697a extends RecyclerView.AbstractC2570l {
        public C13697a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
        /* renamed from: e */
        public void mo11979e(Rect outRect, View view, RecyclerView parent, RecyclerView.C2581w state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            outRect.right = CarouselPaymentMethodsView.this.recyclerItemOffset;
            outRect.left = CarouselPaymentMethodsView.this.recyclerItemOffset;
        }
    }

    /* renamed from: com.yandex.pay.core.widgets.payments.CarouselPaymentMethodsView$b */
    public final class C13698b extends AbstractC2602i.f {
        public C13698b() {
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo12371a(Object obj, Object obj2) {
            AbstractC0272a.m854a(obj);
            AbstractC0272a.m854a(obj2);
            return m48730d(null, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo12372b(Object obj, Object obj2) {
            AbstractC0272a.m854a(obj);
            AbstractC0272a.m854a(obj2);
            return m48731e(null, null);
        }

        /* renamed from: d */
        public boolean m48730d(InterfaceC22052b oldItem, InterfaceC22052b newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        /* renamed from: e */
        public boolean m48731e(InterfaceC22052b oldItem, InterfaceC22052b newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CarouselPaymentMethodsView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.carouselAdapter = new C23151a(new AbstractC19044b[]{AbstractC22690e.m72266e(new CarouselPaymentMethodsView$carouselAdapter$1(this)), AbstractC22706u.m72303d(new CarouselPaymentMethodsView$carouselAdapter$2(this)), AbstractC22702q.m72294d(new Function1() { // from class: com.yandex.pay.core.widgets.payments.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarouselPaymentMethodsView.m48720R1(this.f40850a, (C13703a.d) obj);
            }
        }, new Function0() { // from class: com.yandex.pay.core.widgets.payments.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarouselPaymentMethodsView.m48721S1(this.f40851a);
            }
        }, new Function1() { // from class: com.yandex.pay.core.widgets.payments.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarouselPaymentMethodsView.m48722T1(this.f40852a, (C13703a.d) obj);
            }
        }), AbstractC22694i.m72276d(new CarouselPaymentMethodsView$carouselAdapter$6(this)), AbstractC22698m.m72285d(new CarouselPaymentMethodsView$carouselAdapter$7(this))}, new C13698b());
        this.recyclerItemOffset = (int) AbstractC22049d.m70297e(context, AbstractC21449c.f63513c);
        setLayoutManager(new LinearLayoutManager(context, 0, false));
        setAdapter(this.carouselAdapter);
        m11829h(new C13697a());
        AbstractC23152b.m73311a(this);
    }

    /* renamed from: R1 */
    public static final Unit m48720R1(CarouselPaymentMethodsView this$0, C13703a.d plusCardId) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(plusCardId, "plusCardId");
        this$0.m48729a2(plusCardId);
        return Unit.INSTANCE;
    }

    /* renamed from: S1 */
    public static final Unit m48721S1(CarouselPaymentMethodsView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m48727X1();
        return Unit.INSTANCE;
    }

    /* renamed from: T1 */
    public static final Unit m48722T1(CarouselPaymentMethodsView this$0, C13703a.d dVar) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m48728Y1(dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U1 */
    public final void m48723U1(AbstractC22053c id2) {
        Function1 function1 = this.onCardClickAction;
        if (function1 != null) {
            function1.invoke(id2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z1 */
    public final void m48724Z1(String id2) {
        Function1 function1 = this.onSbpTokenClickAction;
        if (function1 != null) {
            function1.invoke(C22054d.m70306a(id2));
        }
    }

    /* renamed from: V1 */
    public final void m48725V1() {
        Function0 function0 = this.onNewCardClickAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: W1 */
    public final void m48726W1() {
        Function0 function0 = this.onNewSbpTokenClickAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: X1 */
    public final void m48727X1() {
        Function0 function0 = this.onOpenPlusCardAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: Y1 */
    public final void m48728Y1(C13703a.d id2) {
        Function1 function1 = this.onRetrySyncCard;
        if (function1 != null) {
            function1.invoke(id2);
        }
    }

    /* renamed from: a2 */
    public final void m48729a2(C13703a.d id2) {
        Function1 function1 = this.onPlusItemClickAction;
        if (function1 != null) {
            function1.invoke(id2);
        }
    }
}
