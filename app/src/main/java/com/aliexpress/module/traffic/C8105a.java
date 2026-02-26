package com.aliexpress.module.traffic;

import android.content.Context;
import com.aliexpress.module.traffic.service.DeepLink;
import com.aliexpress.service.utils.AbstractC8193l;

/* renamed from: com.aliexpress.module.traffic.a */
/* loaded from: classes.dex */
public class C8105a extends DeepLink {

    /* renamed from: b */
    public static AbstractC8193l f24942b = new a();

    /* renamed from: a */
    public boolean f24943a;

    /* renamed from: com.aliexpress.module.traffic.a$a */
    public class a extends AbstractC8193l {
        @Override // com.aliexpress.service.utils.AbstractC8193l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C8105a mo15328a() {
            return new C8105a();
        }
    }

    /* renamed from: a */
    public static C8105a m30444a() {
        return (C8105a) f24942b.m30879b();
    }

    @Override // com.aliexpress.module.traffic.service.DeepLink
    public void initialize(Context context) {
        if (this.f24943a) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f24943a) {
                    this.f24943a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
