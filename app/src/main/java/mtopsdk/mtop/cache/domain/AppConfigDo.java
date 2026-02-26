package mtopsdk.mtop.cache.domain;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class AppConfigDo implements Serializable {
    public String appConf;
    public long appConfigVersion;

    public AppConfigDo(String str, long j11) {
        this.appConf = str;
        this.appConfigVersion = j11;
    }
}
