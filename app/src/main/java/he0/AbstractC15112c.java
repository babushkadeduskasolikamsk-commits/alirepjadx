package he0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: he0.c */
/* loaded from: classes3.dex */
public abstract class AbstractC15112c {
    /* renamed from: a */
    public static final C15111b m52821a(C15111b c15111b, String id2) {
        Intrinsics.checkNotNullParameter(c15111b, "<this>");
        Intrinsics.checkNotNullParameter(id2, "id");
        for (C15111b c15111b2 : c15111b.m52812g()) {
            if (Intrinsics.areEqual(c15111b2.mo50957b(), id2)) {
                return c15111b2;
            }
            C15111b c15111bM52821a = m52821a(c15111b2, id2);
            if (c15111bM52821a != null) {
                return c15111bM52821a;
            }
        }
        return null;
    }
}
