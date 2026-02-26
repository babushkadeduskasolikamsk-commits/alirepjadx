package p506q3;

import android.os.Bundle;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p542r3.AbstractC20649c;

/* renamed from: q3.a */
/* loaded from: classes.dex */
public abstract class AbstractC20352a {

    /* renamed from: q3.a$a */
    /* loaded from: classes3.dex */
    public interface a {
        /* renamed from: a */
        void mo62485a(AbstractC20649c abstractC20649c, Object obj);

        /* renamed from: b */
        AbstractC20649c mo62486b(int i11, Bundle bundle);

        /* renamed from: c */
        void mo62487c(AbstractC20649c abstractC20649c);
    }

    /* renamed from: b */
    public static AbstractC20352a m65144b(InterfaceC2178v interfaceC2178v) {
        return new C20353b(interfaceC2178v, ((InterfaceC2179v0) interfaceC2178v).mo1134W());
    }

    /* renamed from: a */
    public abstract void mo65145a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: c */
    public abstract AbstractC20649c mo65146c(int i11);

    /* renamed from: d */
    public abstract AbstractC20649c mo65147d(int i11, Bundle bundle, a aVar);

    /* renamed from: e */
    public abstract void mo65148e();

    /* renamed from: f */
    public abstract AbstractC20649c mo65149f(int i11, Bundle bundle, a aVar);
}
