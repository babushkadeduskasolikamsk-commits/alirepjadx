package i10;

import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: i10.m0 */
/* loaded from: classes.dex */
public final class C15277m0 implements InterfaceC15256c {

    /* renamed from: a */
    public final /* synthetic */ Collection f45199a;

    public C15277m0(Collection collection) {
        this.f45199a = collection;
    }

    @Override // i10.InterfaceC15256c
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo34356a(Task task) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f45199a);
        return AbstractC15274l.m53186e(arrayList);
    }
}
