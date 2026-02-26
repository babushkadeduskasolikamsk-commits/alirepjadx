package com.yandex.pay.core.widgets.payments;

import android.content.Context;
import android.content.res.Resources;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yandex.pay.core.widgets.view.C13711a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m60.AbstractC19044b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s60.AbstractC21449c;
import s60.AbstractC21450d;
import u60.AbstractC22049d;
import u70.AbstractC22053c;
import u70.C22054d;
import u70.InterfaceC22051a;
import v70.AbstractC22429e;
import v70.AbstractC22434j;
import y70.AbstractC23152b;
import y70.C23151a;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001fB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R3\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R3\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, m57991d2 = {"Lcom/yandex/pay/core/widgets/payments/BasePaymentView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lu70/c;", "id", "", "L1", "(Lu70/c;)V", "Lu70/d;", "M1", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Y0", "Lkotlin/jvm/functions/Function1;", "onCardClickAction", "Z0", "onSbpTokenClickAction", "Ly70/a;", "Lu70/a;", "a1", "Ly70/a;", "recyclerAdapter", "a", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class BasePaymentView extends RecyclerView {

    /* renamed from: Y0, reason: from kotlin metadata */
    public Function1 onCardClickAction;

    /* renamed from: Z0, reason: from kotlin metadata */
    public Function1 onSbpTokenClickAction;

    /* renamed from: a1, reason: from kotlin metadata */
    public final C23151a recyclerAdapter;

    /* renamed from: com.yandex.pay.core.widgets.payments.BasePaymentView$a */
    public final class C13696a extends AbstractC2602i.f {
        public C13696a() {
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo12371a(Object obj, Object obj2) {
            AbstractC0272a.m854a(obj);
            AbstractC0272a.m854a(obj2);
            return m48710d(null, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC2602i.f
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo12372b(Object obj, Object obj2) {
            AbstractC0272a.m854a(obj);
            AbstractC0272a.m854a(obj2);
            return m48711e(null, null);
        }

        /* renamed from: d */
        public boolean m48710d(InterfaceC22051a oldItem, InterfaceC22051a newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        /* renamed from: e */
        public boolean m48711e(InterfaceC22051a oldItem, InterfaceC22051a newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BasePaymentView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) throws Resources.NotFoundException {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C23151a c23151a = new C23151a(new AbstractC19044b[]{AbstractC22429e.m71597e(new BasePaymentView$recyclerAdapter$1(this)), AbstractC22434j.m71608e(new BasePaymentView$recyclerAdapter$2(this))}, new C13696a());
        this.recyclerAdapter = c23151a;
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        setBackground(AbstractC22049d.m70295c(context, AbstractC21450d.f63535h));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(AbstractC21449c.f63512b);
        m11829h(new C13711a(context, dimensionPixelSize, dimensionPixelSize, 0, 8, null));
        setAdapter(c23151a);
        AbstractC23152b.m73311a(this);
    }

    /* renamed from: L1 */
    public final void m48708L1(AbstractC22053c id2) {
        Function1 function1 = this.onCardClickAction;
        if (function1 != null) {
            function1.invoke(id2);
        }
    }

    /* renamed from: M1 */
    public final void m48709M1(String id2) {
        Function1 function1 = this.onSbpTokenClickAction;
        if (function1 != null) {
            function1.invoke(C22054d.m70306a(id2));
        }
    }
}
