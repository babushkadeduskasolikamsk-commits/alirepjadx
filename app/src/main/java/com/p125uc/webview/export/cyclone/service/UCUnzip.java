package com.p125uc.webview.export.cyclone.service;

import android.content.Context;
import com.p125uc.webview.export.cyclone.Constant;
import java.io.FilenameFilter;

@Constant
/* loaded from: classes5.dex */
public interface UCUnzip extends UCServiceInterface {
    boolean deccompress(Context context, String str, String str2, FilenameFilter filenameFilter);
}
