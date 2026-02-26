package io.appmetrica.analytics.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.bd */
/* loaded from: classes6.dex */
public abstract class AbstractC16156bd extends AbstractC16607te implements InterfaceC15580Dk {
    public AbstractC16156bd(@NotNull InterfaceC15495Aa interfaceC15495Aa, @Nullable String str) {
        super(interfaceC15495Aa, str);
    }

    @Nullable
    /* renamed from: c */
    public final String m54630c(@NotNull String str, @Nullable String str2) {
        return this.f48618a.getString(mo54637f(str), str2);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC15580Dk m54634d(@NotNull String str, @Nullable String str2) {
        return (InterfaceC15580Dk) m55439b(mo54637f(str), str2);
    }

    /* renamed from: e */
    public final boolean m54636e(@NotNull String str) {
        return this.f48618a.mo53637a(mo54637f(str));
    }

    @NotNull
    /* renamed from: f */
    public abstract String mo54637f(@NotNull String str);

    @NotNull
    /* renamed from: g */
    public final InterfaceC15580Dk m54638g(@NotNull String str) {
        return (InterfaceC15580Dk) m55444d(mo54637f(str));
    }

    public AbstractC16156bd(@NotNull InterfaceC15495Aa interfaceC15495Aa) {
        this(interfaceC15495Aa, null);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC15580Dk m54632d(@NotNull String str, int i11) {
        return (InterfaceC15580Dk) m55437b(mo54637f(str), i11);
    }

    /* renamed from: c */
    public final int m54628c(@NotNull String str, int i11) {
        return this.f48618a.getInt(mo54637f(str), i11);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC15580Dk m54633d(@NotNull String str, long j11) {
        return (InterfaceC15580Dk) m55438b(mo54637f(str), j11);
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC15580Dk m54635d(@NotNull String str, boolean z11) {
        return (InterfaceC15580Dk) m55440b(mo54637f(str), z11);
    }

    /* renamed from: c */
    public final long m54629c(@NotNull String str, long j11) {
        return this.f48618a.getLong(mo54637f(str), j11);
    }

    /* renamed from: c */
    public final boolean m54631c(@NotNull String str, boolean z11) {
        return this.f48618a.getBoolean(mo54637f(str), z11);
    }
}
