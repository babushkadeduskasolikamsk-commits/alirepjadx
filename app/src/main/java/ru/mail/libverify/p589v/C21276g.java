package ru.mail.libverify.p589v;

import android.graphics.Bitmap;
import f90.InterfaceC14459a;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p588t.InterfaceC21267y;

/* renamed from: ru.mail.libverify.v.g */
/* loaded from: classes6.dex */
public final class C21276g implements InterfaceC21275f {

    /* renamed from: a */
    public final InterfaceC14459a f63115a;

    /* renamed from: b */
    public final InterfaceC21267y f63116b;

    public C21276g(InterfaceC14459a interfaceC14459a, InterfaceC21267y interfaceC21267y) {
        this.f63115a = interfaceC14459a;
        this.f63116b = interfaceC21267y;
    }

    @Override // ru.mail.libverify.p589v.InterfaceC21275f
    /* renamed from: a */
    public final Bitmap mo68359a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new C21278i(str, this.f63115a).m68361b(this.f63116b);
        } catch (Exception e11) {
            AbstractC21222f.m68248a("SmsCodeNotification", e11, "Failed init download %s", str);
            return null;
        }
    }
}
