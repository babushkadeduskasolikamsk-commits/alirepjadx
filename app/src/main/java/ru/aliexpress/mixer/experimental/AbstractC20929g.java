package ru.aliexpress.mixer.experimental;

import com.alibaba.wireless.security.SecExceptionCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse;

/* renamed from: ru.aliexpress.mixer.experimental.g */
/* loaded from: classes3.dex */
public abstract class AbstractC20929g {
    /* renamed from: a */
    public static final boolean m67055a(WidgetResponse widgetResponse) {
        WidgetResponse.StaticProps staticProps = widgetResponse.getStaticProps();
        if (staticProps != null) {
            return Intrinsics.areEqual(staticProps.getIncludeInMetaTemplate(), Boolean.TRUE);
        }
        return false;
    }

    /* renamed from: b */
    public static final WidgetResponse m67056b(WidgetResponse widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (!m67055a(widget)) {
            return null;
        }
        List children = widget.getChildren();
        ArrayList arrayList = new ArrayList();
        Iterator it = children.iterator();
        while (it.hasNext()) {
            WidgetResponse widgetResponseM67056b = m67056b((WidgetResponse) it.next());
            if (widgetResponseM67056b != null) {
                arrayList.add(widgetResponseM67056b);
            }
        }
        return WidgetResponse.m67017b(widget, null, null, null, "IMMEDIATELY", null, null, null, arrayList, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, null);
    }
}
