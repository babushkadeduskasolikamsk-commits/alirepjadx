package okio.internal;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19801k;
import okio.C19778c0;
import okio.C19799j;

/* renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class FileSystem {
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009e, code lost:
    
        if (r15.yield(r1, r4) == r5) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e6, code lost:
    
        if (r0 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e8, code lost:
    
        if (r11 != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ea, code lost:
    
        r6.addLast(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ed, code lost:
    
        r3 = r3.iterator();
        r3 = r1;
        r1 = r2;
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0138, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0139, code lost:
    
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0160, code lost:
    
        if (r10.yield(r1, r4) == r5) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fb A[Catch: all -> 0x0138, TRY_LEAVE, TryCatch #2 {all -> 0x0138, blocks: (B:48:0x00f5, B:50:0x00fb, B:47:0x00ed), top: B:77:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0130 -> B:19:0x005d). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m63875a(kotlin.sequences.SequenceScope r15, okio.AbstractC19801k r16, kotlin.collections.ArrayDeque r17, okio.C19778c0 r18, boolean r19, boolean r20, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.FileSystem.m63875a(kotlin.sequences.SequenceScope, okio.k, kotlin.collections.ArrayDeque, okio.c0, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public static final void m63876b(AbstractC19801k abstractC19801k, C19778c0 dir, boolean z11) {
        Intrinsics.checkNotNullParameter(abstractC19801k, "<this>");
        Intrinsics.checkNotNullParameter(dir, "dir");
        ArrayDeque arrayDeque = new ArrayDeque();
        for (C19778c0 c19778c0M63762l = dir; c19778c0M63762l != null && !abstractC19801k.m63969j(c19778c0M63762l); c19778c0M63762l = c19778c0M63762l.m63762l()) {
            arrayDeque.addFirst(c19778c0M63762l);
        }
        if (z11 && arrayDeque.isEmpty()) {
            throw new IOException(dir + " already exist.");
        }
        Iterator<E> it = arrayDeque.iterator();
        while (it.hasNext()) {
            abstractC19801k.m63967f((C19778c0) it.next());
        }
    }

    /* renamed from: c */
    public static final boolean m63877c(AbstractC19801k abstractC19801k, C19778c0 path) {
        Intrinsics.checkNotNullParameter(abstractC19801k, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        return abstractC19801k.mo63889n(path) != null;
    }

    /* renamed from: d */
    public static final C19799j m63878d(AbstractC19801k abstractC19801k, C19778c0 path) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(abstractC19801k, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        C19799j c19799jMo63889n = abstractC19801k.mo63889n(path);
        if (c19799jMo63889n != null) {
            return c19799jMo63889n;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    /* renamed from: e */
    public static final C19778c0 m63879e(AbstractC19801k abstractC19801k, C19778c0 path) {
        Intrinsics.checkNotNullParameter(abstractC19801k, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        C19778c0 c19778c0M63961e = abstractC19801k.m63970m(path).m63961e();
        if (c19778c0M63961e == null) {
            return null;
        }
        C19778c0 c19778c0M63762l = path.m63762l();
        Intrinsics.checkNotNull(c19778c0M63762l);
        return c19778c0M63762l.m63765o(c19778c0M63961e);
    }
}
