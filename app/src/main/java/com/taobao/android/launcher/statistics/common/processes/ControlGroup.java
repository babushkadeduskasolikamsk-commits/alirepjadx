package com.taobao.android.launcher.statistics.common.processes;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Locale;

/* loaded from: classes5.dex */
public class ControlGroup {
    public final String group;

    /* renamed from: id */
    public final int f38549id;
    public final String subsystems;

    public ControlGroup(String str) throws IndexOutOfBoundsException, NumberFormatException {
        String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        this.f38549id = Integer.parseInt(strArrSplit[0]);
        this.subsystems = strArrSplit[1];
        this.group = strArrSplit[2];
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "%d:%s:%s", Integer.valueOf(this.f38549id), this.subsystems, this.group);
    }
}
