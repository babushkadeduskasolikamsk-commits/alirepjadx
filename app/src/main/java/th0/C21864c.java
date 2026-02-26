package th0;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: th0.c */
/* loaded from: classes6.dex */
public final class C21864c implements InterfaceC21869h {

    /* renamed from: a */
    public final String f64942a;

    /* renamed from: b */
    public final List f64943b;

    /* renamed from: c */
    public final String f64944c;

    /* renamed from: d */
    public final long f64945d;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0078 A[LOOP:0: B:14:0x0072->B:16:0x0078, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C21864c(java.lang.String r5, java.util.List r6) {
        /*
            r4 = this;
            java.lang.String r0 = "boundary"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "parts"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4.<init>()
            r4.f64942a = r5
            r4.f64943b = r6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "multipart/form-data; boundary="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.f64944c = r5
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r5 = r6 instanceof java.util.Collection
            if (r5 == 0) goto L34
            r5 = r6
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L34
            goto L55
        L34:
            java.util.Iterator r5 = r6.iterator()
        L38:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L55
            java.lang.Object r6 = r5.next()
            th0.f r6 = (th0.C21867f) r6
            th0.h r6 = r6.m69888a()
            long r0 = r6.getContentLength()
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L38
            r5 = -1
            goto L9b
        L55:
            java.util.List r5 = r4.f64943b
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            byte[] r6 = th0.AbstractC21866e.m69882c()
            int r6 = r6.length
            long r0 = (long) r6
            java.lang.String r6 = r4.f64942a
            int r6 = th0.AbstractC21866e.m69883d(r6)
            long r2 = (long) r6
            long r0 = r0 + r2
            byte[] r6 = th0.AbstractC21866e.m69881b()
            int r6 = r6.length
            long r2 = (long) r6
            long r0 = r0 + r2
            java.util.Iterator r5 = r5.iterator()
        L72:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L9a
            java.lang.Object r6 = r5.next()
            th0.f r6 = (th0.C21867f) r6
            byte[] r2 = th0.AbstractC21866e.m69882c()
            int r2 = r2.length
            long r2 = (long) r2
            long r0 = r0 + r2
            java.lang.String r2 = r4.f64942a
            int r2 = th0.AbstractC21866e.m69883d(r2)
            long r2 = (long) r2
            long r0 = r0 + r2
            byte[] r2 = th0.AbstractC21866e.m69881b()
            int r2 = r2.length
            long r2 = (long) r2
            long r0 = r0 + r2
            long r2 = r6.m69889b()
            long r0 = r0 + r2
            goto L72
        L9a:
            r5 = r0
        L9b:
            r4.f64945d = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: th0.C21864c.<init>(java.lang.String, java.util.List):void");
    }

    @Override // th0.InterfaceC21869h
    public long getContentLength() {
        return this.f64945d;
    }

    @Override // th0.InterfaceC21869h, th0.InterfaceC21871j
    public String getContentType() {
        return this.f64944c;
    }

    @Override // th0.InterfaceC21869h
    public void writeTo(OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        for (C21867f c21867f : this.f64943b) {
            stream.write(AbstractC21866e.f64949b);
            AbstractC21866e.m69887h(stream, this.f64942a);
            stream.write(AbstractC21866e.f64948a);
            c21867f.m69890c(stream);
        }
        stream.write(AbstractC21866e.f64949b);
        AbstractC21866e.m69887h(stream, this.f64942a);
        stream.write(AbstractC21866e.f64949b);
    }
}
