package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.data.InterfaceC8317e;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements InterfaceC8317e {

    /* renamed from: a */
    public final InternalRewinder f25607a;

    @RequiresApi
    /* loaded from: classes4.dex */
    public static final class InternalRewinder {

        /* renamed from: a */
        public final ParcelFileDescriptor f25608a;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f25608a = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() throws IOException, ErrnoException {
            try {
                Os.lseek(this.f25608a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f25608a;
            } catch (ErrnoException e11) {
                throw new IOException(e11);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    public static final class C8312a implements InterfaceC8317e.a {
        @Override // com.bumptech.glide.load.data.InterfaceC8317e.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC8317e mo31358a(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8317e.a
        public Class getDataClass() {
            return ParcelFileDescriptor.class;
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f25607a = new InternalRewinder(parcelFileDescriptor);
    }

    /* renamed from: b */
    public static boolean m31355b() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8317e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo31356a() {
        return this.f25607a.rewind();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8317e
    public void cleanup() {
    }
}
