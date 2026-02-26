package sv;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p197ev.InterfaceC14298b;
import tv.AbstractC21946l;

/* renamed from: sv.a */
/* loaded from: classes4.dex */
public final class C21639a implements InterfaceC14298b {

    /* renamed from: b */
    public final int f64011b;

    /* renamed from: c */
    public final InterfaceC14298b f64012c;

    public C21639a(int i11, InterfaceC14298b interfaceC14298b) {
        this.f64011b = i11;
        this.f64012c = interfaceC14298b;
    }

    /* renamed from: b */
    public static InterfaceC14298b m69369b(Context context) {
        return new C21639a(context.getResources().getConfiguration().uiMode & 48, AbstractC21640b.m69372c(context));
    }

    @Override // p197ev.InterfaceC14298b
    public boolean equals(Object obj) {
        if (obj instanceof C21639a) {
            C21639a c21639a = (C21639a) obj;
            if (this.f64011b == c21639a.f64011b && this.f64012c.equals(c21639a.f64012c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p197ev.InterfaceC14298b
    public int hashCode() {
        return AbstractC21946l.m70071q(this.f64012c, this.f64011b);
    }

    @Override // p197ev.InterfaceC14298b
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f64012c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f64011b).array());
    }
}
