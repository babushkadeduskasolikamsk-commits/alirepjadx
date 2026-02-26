package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Ld */
/* loaded from: classes6.dex */
public final class C15771Ld implements InterfaceC16100Z7 {

    /* renamed from: a */
    public final C15843Od f46451a;

    /* renamed from: b */
    public final C15713J3 f46452b;

    /* renamed from: c */
    public final C16403la f46453c;

    /* renamed from: d */
    public final C16233ef f46454d;

    public C15771Ld() {
        this(new C15843Od(), new C15713J3(), new C16403la(100), new C16233ef());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C16135ai> fromModel(@NonNull C15747Kd c15747Kd) {
        C16135ai c16135aiFromModel;
        C16576s8 c16576s8 = new C16576s8();
        c16576s8.f48538a = c15747Kd.f46393a;
        c16576s8.f48543f = new C16301h8();
        C15795Md c15795Md = c15747Kd.f46394b;
        C16251f8 c16251f8 = new C16251f8();
        c16251f8.f47661a = StringUtils.getUTF8Bytes(c15795Md.f46508a);
        C15780Lm c15780LmMo54208a = this.f46453c.mo54208a(c15795Md.f46509b);
        c16251f8.f47662b = StringUtils.getUTF8Bytes((String) c15780LmMo54208a.f46474a);
        c16251f8.f47665e = c15795Md.f46510c.size();
        Map<String, String> map = c15795Md.f46511d;
        if (map != null) {
            c16135aiFromModel = this.f46451a.fromModel(map);
            c16251f8.f47663c = (C16351j8) c16135aiFromModel.f47327a;
        } else {
            c16135aiFromModel = null;
        }
        c16576s8.f48543f.f47806a = c16251f8;
        C15488A3 c15488a3 = new C15488A3(C15488A3.m53622b(c15780LmMo54208a, c16135aiFromModel));
        List list = c15795Md.f46510c;
        ArrayList arrayList = new ArrayList();
        this.f46454d.getClass();
        int iComputeInt32Size = c16576s8.f48538a != new C16576s8().f48538a ? CodedOutputByteBufferNano.computeInt32Size(1, c16576s8.f48538a) : 0;
        C16551r8 c16551r8 = c16576s8.f48539b;
        if (c16551r8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(2, c16551r8);
        }
        C16501p8 c16501p8 = c16576s8.f48540c;
        if (c16501p8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, c16501p8);
        }
        C16526q8 c16526q8 = c16576s8.f48541d;
        int i11 = 4;
        if (c16526q8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(4, c16526q8);
        }
        C16151b8 c16151b8 = c16576s8.f48542e;
        if (c16151b8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(5, c16151b8);
        }
        C16301h8 c16301h8 = c16576s8.f48543f;
        if (c16301h8 != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(6, c16301h8);
        }
        ArrayList arrayList2 = new ArrayList();
        C16576s8 c16576s82 = new C16576s8();
        c16576s82.f48538a = c16576s8.f48538a;
        C16301h8 c16301h82 = new C16301h8();
        c16576s82.f48543f = c16301h82;
        c16301h82.f47806a = new C16251f8();
        C16251f8 c16251f82 = c16576s82.f48543f.f47806a;
        C16251f8 c16251f83 = c16576s8.f48543f.f47806a;
        c16251f82.f47662b = c16251f83.f47662b;
        c16251f82.f47661a = c16251f83.f47661a;
        c16251f82.f47665e = c16251f83.f47665e;
        c16251f82.f47663c = c16251f83.f47663c;
        C15488A3 c15488a32 = c15488a3;
        int i12 = iComputeInt32Size;
        int i13 = 0;
        while (i13 < list.size()) {
            C15737K3 c15737k3 = (C15737K3) list.get(i13);
            C16276g8 c16276g8 = new C16276g8();
            c16276g8.f47721a = i13;
            C16135ai c16135aiFromModel2 = this.f46452b.fromModel(c15737k3);
            c16276g8.f47722b = (C16176c8) c16135aiFromModel2.f47327a;
            C16135ai c16135ai = new C16135ai(c16276g8, c16135aiFromModel2);
            C16233ef c16233ef = this.f46454d;
            C16276g8 c16276g82 = (C16276g8) c16135ai.f47327a;
            c16233ef.getClass();
            int iComputeTagSize = CodedOutputByteBufferNano.computeTagSize(i11);
            int iComputeMessageSizeNoTag = CodedOutputByteBufferNano.computeMessageSizeNoTag(c16276g82);
            int iComputeRawVarint32Size = iComputeTagSize + iComputeMessageSizeNoTag + ((iComputeMessageSizeNoTag & (-128)) == 0 ? 0 : CodedOutputByteBufferNano.computeRawVarint32Size(iComputeMessageSizeNoTag));
            if (arrayList2.size() != 0 && i12 + iComputeRawVarint32Size > 204800) {
                c16576s82.f48543f.f47806a.f47664d = (C16276g8[]) arrayList2.toArray(new C16276g8[arrayList2.size()]);
                ArrayList arrayList3 = new ArrayList();
                arrayList.add(new C16135ai(c16576s82, c15488a32));
                C16576s8 c16576s83 = new C16576s8();
                c16576s83.f48538a = c16576s8.f48538a;
                C16301h8 c16301h83 = new C16301h8();
                c16576s83.f48543f = c16301h83;
                c16301h83.f47806a = new C16251f8();
                C16251f8 c16251f84 = c16576s83.f48543f.f47806a;
                C16251f8 c16251f85 = c16576s8.f48543f.f47806a;
                c16251f84.f47662b = c16251f85.f47662b;
                c16251f84.f47661a = c16251f85.f47661a;
                c16251f84.f47665e = c16251f85.f47665e;
                c16251f84.f47663c = c16251f85.f47663c;
                c15488a32 = c15488a3;
                i12 = iComputeInt32Size;
                c16576s82 = c16576s83;
                arrayList2 = arrayList3;
            }
            arrayList2.add(c16135ai.f47327a);
            c15488a32 = new C15488A3(C15488A3.m53622b(c15488a32, c16135ai.f47328b));
            i12 += iComputeRawVarint32Size;
            i13++;
            i11 = 4;
        }
        c16576s82.f48543f.f47806a.f47664d = (C16276g8[]) arrayList2.toArray(new C16276g8[arrayList2.size()]);
        arrayList.add(new C16135ai(c16576s82, c15488a32));
        return arrayList;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C15771Ld(C15843Od c15843Od, C15713J3 c15713j3, C16403la c16403la, C16233ef c16233ef) {
        this.f46451a = c15843Od;
        this.f46452b = c15713j3;
        this.f46453c = c16403la;
        this.f46454d = c16233ef;
    }

    @NonNull
    /* renamed from: a */
    public final C15747Kd m53988a(@NonNull List<C16135ai> list) {
        throw new UnsupportedOperationException();
    }
}
