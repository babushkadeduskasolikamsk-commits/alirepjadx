package com.taobao.android.launcher.statistics.common.processes;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Parcel;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes5.dex */
public class AndroidProcess {
    public final String name;
    public final int pid;

    public AndroidProcess(int i11) throws IOException {
        this.pid = i11;
        this.name = getProcessName(i11);
    }

    private String getProcessName(int i11) throws IOException {
        String strTrim;
        try {
            strTrim = ProcFile.readFile(String.format(Locale.ENGLISH, "/proc/%d/cmdline", Integer.valueOf(i11))).trim();
        } catch (IOException unused) {
            strTrim = null;
        }
        if (!TextUtils.isEmpty(strTrim)) {
            return strTrim;
        }
        try {
            return Stat.get(i11).getComm();
        } catch (Exception unused2) {
            throw new IOException(String.format(Locale.ENGLISH, "Error reading /proc/%d/stat", Integer.valueOf(i11)));
        }
    }

    public String attr_current() throws IOException {
        return read("attr/current");
    }

    public Cgroup cgroup() throws IOException {
        return Cgroup.get(this.pid);
    }

    public String cmdline() throws IOException {
        return read("cmdline");
    }

    public Debug.MemoryInfo getMemoryInfo(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{this.pid});
        if (processMemoryInfo.length == 1) {
            return processMemoryInfo[0];
        }
        return null;
    }

    public List<Thread> getThreads() {
        File[] fileArrListFiles = new File(String.format(Locale.ENGLISH, "/proc/%d/task", Integer.valueOf(this.pid))).listFiles();
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                try {
                    int i11 = Integer.parseInt(file.getName());
                    try {
                        arrayList.add(Thread.get(this.pid, i11));
                    } catch (IOException e11) {
                        AndroidProcesses.log(e11, "Error reading from /proc/%d/task/%d.", Integer.valueOf(this.pid), Integer.valueOf(i11));
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return arrayList;
    }

    public int oom_adj() throws IOException {
        return Integer.parseInt(read("oom_adj"));
    }

    public int oom_score() throws IOException {
        return Integer.parseInt(read("oom_score"));
    }

    public int oom_score_adj() throws IOException {
        return Integer.parseInt(read("oom_score_adj"));
    }

    public String read(String str) throws IOException {
        return ProcFile.readFile(String.format(Locale.ENGLISH, "/proc/%d/%s", Integer.valueOf(this.pid), str));
    }

    public Stat stat() throws IOException {
        return Stat.get(this.pid);
    }

    public Statm statm() throws IOException {
        return Statm.get(this.pid);
    }

    public Status status() throws IOException {
        return Status.get(this.pid);
    }

    public String wchan() throws IOException {
        return read("wchan");
    }

    public AndroidProcess(Parcel parcel) {
        this.name = parcel.readString();
        this.pid = parcel.readInt();
    }
}
