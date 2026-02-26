package androidx.room.support;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3594d;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
/* renamed from: androidx.room.support.AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$2 */
/* loaded from: classes3.dex */
final /* synthetic */ class C2711x2da6dfef extends FunctionReferenceImpl implements Function1<InterfaceC3594d, Boolean> {
    public static final C2711x2da6dfef INSTANCE = new C2711x2da6dfef();

    public C2711x2da6dfef() {
        super(1, InterfaceC3594d.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(InterfaceC3594d p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        return Boolean.valueOf(p02.mo12964p1());
    }
}
