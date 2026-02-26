package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.qe */
/* loaded from: classes6.dex */
public final class C16532qe implements InterfaceC16730yc {

    /* renamed from: a */
    public final Context f48397a;

    /* renamed from: b */
    public final String f48398b;

    /* renamed from: c */
    public final String f48399c;

    public C16532qe(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        this.f48397a = context;
        this.f48398b = str;
        this.f48399c = str2;
    }

    @NotNull
    /* renamed from: a */
    public final C16532qe m55265a(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return new C16532qe(context, str, str2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16532qe)) {
            return false;
        }
        C16532qe c16532qe = (C16532qe) obj;
        return Intrinsics.areEqual(this.f48397a, c16532qe.f48397a) && Intrinsics.areEqual(this.f48398b, c16532qe.f48398b) && Intrinsics.areEqual(this.f48399c, c16532qe.f48399c);
    }

    public final int hashCode() {
        return this.f48399c.hashCode() + ((this.f48398b.hashCode() + (this.f48397a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "PreferencesBasedModuleEntryPoint(context=" + this.f48397a + ", prefName=" + this.f48398b + ", prefValueName=" + this.f48399c + ')';
    }

    /* renamed from: a */
    public static C16532qe m55264a(C16532qe c16532qe, Context context, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            context = c16532qe.f48397a;
        }
        if ((i11 & 2) != 0) {
            str = c16532qe.f48398b;
        }
        if ((i11 & 4) != 0) {
            str2 = c16532qe.f48399c;
        }
        c16532qe.getClass();
        return new C16532qe(context, str, str2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16730yc
    @NotNull
    /* renamed from: a */
    public final String mo55266a() {
        String string = this.f48397a.getSharedPreferences(this.f48398b, 0).getString(this.f48399c, "");
        return string == null ? "" : string;
    }
}
