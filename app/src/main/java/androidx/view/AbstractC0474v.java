package androidx.view;

import androidx.view.InterfaceC2178v;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.v */
/* loaded from: classes.dex */
public abstract class AbstractC0474v {

    /* renamed from: androidx.activity.v$a */
    public static final class a extends AbstractC0472t {

        /* renamed from: d */
        public final /* synthetic */ Function1 f1256d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z11, Function1 function1) {
            super(z11);
            this.f1256d = function1;
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            this.f1256d.invoke(this);
        }
    }

    /* renamed from: a */
    public static final AbstractC0472t m1273a(OnBackPressedDispatcher onBackPressedDispatcher, InterfaceC2178v interfaceC2178v, boolean z11, Function1 onBackPressed) {
        Intrinsics.checkNotNullParameter(onBackPressedDispatcher, "<this>");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        a aVar = new a(z11, onBackPressed);
        if (interfaceC2178v != null) {
            onBackPressedDispatcher.m1172i(interfaceC2178v, aVar);
            return aVar;
        }
        onBackPressedDispatcher.m1171h(aVar);
        return aVar;
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC0472t m1274b(OnBackPressedDispatcher onBackPressedDispatcher, InterfaceC2178v interfaceC2178v, boolean z11, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC2178v = null;
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return m1273a(onBackPressedDispatcher, interfaceC2178v, z11, function1);
    }
}
