package com.taobao.android.launcher.statistics.common.processes;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Parcel;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class AndroidAppProcess extends AndroidProcess {
    public final boolean foreground;
    public final int uid;
    private static final boolean SYS_SUPPORTS_SCHEDGROUPS = new File("/dev/cpuctl/tasks").exists();
    private static final Pattern PROCESS_NAME_PATTERN = Pattern.compile("^([A-Za-z]{1}[A-Za-z0-9_]*[\\.|:])*[A-Za-z][A-Za-z0-9_]*$");

    public static final class NotAndroidAppProcessException extends Exception {
        public NotAndroidAppProcessException(int i11) {
            super(String.format(Locale.ENGLISH, "The process %d does not belong to any application", Integer.valueOf(i11)));
        }
    }

    public AndroidAppProcess(int i11) throws NotAndroidAppProcessException, IOException, NumberFormatException {
        int uid;
        boolean z11;
        super(i11);
        String str = this.name;
        if (str == null || !PROCESS_NAME_PATTERN.matcher(str).matches() || !new File("/data/data", getPackageName()).exists()) {
            throw new NotAndroidAppProcessException(i11);
        }
        if (SYS_SUPPORTS_SCHEDGROUPS) {
            Cgroup cgroup = cgroup();
            ControlGroup group = cgroup.getGroup("cpuacct");
            ControlGroup group2 = cgroup.getGroup("cpu");
            if (group2 == null || group == null || !group.group.contains("pid_")) {
                throw new NotAndroidAppProcessException(i11);
            }
            z11 = !group2.group.contains("bg_non_interactive");
            try {
                uid = Integer.parseInt(group.group.split("/")[1].replace("uid_", ""));
            } catch (Exception unused) {
                uid = status().getUid();
            }
        } else {
            Stat stat = stat();
            Status status = status();
            boolean z12 = stat.policy() == 0;
            uid = status.getUid();
            z11 = z12;
        }
        this.foreground = z11;
        this.uid = uid;
    }

    public PackageInfo getPackageInfo(Context context, int i11) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getPackageInfo(getPackageName(), i11);
    }

    public String getPackageName() {
        return this.name.split(StringUtils.PROCESS_POSTFIX_DELIMITER)[0];
    }

    public AndroidAppProcess(Parcel parcel) {
        super(parcel);
        this.foreground = parcel.readByte() != 0;
        this.uid = parcel.readInt();
    }
}
