package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.core.mixer.notifications.AerMixerNotificationManager;
import com.aliexpress.aer.core.mixer.notifications.MixerNotification;
import com.aliexpress.aer.webview.data.pojo.Event;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.k */
/* loaded from: classes4.dex */
public final class C7526k implements InterfaceC7519d {

    /* renamed from: a */
    public final Function0 f23350a;

    /* renamed from: b */
    public final String f23351b;

    public C7526k(Function0 getMixerIds) {
        Intrinsics.checkNotNullParameter(getMixerIds, "getMixerIds");
        this.f23350a = getMixerIds;
        this.f23351b = "SEND_MIXER_EVENT";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        List list = (List) this.f23350a.invoke();
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                Object obj = event.getPayload().get("eventName");
                String str = obj instanceof String ? (String) obj : null;
                if (str == null) {
                    return event.makeError("eventName is null or cannot be casted to String");
                }
                Object obj2 = event.getPayload().get("eventParams");
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 == null) {
                    str2 = "{}";
                }
                try {
                    JsonObject jsonObjectM71709l = AbstractC22454i.m71709l(AbstractC22443a.f66721d.m71661h(str2));
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new MixerNotification.WebViewMixerEvent(str, jsonObjectM71709l, (String) it.next()));
                    }
                    AerMixerNotificationManager aerMixerNotificationManager = AerMixerNotificationManager.f17877a;
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        aerMixerNotificationManager.m20950b((MixerNotification) it2.next());
                    }
                    return Event.makeSuccess$default(event, null, 1, null);
                } catch (Exception unused) {
                    return event.makeError("cannot parse event params");
                }
            }
        }
        return event.makeError("mixerIds is null or empty");
    }
}
