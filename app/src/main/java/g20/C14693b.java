package g20;

import android.graphics.RectF;
import java.util.Arrays;

/* renamed from: g20.b */
/* loaded from: classes.dex */
public final class C14693b implements InterfaceC14695d {

    /* renamed from: a */
    public final InterfaceC14695d f43565a;

    /* renamed from: b */
    public final float f43566b;

    public C14693b(float f11, InterfaceC14695d interfaceC14695d) {
        while (interfaceC14695d instanceof C14693b) {
            interfaceC14695d = ((C14693b) interfaceC14695d).f43565a;
            f11 += ((C14693b) interfaceC14695d).f43566b;
        }
        this.f43565a = interfaceC14695d;
        this.f43566b = f11;
    }

    @Override // g20.InterfaceC14695d
    /* renamed from: a */
    public float mo51789a(RectF rectF) {
        return Math.max(0.0f, this.f43565a.mo51789a(rectF) + this.f43566b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14693b)) {
            return false;
        }
        C14693b c14693b = (C14693b) obj;
        return this.f43565a.equals(c14693b.f43565a) && this.f43566b == c14693b.f43566b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f43565a, Float.valueOf(this.f43566b)});
    }
}
