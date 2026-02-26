package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.oa */
/* loaded from: classes6.dex */
public final class C16478oa extends AbstractC15927S2 {

    /* renamed from: b */
    public final C16403la f48293b;

    /* renamed from: c */
    public final C16403la f48294c;

    /* renamed from: d */
    public final C16453na f48295d;

    public C16478oa(int i11, int i12, int i13) {
        this(i11, new C16403la(i12), new C16403la(i13));
    }

    public C16478oa(int i11, @NonNull C16403la c16403la, @NonNull C16403la c16403la2) {
        super(i11);
        this.f48295d = new C16453na();
        this.f48293b = c16403la;
        this.f48294c = c16403la2;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15927S2, io.appmetrica.analytics.impl.InterfaceC16428ma
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15780Lm mo54208a(@Nullable Map<String, String> map) {
        HashMap map2;
        int bytesTruncated;
        int i11 = 0;
        if (map != null) {
            map2 = new HashMap();
            Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
            Map.Entry[] entryArr = (Map.Entry[]) setEntrySet.toArray(new Map.Entry[setEntrySet.size()]);
            Arrays.sort(entryArr, this.f48295d);
            int length = entryArr.length;
            bytesTruncated = 0;
            int i12 = 0;
            boolean z11 = false;
            int i13 = 0;
            while (i11 < length) {
                Map.Entry entry = entryArr[i11];
                C15780Lm c15780LmMo54208a = this.f48293b.mo54208a((String) entry.getKey());
                C15780Lm c15780LmMo54208a2 = this.f48294c.mo54208a((String) entry.getValue());
                int utf8BytesLength = StringUtils.getUtf8BytesLength((String) entry.getValue()) + StringUtils.getUtf8BytesLength((String) entry.getKey());
                int utf8BytesLength2 = StringUtils.getUtf8BytesLength((String) c15780LmMo54208a2.f46474a) + StringUtils.getUtf8BytesLength((String) c15780LmMo54208a.f46474a);
                if (z11 || utf8BytesLength2 + i13 > this.f46792a) {
                    i12++;
                    bytesTruncated += utf8BytesLength;
                    z11 = true;
                } else {
                    bytesTruncated = c15780LmMo54208a2.f46475b.getBytesTruncated() + c15780LmMo54208a.f46475b.getBytesTruncated() + bytesTruncated;
                    int utf8BytesLength3 = StringUtils.getUtf8BytesLength((String) c15780LmMo54208a2.f46474a) + StringUtils.getUtf8BytesLength((String) c15780LmMo54208a.f46474a) + i13;
                    map2.put(c15780LmMo54208a.f46474a, c15780LmMo54208a2.f46474a);
                    i13 = utf8BytesLength3;
                }
                i11++;
            }
            i11 = i12;
        } else {
            map2 = null;
            bytesTruncated = 0;
        }
        return new C15780Lm(map2, new C15589E4(i11, bytesTruncated));
    }
}
