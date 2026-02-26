package p509q6;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.C3983i;
import p669v6.AbstractC22418k;
import p699w6.C22679a;

/* renamed from: q6.i */
/* loaded from: classes3.dex */
public class C20379i extends C22679a {

    /* renamed from: q */
    public Path f59999q;

    /* renamed from: r */
    public final C22679a f60000r;

    public C20379i(C3983i c3983i, C22679a c22679a) {
        super(c3983i, (PointF) c22679a.f67420b, (PointF) c22679a.f67421c, c22679a.f67422d, c22679a.f67423e, c22679a.f67424f, c22679a.f67425g, c22679a.f67426h);
        this.f60000r = c22679a;
        m65254j();
    }

    /* renamed from: j */
    public void m65254j() {
        Object obj;
        Object obj2;
        Object obj3 = this.f67421c;
        boolean z11 = (obj3 == null || (obj2 = this.f67420b) == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        Object obj4 = this.f67420b;
        if (obj4 == null || (obj = this.f67421c) == null || z11) {
            return;
        }
        C22679a c22679a = this.f60000r;
        this.f59999q = AbstractC22418k.m71523d((PointF) obj4, (PointF) obj, c22679a.f67433o, c22679a.f67434p);
    }

    /* renamed from: k */
    public Path m65255k() {
        return this.f59999q;
    }
}
