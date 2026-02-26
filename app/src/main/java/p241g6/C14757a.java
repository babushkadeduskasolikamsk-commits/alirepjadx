package p241g6;

import android.text.TextUtils;
import anetwork.network.cache.RpcCache;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.orange.OConstant;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.UByte;
import mtopsdk.common.util.C19214d;
import mtopsdk.common.util.TBSdkLog;
import ya0.AbstractC23171c;

/* renamed from: g6.a */
/* loaded from: classes.dex */
public class C14757a implements InterfaceC14758b {
    @Override // p241g6.InterfaceC14758b
    /* renamed from: a */
    public boolean mo51918a(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM51920c = null;
        boolean zRemoveObjectForKey = false;
        try {
            AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(m51921d(str));
            if (aVFSCacheCacheForModule != null) {
                strM51920c = m51920c(str2);
                zRemoveObjectForKey = m51922e() ? aVFSCacheCacheForModule.getSQLiteCache().removeObjectForKey(strM51920c) : aVFSCacheCacheForModule.getFileCache().removeObjectForKey(strM51920c);
            }
        } catch (Throwable th2) {
            TBSdkLog.m61549g("mtopsdk.AVFSApiCache", "remove cache failed! ModuleName=" + str + " cacheKey=" + str2, th2);
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("[remove]remove cache result=");
            sb2.append(zRemoveObjectForKey);
            sb2.append(" ,time cost(ms):");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb2.append(",cacheKey=");
            sb2.append(str2);
            sb2.append(",md5key=");
            sb2.append(strM51920c);
            sb2.append(",cacheBlockName=");
            sb2.append(str);
            TBSdkLog.m61544b("mtopsdk.AVFSApiCache", sb2.toString());
        }
        return zRemoveObjectForKey;
    }

    @Override // p241g6.InterfaceC14758b
    /* renamed from: b */
    public boolean mo51919b(String str, String str2, RpcCache rpcCache) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean objectForKey = false;
        String strM51920c = null;
        try {
            AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(m51921d(str2));
            if (aVFSCacheCacheForModule != null) {
                strM51920c = m51920c(str);
                objectForKey = m51922e() ? aVFSCacheCacheForModule.getSQLiteCache().setObjectForKey(strM51920c, rpcCache) : aVFSCacheCacheForModule.getFileCache().setObjectForKey(strM51920c, rpcCache);
            }
        } catch (Throwable th2) {
            TBSdkLog.m61549g("mtopsdk.AVFSApiCache", "[put] put RpcCache failed!ModuleName=" + str2 + " cacheKey=" + str, th2);
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("[put]put RpcCache result=");
            sb2.append(objectForKey);
            sb2.append(" ,time cost(ms):");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb2.append(",cacheKey=");
            sb2.append(str);
            sb2.append(",md5key=");
            sb2.append(strM51920c);
            sb2.append(",cacheBlockName=");
            sb2.append(str2);
            TBSdkLog.m61544b("mtopsdk.AVFSApiCache", sb2.toString());
        }
        return objectForKey;
    }

    /* renamed from: c */
    public final String m51920c(String str) throws NoSuchAlgorithmException {
        if (AbstractC23171c.m73456c(str)) {
            return str;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(OConstant.UTF_8));
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b11 : bArrDigest) {
                String hexString = Integer.toHexString(b11 & UByte.MAX_VALUE);
                while (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (Exception e11) {
            TBSdkLog.m61549g("mtopsdk.AVFSApiCache", "[getMd5] compute md5 value failed for source str=" + str, e11);
            return null;
        }
    }

    /* renamed from: d */
    public final String m51921d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "mtop_apicache_";
        }
        return "mtop_apicache_" + str;
    }

    /* renamed from: e */
    public final boolean m51922e() {
        return C19214d.m61582a().f56090j;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    @Override // p241g6.InterfaceC14758b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public anetwork.network.cache.RpcCache get(java.lang.String r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "mtopsdk.AVFSApiCache"
            long r1 = java.lang.System.currentTimeMillis()
            r3 = 0
            com.taobao.alivfssdk.cache.AVFSCacheManager r4 = com.taobao.alivfssdk.cache.AVFSCacheManager.getInstance()     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = r8.m51921d(r10)     // Catch: java.lang.Throwable -> L38
            com.taobao.alivfssdk.cache.AVFSCache r4 = r4.cacheForModule(r5)     // Catch: java.lang.Throwable -> L38
            if (r4 == 0) goto L3b
            java.lang.String r5 = r8.m51920c(r9)     // Catch: java.lang.Throwable -> L38
            boolean r6 = r8.m51922e()     // Catch: java.lang.Throwable -> L2b
            if (r6 == 0) goto L2d
            com.taobao.alivfssdk.cache.IAVFSCache r4 = r4.getSQLiteCache()     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r4 = r4.objectForKey(r5)     // Catch: java.lang.Throwable -> L2b
            anetwork.network.cache.RpcCache r4 = (anetwork.network.cache.RpcCache) r4     // Catch: java.lang.Throwable -> L2b
        L29:
            r3 = r4
            goto L59
        L2b:
            r4 = move-exception
            goto L3d
        L2d:
            com.taobao.alivfssdk.cache.IAVFSCache r4 = r4.getFileCache()     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r4 = r4.objectForKey(r5)     // Catch: java.lang.Throwable -> L2b
            anetwork.network.cache.RpcCache r4 = (anetwork.network.cache.RpcCache) r4     // Catch: java.lang.Throwable -> L2b
            goto L29
        L38:
            r4 = move-exception
            r5 = r3
            goto L3d
        L3b:
            r5 = r3
            goto L59
        L3d:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "[get] get cache failed!ModuleName="
            r6.append(r7)
            r6.append(r10)
            java.lang.String r7 = " cacheKey="
            r6.append(r7)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            mtopsdk.common.util.TBSdkLog.m61549g(r0, r6, r4)
        L59:
            mtopsdk.common.util.TBSdkLog$LogEnable r4 = mtopsdk.common.util.TBSdkLog.LogEnable.DebugEnable
            boolean r4 = mtopsdk.common.util.TBSdkLog.m61552j(r4)
            if (r4 == 0) goto La1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r6 = 64
            r4.<init>(r6)
            java.lang.String r6 = "[get] get RpcCache result="
            r4.append(r6)
            if (r3 == 0) goto L71
            r6 = 1
            goto L72
        L71:
            r6 = 0
        L72:
            r4.append(r6)
            java.lang.String r6 = " ,time cost(ms):"
            r4.append(r6)
            long r6 = java.lang.System.currentTimeMillis()
            long r6 = r6 - r1
            r4.append(r6)
            java.lang.String r1 = ",cacheKey="
            r4.append(r1)
            r4.append(r9)
            java.lang.String r9 = ",md5key="
            r4.append(r9)
            r4.append(r5)
            java.lang.String r9 = ",cacheBlockName="
            r4.append(r9)
            r4.append(r10)
            java.lang.String r9 = r4.toString()
            mtopsdk.common.util.TBSdkLog.m61544b(r0, r9)
        La1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p241g6.C14757a.get(java.lang.String, java.lang.String):anetwork.network.cache.RpcCache");
    }
}
