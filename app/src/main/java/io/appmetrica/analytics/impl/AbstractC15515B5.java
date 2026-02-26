package io.appmetrica.analytics.impl;

import com.adjust.sdk.Constants;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* renamed from: io.appmetrica.analytics.impl.B5 */
/* loaded from: classes6.dex */
public abstract class AbstractC15515B5 {

    /* renamed from: a */
    public static final Map f45915a;

    static {
        HashMap map = new HashMap();
        map.put(Constants.REFERRER_API_GOOGLE, AdTrackingInfo.Provider.GOOGLE);
        map.put(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI, AdTrackingInfo.Provider.HMS);
        map.put("yandex", AdTrackingInfo.Provider.YANDEX);
        f45915a = Collections.unmodifiableMap(map);
    }
}
