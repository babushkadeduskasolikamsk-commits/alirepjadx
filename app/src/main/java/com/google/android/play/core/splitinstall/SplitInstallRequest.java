package com.google.android.play.core.splitinstall;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import t20.AbstractC21704n;
import t20.AbstractC21706o;

/* loaded from: classes5.dex */
public class SplitInstallRequest {

    /* renamed from: a */
    public final List f34847a;

    /* renamed from: b */
    public final List f34848b;

    /* renamed from: com.google.android.play.core.splitinstall.SplitInstallRequest$a */
    public static class C11163a {

        /* renamed from: a */
        public final List f34849a = new ArrayList();

        /* renamed from: b */
        public final List f34850b = new ArrayList();

        public /* synthetic */ C11163a(AbstractC21704n abstractC21704n) {
        }

        /* renamed from: a */
        public C11163a m40439a(Locale locale) {
            this.f34850b.add(locale);
            return this;
        }

        /* renamed from: b */
        public C11163a m40440b(String str) {
            this.f34849a.add(str);
            return this;
        }

        /* renamed from: c */
        public SplitInstallRequest m40441c() {
            return new SplitInstallRequest(this, null);
        }
    }

    public /* synthetic */ SplitInstallRequest(C11163a c11163a, AbstractC21706o abstractC21706o) {
        this.f34847a = new ArrayList(c11163a.f34849a);
        this.f34848b = new ArrayList(c11163a.f34850b);
    }

    /* renamed from: b */
    public static C11163a m40435b() {
        return new C11163a(null);
    }

    /* renamed from: a */
    public List m40436a() {
        return this.f34847a;
    }

    public String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", this.f34847a, this.f34848b);
    }
}
