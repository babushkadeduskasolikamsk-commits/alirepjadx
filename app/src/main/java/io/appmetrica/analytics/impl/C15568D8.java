package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.D8 */
/* loaded from: classes6.dex */
public final class C15568D8 {

    /* renamed from: a */
    public final C16480oc f45997a;

    /* renamed from: b */
    public final C16480oc f45998b;

    public C15568D8() {
        this(new C15956T7(), new C15619F9(), new C16142b());
    }

    public C15568D8(C15956T7 c15956t7, C15619F9 c15619f9, C16142b c16142b) {
        C16480oc c16480oc = new C16480oc(c15956t7);
        this.f45997a = c16480oc;
        c16480oc.m55209a(EnumC15593E8.NONE, c15956t7);
        c16480oc.m55209a(EnumC15593E8.EXTERNALLY_ENCRYPTED_EVENT_CRYPTER, c15619f9);
        c16480oc.m55209a(EnumC15593E8.AES_VALUE_ENCRYPTION, c16142b);
        this.f45998b = new C16480oc(c15956t7);
    }
}
