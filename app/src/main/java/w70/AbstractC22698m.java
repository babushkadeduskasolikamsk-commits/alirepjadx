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
import t70.C21793f;

/* renamed from: w70.m */
/* loaded from: classes4.dex */
public abstract class AbstractC22698m {

    /* renamed from: w70.m$a */
    public static final class a implements Function3 {

        /* renamed from: a */
        public static final a f67462a = new a();

        /* renamed from: a */
        public final Boolean m72289a(Object obj, List list, int i11) {
            Intrinsics.checkNotNullParameter(list, "<unused var>");
            return false;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m72289a(obj, (List) obj2, ((Number) obj3).intValue());
        }
    }

    /* renamed from: w70.m$b */
    public static final class b implements Function1 {

        /* renamed from: a */
        public static final b f67463a = new b();

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LayoutInflater invoke(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return LayoutInflater.from(parent.getContext());
        }
    }

    /* renamed from: d */
    public static final AbstractC19044b m72285d(final Function0 onNewTokenSelected) {
        Intrinsics.checkNotNullParameter(onNewTokenSelected, "onNewTokenSelected");
        return new C19047e(new Function2() { // from class: w70.j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC22698m.m72286e((LayoutInflater) obj, (ViewGroup) obj2);
            }
        }, a.f67462a, new Function1() { // from class: w70.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22698m.m72287f(onNewTokenSelected, (C19045c) obj);
            }
        }, b.f67463a);
    }

    /* renamed from: e */
    public static final C21793f m72286e(LayoutInflater layoutInflater, ViewGroup root) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(root, "root");
        C21793f c21793fM69678c = C21793f.m69678c(layoutInflater, root, false);
        Intrinsics.checkNotNullExpressionValue(c21793fM69678c, "inflate(...)");
        return c21793fM69678c;
    }

    /* renamed from: f */
    public static final Unit m72287f(final Function0 onNewTokenSelected, final C19045c adapterDelegateViewBinding) {
        Intrinsics.checkNotNullParameter(onNewTokenSelected, "$onNewTokenSelected");
        Intrinsics.checkNotNullParameter(adapterDelegateViewBinding, "$this$adapterDelegateViewBinding");
        adapterDelegateViewBinding.m61056P(new Function1() { // from class: w70.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22698m.m72288g(adapterDelegateViewBinding, onNewTokenSelected, (List) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public static final Unit m72288g(C19045c this_adapterDelegateViewBinding, Function0 onNewTokenSelected, List it) {
        Intrinsics.checkNotNullParameter(this_adapterDelegateViewBinding, "$this_adapterDelegateViewBinding");
        Intrinsics.checkNotNullParameter(onNewTokenSelected, "$onNewTokenSelected");
        Intrinsics.checkNotNullParameter(it, "it");
        CashbackBadgeView ypayCarouselNewPaymentTokenCashback = ((C21793f) this_adapterDelegateViewBinding.m61057Q()).f64258b;
        Intrinsics.checkNotNullExpressionValue(ypayCarouselNewPaymentTokenCashback, "ypayCarouselNewPaymentTokenCashback");
        AbstractC0272a.m854a(this_adapterDelegateViewBinding.m61058R());
        throw null;
    }
}
