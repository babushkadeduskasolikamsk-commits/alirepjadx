package w70;

import android.support.v4.media.AbstractC0272a;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import m60.AbstractC19044b;
import m60.C19045c;
import m60.C19047e;
import t70.C21791d;

/* renamed from: w70.u */
/* loaded from: classes4.dex */
public abstract class AbstractC22706u {

    /* renamed from: w70.u$a */
    public static final class a implements Function3 {

        /* renamed from: a */
        public static final a f67473a = new a();

        /* renamed from: a */
        public final Boolean m72307a(Object obj, List list, int i11) {
            Intrinsics.checkNotNullParameter(list, "<unused var>");
            return false;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m72307a(obj, (List) obj2, ((Number) obj3).intValue());
        }
    }

    /* renamed from: w70.u$b */
    public static final class b implements Function1 {

        /* renamed from: a */
        public static final b f67474a = new b();

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LayoutInflater invoke(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return LayoutInflater.from(parent.getContext());
        }
    }

    /* renamed from: d */
    public static final AbstractC19044b m72303d(final Function1 sbpTokenSelectionAction) {
        Intrinsics.checkNotNullParameter(sbpTokenSelectionAction, "sbpTokenSelectionAction");
        return new C19047e(new Function2() { // from class: w70.r
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC22706u.m72304e((LayoutInflater) obj, (ViewGroup) obj2);
            }
        }, a.f67473a, new Function1() { // from class: w70.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22706u.m72305f(sbpTokenSelectionAction, (C19045c) obj);
            }
        }, b.f67474a);
    }

    /* renamed from: e */
    public static final C21791d m72304e(LayoutInflater layoutInflater, ViewGroup root) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(root, "root");
        C21791d c21791dM69672c = C21791d.m69672c(layoutInflater, root, false);
        Intrinsics.checkNotNullExpressionValue(c21791dM69672c, "inflate(...)");
        return c21791dM69672c;
    }

    /* renamed from: f */
    public static final Unit m72305f(final Function1 sbpTokenSelectionAction, final C19045c adapterDelegateViewBinding) {
        Intrinsics.checkNotNullParameter(sbpTokenSelectionAction, "$sbpTokenSelectionAction");
        Intrinsics.checkNotNullParameter(adapterDelegateViewBinding, "$this$adapterDelegateViewBinding");
        adapterDelegateViewBinding.m61056P(new Function1() { // from class: w70.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22706u.m72306g(adapterDelegateViewBinding, sbpTokenSelectionAction, (List) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public static final Unit m72306g(C19045c this_adapterDelegateViewBinding, Function1 sbpTokenSelectionAction, List it) {
        Intrinsics.checkNotNullParameter(this_adapterDelegateViewBinding, "$this_adapterDelegateViewBinding");
        Intrinsics.checkNotNullParameter(sbpTokenSelectionAction, "$sbpTokenSelectionAction");
        Intrinsics.checkNotNullParameter(it, "it");
        ImageView ypayCarouselSbpLogo = ((C21791d) this_adapterDelegateViewBinding.m61057Q()).f64247f;
        Intrinsics.checkNotNullExpressionValue(ypayCarouselSbpLogo, "ypayCarouselSbpLogo");
        AbstractC0272a.m854a(this_adapterDelegateViewBinding.m61058R());
        throw null;
    }
}
