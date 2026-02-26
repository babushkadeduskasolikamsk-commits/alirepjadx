package kc0;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19689b0;
import okhttp3.C19767v;
import okio.InterfaceC19785g;

/* renamed from: kc0.h */
/* loaded from: classes3.dex */
public final class C17737h extends AbstractC19689b0 {

    /* renamed from: c */
    public final String f52608c;

    /* renamed from: d */
    public final long f52609d;

    /* renamed from: e */
    public final InterfaceC19785g f52610e;

    public C17737h(String str, long j11, InterfaceC19785g source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f52608c = str;
        this.f52609d = j11;
        this.f52610e = source;
    }

    @Override // okhttp3.AbstractC19689b0
    /* renamed from: g */
    public long mo29879g() {
        return this.f52609d;
    }

    @Override // okhttp3.AbstractC19689b0
    /* renamed from: h */
    public C19767v mo29880h() {
        String str = this.f52608c;
        if (str != null) {
            return C19767v.f58299g.m63553b(str);
        }
        return null;
    }

    @Override // okhttp3.AbstractC19689b0
    /* renamed from: j */
    public InterfaceC19785g mo29881j() {
        return this.f52610e;
    }
}
