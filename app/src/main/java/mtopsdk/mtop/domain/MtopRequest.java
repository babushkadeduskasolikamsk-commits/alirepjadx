package mtopsdk.mtop.domain;

import java.io.Serializable;
import java.util.Map;
import mb0.InterfaceC19086a;
import ya0.AbstractC23171c;

/* loaded from: classes3.dex */
public class MtopRequest implements Serializable, InterfaceC19086a {
    private static final long serialVersionUID = -439476282014493612L;
    private String apiName;
    public Map<String, String> dataParams;
    private boolean needEcode;
    private boolean needSession;
    private String version;
    private String data = "{}";
    private String requestLog = "";

    public String getApiName() {
        return this.apiName;
    }

    public String getData() {
        return this.data;
    }

    public String getKey() {
        if (AbstractC23171c.m73456c(this.apiName) || AbstractC23171c.m73456c(this.version)) {
            return null;
        }
        return AbstractC23171c.m73455b(this.apiName, this.version);
    }

    public String getRequestLog() {
        if (AbstractC23171c.m73456c(this.requestLog)) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("MtopRequest [apiName=");
            sb2.append(this.apiName);
            sb2.append(", version=");
            sb2.append(this.version);
            sb2.append(", needEcode=");
            sb2.append(this.needEcode);
            sb2.append(", needSession=");
            sb2.append(this.needSession);
            sb2.append("]");
            this.requestLog = sb2.toString();
        }
        return this.requestLog;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isLegalRequest() {
        return AbstractC23171c.m73458e(this.apiName) && AbstractC23171c.m73458e(this.version) && AbstractC23171c.m73458e(this.data);
    }

    public boolean isNeedEcode() {
        return this.needEcode;
    }

    public boolean isNeedSession() {
        return this.needSession;
    }

    public void setApiName(String str) {
        this.apiName = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setNeedEcode(boolean z11) {
        this.needEcode = z11;
    }

    public void setNeedSession(boolean z11) {
        this.needSession = z11;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("MtopRequest [apiName=");
        sb2.append(this.apiName);
        sb2.append(", version=");
        sb2.append(this.version);
        sb2.append(", data=");
        sb2.append(this.data);
        sb2.append(", needEcode=");
        sb2.append(this.needEcode);
        sb2.append(", needSession=");
        sb2.append(this.needSession);
        sb2.append("]");
        return sb2.toString();
    }
}
