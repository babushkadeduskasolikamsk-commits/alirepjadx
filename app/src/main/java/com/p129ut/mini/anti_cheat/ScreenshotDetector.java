package com.p129ut.mini.anti_cheat;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import p326j9.AbstractC17461k;

/* loaded from: classes.dex */
class ScreenshotDetector {
    private static final long TIME_MAX = 30;
    private long changeTimestamp = 0;
    private ContentObserver contentObserver;
    private ScreenshotListener listener;
    private Context mContext;

    /* loaded from: classes5.dex */
    public class FileData {
        private final long date;
        private final String path;

        public FileData(String str, long j11) {
            this.path = str;
            this.date = j11;
        }
    }

    public interface ScreenshotListener {
        void onScreenCaptured(String str);

        void onScreenCapturedWithDeniedPermission();
    }

    public ScreenshotDetector(Context context) {
        this.mContext = context;
        try {
            this.contentObserver = new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.ut.mini.anti_cheat.ScreenshotDetector.1
                @Override // android.database.ContentObserver
                public boolean deliverSelfNotifications() {
                    return super.deliverSelfNotifications();
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean z11) {
                    super.onChange(z11);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean z11, Uri uri) {
                    AbstractC17461k.m57047d();
                    super.onChange(z11, uri);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - ScreenshotDetector.this.changeTimestamp > 1000) {
                        ScreenshotDetector screenshotDetector = ScreenshotDetector.this;
                        FileData filePathFromContentResolver = screenshotDetector.getFilePathFromContentResolver(screenshotDetector.mContext, uri);
                        if (ScreenshotDetector.this.isValidScreenshot(filePathFromContentResolver)) {
                            ScreenshotDetector.this.onScreenCaptured(filePathFromContentResolver.path);
                        }
                        ScreenshotDetector.this.changeTimestamp = jCurrentTimeMillis;
                    }
                }
            };
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FileData getFilePathFromContentResolver(Context context, Uri uri) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name", "_data", "date_added"}, null, null, "date_added DESC");
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                return null;
            }
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("date_added"));
            cursorQuery.close();
            return new FileData(string, j11);
        } catch (Throwable th2) {
            AbstractC17461k.m57049f("", th2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidScreenshot(FileData fileData) {
        if (fileData == null || TextUtils.isEmpty(fileData.path)) {
            return false;
        }
        AbstractC17461k.m57049f("", "data.path", fileData.path);
        if (fileData.path.toLowerCase().contains("screenshots")) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        AbstractC17461k.m57049f("", "localtime", Long.valueOf(jCurrentTimeMillis), "data.date", Long.valueOf(fileData.date));
        return Math.abs(jCurrentTimeMillis - fileData.date) < TIME_MAX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScreenCaptured(String str) {
        AbstractC17461k.m57047d();
        ScreenshotListener screenshotListener = this.listener;
        if (screenshotListener != null) {
            screenshotListener.onScreenCaptured(str);
        }
    }

    public void start(ScreenshotListener screenshotListener) {
        this.listener = screenshotListener;
        try {
            this.mContext.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this.contentObserver);
        } catch (Throwable unused) {
        }
    }

    public void stop() {
        try {
            this.mContext.getContentResolver().unregisterContentObserver(this.contentObserver);
        } catch (Throwable unused) {
        }
    }
}
