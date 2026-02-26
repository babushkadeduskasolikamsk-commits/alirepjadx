package com.twitter.sdk.android.core.identity;

import android.app.Activity;
import com.twitter.sdk.android.core.C13051p;
import java.util.concurrent.atomic.AtomicReference;
import p030b2.AbstractC3269r;

/* renamed from: com.twitter.sdk.android.core.identity.b */
/* loaded from: classes5.dex */
public class C13026b {

    /* renamed from: a */
    public final AtomicReference f38624a = new AtomicReference(null);

    /* renamed from: a */
    public boolean m46699a(Activity activity, AbstractC13025a abstractC13025a) {
        if (m46702d()) {
            C13051p.m46776g().mo46670w("Twitter", "Authorize already in progress");
            return false;
        }
        if (!abstractC13025a.mo46695a(activity)) {
            return false;
        }
        boolean zM14909a = AbstractC3269r.m14909a(this.f38624a, null, abstractC13025a);
        if (!zM14909a) {
            C13051p.m46776g().mo46670w("Twitter", "Failed to update authHandler, authorize already in progress.");
        }
        return zM14909a;
    }

    /* renamed from: b */
    public void m46700b() {
        this.f38624a.set(null);
    }

    /* renamed from: c */
    public AbstractC13025a m46701c() {
        return (AbstractC13025a) this.f38624a.get();
    }

    /* renamed from: d */
    public boolean m46702d() {
        return this.f38624a.get() != null;
    }
}
