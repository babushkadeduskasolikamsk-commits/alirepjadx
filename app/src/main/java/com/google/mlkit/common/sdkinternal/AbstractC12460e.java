package com.google.mlkit.common.sdkinternal;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.mlkit.common.sdkinternal.e */
/* loaded from: classes5.dex */
public abstract class AbstractC12460e {

    /* renamed from: a */
    public final Map f37436a = new HashMap();

    /* renamed from: a */
    public abstract Object mo36437a(Object obj);

    /* renamed from: b */
    public Object m44883b(Object obj) {
        synchronized (this.f37436a) {
            try {
                if (this.f37436a.containsKey(obj)) {
                    return this.f37436a.get(obj);
                }
                Object objMo36437a = mo36437a(obj);
                this.f37436a.put(obj, objMo36437a);
                return objMo36437a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
