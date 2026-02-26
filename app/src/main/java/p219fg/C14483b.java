package p219fg;

import com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl;
import com.aliexpress.aer.core.utils.C5291c;
import de0.C14022b;
import java.util.HashMap;
import java.util.Map;
import je0.C17496b;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.C19730t;
import ru.aliexpress.mixer.AbstractC20895a;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ru.aliexpress.mixer.experimental.MetaTemplateFetcher;
import ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource;

/* renamed from: fg.b */
/* loaded from: classes.dex */
public final class C14483b {

    /* renamed from: a */
    public static final C14483b f42840a = new C14483b();

    /* renamed from: b */
    public static final OnlineDataSource f42841b = new OnlineDataSource(new AerMixerBackendImpl(), new C14022b(AbstractC20895a.m66872a(C17496b.f50573a.m57195a()).m66871a()));

    /* renamed from: c */
    public static HashMap f42842c = new HashMap();

    /* renamed from: f */
    public static final Unit m50981f(String str, MixerRequestMeta request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.m66890p(MixerRequestMeta.Method.GET);
        request.m66891q(str);
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public final MetaTemplateFetcher m50982b(C20900a interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!C5291c.m21528k().m15243f()) {
            return null;
        }
        MixerRequestMeta mixerRequestMeta = new MixerRequestMeta();
        interceptor.m66899d(mixerRequestMeta, CollectionsKt.emptyList());
        return (MetaTemplateFetcher) f42842c.get(m50984d(mixerRequestMeta.m66885k()));
    }

    /* renamed from: c */
    public final void m50983c() {
        HashMap map;
        synchronized (this) {
            map = f42842c;
            f42842c = new HashMap();
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            MetaTemplateFetcher metaTemplateFetcher = (MetaTemplateFetcher) entry.getValue();
            m50985e(str);
            metaTemplateFetcher.m66916j();
        }
    }

    /* renamed from: d */
    public final String m50984d(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        m50986g(path);
        if (StringsKt.startsWith$default(path, "/", false, 2, (Object) null)) {
            return path;
        }
        return "/" + path;
    }

    /* renamed from: e */
    public final void m50985e(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (C5291c.m21528k().m15243f()) {
            final String strM50984d = m50984d(path);
            if (f42842c.containsKey(strM50984d)) {
                return;
            }
            HashMap map = f42842c;
            OnlineDataSource onlineDataSource = f42841b;
            C20900a c20900a = new C20900a();
            c20900a.m66896a(new Function1() { // from class: fg.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C14483b.m50981f(strM50984d, (MixerRequestMeta) obj);
                }
            });
            map.put(strM50984d, new MetaTemplateFetcher(onlineDataSource, c20900a, null, 4, null));
        }
    }

    /* renamed from: g */
    public final void m50986g(String str) {
        if (StringsKt.isBlank(str)) {
            throw new IllegalStateException("path should be not empty");
        }
        if (C19730t.f58162l.m63356f(str) == null) {
            return;
        }
        throw new IllegalStateException((str + " must be relative. Absolute urls are not supported").toString());
    }
}
