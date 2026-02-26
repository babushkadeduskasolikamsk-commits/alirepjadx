package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.xm */
/* loaded from: classes6.dex */
public final class C16715xm {

    /* renamed from: a */
    public final String f48873a;

    /* renamed from: b */
    public final int f48874b;

    /* renamed from: c */
    public final long f48875c;

    /* renamed from: d */
    public final String f48876d;

    /* renamed from: e */
    public final Integer f48877e;

    /* renamed from: f */
    public final List f48878f;

    public C16715xm(String str, int i11, long j11, String str2, Integer num, List list) {
        this.f48873a = str;
        this.f48874b = i11;
        this.f48875c = j11;
        this.f48876d = str2;
        this.f48877e = num;
        this.f48878f = list == null ? Collections.EMPTY_LIST : CollectionUtils.unmodifiableListCopy(list);
    }
}
