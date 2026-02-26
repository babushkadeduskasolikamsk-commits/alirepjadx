package androidx.emoji2.text;

import androidx.emoji2.text.flatbuffer.C1971b;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.UShort;

/* renamed from: androidx.emoji2.text.k */
/* loaded from: classes.dex */
public abstract class AbstractC1977k {

    /* renamed from: androidx.emoji2.text.k$a */
    public static class a implements c {

        /* renamed from: a */
        public final ByteBuffer f7059a;

        public a(ByteBuffer byteBuffer) {
            this.f7059a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.AbstractC1977k.c
        /* renamed from: b */
        public void mo9303b(int i11) {
            ByteBuffer byteBuffer = this.f7059a;
            byteBuffer.position(byteBuffer.position() + i11);
        }

        @Override // androidx.emoji2.text.AbstractC1977k.c
        /* renamed from: c */
        public int mo9304c() {
            return this.f7059a.getInt();
        }

        @Override // androidx.emoji2.text.AbstractC1977k.c
        /* renamed from: d */
        public long mo9305d() {
            return AbstractC1977k.m9301c(this.f7059a.getInt());
        }

        @Override // androidx.emoji2.text.AbstractC1977k.c
        public long getPosition() {
            return this.f7059a.position();
        }

        @Override // androidx.emoji2.text.AbstractC1977k.c
        public int readUnsignedShort() {
            return AbstractC1977k.m9302d(this.f7059a.getShort());
        }
    }

    /* renamed from: androidx.emoji2.text.k$b */
    public static class b {

        /* renamed from: a */
        public final long f7060a;

        /* renamed from: b */
        public final long f7061b;

        public b(long j11, long j12) {
            this.f7060a = j11;
            this.f7061b = j12;
        }

        /* renamed from: a */
        public long m9306a() {
            return this.f7060a;
        }
    }

    /* renamed from: androidx.emoji2.text.k$c */
    public interface c {
        /* renamed from: b */
        void mo9303b(int i11);

        /* renamed from: c */
        int mo9304c();

        /* renamed from: d */
        long mo9305d();

        long getPosition();

        int readUnsignedShort();
    }

    /* renamed from: a */
    public static b m9299a(c cVar) throws IOException {
        long jMo9305d;
        cVar.mo9303b(4);
        int unsignedShort = cVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.mo9303b(6);
        int i11 = 0;
        while (true) {
            if (i11 >= unsignedShort) {
                jMo9305d = -1;
                break;
            }
            int iMo9304c = cVar.mo9304c();
            cVar.mo9303b(4);
            jMo9305d = cVar.mo9305d();
            cVar.mo9303b(4);
            if (1835365473 == iMo9304c) {
                break;
            }
            i11++;
        }
        if (jMo9305d != -1) {
            cVar.mo9303b((int) (jMo9305d - cVar.getPosition()));
            cVar.mo9303b(12);
            long jMo9305d2 = cVar.mo9305d();
            for (int i12 = 0; i12 < jMo9305d2; i12++) {
                int iMo9304c2 = cVar.mo9304c();
                long jMo9305d3 = cVar.mo9305d();
                long jMo9305d4 = cVar.mo9305d();
                if (1164798569 == iMo9304c2 || 1701669481 == iMo9304c2) {
                    return new b(jMo9305d3 + jMo9305d, jMo9305d4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* renamed from: b */
    public static C1971b m9300b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) m9299a(new a(byteBufferDuplicate)).m9306a());
        return C1971b.m9254h(byteBufferDuplicate);
    }

    /* renamed from: c */
    public static long m9301c(int i11) {
        return i11 & 4294967295L;
    }

    /* renamed from: d */
    public static int m9302d(short s11) {
        return s11 & UShort.MAX_VALUE;
    }
}
