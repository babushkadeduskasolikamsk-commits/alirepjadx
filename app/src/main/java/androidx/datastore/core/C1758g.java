package androidx.datastore.core;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import p206f3.C14407a;
import p206f3.C14408b;

/* renamed from: androidx.datastore.core.g */
/* loaded from: classes.dex */
public final class C1758g {

    /* renamed from: a */
    public static final C1758g f6570a = new C1758g();

    /* renamed from: a */
    public final InterfaceC1757f m7999a(InterfaceC1781w storage, C14408b c14408b, List migrations, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        InterfaceC1754c c14407a = c14408b;
        if (c14408b == null) {
            c14407a = new C14407a();
        }
        return new DataStoreImpl(storage, CollectionsKt.listOf(DataMigrationInitializer.f6516a.m7917b(migrations)), c14407a, scope);
    }
}
