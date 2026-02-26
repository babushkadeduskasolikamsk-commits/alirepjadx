package p298ih;

import com.aliexpress.aer.core.network.shared.interceptors.common.rewriter.RewriterConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import p676vh.InterfaceC22501b;
import p676vh.InterfaceC22502c;
import p676vh.InterfaceC22504e;
import p676vh.InterfaceC22506g;
import p709wh.AbstractC22757b;
import p745xh.C22991a;
import ra0.AbstractC20722a;

/* renamed from: ih.d */
/* loaded from: classes.dex */
public abstract class AbstractC15396d {

    /* renamed from: a */
    public final InterfaceC22502c f45479a;

    public AbstractC15396d(final String configKey, final RewriterConfig defaultConfig) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        this.f45479a = C22991a.f68269m.mo71811a(new InterfaceC22504e.a(configKey, null, new InterfaceC22501b() { // from class: ih.c
            @Override // p676vh.InterfaceC22501b
            /* renamed from: a */
            public final Object mo21435a(InterfaceC22506g interfaceC22506g) {
                return AbstractC15396d.m53459b(configKey, defaultConfig, interfaceC22506g);
            }
        }, 2, null));
    }

    /* renamed from: b */
    public static final List m53459b(String str, RewriterConfig rewriterConfig, InterfaceC22506g DynamicConfigEntryRequest) {
        Intrinsics.checkNotNullParameter(DynamicConfigEntryRequest, "$this$DynamicConfigEntryRequest");
        RewriterConfig rewriterConfig2 = (RewriterConfig) AbstractC22757b.m72411b(DynamicConfigEntryRequest, str, AbstractC20722a.m66310u(RewriterConfig.INSTANCE.serializer()));
        if (rewriterConfig2 != null) {
            rewriterConfig = rewriterConfig2;
        }
        Map mapM21251d = rewriterConfig.getRewriteUrls();
        ArrayList arrayList = new ArrayList(mapM21251d.size());
        for (Map.Entry entry : mapM21251d.entrySet()) {
            String str2 = (String) entry.getKey();
            arrayList.add(TuplesKt.m57998to(new Regex(str2), (String) entry.getValue()));
        }
        return arrayList;
    }

    /* renamed from: c */
    public final String m53460c(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List<Pair> list = (List) this.f45479a.getValue();
        if (list == null) {
            return url;
        }
        for (Pair pair : list) {
            Regex regex = (Regex) pair.component1();
            String str = (String) pair.component2();
            if (regex.containsMatchIn(url)) {
                return regex.replace(url, str);
            }
        }
        return url;
    }
}
