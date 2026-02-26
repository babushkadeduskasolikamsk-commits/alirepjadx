package fusion.biz.yandexMap.runtime;

import kotlin.jvm.functions.Function1;
import r90.C20697a;
import r90.C20699c;
import r90.C20700d;
import r90.C20702f;
import r90.C20704h;
import r90.C20707k;
import r90.C20708l;
import r90.C20709m;
import r90.C20710n;

/* renamed from: fusion.biz.yandexMap.runtime.a */
/* loaded from: classes4.dex */
public interface InterfaceC14573a {

    /* renamed from: fusion.biz.yandexMap.runtime.a$a */
    public interface a {
        /* renamed from: a */
        C20704h mo51217a(C20710n c20710n, long j11);

        /* renamed from: b */
        C20710n mo51218b(C20704h c20704h, long j11);
    }

    /* renamed from: fusion.biz.yandexMap.runtime.a$b */
    public interface b {
        /* renamed from: a */
        void mo51219a(C20697a c20697a, C20697a c20697a2);

        C20700d cameraPosition();

        Boolean isAnchorEnabled();

        void resetAnchor();
    }

    /* renamed from: a */
    boolean mo51208a(Integer num, String str);

    /* renamed from: b */
    C20707k mo51209b(C20704h c20704h);

    /* renamed from: c */
    a mo51210c();

    C20700d cameraPosition();

    /* renamed from: d */
    C20709m mo51211d(C20700d c20700d);

    /* renamed from: e */
    b mo51212e();

    /* renamed from: f */
    void mo51213f(C20700d c20700d, C20699c c20699c, Function1 function1);

    /* renamed from: g */
    C20700d mo51214g(C20702f c20702f, C20708l c20708l);

    C20709m getFocusRegion();

    /* renamed from: h */
    C20704h mo51215h(C20707k c20707k);

    /* renamed from: i */
    C20700d mo51216i(C20702f c20702f, double d11, double d12, C20708l c20708l);

    void resetMapStyles();

    void wipe();
}
