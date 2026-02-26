package com.taobao.android.launcher.statistics.common.processes;

import java.io.IOException;
import java.util.Locale;

/* loaded from: classes5.dex */
public final class Thread extends ProcFile {
    public final String name;
    public final int tid;

    private Thread(int i11, String str) throws IOException {
        super(str);
        this.tid = i11;
        this.name = this.content.trim();
    }

    public static Thread get(int i11, int i12) throws IOException {
        return new Thread(i12, String.format(Locale.ENGLISH, "/proc/%d/task/%d/comm", Integer.valueOf(i11), Integer.valueOf(i12)));
    }

    @Override // java.io.File
    public String toString() {
        return "[tid:" + this.tid + ", name:\"" + this.name + "\"]";
    }
}
