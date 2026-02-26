package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.W */
/* loaded from: classes6.dex */
public final class C16020W {

    /* renamed from: a */
    public final C16715xm f46990a;

    /* renamed from: b */
    public final List f46991b;

    /* renamed from: c */
    public final String f46992c;

    public C16020W(C16715xm c16715xm, ArrayList arrayList, String str) {
        this.f46990a = c16715xm;
        this.f46991b = arrayList == null ? Collections.EMPTY_LIST : CollectionUtils.unmodifiableListCopy(arrayList);
        this.f46992c = str;
    }
}
