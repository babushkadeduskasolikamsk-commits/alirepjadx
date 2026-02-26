package com.google.android.datatransport.cct.internal;

import az.AbstractC3107a;
import com.google.android.datatransport.cct.internal.C8876b;

/* loaded from: classes.dex */
public abstract class ClientInfo {

    public enum ClientType {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        private final int value;

        ClientType(int i11) {
            this.value = i11;
        }
    }

    /* renamed from: com.google.android.datatransport.cct.internal.ClientInfo$a */
    public static abstract class AbstractC8872a {
        /* renamed from: a */
        public abstract ClientInfo mo33567a();

        /* renamed from: b */
        public abstract AbstractC8872a mo33568b(AbstractC3107a abstractC3107a);

        /* renamed from: c */
        public abstract AbstractC8872a mo33569c(ClientType clientType);
    }

    /* renamed from: a */
    public static AbstractC8872a m33564a() {
        return new C8876b.b();
    }

    /* renamed from: b */
    public abstract AbstractC3107a mo33565b();

    /* renamed from: c */
    public abstract ClientType mo33566c();
}
