package p140ct;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import androidx.view.ComponentActivity;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.module.share.provider.ShareImageProvider;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.pojo.message.BizContent;
import com.aliexpress.module.share.service.pojo.message.ImageContent;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.MediaContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.pojo.message.VideoContent;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p166dt.AbstractC14079b;
import p438nt.InterfaceC19510a;
import p734x6.AbstractC22919a;
import tt.C21926a;

/* renamed from: ct.h */
/* loaded from: classes4.dex */
public class C13841h extends AbstractC14079b {

    /* renamed from: ct.h$a */
    public class a implements InterfaceC19510a {

        /* renamed from: a */
        public final /* synthetic */ List f41141a;

        /* renamed from: b */
        public final /* synthetic */ Activity f41142b;

        /* renamed from: c */
        public final /* synthetic */ ShareMessage f41143c;

        /* renamed from: d */
        public final /* synthetic */ IShareCallback f41144d;

        public a(List list, Activity activity, ShareMessage shareMessage, IShareCallback iShareCallback) {
            this.f41141a = list;
            this.f41142b = activity;
            this.f41143c = shareMessage;
            this.f41144d = iShareCallback;
        }

        @Override // p438nt.InterfaceC19510a
        /* renamed from: a */
        public void mo49076a(String str, String str2) {
            C13841h.this.m49757g(this.f41144d, str, str2);
        }

