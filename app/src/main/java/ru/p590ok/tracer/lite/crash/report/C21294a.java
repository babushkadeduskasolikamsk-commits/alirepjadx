package ru.p590ok.tracer.lite.crash.report;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.ok.tracer.lite.crash.report.a */
/* loaded from: classes6.dex */
public final class C21294a {

    /* renamed from: a */
    public final long f63213a;

    /* renamed from: b */
    public final String f63214b;

    public C21294a(long j11, String messageString) {
        Intrinsics.checkNotNullParameter(messageString, "messageString");
        this.f63213a = j11;
        this.f63214b = messageString;
    }

    /* renamed from: a */
    public final void m68476a(Appendable out, int i11) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        out.append("#");
        out.append(String.valueOf(i11));
        out.append(" ");
        out.append(String.valueOf(this.f63213a));
        out.append(" | ");
        out.append(this.f63214b);
        out.append("\n");
    }
}
