package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* renamed from: com.google.firebase.crashlytics.internal.common.b */
/* loaded from: classes.dex */
public final class C11985b extends AbstractC11986b0 {

    /* renamed from: a */
    public final CrashlyticsReport f36212a;

    /* renamed from: b */
    public final String f36213b;

    /* renamed from: c */
    public final File f36214c;

    public C11985b(CrashlyticsReport crashlyticsReport, String str, File file) {
        if (crashlyticsReport == null) {
            throw new NullPointerException("Null report");
        }
        this.f36212a = crashlyticsReport;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f36213b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f36214c = file;
    }

    @Override // com.google.firebase.crashlytics.internal.common.AbstractC11986b0
    /* renamed from: b */
    public CrashlyticsReport mo43171b() {
        return this.f36212a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.AbstractC11986b0
    /* renamed from: c */
    public File mo43172c() {
        return this.f36214c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.AbstractC11986b0
    /* renamed from: d */
    public String mo43173d() {
        return this.f36213b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC11986b0) {
            AbstractC11986b0 abstractC11986b0 = (AbstractC11986b0) obj;
            if (this.f36212a.equals(abstractC11986b0.mo43171b()) && this.f36213b.equals(abstractC11986b0.mo43173d()) && this.f36214c.equals(abstractC11986b0.mo43172c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f36212a.hashCode() ^ 1000003) * 1000003) ^ this.f36213b.hashCode()) * 1000003) ^ this.f36214c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f36212a + ", sessionId=" + this.f36213b + ", reportFile=" + this.f36214c + "}";
    }
}
