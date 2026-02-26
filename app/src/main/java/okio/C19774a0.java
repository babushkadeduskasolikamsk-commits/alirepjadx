package okio;

import java.util.List;
import java.util.RandomAccess;
import kotlin.UByte;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: okio.a0 */
/* loaded from: classes3.dex */
public final class C19774a0 extends AbstractList implements RandomAccess {

    /* renamed from: c */
    public static final a f58408c = new a(null);

    /* renamed from: a */
    public final ByteString[] f58409a;

    /* renamed from: b */
    public final int[] f58410b;

    /* renamed from: okio.a0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ void m63714b(a aVar, long j11, C19781e c19781e, int i11, List list, int i12, int i13, List list2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                j11 = 0;
            }
            aVar.m63715a(j11, c19781e, (i14 & 4) != 0 ? 0 : i11, list, (i14 & 16) != 0 ? 0 : i12, (i14 & 32) != 0 ? list.size() : i13, list2);
        }

        /* renamed from: a */
        public final void m63715a(long j11, C19781e c19781e, int i11, List list, int i12, int i13, List list2) {
            int i14;
            int i15;
            int i16;
            long j12;
            int i17 = i11;
            if (i12 >= i13) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i18 = i12; i18 < i13; i18++) {
                if (((ByteString) list.get(i18)).size() < i17) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            ByteString byteString = (ByteString) list.get(i12);
            ByteString byteString2 = (ByteString) list.get(i13 - 1);
            if (i17 == byteString.size()) {
                int iIntValue = ((Number) list2.get(i12)).intValue();
                int i19 = i12 + 1;
                ByteString byteString3 = (ByteString) list.get(i19);
                i14 = i19;
                i15 = iIntValue;
                byteString = byteString3;
            } else {
                i14 = i12;
                i15 = -1;
            }
            if (byteString.getByte(i17) == byteString2.getByte(i17)) {
                int iMin = Math.min(byteString.size(), byteString2.size());
                int i21 = 0;
                for (int i22 = i17; i22 < iMin && byteString.getByte(i22) == byteString2.getByte(i22); i22++) {
                    i21++;
                }
                long jM63716c = j11 + m63716c(c19781e) + 2 + i21 + 1;
                c19781e.writeInt(-i21);
                c19781e.writeInt(i15);
                int i23 = i17 + i21;
                while (i17 < i23) {
                    c19781e.writeInt(byteString.getByte(i17) & UByte.MAX_VALUE);
                    i17++;
                }
                if (i14 + 1 == i13) {
                    if (i23 != ((ByteString) list.get(i14)).size()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c19781e.writeInt(((Number) list2.get(i14)).intValue());
                    return;
                } else {
                    C19781e c19781e2 = new C19781e();
                    c19781e.writeInt(((int) (m63716c(c19781e2) + jM63716c)) * (-1));
                    m63715a(jM63716c, c19781e2, i23, list, i14, i13, list2);
                    c19781e.mo63828o0(c19781e2);
                    return;
                }
            }
            int i24 = 1;
            for (int i25 = i14 + 1; i25 < i13; i25++) {
                if (((ByteString) list.get(i25 - 1)).getByte(i17) != ((ByteString) list.get(i25)).getByte(i17)) {
                    i24++;
                }
            }
            long jM63716c2 = j11 + m63716c(c19781e) + 2 + (i24 * 2);
            c19781e.writeInt(i24);
            c19781e.writeInt(i15);
            for (int i26 = i14; i26 < i13; i26++) {
                byte b11 = ((ByteString) list.get(i26)).getByte(i17);
                if (i26 == i14 || b11 != ((ByteString) list.get(i26 - 1)).getByte(i17)) {
                    c19781e.writeInt(b11 & UByte.MAX_VALUE);
                }
            }
            C19781e c19781e3 = new C19781e();
            while (i14 < i13) {
                byte b12 = ((ByteString) list.get(i14)).getByte(i17);
                int i27 = i14 + 1;
                int i28 = i27;
                while (true) {
                    if (i28 >= i13) {
                        i16 = i13;
                        break;
                    } else {
                        if (b12 != ((ByteString) list.get(i28)).getByte(i17)) {
                            i16 = i28;
                            break;
                        }
                        i28++;
                    }
                }
                if (i27 == i16 && i17 + 1 == ((ByteString) list.get(i14)).size()) {
                    c19781e.writeInt(((Number) list2.get(i14)).intValue());
                    j12 = jM63716c2;
                } else {
                    c19781e.writeInt(((int) (m63716c(c19781e3) + jM63716c2)) * (-1));
                    j12 = jM63716c2;
                    m63715a(j12, c19781e3, i17 + 1, list, i14, i16, list2);
                }
                jM63716c2 = j12;
                i14 = i16;
            }
            c19781e.mo63828o0(c19781e3);
        }

        /* renamed from: c */
        public final long m63716c(C19781e c19781e) {
            return c19781e.size() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
        
            continue;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final okio.C19774a0 m63717d(okio.ByteString... r17) {
            /*
                Method dump skipped, instructions count: 286
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.C19774a0.a.m63717d(okio.ByteString[]):okio.a0");
        }

        public a() {
        }
    }

    public /* synthetic */ C19774a0(ByteString[] byteStringArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteStringArr, iArr);
    }

    /* renamed from: p */
    public static final C19774a0 m63707p(ByteString... byteStringArr) {
        return f58408c.m63717d(byteStringArr);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return m63708d((ByteString) obj);
        }
        return false;
    }

    /* renamed from: d */
    public /* bridge */ boolean m63708d(ByteString byteString) {
        return super.contains(byteString);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public ByteString get(int i11) {
        return this.f58409a[i11];
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    /* renamed from: getSize */
    public int get_size() {
        return this.f58409a.length;
    }

    /* renamed from: i */
    public final ByteString[] m63710i() {
        return this.f58409a;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return m63712l((ByteString) obj);
        }
        return -1;
    }

    /* renamed from: k */
    public final int[] m63711k() {
        return this.f58410b;
    }

    /* renamed from: l */
    public /* bridge */ int m63712l(ByteString byteString) {
        return super.indexOf(byteString);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return m63713o((ByteString) obj);
        }
        return -1;
    }

    /* renamed from: o */
    public /* bridge */ int m63713o(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }

    public C19774a0(ByteString[] byteStringArr, int[] iArr) {
        this.f58409a = byteStringArr;
        this.f58410b = iArr;
    }
}
