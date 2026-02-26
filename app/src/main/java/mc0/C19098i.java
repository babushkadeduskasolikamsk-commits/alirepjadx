package mc0;

import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.cyclone.ErrorCode;
import hc0.AbstractC15098b;
import kotlin.KotlinVersion;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;

/* renamed from: mc0.i */
/* loaded from: classes3.dex */
public final class C19098i {

    /* renamed from: a */
    public static final int[] f55790a;

    /* renamed from: b */
    public static final byte[] f55791b;

    /* renamed from: c */
    public static final a f55792c;

    /* renamed from: d */
    public static final C19098i f55793d;

    static {
        C19098i c19098i = new C19098i();
        f55793d = c19098i;
        f55790a = new int[]{8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, ErrorCode.FILE_CANNOT_READ, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, 113, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED, 252, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, 40, 41, 42, 7, 43, SecExceptionCode.SEC_ERROR_INIT_INVALID_PARAM, 44, 8, 9, 45, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, 120, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
        byte[] bArr = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        f55791b = bArr;
        f55792c = new a();
        int length = bArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            c19098i.m61414a(i11, f55790a[i11], f55791b[i11]);
        }
    }

    /* renamed from: a */
    public final void m61414a(int i11, int i12, int i13) {
        a aVar = new a(i11, i13);
        a aVar2 = f55792c;
        while (i13 > 8) {
            i13 -= 8;
            int i14 = (i12 >>> i13) & KotlinVersion.MAX_COMPONENT_VALUE;
            a[] aVarArrM61418a = aVar2.m61418a();
            Intrinsics.checkNotNull(aVarArrM61418a);
            a aVar3 = aVarArrM61418a[i14];
            if (aVar3 == null) {
                aVar3 = new a();
                aVarArrM61418a[i14] = aVar3;
            }
            aVar2 = aVar3;
        }
        int i15 = 8 - i13;
        int i16 = (i12 << i15) & KotlinVersion.MAX_COMPONENT_VALUE;
        a[] aVarArrM61418a2 = aVar2.m61418a();
        Intrinsics.checkNotNull(aVarArrM61418a2);
        ArraysKt.fill(aVarArrM61418a2, aVar, i16, (1 << i15) + i16);
    }

    /* renamed from: b */
    public final void m61415b(InterfaceC19785g source, long j11, InterfaceC19783f sink) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        a aVar = f55792c;
        int iM52754b = 0;
        int iM61420c = 0;
        for (long j12 = 0; j12 < j11; j12++) {
            iM52754b = (iM52754b << 8) | AbstractC15098b.m52754b(source.readByte(), KotlinVersion.MAX_COMPONENT_VALUE);
            iM61420c += 8;
            while (iM61420c >= 8) {
                int i11 = iM61420c - 8;
                int i12 = (iM52754b >>> i11) & KotlinVersion.MAX_COMPONENT_VALUE;
                a[] aVarArrM61418a = aVar.m61418a();
                Intrinsics.checkNotNull(aVarArrM61418a);
                aVar = aVarArrM61418a[i12];
                Intrinsics.checkNotNull(aVar);
                if (aVar.m61418a() == null) {
                    sink.writeByte(aVar.m61419b());
                    iM61420c -= aVar.m61420c();
                    aVar = f55792c;
                } else {
                    iM61420c = i11;
                }
            }
        }
        while (iM61420c > 0) {
            int i13 = (iM52754b << (8 - iM61420c)) & KotlinVersion.MAX_COMPONENT_VALUE;
            a[] aVarArrM61418a2 = aVar.m61418a();
            Intrinsics.checkNotNull(aVarArrM61418a2);
            a aVar2 = aVarArrM61418a2[i13];
            Intrinsics.checkNotNull(aVar2);
            if (aVar2.m61418a() != null || aVar2.m61420c() > iM61420c) {
                return;
            }
            sink.writeByte(aVar2.m61419b());
            iM61420c -= aVar2.m61420c();
            aVar = f55792c;
        }
    }

    /* renamed from: c */
    public final void m61416c(ByteString source, InterfaceC19783f sink) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        int size = source.size();
        long j11 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            int iM52754b = AbstractC15098b.m52754b(source.getByte(i12), KotlinVersion.MAX_COMPONENT_VALUE);
            int i13 = f55790a[iM52754b];
            byte b11 = f55791b[iM52754b];
            j11 = (j11 << b11) | i13;
            i11 += b11;
            while (i11 >= 8) {
                i11 -= 8;
                sink.writeByte((int) (j11 >> i11));
            }
        }
        if (i11 > 0) {
            sink.writeByte((int) ((j11 << (8 - i11)) | (255 >>> i11)));
        }
    }

    /* renamed from: d */
    public final int m61417d(ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        long j11 = 0;
        for (int i11 = 0; i11 < bytes.size(); i11++) {
            j11 += f55791b[AbstractC15098b.m52754b(bytes.getByte(i11), KotlinVersion.MAX_COMPONENT_VALUE)];
        }
        return (int) ((j11 + 7) >> 3);
    }

    /* renamed from: mc0.i$a */
    public static final class a {

        /* renamed from: a */
        public final a[] f55794a;

        /* renamed from: b */
        public final int f55795b;

        /* renamed from: c */
        public final int f55796c;

        public a() {
            this.f55794a = new a[256];
            this.f55795b = 0;
            this.f55796c = 0;
        }

        /* renamed from: a */
        public final a[] m61418a() {
            return this.f55794a;
        }

        /* renamed from: b */
        public final int m61419b() {
            return this.f55795b;
        }

        /* renamed from: c */
        public final int m61420c() {
            return this.f55796c;
        }

        public a(int i11, int i12) {
            this.f55794a = null;
            this.f55795b = i11;
            int i13 = i12 & 7;
            this.f55796c = i13 == 0 ? 8 : i13;
        }
    }
}
