package com.aliexpress.aer.module.aer.channels.navigation;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSON;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.utils.C5294f;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.data.MixerRequestMeta;

/* renamed from: com.aliexpress.aer.module.aer.channels.navigation.a */
/* loaded from: classes.dex */
public final class C7043a {

    /* renamed from: a */
    public Uri f22179a;

    /* renamed from: a */
    public final Fragment m26866a() {
        AerMixerFragment.Companion companion = AerMixerFragment.INSTANCE;
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21548a().m21517b());
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("analyticsPageName", "BigSave"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri uri = this.f22179a;
        if (uri != null) {
            for (String str : uri.getQueryParameterNames()) {
                String queryParameter = uri.getQueryParameter(str);
                if (queryParameter != null) {
                    mapMutableMapOf.put(str, queryParameter);
                    linkedHashMap.put(str, queryParameter);
                }
            }
        }
        builder.m20731l(linkedHashMap.isEmpty() ? MixerRequestMeta.Method.GET : MixerRequestMeta.Method.POST);
        builder.m20733n(mapMutableMapOf);
        builder.m20734o(JSON.toJSONString(new HashMap(mapMutableMapOf)));
        builder.m20728i(linkedHashMap);
        this.f22179a = null;
        return AerMixerFragment.Companion.m20700b(companion, builder.m20722b(), false, false, 6, null);
    }

    /* renamed from: b */
    public final void m26867b(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f22179a = uri;
    }
}
