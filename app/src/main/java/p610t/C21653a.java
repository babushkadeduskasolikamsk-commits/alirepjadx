package p610t;

/* renamed from: t.a */
/* loaded from: classes3.dex */
public class C21653a {
    public double count;
    public int failCount;
    public long lastAccessTime;
    public String name;
    public boolean needReinstall;

    public C21653a() {
        this.name = "";
        this.lastAccessTime = 0L;
        this.count = 0.0d;
        this.failCount = 0;
        this.needReinstall = false;
    }

    public String toString() {
        return "InfoSnippet{name='" + this.name + "', lastAccessTime=" + this.lastAccessTime + ", needReinstall=" + this.needReinstall + ", failCount=" + this.failCount + ", count=" + this.count + '}';
    }

    public C21653a(String str, long j11, long j12, int i11, int i12) {
        this.needReinstall = false;
        this.name = str;
        this.count = j11;
        this.lastAccessTime = j12;
        this.failCount = i12;
    }
}
