package g20;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: g20.c */
/* loaded from: classes5.dex */
public final class C14694c implements InterfaceC14695d {

    /* renamed from: a */
    public final float f43567a;

    public C14694c(float f11) {
        this.f43567a = f11;
    }

    /* renamed from: b */
    public static C14694c m51791b(C14692a c14692a) {
        return new C14694c(c14692a.m51790b());
    }

    /* renamed from: c */
    public static float m51792c(RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    @Override // g20.InterfaceC14695d
    /* renamed from: a */
    public float mo51789a(RectF rectF) {
        return Math.min(this.f43567a, m51792c(rectF));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14694c) && this.f43567a == ((C14694c) obj).f43567a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f43567a)});
    }
}
