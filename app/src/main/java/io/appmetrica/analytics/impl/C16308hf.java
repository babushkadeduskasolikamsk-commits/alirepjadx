package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateSerializer;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.hf */
/* loaded from: classes6.dex */
public final class C16308hf implements ProtobufStateStorage {

    /* renamed from: a */
    public final String f47830a;

    /* renamed from: b */
    public final IBinaryDataHelper f47831b;

    /* renamed from: c */
    public final ProtobufStateSerializer f47832c;

    /* renamed from: d */
    public final ProtobufConverter f47833d;

    public C16308hf(@NonNull String str, @NonNull IBinaryDataHelper iBinaryDataHelper, @NonNull ProtobufStateSerializer<MessageNano> protobufStateSerializer, @NonNull ProtobufConverter<Object, MessageNano> protobufConverter) {
        this.f47830a = str;
        this.f47831b = iBinaryDataHelper;
        this.f47832c = protobufStateSerializer;
        this.f47833d = protobufConverter;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage
    public final void delete() {
        this.f47831b.remove(this.f47830a);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage
    @NonNull
    public final Object read() {
        try {
            byte[] bArr = this.f47831b.get(this.f47830a);
            if (bArr != null && bArr.length != 0) {
                return this.f47833d.toModel(this.f47832c.toState(bArr));
            }
            return this.f47833d.toModel(this.f47832c.defaultValue());
        } catch (Throwable unused) {
            return this.f47833d.toModel(this.f47832c.defaultValue());
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage
    public final void save(@NonNull Object obj) {
        this.f47831b.insert(this.f47830a, this.f47832c.toByteArray(this.f47833d.fromModel(obj)));
    }
}
