package com.google.android.datatransport.cct.internal;

import az.AbstractC3107a;
import com.google.android.datatransport.cct.internal.ClientInfo;

/* renamed from: com.google.android.datatransport.cct.internal.b */
/* loaded from: classes.dex */
public final class C8876b extends ClientInfo {

    /* renamed from: a */
    public final ClientInfo.ClientType f27702a;

    /* renamed from: b */
    public final AbstractC3107a f27703b;

    /* renamed from: com.google.android.datatransport.cct.internal.b$b */
    public static final class b extends ClientInfo.AbstractC8872a {

        /* renamed from: a */
        public ClientInfo.ClientType f27704a;

        /* renamed from: b */
        public AbstractC3107a f27705b;

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.AbstractC8872a
        /* renamed from: a */
        public ClientInfo mo33567a() {
            return new C8876b(this.f27704a, this.f27705b);
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.AbstractC8872a
        /* renamed from: b */
        public ClientInfo.AbstractC8872a mo33568b(AbstractC3107a abstractC3107a) {
            this.f27705b = abstractC3107a;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.AbstractC8872a
        /* renamed from: c */
        public ClientInfo.AbstractC8872a mo33569c(ClientInfo.ClientType clientType) {
            this.f27704a = clientType;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    /* renamed from: b */
    public AbstractC3107a mo33565b() {
        return this.f27703b;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    /* renamed from: c */
    public ClientInfo.ClientType mo33566c() {
        return this.f27702a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ClientInfo) {
            ClientInfo clientInfo = (ClientInfo) obj;
            ClientInfo.ClientType clientType = this.f27702a;
            if (clientType != null ? clientType.equals(clientInfo.mo33566c()) : clientInfo.mo33566c() == null) {
                AbstractC3107a abstractC3107a = this.f27703b;
                if (abstractC3107a != null ? abstractC3107a.equals(clientInfo.mo33565b()) : clientInfo.mo33565b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        ClientInfo.ClientType clientType = this.f27702a;
        int iHashCode = ((clientType == null ? 0 : clientType.hashCode()) ^ 1000003) * 1000003;
        AbstractC3107a abstractC3107a = this.f27703b;
        return iHashCode ^ (abstractC3107a != null ? abstractC3107a.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f27702a + ", androidClientInfo=" + this.f27703b + "}";
    }

    public C8876b(ClientInfo.ClientType clientType, AbstractC3107a abstractC3107a) {
        this.f27702a = clientType;
        this.f27703b = abstractC3107a;
    }
}
