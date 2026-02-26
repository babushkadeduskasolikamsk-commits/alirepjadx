package com.aliexpress.aer.reviews.fileUpload.common;

import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.reviews.fileUpload.common.a */
/* loaded from: classes4.dex */
public final class C7250a {

    /* renamed from: a */
    public final String f22708a;

    /* renamed from: b */
    public final MediaFile f22709b;

    public C7250a(String id2, MediaFile mediaFile) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(mediaFile, "mediaFile");
        this.f22708a = id2;
        this.f22709b = mediaFile;
    }

    /* renamed from: a */
    public final File m27569a() {
        return this.f22709b.getFile();
    }

    /* renamed from: b */
    public final String m27570b() {
        String name = this.f22709b.getFile().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    /* renamed from: c */
    public final String m27571c() {
        return this.f22708a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7250a)) {
            return false;
        }
        C7250a c7250a = (C7250a) obj;
        return Intrinsics.areEqual(this.f22708a, c7250a.f22708a) && Intrinsics.areEqual(this.f22709b, c7250a.f22709b);
    }

    public int hashCode() {
        return (this.f22708a.hashCode() * 31) + this.f22709b.hashCode();
    }

    public String toString() {
        return "Media(id=" + this.f22708a + ", mediaFile=" + this.f22709b + ")";
    }
}
