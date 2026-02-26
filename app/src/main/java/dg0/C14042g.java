package dg0;

import androidx.annotation.Nullable;
import cg0.AbstractC3686a;

/* renamed from: dg0.g */
/* loaded from: classes6.dex */
public class C14042g extends AbstractC3686a {
    private final long contentLength;
    private final int httpCode;

    @Nullable
    private final String locationHeader;

    public C14042g(int i11, @Nullable String str, long j11) {
        this.httpCode = i11;
        this.locationHeader = str;
        this.contentLength = j11;
    }

    /* renamed from: g */
    public final int m49654g() {
        return this.httpCode;
    }

    /* renamed from: h */
    public final String m49655h() {
        return this.locationHeader;
    }
}
