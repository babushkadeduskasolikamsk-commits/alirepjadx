package dg0;

import cg0.AbstractC3686a;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: dg0.d */
/* loaded from: classes6.dex */
public final class C14039d extends AbstractC3686a {

    @Nullable
    private InputStream content;

    @NotNull
    private String eTag = "";
    private boolean isLoadedFromCache;

    /* renamed from: g */
    public final void m49644g(ByteArrayInputStream byteArrayInputStream) {
        this.content = byteArrayInputStream;
    }

    /* renamed from: h */
    public final void m49645h(String str) {
        this.eTag = str;
    }

    /* renamed from: i */
    public final InputStream m49646i() {
        return this.content;
    }

    /* renamed from: j */
    public final void m49647j() {
        this.isLoadedFromCache = true;
    }
}
