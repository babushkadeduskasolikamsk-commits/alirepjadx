package mtopsdk.common.log;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes3.dex */
public interface LogAdapter {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes6.dex */
    public @interface Definition {
    }

    /* renamed from: a */
    void mo61541a(int i11, String str, String str2, Throwable th2);

    /* renamed from: b */
    void mo61542b(String str, String str2);

    String getLogLevel();
}
