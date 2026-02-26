package w70;

import android.support.v4.media.AbstractC0272a;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.yandex.pay.core.widgets.plus.card.SmallPlusCardView;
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
import t70.C21795h;

/* renamed from: w70.q */
/* loaded from: classes4.dex */
public abstract class AbstractC22702q {

    /* renamed from: w70.q$a */
    public static final class a implements Function3 {

        /* renamed from: a */
        public static final a f67468a = new a();

        /* renamed from: a */
        public final Boolean m72298a(Object obj, List list, int i11) {
            Intrinsics.checkNotNullParameter(list, "<unused var>");
            return false;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m72298a(obj, (List) obj2, ((Number) obj3).intValue());
        }
    }

    /* renamed from: w70.q$b */
    public static final class b implements Function1 {

        /* renamed from: a */
        public static final b f67469a = new b();

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LayoutInflater invoke(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return LayoutInflater.from(parent.getContext());
        }
    }

    /* renamed from: d */
    public static final AbstractC19044b m72294d(final Function1 onSelectPlusCardAction, final Function0 onOpenPlusCardAction, final Function1 onRetrySyncCard) {
        Intrinsics.checkNotNullParameter(onSelectPlusCardAction, "onSelectPlusCardAction");
        Intrinsics.checkNotNullParameter(onOpenPlusCardAction, "onOpenPlusCardAction");
        Intrinsics.checkNotNullParameter(onRetrySyncCard, "onRetrySyncCard");
        return new C19047e(new Function2() { // from class: w70.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC22702q.m72295e(onSelectPlusCardAction, onOpenPlusCardAction, onRetrySyncCard, (LayoutInflater) obj, (ViewGroup) obj2);
            }
        }, a.f67468a, new Function1() { // from class: w70.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22702q.m72296f((C19045c) obj);
            }
        }, b.f67469a);
    }

    /* renamed from: e */
    public static final C21795h m72295e(Function1 onSelectPlusCardAction, Function0 onOpenPlusCardAction, Function1 onRetrySyncCard, LayoutInflater layoutInflater, ViewGroup root) {
        Intrinsics.checkNotNullParameter(onSelectPlusCardAction, "$onSelectPlusCardAction");
        Intrinsics.checkNotNullParameter(onOpenPlusCardAction, "$onOpenPlusCardAction");
        Intrinsics.checkNotNullParameter(onRetrySyncCard, "$onRetrySyncCard");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(root, "root");
        C21795h c21795hM69684c = C21795h.m69684c(layoutInflater, root, false);
        c21795hM69684c.f64269b.m48740d(onSelectPlusCardAction, onOpenPlusCardAction, onRetrySyncCard);
        Intrinsics.checkNotNullExpressionValue(c21795hM69684c, "apply(...)");
        return c21795hM69684c;
    }

    /* renamed from: f */
    public static final Unit m72296f(final C19045c adapterDelegateViewBinding) {
        Intrinsics.checkNotNullParameter(adapterDelegateViewBinding, "$this$adapterDelegateViewBinding");
        adapterDelegateViewBinding.m61056P(new Function1() { // from class: w70.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22702q.m72297g(adapterDelegateViewBinding, (List) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public static final Unit m72297g(C19045c this_adapterDelegateViewBinding, List it) {
        Intrinsics.checkNotNullParameter(this_adapterDelegateViewBinding, "$this_adapterDelegateViewBinding");
        Intrinsics.checkNotNullParameter(it, "it");
        SmallPlusCardView smallPlusCardView = ((C21795h) this_adapterDelegateViewBinding.m61057Q()).f64269b;
        AbstractC0272a.m854a(this_adapterDelegateViewBinding.m61058R());
        throw null;
    }
}
