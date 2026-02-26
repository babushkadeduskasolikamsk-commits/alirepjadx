package ni;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p350k0.C17623f;

/* renamed from: ni.f */
/* loaded from: classes4.dex */
public final class C19471f extends AbstractC19466a {

    /* renamed from: c */
    public final C17623f f57081c = new C17623f();

    /* renamed from: j */
    public static final boolean m62412j(Map map) {
        boolean z11;
        Intrinsics.checkNotNullParameter(map, "map");
        Iterator it = map.entrySet().iterator();
        while (true) {
            while (it.hasNext()) {
                z11 = z11 && ((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue();
            }
            return z11;
        }
    }

    @Override // ni.AbstractC19466a
    /* renamed from: f */
    public Function1 mo62404f() {
        return new Function1() { // from class: ni.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C19471f.m62412j((Map) obj));
            }
        };
    }

    @Override // ni.AbstractC19466a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C17623f mo62403e() {
        return this.f57081c;
    }
}
