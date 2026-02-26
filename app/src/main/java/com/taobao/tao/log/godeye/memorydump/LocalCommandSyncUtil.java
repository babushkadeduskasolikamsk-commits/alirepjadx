package com.taobao.tao.log.godeye.memorydump;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.tao.log.godeye.api.control.AbsCommandController;

/* loaded from: classes5.dex */
public class LocalCommandSyncUtil {
    private final String mConfigGroup;
    private final Context mContext;

    public LocalCommandSyncUtil(Context context, String str) {
        this.mConfigGroup = str;
        this.mContext = context;
    }

    public String getRawCommandString(AbsCommandController absCommandController) {
        return this.mContext.getSharedPreferences(this.mConfigGroup, 0).getString(absCommandController.opCode, null);
    }

    public void removeLocalCommand(AbsCommandController absCommandController) {
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences(this.mConfigGroup, 0).edit();
        editorEdit.remove(absCommandController.opCode);
        editorEdit.apply();
    }

    public void saveRawCommandString(AbsCommandController absCommandController, String str) {
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences(this.mConfigGroup, 0).edit();
        editorEdit.putString(absCommandController.opCode, str);
        editorEdit.apply();
    }
}
