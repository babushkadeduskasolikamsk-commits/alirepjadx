package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;

/* renamed from: io.appmetrica.analytics.impl.pl */
/* loaded from: classes6.dex */
public final class C16514pl {

    /* renamed from: a */
    public final ProtobufStateStorage f48363a;

    /* renamed from: b */
    public final C16691wn f48364b;

    public C16514pl(ProtobufStateStorage protobufStateStorage, C16691wn c16691wn) {
        this.f48363a = protobufStateStorage;
        this.f48364b = c16691wn;
    }

    /* renamed from: a */
    public final C16539ql m55239a() {
        String strOptStringOrNull;
        C16691wn c16691wn = this.f48364b;
        synchronized (c16691wn) {
            strOptStringOrNull = JsonUtils.optStringOrNull(c16691wn.f48834a.m55623a(), "device_id");
        }
        return new C16539ql(strOptStringOrNull, this.f48364b.m55552a(), (C16639ul) this.f48363a.read());
    }

    public C16514pl(Context context) {
        this(C16165bm.m54643a(C16639ul.class).m54679a(context), C16278ga.m54855h().m54881z().m53695a());
    }
}
