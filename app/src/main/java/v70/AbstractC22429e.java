package v70;

import android.support.v4.media.AbstractC0272a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import m60.AbstractC19044b;
import m60.C19045c;
import m60.C19047e;
import t70.C21790c;

/* renamed from: v70.e */
/* loaded from: classes4.dex */
public abstract class AbstractC22429e {

    /* renamed from: v70.e$a */
    public static final class a implements Function3 {

        /* renamed from: a */
        public static final a f66656a = new a();

        /* renamed from: a */
        public final Boolean m71602a(Object obj, List list, int i11) {
            Intrinsics.checkNotNullParameter(list, "<unused var>");
            return false;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m71602a(obj, (List) obj2, ((Number) obj3).intValue());
        }
    }

    /* renamed from: v70.e$b */
    public static final class b implements Function1 {

        /* renamed from: a */
        public static final b f66657a = new b();

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LayoutInflater invoke(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return LayoutInflater.from(parent.getContext());
        }
    }

    /* renamed from: e */
    public static final AbstractC19044b m71597e(final Function1 cardSelectionHandler) {
        Intrinsics.checkNotNullParameter(cardSelectionHandler, "cardSelectionHandler");
        return new C19047e(new Function2() { // from class: v70.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AbstractC22429e.m71598f((LayoutInflater) obj, (ViewGroup) obj2);
            }
        }, a.f66656a, new Function1() { // from class: v70.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22429e.m71599g(cardSelectionHandler, (C19045c) obj);
            }
        }, b.f66657a);
    }

    /* renamed from: f */
    public static final C21790c m71598f(LayoutInflater layoutInflater, ViewGroup root) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(root, "root");
        C21790c c21790cM69669c = C21790c.m69669c(layoutInflater, root, false);
        Intrinsics.checkNotNullExpressionValue(c21790cM69669c, "inflate(...)");
        return c21790cM69669c;
    }

    /* renamed from: g */
    public static final Unit m71599g(final Function1 cardSelectionHandler, final C19045c adapterDelegateViewBinding) {
        Intrinsics.checkNotNullParameter(cardSelectionHandler, "$cardSelectionHandler");
        Intrinsics.checkNotNullParameter(adapterDelegateViewBinding, "$this$adapterDelegateViewBinding");
        adapterDelegateViewBinding.m61056P(new Function1() { // from class: v70.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC22429e.m71600h(adapterDelegateViewBinding, cardSelectionHandler, (List) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: h */
    public static final Unit m71600h(final C19045c this_adapterDelegateViewBinding, final Function1 cardSelectionHandler, List it) {
        Intrinsics.checkNotNullParameter(this_adapterDelegateViewBinding, "$this_adapterDelegateViewBinding");
        Intrinsics.checkNotNullParameter(cardSelectionHandler, "$cardSelectionHandler");
        Intrinsics.checkNotNullParameter(it, "it");
        ((C21790c) this_adapterDelegateViewBinding.m61057Q()).getRoot().setOnClickListener(new View.OnClickListener() { // from class: v70.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC22429e.m71601i(cardSelectionHandler, this_adapterDelegateViewBinding, view);
            }
        });
        AbstractC0272a.m854a(this_adapterDelegateViewBinding.m61058R());
        throw null;
    }

    /* renamed from: i */
    public static final void m71601i(Function1 cardSelectionHandler, C19045c this_adapterDelegateViewBinding, View view) {
        Intrinsics.checkNotNullParameter(cardSelectionHandler, "$cardSelectionHandler");
        Intrinsics.checkNotNullParameter(this_adapterDelegateViewBinding, "$this_adapterDelegateViewBinding");
        AbstractC0272a.m854a(this_adapterDelegateViewBinding.m61058R());
        throw null;
    }
}
