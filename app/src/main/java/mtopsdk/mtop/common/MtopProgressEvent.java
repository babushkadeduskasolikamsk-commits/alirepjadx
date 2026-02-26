package mtopsdk.mtop.common;

@Deprecated
/* loaded from: classes6.dex */
public class MtopProgressEvent extends AbstractC19217a {
    String desc;
    public String seqNo;
    int size;
    int total;

    public MtopProgressEvent(String str, int i11, int i12) {
        this.desc = str;
        this.size = i11;
        this.total = i12;
    }

    public String getDesc() {
        return this.desc;
    }

    public int getSize() {
        return this.size;
    }

    public int getTotal() {
        return this.total;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append("MtopProgressEvent [seqNo=");
        sb2.append(this.seqNo);
        sb2.append(", desc=");
        sb2.append(this.desc);
        sb2.append(", size=");
        sb2.append(this.size);
        sb2.append(", total=");
        sb2.append(this.total);
        sb2.append("]");
        return sb2.toString();
    }
}
