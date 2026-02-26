package androidx.room;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.b0 */
/* loaded from: classes.dex */
public final class C2646b0 {

    /* renamed from: a */
    public static final C2646b0 f9696a = new C2646b0();

    /* renamed from: a */
    public static final String m12761a(String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')";
    }
}
