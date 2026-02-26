package com.aliexpress.aer.login.tools.utils;

import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import kotlin.jvm.internal.Intrinsics;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.aliexpress.aer.login.tools.utils.c */
/* loaded from: classes4.dex */
public abstract class AbstractC5790c {
    /* renamed from: a */
    public static final Boolean m23361a(ConcurrentHashMap concurrentHashMap, ProcessStateRequestBody.ProcessType processType) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
        if (processType == null) {
            processType = ProcessStateRequestBody.ProcessType.DEFAULT;
        }
        return (Boolean) concurrentHashMap.get(m23365e(processType));
    }

    /* renamed from: b */
    public static final String m23362b(ConcurrentHashMap concurrentHashMap, ProcessStateRequestBody.ProcessType processType) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
        if (processType == null) {
            C5789b c5789b = C5789b.f19857a;
            processType = Intrinsics.areEqual(concurrentHashMap, c5789b.m23360e()) ? (ProcessStateRequestBody.ProcessType) c5789b.m23359d().get() : Intrinsics.areEqual(concurrentHashMap, c5789b.m23356a()) ? (ProcessStateRequestBody.ProcessType) c5789b.m23358c().get() : ProcessStateRequestBody.ProcessType.DEFAULT;
        }
        Intrinsics.checkNotNull(processType);
        return (String) concurrentHashMap.get(m23365e(processType));
    }

    /* renamed from: c */
    public static /* synthetic */ Boolean m23363c(ConcurrentHashMap concurrentHashMap, ProcessStateRequestBody.ProcessType processType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            processType = ProcessStateRequestBody.ProcessType.DEFAULT;
        }
        return m23361a(concurrentHashMap, processType);
    }

    /* renamed from: d */
    public static /* synthetic */ String m23364d(ConcurrentHashMap concurrentHashMap, ProcessStateRequestBody.ProcessType processType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            C5789b c5789b = C5789b.f19857a;
            processType = Intrinsics.areEqual(concurrentHashMap, c5789b.m23360e()) ? (ProcessStateRequestBody.ProcessType) c5789b.m23359d().get() : Intrinsics.areEqual(concurrentHashMap, c5789b.m23356a()) ? (ProcessStateRequestBody.ProcessType) c5789b.m23358c().get() : ProcessStateRequestBody.ProcessType.DEFAULT;
        }
        return m23362b(concurrentHashMap, processType);
    }

    /* renamed from: e */
    public static final ProcessStateRequestBody.ProcessType m23365e(ProcessStateRequestBody.ProcessType processType) {
        return processType == ProcessStateRequestBody.ProcessType.RECOVER_PASSWORD ? processType : ProcessStateRequestBody.ProcessType.DEFAULT;
    }

    /* renamed from: f */
    public static final void m23366f(ConcurrentHashMap concurrentHashMap, Boolean bool, ProcessStateRequestBody.ProcessType key) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (bool != null) {
            concurrentHashMap.put(m23365e(key), bool);
        }
    }

    /* renamed from: g */
    public static final void m23367g(ConcurrentHashMap concurrentHashMap, String str, ProcessStateRequestBody.ProcessType key) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            C5789b c5789b = C5789b.f19857a;
            if (Intrinsics.areEqual(concurrentHashMap, c5789b.m23360e())) {
                c5789b.m23359d().set(key);
            } else if (Intrinsics.areEqual(concurrentHashMap, c5789b.m23356a())) {
                c5789b.m23358c().set(key);
            }
            concurrentHashMap.put(m23365e(key), str);
        }
    }

    /* renamed from: h */
    public static /* synthetic */ void m23368h(ConcurrentHashMap concurrentHashMap, Boolean bool, ProcessStateRequestBody.ProcessType processType, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            processType = ProcessStateRequestBody.ProcessType.DEFAULT;
        }
        m23366f(concurrentHashMap, bool, processType);
    }

    /* renamed from: i */
    public static /* synthetic */ void m23369i(ConcurrentHashMap concurrentHashMap, String str, ProcessStateRequestBody.ProcessType processType, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            processType = ProcessStateRequestBody.ProcessType.DEFAULT;
        }
        m23367g(concurrentHashMap, str, processType);
    }
}
