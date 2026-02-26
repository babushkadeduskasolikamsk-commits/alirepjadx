package io.appmetrica.analytics.impl;

import android.util.Pair;

/* renamed from: io.appmetrica.analytics.impl.e0 */
/* loaded from: classes6.dex */
public final class C16218e0 {

    /* renamed from: a */
    public C16530qc f47550a;

    /* renamed from: b */
    public long f47551b;

    /* renamed from: c */
    public boolean f47552c;

    /* renamed from: d */
    public final C15505Ak f47553d;

    public C16218e0(String str, long j11, C15505Ak c15505Ak) {
        this.f47551b = j11;
        try {
            this.f47550a = new C16530qc(str);
        } catch (Throwable unused) {
            this.f47550a = new C16530qc();
        }
        this.f47553d = c15505Ak;
    }

    /* renamed from: a */
    public final synchronized void m54724a(Pair pair) {
        if (this.f47553d.m53648b(this.f47550a, (String) pair.first, (String) pair.second)) {
            this.f47552c = true;
        }
    }

    public final synchronized String toString() {
        return "Map size " + this.f47550a.size() + ". Is changed " + this.f47552c + ". Current revision " + this.f47551b;
    }

    /* renamed from: a */
    public final synchronized C16193d0 m54723a() {
        try {
            if (this.f47552c) {
                this.f47551b++;
                this.f47552c = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return new C16193d0(AbstractC16055Xa.m54437b(this.f47550a), this.f47551b);
    }
}