        @Override // p438nt.InterfaceC19510a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo49077b(List list) {
            ArrayList arrayList = new ArrayList();
            if (list != null && !list.isEmpty()) {
                arrayList.addAll(list);
            }
            List list2 = this.f41141a;
            if (list2 != null && !list2.isEmpty()) {
                arrayList.addAll(this.f41141a);
            }
            C13841h.this.m49073s(this.f41142b, this.f41143c, arrayList, this.f41144d);
        }
    }

    public C13841h(UnitInfo unitInfo) {
        super(unitInfo);
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: k */
    public void mo49064k(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        m49758h(iShareCallback);
        MediaContent mediaContent = shareMessage.getMediaContent();
        if (mediaContent == null) {
            m49074t(componentActivity, shareMessage, iShareCallback);
            return;
        }
        if (mediaContent instanceof ImageContent) {
            AbstractC8190i.m30863a(ShareLog.TAG, "system default share, type is image", new Object[0]);
            m49071q(componentActivity, shareMessage, (ImageContent) mediaContent, iShareCallback);
            return;
        }
        if (mediaContent instanceof VideoContent) {
            AbstractC8190i.m30863a(ShareLog.TAG, "system default share, type is video", new Object[0]);
            m49075u(componentActivity, shareMessage, (VideoContent) mediaContent, iShareCallback);
        } else if (mediaContent instanceof LinkContent) {
            AbstractC8190i.m30863a(ShareLog.TAG, "system default share, type is link", new Object[0]);
            m49072r(componentActivity, shareMessage, (LinkContent) mediaContent, iShareCallback);
        } else if (mediaContent instanceof BizContent) {
            m49070p(componentActivity, shareMessage, (BizContent) mediaContent, iShareCallback);
        } else {
            m49757g(iShareCallback, ShareConstants.NOT_SUPPORTED, null);
        }
    }

    /* renamed from: n */
    public final void m49068n(Activity activity, ShareMessage shareMessage, List list, List list2, IShareCallback iShareCallback) {
        C21926a.m70009g().m70011e(list, new a(list2, activity, shareMessage, iShareCallback));
    }

    /* renamed from: o */
    public final ArrayList m49069o(Activity activity, List list, Intent intent) {
        Uri uriForFile;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(str)) {
                try {
                    uriForFile = FileProvider.getUriForFile(activity, AbstractC22919a.m72628a(activity, ShareImageProvider.class), new File(str));
                } catch (Exception unused) {
                    AbstractC8190i.m30865c(ShareLog.TAG, "File Selector", "The selected file can't be shared: " + str);
                    uriForFile = null;
                }
                if (uriForFile != null) {
                    if (activity.getContentResolver() != null) {
                        String type = activity.getContentResolver().getType(uriForFile);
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
        return arrayList;
    }

    /* renamed from: p */
    public final void m49070p(Activity activity, ShareMessage shareMessage, BizContent bizContent, IShareCallback iShareCallback) {
        LinkContent linkContent = new LinkContent();
        linkContent.setLinkUrl(shareMessage.getShortUrl());
        m49072r(activity, shareMessage, linkContent, iShareCallback);
    }

    /* renamed from: q */
    public final void m49071q(Activity activity, ShareMessage shareMessage, ImageContent imageContent, IShareCallback iShareCallback) {
        List<String> urlPathList = imageContent.getUrlPathList();
        List<String> filePathList = imageContent.getFilePathList();
        if ((urlPathList == null || urlPathList.isEmpty()) && (filePathList == null || filePathList.isEmpty())) {
            m49757g(iShareCallback, ShareConstants.PARAMS_INVALID, null);
            return;
        }
        if (urlPathList != null && urlPathList.isEmpty()) {
            m49073s(activity, shareMessage, filePathList, iShareCallback);
        } else if (filePathList == null || filePathList.isEmpty()) {
            m49068n(activity, shareMessage, urlPathList, filePathList, iShareCallback);
        } else {
            m49073s(activity, shareMessage, filePathList, iShareCallback);
        }
    }

    /* renamed from: r */
    public final void m49072r(Activity activity, ShareMessage shareMessage, LinkContent linkContent, IShareCallback iShareCallback) {
        if (TextUtils.isEmpty(linkContent.getLinkUrl())) {
            AbstractC8190i.m30865c(ShareLog.TAG, "link share fail, link is empty", new Object[0]);
            m49757g(iShareCallback, ShareConstants.PARAMS_INVALID, null);
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        if (TextUtils.isEmpty(getUnitInfo().getClassName())) {
            intent.setPackage(getUnitInfo().getPkgId());
        } else {
            intent.setClassName(getUnitInfo().getPkgId(), getUnitInfo().getClassName());
        }
        intent.setType(MimeType.TEXT);
        String content = shareMessage.getContent();
        String title = shareMessage.getTitle();
        if (TextUtils.isEmpty(title)) {
            title = content;
        }
        if (TextUtils.isEmpty(content)) {
            content = title;
        }
        if (getUnitInfo() != null && getUnitInfo().getPkgId() != null && !getUnitInfo().getPkgId().equals(UnitInfoFactory.PACKAGEID_TWITTER)) {
            intent.putExtra("android.intent.extra.SUBJECT", title);
        }
        intent.putExtra("android.intent.extra.TEXT", content);
        intent.addFlags(1);
        try {
            activity.startActivity(intent);
            m49759i(iShareCallback);
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC8190i.m30865c(ShareLog.TAG, "share link to pckId :" + getUnitInfo().getPkgId() + " error:" + e11.toString(), new Object[0]);
            m49757g(iShareCallback, ShareConstants.NOT_SUPPORTED, null);
        }
    }

    /* renamed from: s */
    public final void m49073s(Activity activity, ShareMessage shareMessage, List list, IShareCallback iShareCallback) {
        Intent intent = list.size() > 1 ? new Intent("android.intent.action.SEND_MULTIPLE") : new Intent("android.intent.action.SEND");
        ArrayList<? extends Parcelable> arrayListM49069o = m49069o(activity, list, intent);
        if (arrayListM49069o.size() == 1) {
            intent.putExtra("android.intent.extra.STREAM", arrayListM49069o.get(0));
        } else {
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayListM49069o);
        }
        if (arrayListM49069o.isEmpty()) {
            AbstractC8190i.m30865c(ShareLog.TAG, "image share fail, image list is empty, downgrade to link share", new Object[0]);
            LinkContent linkContent = new LinkContent();
            linkContent.setLinkUrl(shareMessage.getShortUrl());
            m49072r(activity, shareMessage, linkContent, iShareCallback);
            return;
        }
        if (getUnitInfo() != null && getUnitInfo().getPkgId() != null && !getUnitInfo().getPkgId().equals(UnitInfoFactory.PACKAGEID_TWITTER)) {
            intent.putExtra("android.intent.extra.SUBJECT", shareMessage.getTitle());
        }
        intent.putExtra("android.intent.extra.TEXT", shareMessage.getContent());
        intent.addFlags(1);
        intent.addFlags(8388608);
        intent.addFlags(268435456);
        if (TextUtils.isEmpty(getUnitInfo().getClassName())) {
            intent.setPackage(getUnitInfo().getPkgId());
        } else {
            intent.setClassName(getUnitInfo().getPkgId(), getUnitInfo().getClassName());
        }
        try {
            activity.startActivity(intent);
        } catch (Exception e11) {
            AbstractC8190i.m30865c(ShareLog.TAG, "share media to pkgId:" + getUnitInfo().getPkgId() + " error:" + e11.toString(), new Object[0]);
        }
        m49759i(iShareCallback);
    }

    /* renamed from: t */
    public final void m49074t(Activity activity, ShareMessage shareMessage, IShareCallback iShareCallback) {
        Intent intent = new Intent("android.intent.action.SEND");
        if (TextUtils.isEmpty(getUnitInfo().getClassName())) {
            intent.setPackage(getUnitInfo().getPkgId());
        } else {
            intent.setClassName(getUnitInfo().getPkgId(), getUnitInfo().getClassName());
        }
        intent.setType(MimeType.TEXT);
        String title = shareMessage.getTitle();
        String content = shareMessage.getContent();
        if (TextUtils.isEmpty(title)) {
            title = content;
        }
        if (TextUtils.isEmpty(content)) {
            content = title;
        }
        if (getUnitInfo() != null && getUnitInfo().getPkgId() != null && !getUnitInfo().getPkgId().equals(UnitInfoFactory.PACKAGEID_TWITTER)) {
            intent.putExtra("android.intent.extra.SUBJECT", title);
        }
        intent.putExtra("android.intent.extra.TEXT", content);
        intent.addFlags(1);
        try {
            activity.startActivity(intent);
            m49759i(iShareCallback);
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC8190i.m30865c(ShareLog.TAG, "share text to pckId :" + getUnitInfo().getPkgId() + " error:" + e11.toString(), new Object[0]);
            m49757g(iShareCallback, ShareConstants.NOT_SUPPORTED, null);
        }
    }

    /* renamed from: u */
    public final void m49075u(Activity activity, ShareMessage shareMessage, VideoContent videoContent, IShareCallback iShareCallback) {
        List<String> urlPathList = videoContent.getUrlPathList();
        List<String> filePathList = videoContent.getFilePathList();
        if ((urlPathList == null || urlPathList.isEmpty()) && (filePathList == null || filePathList.isEmpty())) {
            m49757g(iShareCallback, ShareConstants.PARAMS_INVALID, null);
            return;
        }
        if (urlPathList != null && urlPathList.isEmpty()) {
            m49073s(activity, shareMessage, filePathList, iShareCallback);
        } else if (filePathList == null || filePathList.isEmpty()) {
            m49068n(activity, shareMessage, urlPathList, filePathList, iShareCallback);
        } else {
            m49068n(activity, shareMessage, urlPathList, filePathList, iShareCallback);
        }
    }
}
