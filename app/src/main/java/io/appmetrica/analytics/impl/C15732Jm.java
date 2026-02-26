package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreutils.internal.toggle.ConjunctiveCompositeThreadSafeToggle;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.Jm */
/* loaded from: classes6.dex */
public final class C15732Jm {

    /* renamed from: a */
    public final C16222e4 f46366a;

    /* renamed from: b */
    public final C15583Dn f46367b;

    /* renamed from: c */
    public final ConjunctiveCompositeThreadSafeToggle f46368c;

    public C15732Jm(Toggle toggle) {
        C16222e4 c16222e4 = new C16222e4(C16278ga.m54855h().m54878w());
        this.f46366a = c16222e4;
        C15583Dn c15583Dn = new C15583Dn();
        this.f46367b = c15583Dn;
        this.f46368c = new ConjunctiveCompositeThreadSafeToggle(CollectionsKt.listOf((Object[]) new Toggle[]{c16222e4, c15583Dn, toggle == null ? new C16641un() : toggle}), "loc-def");
    }
}
