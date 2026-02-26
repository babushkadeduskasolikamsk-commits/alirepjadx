package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import java.net.URL;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ra */
/* loaded from: classes5.dex */
public final class RunnableC10644ra implements Runnable {

    /* renamed from: a */
    public final URL f32112a;

    /* renamed from: b */
    public final byte[] f32113b;

    /* renamed from: c */
    public final InterfaceC10612pa f32114c;

    /* renamed from: d */
    public final String f32115d;

    /* renamed from: e */
    public final Map f32116e;

    /* renamed from: f */
    public final /* synthetic */ C10660sa f32117f;

    public RunnableC10644ra(C10660sa c10660sa, String str, URL url, byte[] bArr, Map map, InterfaceC10612pa interfaceC10612pa) {
        Objects.requireNonNull(c10660sa);
        this.f32117f = c10660sa;
        AbstractC13910m.m49329f(str);
        AbstractC13910m.m49335l(url);
        AbstractC13910m.m49335l(interfaceC10612pa);
        this.f32112a = url;
        this.f32113b = bArr;
        this.f32114c = interfaceC10612pa;
        this.f32115d = str;
        this.f32116e = map;
    }

    /* renamed from: a */
    public final /* synthetic */ void m37468a(int i11, Exception exc, byte[] bArr, Map map) {
        this.f32114c.mo36855a(this.f32115d, i11, exc, bArr, map);
    }

    /* renamed from: b */
    public final void m37469b(final int i11, final Exception exc, final byte[] bArr, final Map map) {
        this.f32117f.f31753a.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.qa
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f32074a.m37468a(i11, exc, bArr, map);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.OutputStream] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.RunnableC10644ra.run():void");
    }
}
