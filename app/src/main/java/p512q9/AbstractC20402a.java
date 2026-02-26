package p512q9;

import android.support.v4.media.AbstractC0272a;
import com.alibaba.appmonitor.event.AbstractC4264g;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.model.UTDimensionValueSet;
import java.util.List;
import java.util.Map;
import p453o9.C19606a;

/* renamed from: q9.a */
/* loaded from: classes4.dex */
public abstract class AbstractC20402a {
    /* renamed from: a */
    public static void m65310a(Map map) {
        Integer eventId;
        for (Map.Entry entry : map.entrySet()) {
            UTDimensionValueSet uTDimensionValueSet = (UTDimensionValueSet) entry.getKey();
            if (((List) entry.getValue()).size() != 0 && (eventId = uTDimensionValueSet.getEventId()) != null) {
                EventType.getEventType(eventId.intValue());
                AbstractC0272a.m854a(C19606a.m62617a().m62620d(AbstractC4264g.class, new Object[0]));
                throw null;
            }
            C19606a.m62617a().m62619c(uTDimensionValueSet);
        }
    }
}
