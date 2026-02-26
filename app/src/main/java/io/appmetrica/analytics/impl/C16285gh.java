package io.appmetrica.analytics.impl;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.internal.CounterConfiguration;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.gh */
/* loaded from: classes6.dex */
public class C16285gh extends C16297h4 {

    /* renamed from: c */
    protected C15493A8 f47763c;

    /* renamed from: d */
    protected C15892Qe f47764d;

    /* renamed from: e */
    public boolean f47765e;

    /* renamed from: f */
    public final String f47766f;

    public C16285gh(@NonNull C16035We c16035We, @NonNull CounterConfiguration counterConfiguration) {
        this(c16035We, counterConfiguration, null);
    }

    /* renamed from: a */
    public final void m54885a(C15505Ak c15505Ak) {
        this.f47763c = new C15493A8(c15505Ak);
    }

    /* renamed from: c */
    public final Bundle m54887c() {
        Bundle bundle = new Bundle();
        this.f47799b.toBundle(bundle);
        C16035We c16035We = this.f47798a;
        synchronized (c16035We) {
            bundle.putParcelable("PROCESS_CFG_OBJ", c16035We);
        }
        return bundle;
    }

    @Nullable
    /* renamed from: d */
    public final String m54888d() {
        C15493A8 c15493a8 = this.f47763c;
        if (c15493a8.f45873a.isEmpty()) {
            return null;
        }
        return new JSONObject(c15493a8.f45873a).toString();
    }

    @Nullable
    /* renamed from: e */
    public final String m54889e() {
        return this.f47766f;
    }

    /* renamed from: f */
    public boolean mo54370f() {
        return this.f47765e;
    }

    public C16285gh(@NonNull C16035We c16035We, @NonNull CounterConfiguration counterConfiguration, @Nullable String str) {
        super(c16035We, counterConfiguration);
        this.f47765e = true;
        this.f47766f = str;
    }

    /* renamed from: a */
    public final void m54886a(C15892Qe c15892Qe) {
        this.f47764d = c15892Qe;
    }
}
