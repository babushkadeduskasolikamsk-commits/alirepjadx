package ht;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import androidx.view.ComponentActivity;
import com.aliexpress.module.share.provider.ShareImageProvider;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.ShareServiceHelperInner;
import com.aliexpress.module.share.service.pojo.message.ImageContent;
import com.aliexpress.module.share.service.pojo.message.MediaContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.pojo.message.VideoContent;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p734x6.AbstractC22919a;

/* renamed from: ht.c */
/* loaded from: classes4.dex */
public abstract class AbstractC15202c {
    /* renamed from: a */
    public static void m53028a(ComponentActivity componentActivity, ShareMessage shareMessage, List list, ShareContext shareContext, IShareCallback iShareCallback) {
        Uri uriForFile;
        MediaContent mediaContent = shareMessage.getMediaContent();
        if (mediaContent instanceof ImageContent) {
            ImageContent imageContent = (ImageContent) mediaContent;
            imageContent.setFilePathList(list);
            shareMessage.setMediaContent(imageContent);
        } else if (mediaContent instanceof VideoContent) {
            VideoContent videoContent = (VideoContent) mediaContent;
            videoContent.setFilePathList(list);
            shareMessage.setMediaContent(videoContent);
        } else if (iShareCallback != null) {
            iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
            return;
        }
        Intent intent = list.size() > 1 ? new Intent("android.intent.action.SEND_MULTIPLE") : new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.SUBJECT", shareMessage.getTitle());
        intent.putExtra("android.intent.extra.TEXT", shareMessage.getContent());
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                try {
                    uriForFile = FileProvider.getUriForFile(componentActivity, AbstractC22919a.m72628a(componentActivity, ShareImageProvider.class), new File(str));
                } catch (Exception unused) {
                    AbstractC8190i.m30865c(ShareLog.TAG, "File Selector", "The selected file can't be shared: " + str);
                    uriForFile = null;
                }
                if (uriForFile != null) {
                    if (componentActivity.getContentResolver() != null) {
                        String type = componentActivity.getContentResolver().getType(uriForFile);
                        intent.setType(type);
                        if (type != null && type.contains("video") && Build.VERSION.SDK_INT < 24) {
                            uriForFile = Uri.parse(str);
                        }
                    } else {
                        intent.setType("image/*");
                    }
                    arrayList.add(uriForFile);
                }
            }
        }
        if (arrayList.size() == 1) {
            intent.putExtra("android.intent.extra.STREAM", arrayList.get(0));
        } else {
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        }
        ShareServiceHelperInner.startShareIntent(componentActivity, intent, false, shareMessage, shareContext, iShareCallback);
    }
}
