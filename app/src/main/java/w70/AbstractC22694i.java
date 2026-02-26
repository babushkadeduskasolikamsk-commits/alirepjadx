package w70;

import android.support.v4.media.AbstractC0272a;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.yandex.pay.core.widgets.CashbackBadgeView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import m60.AbstractC19044b;
import m60.C19045c;
import m60.C19047e;
import t70.C21794g;

/* renamed from: w70.i */
/* loaded from: classes4.dex */
public abstract class AbstractC22694i {

    /* renamed from: w70.i$a */
    public static final class a implements Function3 {

        /* renamed from: a */
        public static final a f67457a = new a();

        /* renamed from: a */
        public final Boolean m72280a(Object obj, List list, int i11) {
            Intrinsics.checkNotNullParameter(list, "<unused var>");
            return false;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m72280a(obj, (List) obj2, ((Number) obj3).intValue());
        }
    }

    /* renamed from: w70.i$b */
    public static final class b implements Function1 {

        /* renamed from: a */
        public static final b f67458a = new b();

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LayoutInflater invoke(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return LayoutInflater.from(parent.getContext());
        }
    }

    /* renamed from: d */
    public static final AbstractC19044b m72276d(final Function0 newCardSelectionHandler) {
        Intrinsics.checkNotNullParameter(newCardSelectionHandler, "newCardSelectionHandler");
        return new C19047e(new Function2() { // from class: w70.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC22694i.m72277e((LayoutInflater) obj, (ViewGroup) obj2);
            }
        }, a.f67457a, new Function1() { // from class: w70.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22694i.m72278f(newCardSelectionHandler, (C19045c) obj);
            }
        }, b.f67458a);
    }

    /* renamed from: e */
    public static final C21794g m72277e(LayoutInflater layoutInflater, ViewGroup root) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(root, "root");
        C21794g c21794gM69681c = C21794g.m69681c(layoutInflater, root, false);
        Intrinsics.checkNotNullExpressionValue(c21794gM69681c, "inflate(...)");
        return c21794gM69681c;
    }

    /* renamed from: f */
    public static final Unit m72278f(final Function0 newCardSelectionHandler, final C19045c adapterDelegateViewBinding) {
        Intrinsics.checkNotNullParameter(newCardSelectionHandler, "$newCardSelectionHandler");
        Intrinsics.checkNotNullParameter(adapterDelegateViewBinding, "$this$adapterDelegateViewBinding");
        adapterDelegateViewBinding.m61056P(new Function1() { // from class: w70.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22694i.m72279g(adapterDelegateViewBinding, newCardSelectionHandler, (List) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public static final Unit m72279g(C19045c this_adapterDelegateViewBinding, Function0 newCardSelectionHandler, List it) {
        Intrinsics.checkNotNullParameter(this_adapterDelegateViewBinding, "$this_adapterDelegateViewBinding");
        Intrinsics.checkNotNullParameter(newCardSelectionHandler, "$newCardSelectionHandler");
        Intrinsics.checkNotNullParameter(it, "it");
        CashbackBadgeView ypayCarouselNewCardCashback = ((C21794g) this_adapterDelegateViewBinding.m61057Q()).f64264c;
        Intrinsics.checkNotNullExpressionValue(ypayCarouselNewCardCashback, "ypayCarouselNewCardCashback");
        AbstractC0272a.m854a(this_adapterDelegateViewBinding.m61058R());
        throw null;
    }
}
