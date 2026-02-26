package ch;

import com.aliexpress.aer.core.network.model.request.Configuration;
import com.aliexpress.service.app.AbstractC8160a;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19690c;
import okhttp3.C19769x;
import okhttp3.InterfaceC19723m;
import p519qh.AbstractC20479b;

/* renamed from: ch.e */
/* loaded from: classes.dex */
public final class C3691e {

    /* renamed from: a */
    public final Map f12582a;

    /* renamed from: b */
    public final Lazy f12583b;

    public C3691e(final InterfaceC19723m cookieJar, final File cacheDirectory) {
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        Intrinsics.checkNotNullParameter(cacheDirectory, "cacheDirectory");
        this.f12582a = new LinkedHashMap();
        this.f12583b = LazyKt.lazy(new Function0() { // from class: ch.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C3691e.m15955b(cookieJar, cacheDirectory);
            }
        });
    }

    /* renamed from: b */
    public static final C19769x m15955b(InterfaceC19723m interfaceC19723m, File file) {
        return new C19769x.a().m63635i(interfaceC19723m).m63631e(new C19690c(file, 52428800L)).m63623U(false).m63630d();
    }

    /* renamed from: c */
    public final C19769x m15956c(Configuration configuration) {
        return AbstractC20479b.m65476d(AbstractC8160a.m30717b(), AbstractC20479b.m65480h(m15957d().m63573C(), configuration.getTimeout()), configuration.getCertificates(), false, 4, null).m63630d();
    }

    /* renamed from: d */
    public final C19769x m15957d() {
        return (C19769x) this.f12583b.getValue();
    }

    /* renamed from: e */
    public final C19769x m15958e(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Map map = this.f12582a;
        String key = configuration.getKey();
        Object objM15956c = map.get(key);
        if (objM15956c == null) {
            objM15956c = m15956c(configuration);
            map.put(key, objM15956c);
        }
        return (C19769x) objM15956c;
    }
}
