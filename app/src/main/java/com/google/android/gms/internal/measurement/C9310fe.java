package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.fe */
/* loaded from: classes.dex */
public final class C9310fe implements InterfaceC9293ee {

    /* renamed from: a */
    public static final AbstractC9288e9 f29049a;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        c9622y8M36188b.m36190d("measurement.sdk.collection.enable_extend_user_property_size", true);
        f29049a = c9622y8M36188b.m36190d("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        c9622y8M36188b.m36189c("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9293ee
    public final boolean zza() {
        return ((Boolean) f29049a.m34894d()).booleanValue();
    }
}
