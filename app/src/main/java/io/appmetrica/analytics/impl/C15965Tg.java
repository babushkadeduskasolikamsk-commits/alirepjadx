package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Tg */
/* loaded from: classes6.dex */
public final class C15965Tg implements InterfaceC16640um {

    /* renamed from: a */
    public final /* synthetic */ C16302h9 f46891a;

    /* renamed from: b */
    public final /* synthetic */ C16037Wg f46892b;

    public C15965Tg(C16037Wg c16037Wg, C16302h9 c16302h9) {
        this.f46892b = c16037Wg;
        this.f46891a = c16302h9;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16640um
    /* renamed from: a */
    public final void mo54293a(Object obj) {
        List list = (List) obj;
        C16302h9 c16302h9 = this.f46891a;
        if (AbstractC16391kn.m55074a((Collection) list)) {
            return;
        }
        c16302h9.f47814d = new C16252f9[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            C16538qk c16538qk = (C16538qk) list.get(i11);
            C16252f9[] c16252f9Arr = c16302h9.f47814d;
            Map map = AbstractC16383kf.f48052a;
            C16252f9 c16252f9 = new C16252f9();
            Integer num = c16538qk.f48409a;
            if (num != null) {
                c16252f9.f47667a = num.intValue();
            }
            Integer num2 = c16538qk.f48410b;
            if (num2 != null) {
                c16252f9.f47668b = num2.intValue();
            }
            if (!TextUtils.isEmpty(c16538qk.f48412d)) {
                c16252f9.f47669c = c16538qk.f48412d;
            }
            c16252f9.f47670d = c16538qk.f48411c;
            c16252f9Arr[i11] = c16252f9;
            this.f46892b.f47034g += CodedOutputByteBufferNano.computeMessageSizeNoTag(c16302h9.f47814d[i11]);
            this.f46892b.f47034g += CodedOutputByteBufferNano.computeTagSize(10);
        }
    }
}
