package d00;

import com.google.android.gms.common.api.AbstractC8912f;
import com.google.android.gms.common.api.InterfaceC8914h;
import com.google.android.gms.tasks.Task;
import i10.C15270j;

/* renamed from: d00.l */
/* loaded from: classes5.dex */
public abstract class AbstractC13907l {

    /* renamed from: a */
    public static final InterfaceC13902j0 f41335a = new C13893g0();

    /* renamed from: d00.l$a */
    public interface a {
        /* renamed from: a */
        Object mo49300a(InterfaceC8914h interfaceC8914h);
    }

    /* renamed from: a */
    public static Task m49322a(AbstractC8912f abstractC8912f, a aVar) {
        InterfaceC13902j0 interfaceC13902j0 = f41335a;
        C15270j c15270j = new C15270j();
        abstractC8912f.mo34067b(new C13896h0(abstractC8912f, c15270j, aVar, interfaceC13902j0));
        return c15270j.m53167a();
    }

    /* renamed from: b */
    public static Task m49323b(AbstractC8912f abstractC8912f) {
        return m49322a(abstractC8912f, new C13899i0());
    }
}
