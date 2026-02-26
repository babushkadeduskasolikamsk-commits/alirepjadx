package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: io.appmetrica.analytics.impl.D5 */
/* loaded from: classes6.dex */
public final class C15565D5 implements InterfaceC15518B8, InterfaceC15838O8 {

    /* renamed from: a */
    public final HashSet f45986a;

    /* renamed from: b */
    public final AtomicLong f45987b;

    public C15565D5(@NonNull C15764L6 c15764l6) {
        HashSet hashSet = new HashSet();
        this.f45986a = hashSet;
        hashSet.add(Integer.valueOf(EnumC15935Sa.EVENT_TYPE_FIRST_ACTIVATION.m54227a()));
        hashSet.add(Integer.valueOf(EnumC15935Sa.EVENT_TYPE_APP_UPDATE.m54227a()));
        hashSet.add(Integer.valueOf(EnumC15935Sa.EVENT_TYPE_INIT.m54227a()));
        hashSet.add(Integer.valueOf(EnumC15935Sa.EVENT_TYPE_SEND_REFERRER.m54227a()));
        c15764l6.m53980a(this);
        this.f45987b = new AtomicLong(c15764l6.m53974a(hashSet));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15518B8
    /* renamed from: a */
    public final boolean mo53661a() {
        return this.f45987b.get() > 0;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15838O8
    /* renamed from: b */
    public final void mo53728b(@NonNull List<Integer> list) {
        int i11 = 0;
        for (Integer num : list) {
            num.intValue();
            if (this.f45986a.contains(num)) {
                i11++;
            }
        }
        this.f45987b.addAndGet(-i11);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15838O8
    /* renamed from: a */
    public final void mo53727a(@NonNull List<Integer> list) {
        int i11 = 0;
        for (Integer num : list) {
            num.intValue();
            if (this.f45986a.contains(num)) {
                i11++;
            }
        }
        this.f45987b.addAndGet(i11);
    }
}
