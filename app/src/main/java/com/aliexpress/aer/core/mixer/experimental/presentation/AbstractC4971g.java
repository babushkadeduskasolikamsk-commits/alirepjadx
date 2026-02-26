package com.aliexpress.aer.core.mixer.experimental.presentation;

import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import gg.AbstractC14837a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import ki.C17775a;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.data.MixerRequestMeta;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.presentation.g */
/* loaded from: classes.dex */
public abstract class AbstractC4971g {
    /* renamed from: b */
    public static final void m20576b(MixerRequestMeta mixerRequestMeta, MixerArgs mixerArgs) {
        String baseUrl = mixerArgs.getBaseUrl();
        if (baseUrl == null) {
            baseUrl = C17775a.f52774a.m57927a();
        }
        mixerRequestMeta.m66886l(baseUrl);
        String path = mixerArgs.getPath();
        if (path != null) {
            mixerRequestMeta.m66891q(path);
        }
        MixerRequestMeta.Method method = mixerArgs.getMethod();
        if (method != null) {
            mixerRequestMeta.m66890p(method);
        }
        JsonObject bodyJsonElement = mixerArgs.getBodyJsonElement();
        if (bodyJsonElement != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(bodyJsonElement.size()));
            Iterator<T> it = bodyJsonElement.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), AbstractC14837a.m52030c((JsonElement) entry.getValue()));
            }
            mixerRequestMeta.m66887m(linkedHashMap);
        }
        for (Pair<String, String> pair : mixerArgs.getQuery()) {
            mixerRequestMeta.m66876b(pair.component1(), pair.component2());
        }
        for (Pair<String, String> pair2 : mixerArgs.getHeaders()) {
            mixerRequestMeta.m66875a(pair2.component1(), pair2.component2());
        }
    }

    /* renamed from: c */
    public static final C20900a m20577c(final MixerArgs mixerArgs) {
        Intrinsics.checkNotNullParameter(mixerArgs, "<this>");
        C20900a c20900a = new C20900a();
        c20900a.m66896a(new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.presentation.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC4971g.m20578d(mixerArgs, (MixerRequestMeta) obj);
            }
        });
        Iterator<String> it = mixerArgs.getInterceptors().iterator();
        while (it.hasNext()) {
            c20900a.m66897b(it.next());
        }
        return c20900a;
    }

    /* renamed from: d */
    public static final Unit m20578d(MixerArgs mixerArgs, MixerRequestMeta meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        m20576b(meta, mixerArgs);
        return Unit.INSTANCE;
    }
}
