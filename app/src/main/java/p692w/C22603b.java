package p692w;

import java.io.File;

/* renamed from: w.b */
/* loaded from: classes3.dex */
public class C22603b {

    /* renamed from: a */
    public File f67210a;

    /* renamed from: b */
    public String f67211b;

    public File getRootDir() {
        return this.f67210a;
    }

    public String getStorage() {
        return this.f67211b;
    }

    public void setRootDir(File file) {
        this.f67210a = file;
    }

    public void setStorage(String str) {
        this.f67211b = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("file:");
        File file = this.f67210a;
        sb2.append(file != null ? file.getPath() : "error file, ");
        sb2.append("storage: ");
        sb2.append(this.f67211b);
        return sb2.toString();
    }
}
