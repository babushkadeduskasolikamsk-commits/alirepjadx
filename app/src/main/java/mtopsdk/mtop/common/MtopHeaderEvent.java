package mtopsdk.mtop.common;

import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class MtopHeaderEvent extends AbstractC19217a {
    private int code;
    private Map<String, List<String>> headers;
    public String seqNo;

    public MtopHeaderEvent(int i11, Map<String, List<String>> map) {
        this.code = i11;
        this.headers = map;
    }

    public int getCode() {
        return this.code;
    }

    public Map<String, List<String>> getHeader() {
        return this.headers;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("MtopHeaderEvent [seqNo=");
        sb2.append(this.seqNo);
        sb2.append(", code=");
        sb2.append(this.code);
        sb2.append(", headers=");
        sb2.append(this.headers);
        sb2.append("]");
        return sb2.toString();
    }
}
