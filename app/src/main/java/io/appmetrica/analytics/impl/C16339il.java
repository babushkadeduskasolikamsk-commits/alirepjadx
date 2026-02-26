package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.il */
/* loaded from: classes6.dex */
public final class C16339il extends BaseRequestConfig.BaseRequestArguments {

    /* renamed from: a */
    @Nullable
    public final String f47928a;

    /* renamed from: b */
    @Nullable
    public final String f47929b;

    /* renamed from: c */
    @Nullable
    public final Map<String, String> f47930c;

    /* renamed from: d */
    public final boolean f47931d;

    /* renamed from: e */
    @Nullable
    public final List<String> f47932e;

    public C16339il(@NonNull C16297h4 c16297h4) {
        this(c16297h4.m54911a().m54391d(), c16297h4.m54911a().m54392e(), c16297h4.m54911a().m54385a(), c16297h4.m54911a().m54396i(), c16297h4.m54911a().m54387b());
    }

    /* renamed from: a */
    public final boolean m54962a(@NonNull C16339il c16339il) {
        return false;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C16339il mergeFrom(@NonNull C16339il c16339il) {
        return new C16339il((String) WrapUtils.getOrDefaultNullable(this.f47928a, c16339il.f47928a), (String) WrapUtils.getOrDefaultNullable(this.f47929b, c16339il.f47929b), (Map) WrapUtils.getOrDefaultNullable(this.f47930c, c16339il.f47930c), this.f47931d || c16339il.f47931d, c16339il.f47931d ? c16339il.f47932e : this.f47932e);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    public final boolean compareWithOtherArguments(@NonNull Object obj) {
        return false;
    }

    public C16339il(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map, boolean z11, @Nullable List<String> list) {
        this.f47928a = str;
        this.f47929b = str2;
        this.f47930c = map;
        this.f47931d = z11;
        this.f47932e = list;
    }

    public C16339il() {
        this(null, null, null, false, null);
    }
}
