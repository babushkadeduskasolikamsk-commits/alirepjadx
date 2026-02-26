package com.aliexpress.aer.login.tools.utils;

import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.aliexpress.aer.login.tools.utils.b */
/* loaded from: classes4.dex */
public final class C5789b {

    /* renamed from: a */
    public static final C5789b f19857a = new C5789b();

    /* renamed from: b */
    public static final ConcurrentHashMap f19858b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f19859c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final ConcurrentHashMap f19860d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final AtomicReference f19861e;

    /* renamed from: f */
    public static final AtomicReference f19862f;

    static {
        ProcessStateRequestBody.ProcessType processType = ProcessStateRequestBody.ProcessType.DEFAULT;
        f19861e = new AtomicReference(processType);
        f19862f = new AtomicReference(processType);
    }

    /* renamed from: a */
    public final ConcurrentHashMap m23356a() {
        return f19859c;
    }

    /* renamed from: b */
    public final ConcurrentHashMap m23357b() {
        return f19860d;
    }

    /* renamed from: c */
    public final AtomicReference m23358c() {
        return f19862f;
    }

    /* renamed from: d */
    public final AtomicReference m23359d() {
        return f19861e;
    }

    /* renamed from: e */
    public final ConcurrentHashMap m23360e() {
        return f19858b;
    }
}
