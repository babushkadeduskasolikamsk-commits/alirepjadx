package androidx.datastore.preferences;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.datastore.preferences.b */
/* loaded from: classes3.dex */
public abstract class AbstractC1789b {

    /* renamed from: a */
    public static final a f6619a = new a(null);

    /* renamed from: androidx.datastore.preferences.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C1798d m8089a(InputStream input) throws CorruptionException {
            Intrinsics.checkNotNullParameter(input, "input");
            try {
                C1798d c1798dM8127V = C1798d.m8127V(input);
                Intrinsics.checkNotNullExpressionValue(c1798dM8127V, "{\n                Prefer…From(input)\n            }");
                return c1798dM8127V;
            } catch (InvalidProtocolBufferException e11) {
                throw new CorruptionException("Unable to parse preferences proto.", e11);
            }
        }

        public a() {
        }
    }
}
