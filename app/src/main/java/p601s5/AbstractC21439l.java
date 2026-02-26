package p601s5;

import android.content.Context;
import anet.channel.AbstractC3018e;
import java.io.File;

/* renamed from: s5.l */
/* loaded from: classes.dex */
public abstract class AbstractC21439l {

    /* renamed from: a */
    public static File f63475a;

    /* renamed from: a */
    public static File m68848a(String str) {
        Context contextM14179c;
        if (f63475a == null && (contextM14179c = AbstractC3018e.m14179c()) != null) {
            f63475a = contextM14179c.getCacheDir();
        }
        return new File(f63475a, str);
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0053: MOVE (r5 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:84), block:B:19:0x0053 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088 A[Catch: all -> 0x004d, TryCatch #9 {, blocks: (B:8:0x0011, B:13:0x0049, B:34:0x0081, B:36:0x0088, B:38:0x009a, B:40:0x00a0, B:43:0x00db, B:48:0x00ec, B:50:0x00f0, B:41:0x00d0, B:54:0x00fd, B:55:0x0100, B:32:0x007d, B:56:0x0101), top: B:78:0x000b, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a A[Catch: all -> 0x004d, TryCatch #9 {, blocks: (B:8:0x0011, B:13:0x0049, B:34:0x0081, B:36:0x0088, B:38:0x009a, B:40:0x00a0, B:43:0x00db, B:48:0x00ec, B:50:0x00f0, B:41:0x00d0, B:54:0x00fd, B:55:0x0100, B:32:0x007d, B:56:0x0101), top: B:78:0x000b, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void m68849b(java.io.Serializable r17, java.io.File r18, anet.channel.statist.StrategyStatObject r19) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p601s5.AbstractC21439l.m68849b(java.io.Serializable, java.io.File, anet.channel.statist.StrategyStatObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:10:0x0014, B:12:0x001c, B:14:0x0022, B:21:0x003e, B:22:0x0040), top: B:53:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized java.lang.Object m68850c(java.io.File r17, anet.channel.statist.StrategyStatObject r18) {
        /*
            r1 = r18
            java.lang.Class<s5.l> r2 = p601s5.AbstractC21439l.class
            monitor-enter(r2)
            if (r1 == 0) goto L11
            java.lang.String r0 = java.lang.String.valueOf(r17)     // Catch: java.lang.Throwable -> Le
            r1.readStrategyFilePath = r0     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r0 = move-exception
            goto Lc1
        L11:
            r3 = 0
            r4 = 3
            r5 = 0
            boolean r0 = r17.exists()     // Catch: java.lang.Throwable -> L36
            r6 = 2
            r7 = 1
            if (r0 != 0) goto L3c
            boolean r0 = anet.channel.util.ALog.m14361g(r4)     // Catch: java.lang.Throwable -> L36
            if (r0 == 0) goto L3a
            java.lang.String r0 = "awcn.SerializeHelper"
            java.lang.String r8 = "file not exist."
            java.lang.String r9 = r17.getName()     // Catch: java.lang.Throwable -> L36
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L36
            java.lang.String r10 = "file"
            r6[r3] = r10     // Catch: java.lang.Throwable -> L36
            r6[r7] = r9     // Catch: java.lang.Throwable -> L36
            anet.channel.util.ALog.m14365k(r0, r8, r5, r6)     // Catch: java.lang.Throwable -> L36
            goto L3a
        L36:
            r0 = move-exception
            r10 = r5
            r12 = r10
            goto L9b
        L3a:
            monitor-exit(r2)
            return r5
        L3c:
            if (r1 == 0) goto L40
            r1.isFileExists = r7     // Catch: java.lang.Throwable -> L36
        L40:
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L36
            java.io.FileInputStream r10 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L36
            r0 = r17
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L36
            java.io.ObjectInputStream r11 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L99
            java.io.BufferedInputStream r12 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L99
            r12.<init>(r10)     // Catch: java.lang.Throwable -> L99
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L99
            java.lang.Object r12 = r11.readObject()     // Catch: java.lang.Throwable -> L99
            r11.close()     // Catch: java.lang.Throwable -> L68
            long r13 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L68
            long r13 = r13 - r8
            if (r1 == 0) goto L6a
            r1.isReadObjectSucceed = r7     // Catch: java.lang.Throwable -> L68
            r1.readCostTime = r13     // Catch: java.lang.Throwable -> L68
            goto L6a
        L68:
            r0 = move-exception
            goto L9b
        L6a:
            java.lang.String r8 = "awcn.SerializeHelper"
            java.lang.String r9 = "restore end."
            java.io.File r11 = r0.getAbsoluteFile()     // Catch: java.lang.Throwable -> L68
            long r15 = r0.length()     // Catch: java.lang.Throwable -> L68
            java.lang.Long r0 = java.lang.Long.valueOf(r15)     // Catch: java.lang.Throwable -> L68
            java.lang.Long r13 = java.lang.Long.valueOf(r13)     // Catch: java.lang.Throwable -> L68
            r14 = 6
            java.lang.Object[] r14 = new java.lang.Object[r14]     // Catch: java.lang.Throwable -> L68
            java.lang.String r15 = "file"
            r14[r3] = r15     // Catch: java.lang.Throwable -> L68
            r14[r7] = r11     // Catch: java.lang.Throwable -> L68
            java.lang.String r7 = "size"
            r14[r6] = r7     // Catch: java.lang.Throwable -> L68
            r14[r4] = r0     // Catch: java.lang.Throwable -> L68
            java.lang.String r0 = "cost"
            r6 = 4
            r14[r6] = r0     // Catch: java.lang.Throwable -> L68
            r0 = 5
            r14[r0] = r13     // Catch: java.lang.Throwable -> L68
            anet.channel.util.ALog.m14360f(r8, r9, r5, r14)     // Catch: java.lang.Throwable -> L68
            goto Lb6
        L99:
            r0 = move-exception
            r12 = r5
        L9b:
            boolean r4 = anet.channel.util.ALog.m14361g(r4)     // Catch: java.lang.Throwable -> Lab
            if (r4 == 0) goto Lad
            java.lang.String r4 = "awcn.SerializeHelper"
            java.lang.String r6 = "restore file fail."
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Lab
            anet.channel.util.ALog.m14364j(r4, r6, r5, r0, r3)     // Catch: java.lang.Throwable -> Lab
            goto Lad
        Lab:
            r0 = move-exception
            goto Lbb
        Lad:
            if (r1 == 0) goto Lb4
            java.lang.String r3 = "SerializeHelper.restore()"
            r1.appendErrorTrace(r3, r0)     // Catch: java.lang.Throwable -> Lab
        Lb4:
            if (r10 == 0) goto Lb9
        Lb6:
            r10.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> Lb9
        Lb9:
            monitor-exit(r2)
            return r12
        Lbb:
            if (r10 == 0) goto Lc0
            r10.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> Lc0
        Lc0:
            throw r0     // Catch: java.lang.Throwable -> Le
        Lc1:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p601s5.AbstractC21439l.m68850c(java.io.File, anet.channel.statist.StrategyStatObject):java.lang.Object");
    }
}
