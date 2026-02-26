package p008a4;

import androidx.room.driver.C2667a;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;
import p050c4.InterfaceC3594d;

/* renamed from: a4.b */
/* loaded from: classes.dex */
public abstract class AbstractC0109b {

    /* renamed from: a */
    public final int f208a;

    /* renamed from: b */
    public final int f209b;

    public AbstractC0109b(int i11, int i12) {
        this.f208a = i11;
        this.f209b = i12;
    }

    /* renamed from: a */
    public void m381a(InterfaceC3283b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        if (!(connection instanceof C2667a)) {
            throw new NotImplementedError("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        mo382b(((C2667a) connection).m12836a());
    }

    /* renamed from: b */
    public abstract void mo382b(InterfaceC3594d interfaceC3594d);
}
