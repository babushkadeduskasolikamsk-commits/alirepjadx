package p235g0;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.io.File;
import java.nio.ByteBuffer;
import p202f.C14319a;
import p418n.AbstractC19260a;
import p418n.AbstractC19261b;

/* renamed from: g0.b */
/* loaded from: classes.dex */
public abstract class AbstractC14661b {

    /* renamed from: a */
    public static String f43533a = "ConfigStorage";

    /* renamed from: g0.b$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f43534a;

        /* renamed from: b */
        public final /* synthetic */ String f43535b;

        /* renamed from: c */
        public final /* synthetic */ String f43536c;

        public a(String str, String str2, String str3) {
            this.f43534a = str;
            this.f43535b = str2;
            this.f43536c = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM51674d = AbstractC14661b.m51674d(this.f43534a, this.f43535b);
            try {
                AbstractC19260a.m61820h(AbstractC14661b.m51675e(strM51674d), ByteBuffer.wrap(this.f43536c.getBytes()));
            } catch (Exception unused) {
                AbstractC14671l.m51722d(AbstractC14661b.f43533a, "can not sava file : " + strM51674d + " value : " + this.f43536c);
            }
        }
    }

    /* renamed from: g0.b$b */
    /* loaded from: classes3.dex */
    public static class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f43537a;

        /* renamed from: b */
        public final /* synthetic */ String f43538b;

        /* renamed from: c */
        public final /* synthetic */ long f43539c;

        public b(String str, String str2, long j11) {
            this.f43537a = str;
            this.f43538b = str2;
            this.f43539c = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM51674d = AbstractC14661b.m51674d(this.f43537a, this.f43538b);
            String strM51675e = AbstractC14661b.m51675e(strM51674d);
            try {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.putLong(this.f43539c);
                AbstractC19260a.m61820h(strM51675e, byteBufferAllocate);
            } catch (Exception unused) {
                AbstractC14671l.m51722d(AbstractC14661b.f43533a, "can not sava file : " + strM51674d + " value : " + this.f43539c);
            }
        }
    }

    /* renamed from: d */
    public static String m51674d(String str, String str2) {
        return "WindVane_" + str + str2;
    }

    /* renamed from: e */
    public static String m51675e(String str) {
        String str2 = "";
        if (C14319a.f42267y == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(C14319a.f42267y.getFilesDir().getAbsolutePath());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append("windvane/config");
        if (str != null) {
            str2 = str3 + str;
        }
        sb2.append(str2);
        return sb2.toString();
    }

    /* renamed from: f */
    public static long m51676f(String str, String str2) throws Throwable {
        String strM51674d = m51674d(str, str2);
        try {
            File file = new File(m51675e(strM51674d));
            if (file.exists()) {
                byte[] bArrM61817e = AbstractC19260a.m61817e(file);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                byteBufferAllocate.put(bArrM61817e);
                byteBufferAllocate.flip();
                long j11 = byteBufferAllocate.getLong();
                AbstractC14671l.m51719a(f43533a, "read " + strM51674d + " by file : " + j11);
                return j11;
            }
            SharedPreferences sharedPreferencesM51678h = m51678h();
            if (sharedPreferencesM51678h == null) {
                return 0L;
            }
            long j12 = sharedPreferencesM51678h.getLong(strM51674d, 0L);
            m51682l(str, str2, j12);
            SharedPreferences.Editor editorEdit = sharedPreferencesM51678h.edit();
            editorEdit.remove(strM51674d);
            editorEdit.commit();
            AbstractC14671l.m51727i(f43533a, "read " + strM51674d + " by sp : " + j12);
            return j12;
        } catch (Exception unused) {
            AbstractC14671l.m51722d(f43533a, "can not read file : " + strM51674d);
            return 0L;
        }
    }

    /* renamed from: g */
    public static long m51677g(String str, String str2, long j11) throws Throwable {
        try {
            long jM51676f = m51676f(str, str2);
            return jM51676f == 0 ? j11 : jM51676f;
        } catch (ClassCastException e11) {
            e11.printStackTrace();
            return j11;
        }
    }

    /* renamed from: h */
    public static SharedPreferences m51678h() {
        Application application = C14319a.f42267y;
        if (application == null) {
            return null;
        }
        return PreferenceManager.getDefaultSharedPreferences(application);
    }

    /* renamed from: i */
    public static String m51679i(String str, String str2) {
        String strM51674d = m51674d(str, str2);
        String str3 = "";
        try {
            if (new File(m51675e(strM51674d)).exists()) {
                String str4 = new String(AbstractC19260a.m61817e(new File(m51675e(strM51674d))));
                try {
                    AbstractC14671l.m51719a(f43533a, "read " + strM51674d + " by file : " + str4);
                    return str4;
                } catch (Exception unused) {
                    str3 = str4;
                    AbstractC14671l.m51722d(f43533a, "can not read file : " + strM51674d);
                    return str3;
                }
            }
            SharedPreferences sharedPreferencesM51678h = m51678h();
            if (sharedPreferencesM51678h == null) {
                return "";
            }
            String string = sharedPreferencesM51678h.getString(strM51674d, "");
            m51683m(str, str2, string);
            SharedPreferences.Editor editorEdit = sharedPreferencesM51678h.edit();
            editorEdit.remove(strM51674d);
            editorEdit.commit();
            AbstractC14671l.m51727i(f43533a, "read " + strM51674d + " by sp : " + string);
            return string;
        } catch (Exception unused2) {
        }
    }

    /* renamed from: j */
    public static String m51680j(String str, String str2, String str3) {
        try {
            String strM51679i = m51679i(str, str2);
            return TextUtils.isEmpty(strM51679i) ? str3 : strM51679i;
        } catch (ClassCastException e11) {
            e11.printStackTrace();
            return str3;
        }
    }

    /* renamed from: k */
    public static synchronized boolean m51681k() {
        Application application = C14319a.f42267y;
        if (application == null) {
            return false;
        }
        File fileM61825e = AbstractC19261b.m61825e(application, "windvane/config");
        AbstractC14671l.m51719a(f43533a, "createDir: dir[" + fileM61825e.getAbsolutePath() + "]:" + fileM61825e.exists());
        return fileM61825e.exists();
    }

    /* renamed from: l */
    public static synchronized void m51682l(String str, String str2, long j11) {
        if (str == null || str2 == null) {
            return;
        }
        AsyncTask.execute(new b(str, str2, j11));
    }

    /* renamed from: m */
    public static synchronized void m51683m(String str, String str2, String str3) {
        if (str == null || str2 == null) {
            return;
        }
        AsyncTask.execute(new a(str, str2, str3));
    }
}
