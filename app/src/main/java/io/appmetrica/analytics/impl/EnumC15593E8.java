package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.E8 */
/* loaded from: classes6.dex */
public enum EnumC15593E8 {
    NONE(0),
    EXTERNALLY_ENCRYPTED_EVENT_CRYPTER(1),
    AES_VALUE_ENCRYPTION(2);


    /* renamed from: a */
    public final int f46050a;

    EnumC15593E8(int i11) {
        this.f46050a = i11;
    }

    /* renamed from: a */
    public static EnumC15593E8 m53769a(Integer num) {
        if (num != null) {
            for (EnumC15593E8 enumC15593E8 : values()) {
                if (enumC15593E8.f46050a == num.intValue()) {
                    return enumC15593E8;
                }
            }
        }
        return NONE;
    }
}
