package df0;

/* renamed from: df0.h */
/* loaded from: classes6.dex */
public class C14032h implements Comparable {

    /* renamed from: a */
    public final long[] f41564a;

    public C14032h(long[] jArr) {
        this.f41564a = jArr;
    }

    /* renamed from: b */
    public static C14032h m49628b(String str) {
        if (str == null) {
            return new C14032h(new long[0]);
        }
        String[] strArrSplit = str.split("[^0-9]+");
        long[] jArr = new long[strArrSplit.length];
        int i11 = 0;
        for (String str2 : strArrSplit) {
            if (!str2.isEmpty()) {
                jArr[i11] = Long.parseLong(str2);
                i11++;
            }
        }
        do {
            i11--;
            if (i11 < 0) {
                break;
            }
        } while (jArr[i11] <= 0);
        int i12 = i11 + 1;
        long[] jArr2 = new long[i12];
        System.arraycopy(jArr, 0, jArr2, 0, i12);
        return new C14032h(jArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        return java.lang.Long.compare(r1.length, r6.f41564a.length);
     */
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(df0.C14032h r6) {
        /*
            r5 = this;
            r0 = 0
        L1:
            long[] r1 = r5.f41564a
            int r2 = r1.length
            if (r0 >= r2) goto L19
            long[] r2 = r6.f41564a
            int r3 = r2.length
            if (r0 >= r3) goto L19
            r3 = r1[r0]
            r1 = r2[r0]
            int r1 = java.lang.Long.compare(r3, r1)
            if (r1 == 0) goto L16
            return r1
        L16:
            int r0 = r0 + 1
            goto L1
        L19:
            int r0 = r1.length
            long r0 = (long) r0
            long[] r6 = r6.f41564a
            int r6 = r6.length
            long r2 = (long) r6
            int r6 = java.lang.Long.compare(r0, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: df0.C14032h.compareTo(df0.h):int");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof C14032h) && compareTo((C14032h) obj) == 0;
    }

    public int hashCode() {
        int i11 = 0;
        for (long j11 : this.f41564a) {
            i11 = (i11 * 92821) + ((int) j11);
        }
        return i11;
    }

    public String toString() {
        if (this.f41564a.length == 0) {
            return "0";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f41564a[0]);
        for (int i11 = 1; i11 < this.f41564a.length; i11++) {
            sb2.append('.');
            sb2.append(this.f41564a[i11]);
        }
        return sb2.toString();
    }
}
