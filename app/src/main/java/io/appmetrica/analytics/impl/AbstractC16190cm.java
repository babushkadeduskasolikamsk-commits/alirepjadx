package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* renamed from: io.appmetrica.analytics.impl.cm */
/* loaded from: classes6.dex */
public abstract class AbstractC16190cm {
    /* renamed from: a */
    public final ProtobufStateStorage<Object> m54679a(@NonNull Context context) {
        return mo54359a(context, mo54360c(context));
    }

    @NonNull
    /* renamed from: a */
    public abstract ProtobufStateStorage<Object> mo54359a(@NonNull Context context, @NonNull IBinaryDataHelper iBinaryDataHelper);

    /* renamed from: b */
    public final ProtobufStateStorage<Object> m54680b(@NonNull Context context) {
        return mo54359a(context, mo54361d(context));
    }

    @NonNull
    /* renamed from: c */
    public abstract IBinaryDataHelper mo54360c(@NonNull Context context);

    @NonNull
    /* renamed from: d */
    public abstract IBinaryDataHelper mo54361d(@NonNull Context context);
}
