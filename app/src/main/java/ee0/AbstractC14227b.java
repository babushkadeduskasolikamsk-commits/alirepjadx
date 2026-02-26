package ee0;

import he0.C15111b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse;
import ru.aliexpress.mixer.experimental.data.models.AsyncType;

/* renamed from: ee0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC14227b {
    /* renamed from: a */
    public static final List m50289a(WidgetResponse widgetResponse) {
        Intrinsics.checkNotNullParameter(widgetResponse, "<this>");
        List listListOf = CollectionsKt.listOf(widgetResponse);
        List children = widgetResponse.getChildren();
        ArrayList arrayList = new ArrayList();
        Iterator it = children.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, m50289a((WidgetResponse) it.next()));
        }
        return CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
    }

    /* renamed from: b */
    public static final C15111b m50290b(WidgetResponse widgetResponse) {
        String moleculeUrl;
        Intrinsics.checkNotNullParameter(widgetResponse, "<this>");
        WidgetResponse.StaticProps staticProps = widgetResponse.getStaticProps();
        if (staticProps == null || (moleculeUrl = staticProps.getMoleculeUrl()) == null) {
            return null;
        }
        String uuid = widgetResponse.getUuid();
        String name = widgetResponse.getName();
        String version = widgetResponse.getVersion();
        AsyncType asyncTypeM50288a = AbstractC14226a.m50288a(widgetResponse.getAsyncType());
        WidgetResponse.State state = widgetResponse.getState();
        String realError = state != null ? state.getRealError() : null;
        JsonObject props = widgetResponse.getProps();
        JsonObject params = widgetResponse.getStaticProps().getParams();
        WidgetResponse.State state2 = widgetResponse.getState();
        JsonObject data = state2 != null ? state2.getData() : null;
        boolean zAreEqual = Intrinsics.areEqual(widgetResponse.getStaticProps().getIncludeInMetaTemplate(), Boolean.TRUE);
        WidgetResponse.State state3 = widgetResponse.getState();
        boolean z11 = state3 != null && state3.getIsHidden();
        List children = widgetResponse.getChildren();
        ArrayList arrayList = new ArrayList();
        Iterator it = children.iterator();
        while (it.hasNext()) {
            C15111b c15111bM50290b = m50290b((WidgetResponse) it.next());
            if (c15111bM50290b != null) {
                arrayList.add(c15111bM50290b);
            }
        }
        return new C15111b(uuid, name, version, asyncTypeM50288a, realError, moleculeUrl, props, params, data, zAreEqual, z11, arrayList);
    }
}
