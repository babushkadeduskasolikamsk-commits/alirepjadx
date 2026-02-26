package cy;

import com.fusion.json.identifiers.C8788b;
import com.fusion.json.identifiers.FAnySchemaInfoSerializer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import wa0.AbstractC22720a;

/* renamed from: cy.a */
/* loaded from: classes4.dex */
public abstract class AbstractC13850a {
    /* renamed from: a */
    public static final C8788b m49138a(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        try {
            return (C8788b) AbstractC22720a.f67519c.m72334d(FAnySchemaInfoSerializer.f27188a, bArr);
        } catch (SerializationException unused) {
            return null;
        }
    }
}
