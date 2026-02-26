package com.p125uc.webview.export.extension;

import com.p125uc.webview.export.annotations.Interface;

@Interface
/* loaded from: classes5.dex */
public class MustOverrideException extends RuntimeException {
    public MustOverrideException() {
        super("abstract function called: must be overriden!");
    }
}
