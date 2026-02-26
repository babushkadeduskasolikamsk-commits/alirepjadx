package de0;

import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.data.dataSources.response.AsyncWidgetsResponse;
import va0.AbstractC22443a;

/* renamed from: de0.b */
/* loaded from: classes3.dex */
public final class C14022b implements InterfaceC14021a {

    /* renamed from: a */
    public final AbstractC22443a f41547a;

    public C14022b(AbstractC22443a json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f41547a = json;
    }

    @Override // de0.InterfaceC14021a
    /* renamed from: a */
    public AsyncWidgetsResponse mo49614a(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return (AsyncWidgetsResponse) this.f41547a.mo65389c(AsyncWidgetsResponse.INSTANCE.serializer(), string);
    }

    @Override // de0.InterfaceC14021a
    public MixerResponseBody decode(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return (MixerResponseBody) this.f41547a.mo65389c(MixerResponseBody.INSTANCE.serializer(), string);
    }
}
