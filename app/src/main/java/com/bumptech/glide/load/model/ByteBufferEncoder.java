package com.bumptech.glide.load.model;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p197ev.C14301e;
import p197ev.InterfaceC14297a;
import tv.AbstractC21935a;

/* loaded from: classes.dex */
public class ByteBufferEncoder implements InterfaceC14297a {
    private static final String TAG = "ByteBufferEncoder";

    @Override // p197ev.InterfaceC14297a
    public boolean encode(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull C14301e c14301e) throws Throwable {
        try {
            AbstractC21935a.m70033f(byteBuffer, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable(TAG, 3);
            return false;
        }
    }
}
