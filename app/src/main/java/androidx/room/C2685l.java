package androidx.room;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.l */
/* loaded from: classes.dex */
public final class C2685l {

    /* renamed from: a */
    public final RoomDatabase f9819a;

    /* renamed from: b */
    public final Set f9820b;

    public C2685l(RoomDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f9819a = database;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        this.f9820b = setNewSetFromMap;
    }
}
