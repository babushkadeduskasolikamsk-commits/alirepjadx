package ax;

import android.view.View;
import com.fusion.nodes.standard.AbstractC8853p;
import kotlin.jvm.internal.Intrinsics;
import p310iw.InterfaceC16873a;

/* renamed from: ax.a */
/* loaded from: classes.dex */
public interface InterfaceC3104a {

    /* renamed from: ax.a$a */
    /* loaded from: classes4.dex */
    public static final class a {
        /* renamed from: a */
        public static InterfaceC16873a m14465a(InterfaceC3104a interfaceC3104a, View view, AbstractC8853p node, InterfaceC16873a state) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(state, "state");
            return interfaceC3104a.mo14464d(view, state);
        }

        /* renamed from: b */
        public static InterfaceC16873a m14466b(InterfaceC3104a interfaceC3104a, View view, InterfaceC16873a state) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(state, "state");
            throw new IllegalStateException();
        }

        /* renamed from: c */
        public static void m14467c(InterfaceC3104a interfaceC3104a, View view, AbstractC8853p node, InterfaceC16873a state) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(state, "state");
        }
    }

    /* renamed from: a */
    InterfaceC16873a mo14461a(View view, AbstractC8853p abstractC8853p);

    /* renamed from: b */
    void mo14462b(View view, AbstractC8853p abstractC8853p, InterfaceC16873a interfaceC16873a);

    /* renamed from: c */
    InterfaceC16873a mo14463c(View view, AbstractC8853p abstractC8853p, InterfaceC16873a interfaceC16873a);

    /* renamed from: d */
    InterfaceC16873a mo14464d(View view, InterfaceC16873a interfaceC16873a);
}
