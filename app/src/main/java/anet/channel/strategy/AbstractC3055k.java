package anet.channel.strategy;

import android.content.Context;
import anet.channel.AbstractC3018e;
import anet.channel.statist.StrategyStatObject;
import anet.channel.util.ALog;
import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import p601s5.AbstractC21439l;

/* renamed from: anet.channel.strategy.k */
/* loaded from: classes.dex */
public abstract class AbstractC3055k {

    /* renamed from: a */
    public static File f11163a = null;

    /* renamed from: b */
    public static volatile boolean f11164b = false;

    /* renamed from: c */
    public static Comparator f11165c = new a();

    /* renamed from: anet.channel.strategy.k$a */
    public static class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return (int) (file2.lastModified() - file.lastModified());
        }
    }

    /* renamed from: a */
    public static boolean m14343a(File file) {
        if (file == null || file.exists()) {
            return true;
        }
        return file.mkdir();
    }

    /* renamed from: b */
    public static synchronized void m14344b() {
        ALog.m14360f("awcn.StrategySerializeHelper", "clear start.", null, new Object[0]);
        File file = f11163a;
        if (file == null) {
            ALog.m14365k("awcn.StrategySerializeHelper", "folder path not initialized, wait to clear", null, new Object[0]);
            f11164b = true;
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                file2.delete();
            }
        }
        ALog.m14360f("awcn.StrategySerializeHelper", "clear end.", null, new Object[0]);
    }

    /* renamed from: c */
    public static synchronized File[] m14345c() {
        File file = f11163a;
        if (file == null) {
            return null;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, f11165c);
        }
        return fileArrListFiles;
    }

    /* renamed from: d */
    public static File m14346d(String str) {
        m14343a(f11163a);
        return new File(f11163a, str);
    }

    /* renamed from: e */
    public static void m14347e(Context context) {
        if (context != null) {
            try {
                File file = new File(context.getFilesDir(), "awcn_strategy");
                f11163a = file;
                if (!m14343a(file)) {
                    ALog.m14359e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", f11163a.getAbsolutePath());
                }
                if (!AbstractC3018e.m14186j()) {
                    String strM14180d = AbstractC3018e.m14180d();
                    File file2 = new File(f11163a, strM14180d.substring(strM14180d.indexOf(58) + 1));
                    f11163a = file2;
                    if (!m14343a(file2)) {
                        ALog.m14359e("awcn.StrategySerializeHelper", "create directory failed!!!", null, "dir", f11163a.getAbsolutePath());
                    }
                }
                ALog.m14360f("awcn.StrategySerializeHelper", "StrateyFolder", null, "path", f11163a.getAbsolutePath());
                if (!f11164b) {
                    m14349g();
                } else {
                    m14344b();
                    f11164b = false;
                }
            } catch (Throwable th2) {
                ALog.m14358d("awcn.StrategySerializeHelper", "StrategySerializeHelper initialize failed!!!", null, th2, new Object[0]);
            }
        }
    }

    /* renamed from: f */
    public static synchronized void m14348f(Serializable serializable, String str, StrategyStatObject strategyStatObject) {
        AbstractC21439l.m68849b(serializable, m14346d(str), strategyStatObject);
    }

    /* renamed from: g */
    public static synchronized void m14349g() {
        try {
            File[] fileArrM14345c = m14345c();
            if (fileArrM14345c == null) {
                return;
            }
            int i11 = 0;
            for (File file : fileArrM14345c) {
                if (!file.isDirectory()) {
                    if (System.currentTimeMillis() - file.lastModified() > 172800000) {
                        file.delete();
                    } else if (file.getName().startsWith("WIFI")) {
                        int i12 = i11 + 1;
                        if (i11 > 10) {
                            file.delete();
                        }
                        i11 = i12;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: h */
    public static synchronized Object m14350h(String str, StrategyStatObject strategyStatObject) {
        return AbstractC21439l.m68850c(m14346d(str), strategyStatObject);
    }
}
