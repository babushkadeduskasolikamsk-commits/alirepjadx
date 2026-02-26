package p249gv;

import java.io.File;
import p249gv.InterfaceC14963a;

/* renamed from: gv.d */
/* loaded from: classes.dex */
public abstract class AbstractC14966d implements InterfaceC14963a.a {

    /* renamed from: a */
    public final long f44230a;

    /* renamed from: b */
    public final a f44231b;

    /* renamed from: gv.d$a */
    public interface a {
        /* renamed from: a */
        File mo52365a();
    }

    public AbstractC14966d(a aVar, long j11) {
        this.f44230a = j11;
        this.f44231b = aVar;
    }

    @Override // p249gv.InterfaceC14963a.a
    public InterfaceC14963a build() {
        File fileMo52365a = this.f44231b.mo52365a();
        if (fileMo52365a == null) {
            return null;
        }
        if (fileMo52365a.isDirectory() || fileMo52365a.mkdirs()) {
            return C14967e.m52366c(fileMo52365a, this.f44230a);
        }
        return null;
    }
}
