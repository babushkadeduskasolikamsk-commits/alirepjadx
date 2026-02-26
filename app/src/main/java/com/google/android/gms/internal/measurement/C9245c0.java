package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* renamed from: com.google.android.gms.internal.measurement.c0 */
/* loaded from: classes5.dex */
public final class C9245c0 implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ AbstractC9379k f28958a;

    /* renamed from: b */
    public final /* synthetic */ C9486q4 f28959b;

    public C9245c0(AbstractC9379k abstractC9379k, C9486q4 c9486q4) {
        this.f28958a = abstractC9379k;
        this.f28959b = c9486q4;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC9498r interfaceC9498r = (InterfaceC9498r) obj;
        InterfaceC9498r interfaceC9498r2 = (InterfaceC9498r) obj2;
        if (interfaceC9498r instanceof C9581w) {
            return !(interfaceC9498r2 instanceof C9581w) ? 1 : 0;
        }
        if (interfaceC9498r2 instanceof C9581w) {
            return -1;
        }
        AbstractC9379k abstractC9379k = this.f28958a;
        return abstractC9379k == null ? interfaceC9498r.mo34914c().compareTo(interfaceC9498r2.mo34914c()) : (int) AbstractC9504r5.m35519i(abstractC9379k.mo34726a(this.f28959b, Arrays.asList(interfaceC9498r, interfaceC9498r2)).mo34915d().doubleValue());
    }
}
