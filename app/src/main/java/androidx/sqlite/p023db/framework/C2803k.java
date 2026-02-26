package androidx.sqlite.p023db.framework;

import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3598h;

/* renamed from: androidx.sqlite.db.framework.k */
/* loaded from: classes.dex */
public final class C2803k extends C2802j implements InterfaceC3598h {

    /* renamed from: b */
    public final SQLiteStatement f10038b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2803k(SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f10038b = delegate;
    }

    @Override // p050c4.InterfaceC3598h
    /* renamed from: F */
    public int mo12978F() {
        return this.f10038b.executeUpdateDelete();
    }

    @Override // p050c4.InterfaceC3598h
    /* renamed from: K0 */
    public long mo12979K0() {
        return this.f10038b.executeInsert();
    }

    @Override // p050c4.InterfaceC3598h
    public void execute() {
        this.f10038b.execute();
    }
}
