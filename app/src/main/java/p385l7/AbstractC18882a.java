package p385l7;

import android.os.SystemClock;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p315j$.util.Objects;

/* renamed from: l7.a */
/* loaded from: classes3.dex */
public abstract class AbstractC18882a {

    /* renamed from: a */
    public static boolean f55084a = true;

    /* renamed from: b */
    public static long f55085b;

    /* renamed from: c */
    public static long f55086c;

    /* renamed from: d */
    public static ReentrantReadWriteLock f55087d = new ReentrantReadWriteLock();

    /* renamed from: a */
    public static long m60709a() {
        long j11;
        f55087d.readLock().lock();
        long jElapsedRealtime = 0;
        try {
            try {
                j11 = f55085b;
            } catch (Exception e11) {
                e = e11;
            }
            if (j11 == 0) {
                return j11;
            }
            try {
                jElapsedRealtime = (f55085b + SystemClock.elapsedRealtime()) - f55086c;
                if (f55084a) {
                    AbstractC8190i.m30867e("GdmServerTimeUtil", "getLastRequestServerTime serverTime: " + jElapsedRealtime, new Object[0]);
                }
            } catch (Exception e12) {
                e = e12;
                jElapsedRealtime = j11;
                AbstractC8190i.m30866d("GdmServerTimeUtil", e, new Object[0]);
                return jElapsedRealtime;
            }
            return jElapsedRealtime;
        } finally {
            f55087d.readLock().unlock();
        }
    }

    /* renamed from: b */
    public static long m60710b() {
        long j11;
        f55087d.readLock().lock();
        try {
            try {
                j11 = f55085b;
            } finally {
                f55087d.readLock().unlock();
            }
        } catch (Exception e11) {
            e = e11;
            j11 = 0;
        }
        try {
            if (f55084a) {
                AbstractC8190i.m30867e("GdmServerTimeUtil", "getLastRequestServerTime serverTime: " + j11, new Object[0]);
            }
        } catch (Exception e12) {
            e = e12;
            AbstractC8190i.m30866d("GdmServerTimeUtil", e, new Object[0]);
            return j11;
        }
        return j11;
    }

    /* renamed from: c */
    public static void m60711c(GdmOceanNetScene gdmOceanNetScene) {
        GdmOceanParam2Result.Head responseHeader;
        if (f55084a) {
            Objects.toString(gdmOceanNetScene);
        }
        if (gdmOceanNetScene == null || (responseHeader = gdmOceanNetScene.getResponseHeader()) == null || responseHeader.serverTime <= 0) {
            return;
        }
        f55087d.writeLock().lock();
        try {
            try {
                f55085b = responseHeader.serverTime;
                f55086c = SystemClock.elapsedRealtime();
            } catch (Exception e11) {
                AbstractC8190i.m30866d("GdmServerTimeUtil", e11, new Object[0]);
            }
        } finally {
            f55087d.writeLock().unlock();
        }
    }
}
