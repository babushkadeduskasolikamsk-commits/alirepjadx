package g20;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: g20.k */
/* loaded from: classes.dex */
public final class C14702k implements InterfaceC14695d {

    /* renamed from: a */
    public final float f43572a;

    public C14702k(float f11) {
        this.f43572a = f11;
    }

    /* renamed from: b */
    private static float m51802b(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // g20.InterfaceC14695d
    /* renamed from: a */
    public float mo51789a(RectF rectF) {
        return this.f43572a * m51802b(rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14702k) && this.f43572a == ((C14702k) obj).f43572a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f43572a)});
    }
}
