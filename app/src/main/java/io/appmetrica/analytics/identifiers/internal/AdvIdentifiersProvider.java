package io.appmetrica.analytics.identifiers.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.identifiers.impl.C15463a;
import io.appmetrica.analytics.identifiers.impl.C15465c;
import io.appmetrica.analytics.identifiers.impl.C15466d;
import io.appmetrica.analytics.identifiers.impl.InterfaceC15464b;

@Keep
/* loaded from: classes5.dex */
public class AdvIdentifiersProvider {

    /* renamed from: a */
    public static final /* synthetic */ int f45852a = 0;
    private static final C15466d retriever = new C15466d();

    public static Bundle requestIdentifiers(@NonNull Context context, @NonNull Bundle bundle) {
        C15465c c15465cMo53604a;
        InterfaceC15464b interfaceC15464b = (InterfaceC15464b) retriever.f45835a.get(bundle.getString("io.appmetrica.analytics.identifiers.extra.PROVIDER"));
        if (interfaceC15464b == null || (c15465cMo53604a = interfaceC15464b.mo53604a(context)) == null) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        C15463a c15463a = c15465cMo53604a.f45833b;
        if (c15463a != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("io.appmetrica.analytics.identifiers.extra.PROVIDER", c15463a.f45829a);
            bundle3.putString("io.appmetrica.analytics.identifiers.extra.ID", c15463a.f45830b);
            Boolean bool = c15463a.f45831c;
            if (bool != null) {
                bundle3.putBoolean("io.appmetrica.analytics.identifiers.extra.LIMITED", bool.booleanValue());
            }
            bundle2.putBundle("io.appmetrica.analytics.identifiers.extra.TRACKING_INFO", bundle3);
        }
        bundle2.putString("io.appmetrica.analytics.identifiers.extra.STATUS", c15465cMo53604a.f45832a.getValue());
        bundle2.putString("io.appmetrica.analytics.identifiers.extra.ERROR_MESSAGE", c15465cMo53604a.f45834c);
        return bundle2;
    }
}
