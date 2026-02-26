package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.p9 */
/* loaded from: classes5.dex */
public final class C9474p9 extends AbstractC9508r9 {

    /* renamed from: a */
    public int f29249a;

    /* renamed from: b */
    public final int f29250b;

    /* renamed from: c */
    public final /* synthetic */ zzlg f29251c;

    public C9474p9(zzlg zzlgVar) {
        Objects.requireNonNull(zzlgVar);
        this.f29251c = zzlgVar;
        this.f29249a = 0;
        this.f29250b = zzlgVar.zzc();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f29249a < this.f29250b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9525s9
    public final byte zza() {
        int i11 = this.f29249a;
        if (i11 >= this.f29250b) {
            throw new NoSuchElementException();
        }
        this.f29249a = i11 + 1;
        return this.f29251c.zzb(i11);
    }
}
