package p345jw;

import com.fusion.core.runtime.rendering.FusionAtomRenderingProvider;
import com.fusion.engine.FusionEngine;
import com.fusion.engine.FusionView;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p345jw.InterfaceC17556f;
import p592rx.AbstractC21315f;
import p724wx.AbstractC22842c;

/* renamed from: jw.c */
/* loaded from: classes.dex */
public interface InterfaceC17553c extends InterfaceC17556f {

    /* renamed from: jw.c$a */
    public static final class a {
        /* renamed from: a */
        public static void m57342a(InterfaceC17553c interfaceC17553c, FusionEngine engine) {
            Intrinsics.checkNotNullParameter(engine, "engine");
        }

        /* renamed from: b */
        public static void m57343b(InterfaceC17553c interfaceC17553c, FusionView view) {
            Intrinsics.checkNotNullParameter(view, "view");
        }

        /* renamed from: c */
        public static Map m57344c(InterfaceC17553c interfaceC17553c, AbstractC21315f ids) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            return InterfaceC17556f.a.m57349a(interfaceC17553c, ids);
        }

        /* renamed from: d */
        public static List m57345d(InterfaceC17553c interfaceC17553c, InterfaceC17557g registry) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            return InterfaceC17556f.a.m57350b(interfaceC17553c, registry);
        }

        /* renamed from: e */
        public static List m57346e(InterfaceC17553c interfaceC17553c, AbstractC22842c ids) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            return InterfaceC17556f.a.m57351c(interfaceC17553c, ids);
        }

        /* renamed from: f */
        public static InterfaceC17555e m57347f(InterfaceC17553c interfaceC17553c) {
            return InterfaceC17556f.a.m57352d(interfaceC17553c);
        }

        /* renamed from: g */
        public static FusionAtomRenderingProvider m57348g(InterfaceC17553c interfaceC17553c) {
            return FusionAtomRenderingProvider.f26558c.m32460a();
        }
    }

    /* renamed from: d */
    FusionAtomRenderingProvider mo686d();

    /* renamed from: g */
    void mo689g(FusionEngine fusionEngine);

    /* renamed from: h */
    void mo690h(FusionView fusionView);
}
