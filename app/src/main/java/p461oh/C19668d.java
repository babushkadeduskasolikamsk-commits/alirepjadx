package p461oh;

import ch.C3687a;
import com.aliexpress.aer.core.cookie.C4851a;
import com.aliexpress.service.app.AbstractC8160a;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import p815zg.InterfaceC23407a;

/* renamed from: oh.d */
/* loaded from: classes.dex */
public final class C19668d {

    /* renamed from: a */
    public static final C19668d f57656a = new C19668d();

    /* renamed from: b */
    public static final Lazy f57657b = LazyKt.lazy(new Function0() { // from class: oh.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C19668d.m62791b();
        }
    });

    /* renamed from: b */
    public static final C3687a m62791b() {
        File file = new File(AbstractC8160a.m30717b().getCacheDir(), "MixerCache");
        C4851a c4851a = C4851a.f17343c;
        C19670f c19670f = C19670f.f57658a;
        return new C3687a(file, c4851a, c19670f.m62803k(), c19670f.m62802j(), c19670f.m62801i(), c19670f.m62800h());
    }

    /* renamed from: c */
    public final InterfaceC23407a m62792c() {
        return (InterfaceC23407a) f57657b.getValue();
    }
}
