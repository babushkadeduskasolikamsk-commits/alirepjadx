package b00;

import com.google.android.gms.tasks.Task;
import i10.C15270j;
import i10.InterfaceC15260e;
import p315j$.util.Objects;

/* renamed from: b00.x2 */
/* loaded from: classes5.dex */
public final class C3225x2 implements InterfaceC15260e {

    /* renamed from: a */
    public final /* synthetic */ C15270j f11615a;

    /* renamed from: b */
    public final /* synthetic */ C3222x f11616b;

    public C3225x2(C3222x c3222x, C15270j c15270j) {
        this.f11615a = c15270j;
        Objects.requireNonNull(c3222x);
        this.f11616b = c3222x;
    }

    @Override // i10.InterfaceC15260e
    public final void onComplete(Task task) {
        this.f11616b.m14883g().remove(this.f11615a);
    }
}
