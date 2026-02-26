package android.taobao.windvane.util.log;

/* loaded from: classes.dex */
public interface ILog {

    public enum LogLevelEnum {
        VERBOSE(0, "V"),
        DEBUG(1, "D"),
        INFO(2, "I"),
        WARNING(3, "W"),
        ERROR(4, "E");

        private int LogLevel;
        private String LogLevelName;

        LogLevelEnum(int i11, String str) {
            this.LogLevelName = str;
            this.LogLevel = i11;
        }

        public int getLogLevel() {
            return this.LogLevel;
        }

        public String getLogLevelName() {
            return this.LogLevelName;
        }
    }

    /* renamed from: a */
    void mo1084a(String str, String str2);

    /* renamed from: b */
    void mo1085b(String str, String str2, Throwable th2);

    /* renamed from: c */
    void mo1086c(String str, String str2, Throwable th2);

    /* renamed from: d */
    void mo1087d(String str, String str2);

    /* renamed from: d */
    void mo1088d(String str, String str2, Throwable th2);

    /* renamed from: e */
    void mo1089e(String str, String str2);

    /* renamed from: e */
    void mo1090e(String str, String str2, Throwable th2);

    /* renamed from: e */
    boolean mo1091e(int i11);

    /* renamed from: f */
    void mo1092f(String str, String str2, Throwable th2);

    /* renamed from: i */
    void mo1093i(String str, String str2);

    /* renamed from: w */
    void mo1094w(String str, String str2);
}
