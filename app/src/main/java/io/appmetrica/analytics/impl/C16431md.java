package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.md */
/* loaded from: classes6.dex */
public final class C16431md implements NativeCrashHandler {

    /* renamed from: a */
    public final C16659vg f48157a;

    /* renamed from: b */
    public final Function1 f48158b;

    public C16431md(@NotNull C16659vg c16659vg, @NotNull Function1<? super String, Unit> function1) {
        this.f48157a = c16659vg;
        this.f48158b = function1;
    }

    @Override // io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler
    public final void newCrash(@NotNull NativeCrash nativeCrash) {
        C16668w0 c16668w0;
        try {
            NativeCrashSource source = nativeCrash.getSource();
            String handlerVersion = nativeCrash.getHandlerVersion();
            String str = nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String();
            String dumpFile = nativeCrash.getDumpFile();
            long creationTime = nativeCrash.getCreationTime();
            C16693x0 c16693x0M55575a = C16718y0.m55575a(nativeCrash.getMetadata());
            Intrinsics.checkNotNull(c16693x0M55575a);
            c16668w0 = new C16668w0(source, handlerVersion, str, dumpFile, creationTime, c16693x0M55575a);
        } catch (Throwable unused) {
            c16668w0 = null;
        }
        if (c16668w0 == null) {
            this.f48158b.invoke(nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String());
            return;
        }
        C16659vg c16659vg = this.f48157a;
        C16381kd c16381kd = new C16381kd(this, nativeCrash);
        c16659vg.getClass();
        c16659vg.m55526a(c16668w0, c16381kd, new C16584sg(c16668w0));
    }

    /* renamed from: a */
    public final void m55108a(@NotNull List<NativeCrash> list) {
        C16668w0 c16668w0;
        for (NativeCrash nativeCrash : list) {
            try {
                NativeCrashSource source = nativeCrash.getSource();
                String handlerVersion = nativeCrash.getHandlerVersion();
                String str = nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String();
                String dumpFile = nativeCrash.getDumpFile();
                long creationTime = nativeCrash.getCreationTime();
                C16693x0 c16693x0M55575a = C16718y0.m55575a(nativeCrash.getMetadata());
                Intrinsics.checkNotNull(c16693x0M55575a);
                c16668w0 = new C16668w0(source, handlerVersion, str, dumpFile, creationTime, c16693x0M55575a);
            } catch (Throwable unused) {
                c16668w0 = null;
            }
            if (c16668w0 != null) {
                C16659vg c16659vg = this.f48157a;
                C16406ld c16406ld = new C16406ld(this, nativeCrash);
                c16659vg.getClass();
                c16659vg.m55526a(c16668w0, c16406ld, new C16609tg(c16668w0));
            } else {
                this.f48158b.invoke(nativeCrash.getIo.appmetrica.analytics.networktasks.internal.CommonUrlParts.UUID java.lang.String());
            }
        }
    }
}
