package com.aliexpress.service.utils;

/* renamed from: com.aliexpress.service.utils.l */
/* loaded from: classes.dex */
public abstract class AbstractC8193l {

    /* renamed from: a */
    public volatile Object f25226a;

    /* renamed from: a */
    public abstract Object mo15328a();

    /* renamed from: b */
    public final Object m30879b() {
        if (this.f25226a == null) {
            synchronized (this) {
                try {
                    if (this.f25226a == null) {
                        this.f25226a = mo15328a();
                    }
                } finally {
                }
            }
        }
        return this.f25226a;
    }
}
