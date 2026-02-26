package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.profile.UserProfile;

/* renamed from: io.appmetrica.analytics.impl.Ti */
/* loaded from: classes6.dex */
public final class C15967Ti implements InterfaceC15720Ja {

    /* renamed from: a */
    public final /* synthetic */ UserProfile f46895a;

    public C15967Ti(UserProfile userProfile) {
        this.f46895a = userProfile;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15720Ja
    /* renamed from: a */
    public final void mo53923a(InterfaceC15744Ka interfaceC15744Ka) {
        interfaceC15744Ka.reportUserProfile(this.f46895a);
    }
}
