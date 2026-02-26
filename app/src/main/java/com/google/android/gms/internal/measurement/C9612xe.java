package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.xe */
/* loaded from: classes.dex */
public final class C9612xe implements InterfaceC9596we {

    /* renamed from: a */
    public static final AbstractC9288e9 f29457a;

    static {
        C9622y8 c9622y8M36188b = new C9622y8(AbstractC9541t8.m35603a("com.google.android.gms.measurement")).m36187a().m36188b();
        f29457a = c9622y8M36188b.m36190d("measurement.client.sessions.enable_fix_background_engagement", false);
        c9622y8M36188b.m36190d("measurement.client.sessions.enable_pause_engagement_in_background", true);
        c9622y8M36188b.m36189c("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9596we
    public final boolean zza() {
        return ((Boolean) f29457a.m34894d()).booleanValue();
    }
}
