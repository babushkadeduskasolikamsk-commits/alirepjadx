package p780yg;

/* renamed from: yg.a */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC23211a {
    /* renamed from: a */
    public static /* synthetic */ int m73543a(double d11) {
        long jDoubleToLongBits = Double.doubleToLongBits(d11);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }
}
