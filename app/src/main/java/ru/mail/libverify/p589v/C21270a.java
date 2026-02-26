package ru.mail.libverify.p589v;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: ru.mail.libverify.v.a */
/* loaded from: classes3.dex */
public final class C21270a implements Serializable {

    /* renamed from: a */
    @NotNull
    private final String f63103a;

    /* renamed from: b */
    @NotNull
    private final byte[] f63104b;

    public C21270a(@NotNull String str, @NotNull byte[] bArr) {
        this.f63103a = str;
        this.f63104b = bArr;
    }

    @NotNull
    /* renamed from: a */
    public final byte[] m68351a() {
        return this.f63104b;
    }

    @NotNull
    /* renamed from: b */
    public final String m68352b() {
        return this.f63103a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C21270a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        C21270a c21270a = (C21270a) obj;
        return Intrinsics.areEqual(this.f63103a, c21270a.f63103a) && Arrays.equals(this.f63104b, c21270a.f63104b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f63104b) + (this.f63103a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "";
    }
}
