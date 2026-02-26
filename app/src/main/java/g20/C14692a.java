package g20;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: g20.a */
/* loaded from: classes.dex */
public final class C14692a implements InterfaceC14695d {

    /* renamed from: a */
    public final float f43564a;

    public C14692a(float f11) {
        this.f43564a = f11;
    }

    @Override // g20.InterfaceC14695d
    /* renamed from: a */
    public float mo51789a(RectF rectF) {
        return this.f43564a;
    }

    /* renamed from: b */
    public float m51790b() {
        return this.f43564a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14692a) && this.f43564a == ((C14692a) obj).f43564a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f43564a)});
    }
}
