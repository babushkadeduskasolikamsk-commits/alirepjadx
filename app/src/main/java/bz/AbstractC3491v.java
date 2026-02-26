package bz;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p348jz.InterfaceC17574d;

/* renamed from: bz.v */
/* loaded from: classes.dex */
public abstract class AbstractC3491v implements Closeable {

    /* renamed from: bz.v$a */
    public interface a {
        /* renamed from: a */
        a mo15414a(Context context);

        AbstractC3491v build();
    }

    /* renamed from: a */
    public abstract InterfaceC17574d mo15416a();

    /* renamed from: b */
    public abstract C3490u mo15417b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo15416a().close();
    }
}
