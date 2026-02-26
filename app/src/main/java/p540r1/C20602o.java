package p540r1;

import androidx.camera.core.impl.AbstractC1013b1;
import androidx.camera.core.impl.C1052l0;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.Collections;
import java.util.List;
import p204f1.InterfaceC14364k;
import p254h1.AbstractC15002n;
import p254h1.C14992d;
import p254h1.InterfaceC14989a;
import p315j$.util.Objects;
import p540r1.C20593f;

/* renamed from: r1.o */
/* loaded from: classes3.dex */
public class C20602o extends AbstractC1013b1 {

    /* renamed from: c */
    public final C20593f.a f60698c;

    public C20602o(CameraControlInternal cameraControlInternal, C20593f.a aVar) {
        super(cameraControlInternal);
        this.f60698c = aVar;
    }

    @Override // androidx.camera.core.impl.AbstractC1013b1, androidx.camera.core.impl.CameraControlInternal
    /* renamed from: d */
    public InterfaceFutureC11769o mo3326d(final List list, int i11, int i12) {
        AbstractC1614i.m7163b(list.size() == 1, "Only support one capture config.");
        final InterfaceFutureC11769o interfaceFutureC11769oMo3343m = mo3343m(i11, i12);
        return AbstractC15002n.m52415k(Collections.singletonList(C14992d.m52400a(interfaceFutureC11769oMo3343m).m52404f(new InterfaceC14989a() { // from class: r1.l
            @Override // p254h1.InterfaceC14989a
            public final InterfaceFutureC11769o apply(Object obj) {
                return ((InterfaceC14364k) interfaceFutureC11769oMo3343m.get()).mo3451a();
            }
        }, AbstractC1101a.m4330a()).m52404f(new InterfaceC14989a() { // from class: r1.m
            @Override // p254h1.InterfaceC14989a
            public final InterfaceFutureC11769o apply(Object obj) {
                C20602o c20602o = this.f60695a;
                List list2 = list;
                return c20602o.f60698c.mo65847a(c20602o.m65899s((C1052l0) list2.get(0)), c20602o.m65900t((C1052l0) list2.get(0)));
            }
        }, AbstractC1101a.m4330a()).m52404f(new InterfaceC14989a() { // from class: r1.n
            @Override // p254h1.InterfaceC14989a
            public final InterfaceFutureC11769o apply(Object obj) {
                return ((InterfaceC14364k) interfaceFutureC11769oMo3343m.get()).mo3452b();
            }
        }, AbstractC1101a.m4330a())));
    }

    /* renamed from: s */
    public final int m65899s(C1052l0 c1052l0) {
        Integer num = (Integer) c1052l0.m4165g().mo2769d(C1052l0.f3749j, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* renamed from: t */
    public final int m65900t(C1052l0 c1052l0) {
        Integer num = (Integer) c1052l0.m4165g().mo2769d(C1052l0.f3748i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
