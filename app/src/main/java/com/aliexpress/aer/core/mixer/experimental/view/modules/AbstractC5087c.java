package com.aliexpress.aer.core.mixer.experimental.view.modules;

import com.aliexpress.service.eventcenter.EventType;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.modules.c */
/* loaded from: classes.dex */
public abstract class AbstractC5087c {
    /* renamed from: a */
    public static final EventType m20914a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return EventType.build(str, 0);
    }

    /* renamed from: b */
    public static final EventType m20915b(String str) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            EventType eventTypeM20914a = m20914a(str);
            Intrinsics.checkNotNullExpressionValue(eventTypeM20914a, "defaultEventType(...)");
            return eventTypeM20914a;
        }
        String str2 = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{StringUtils.PROCESS_POSTFIX_DELIMITER}, false, 0, 6, (Object) null), 1);
        if (str2 == null) {
            EventType eventTypeM20914a2 = m20914a(str);
            Intrinsics.checkNotNullExpressionValue(eventTypeM20914a2, "defaultEventType(...)");
            return eventTypeM20914a2;
        }
        String str3 = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{StringUtils.PROCESS_POSTFIX_DELIMITER}, false, 0, 6, (Object) null), 1);
        if (str3 == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) {
            EventType eventTypeM20914a3 = m20914a(str);
            Intrinsics.checkNotNullExpressionValue(eventTypeM20914a3, "defaultEventType(...)");
            return eventTypeM20914a3;
        }
        EventType eventTypeBuild = EventType.build(str2, intOrNull.intValue());
        Intrinsics.checkNotNullExpressionValue(eventTypeBuild, "build(...)");
        return eventTypeBuild;
    }
}
