package coil.disk;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import okio.AbstractC19805m;
import okio.C19781e;
import okio.InterfaceC19790i0;

/* renamed from: coil.disk.b */
/* loaded from: classes3.dex */
public final class C3762b extends AbstractC19805m {

    /* renamed from: b */
    public final Function1 f12835b;

    /* renamed from: c */
    public boolean f12836c;

    public C3762b(InterfaceC19790i0 interfaceC19790i0, Function1 function1) {
        super(interfaceC19790i0);
        this.f12835b = function1;
    }

    @Override // okio.AbstractC19805m, okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            super.close();
        } catch (IOException e11) {
            this.f12836c = true;
            this.f12835b.invoke(e11);
        }
    }

    @Override // okio.AbstractC19805m, okio.InterfaceC19790i0, java.io.Flushable
    public void flush() {
        try {
            super.flush();
        } catch (IOException e11) {
            this.f12836c = true;
            this.f12835b.invoke(e11);
        }
    }

    @Override // okio.AbstractC19805m, okio.InterfaceC19790i0
    /* renamed from: l0 */
    public void mo16242l0(C19781e c19781e, long j11) throws EOFException {
        if (this.f12836c) {
            c19781e.skip(j11);
            return;
        }
        try {
            super.mo16242l0(c19781e, j11);
        } catch (IOException e11) {
            this.f12836c = true;
            this.f12835b.invoke(e11);
        }
    }
}
