package androidx.room.support;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3594d;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
/* renamed from: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$inTransaction$1 */
/* loaded from: classes3.dex */
public /* synthetic */ class C2701x5693171d extends FunctionReferenceImpl implements Function1<InterfaceC3594d, Boolean> {
    public static final C2701x5693171d INSTANCE = new C2701x5693171d();

    public C2701x5693171d() {
        super(1, InterfaceC3594d.class, "inTransaction", "inTransaction()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(InterfaceC3594d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return Boolean.valueOf(p02.mo12948H1());
    }
}
