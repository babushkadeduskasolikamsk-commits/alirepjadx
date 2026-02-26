package com.google.firebase.crashlytics.internal.model;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.accs.common.Constants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import e40.C14146c;
import e40.InterfaceC14147d;
import e40.InterfaceC14148e;
import f40.InterfaceC14423a;
import f40.InterfaceC14424b;
import io.appmetrica.analytics.impl.C15856P2;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;

/* loaded from: classes.dex */
public final class AutoCrashlyticsReportEncoder implements InterfaceC14423a {
    public static final int CODEGEN_VERSION = 2;
    public static final InterfaceC14423a CONFIG = new AutoCrashlyticsReportEncoder();

    public static final class CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder implements InterfaceC14147d {
        static final CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder INSTANCE = new CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder();
        private static final C14146c ARCH_DESCRIPTOR = C14146c.m50073d("arch");
        private static final C14146c LIBRARYNAME_DESCRIPTOR = C14146c.m50073d("libraryName");
        private static final C14146c BUILDID_DESCRIPTOR = C14146c.m50073d("buildId");

        private CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch buildIdMappingForArch, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(ARCH_DESCRIPTOR, buildIdMappingForArch.getArch());
            interfaceC14148e.mo36454b(LIBRARYNAME_DESCRIPTOR, buildIdMappingForArch.getLibraryName());
            interfaceC14148e.mo36454b(BUILDID_DESCRIPTOR, buildIdMappingForArch.getBuildId());
        }
    }

    public static final class CrashlyticsReportApplicationExitInfoEncoder implements InterfaceC14147d {
        static final CrashlyticsReportApplicationExitInfoEncoder INSTANCE = new CrashlyticsReportApplicationExitInfoEncoder();
        private static final C14146c PID_DESCRIPTOR = C14146c.m50073d(IpcMessageConstants.EXTRA_PID);
        private static final C14146c PROCESSNAME_DESCRIPTOR = C14146c.m50073d("processName");
        private static final C14146c REASONCODE_DESCRIPTOR = C14146c.m50073d("reasonCode");
        private static final C14146c IMPORTANCE_DESCRIPTOR = C14146c.m50073d("importance");
        private static final C14146c PSS_DESCRIPTOR = C14146c.m50073d("pss");
        private static final C14146c RSS_DESCRIPTOR = C14146c.m50073d("rss");
        private static final C14146c TIMESTAMP_DESCRIPTOR = C14146c.m50073d(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP);
        private static final C14146c TRACEFILE_DESCRIPTOR = C14146c.m50073d("traceFile");
        private static final C14146c BUILDIDMAPPINGFORARCH_DESCRIPTOR = C14146c.m50073d("buildIdMappingForArch");

        private CrashlyticsReportApplicationExitInfoEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.ApplicationExitInfo applicationExitInfo, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36455c(PID_DESCRIPTOR, applicationExitInfo.getPid());
            interfaceC14148e.mo36454b(PROCESSNAME_DESCRIPTOR, applicationExitInfo.getProcessName());
            interfaceC14148e.mo36455c(REASONCODE_DESCRIPTOR, applicationExitInfo.getReasonCode());
            interfaceC14148e.mo36455c(IMPORTANCE_DESCRIPTOR, applicationExitInfo.getImportance());
            interfaceC14148e.mo36456d(PSS_DESCRIPTOR, applicationExitInfo.getPss());
            interfaceC14148e.mo36456d(RSS_DESCRIPTOR, applicationExitInfo.getRss());
            interfaceC14148e.mo36456d(TIMESTAMP_DESCRIPTOR, applicationExitInfo.getTimestamp());
            interfaceC14148e.mo36454b(TRACEFILE_DESCRIPTOR, applicationExitInfo.getTraceFile());
            interfaceC14148e.mo36454b(BUILDIDMAPPINGFORARCH_DESCRIPTOR, applicationExitInfo.getBuildIdMappingForArch());
        }
    }

    public static final class CrashlyticsReportCustomAttributeEncoder implements InterfaceC14147d {
        static final CrashlyticsReportCustomAttributeEncoder INSTANCE = new CrashlyticsReportCustomAttributeEncoder();
        private static final C14146c KEY_DESCRIPTOR = C14146c.m50073d(ExperimentGroupDO.COLUMN_KEY);
        private static final C14146c VALUE_DESCRIPTOR = C14146c.m50073d("value");

        private CrashlyticsReportCustomAttributeEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.CustomAttribute customAttribute, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(KEY_DESCRIPTOR, customAttribute.getKey());
            interfaceC14148e.mo36454b(VALUE_DESCRIPTOR, customAttribute.getValue());
        }
    }

    public static final class CrashlyticsReportEncoder implements InterfaceC14147d {
        static final CrashlyticsReportEncoder INSTANCE = new CrashlyticsReportEncoder();
        private static final C14146c SDKVERSION_DESCRIPTOR = C14146c.m50073d(Constants.KEY_SDK_VERSION);
        private static final C14146c GMPAPPID_DESCRIPTOR = C14146c.m50073d("gmpAppId");
        private static final C14146c PLATFORM_DESCRIPTOR = C14146c.m50073d("platform");
        private static final C14146c INSTALLATIONUUID_DESCRIPTOR = C14146c.m50073d("installationUuid");
        private static final C14146c FIREBASEINSTALLATIONID_DESCRIPTOR = C14146c.m50073d("firebaseInstallationId");
        private static final C14146c FIREBASEAUTHENTICATIONTOKEN_DESCRIPTOR = C14146c.m50073d("firebaseAuthenticationToken");
        private static final C14146c APPQUALITYSESSIONID_DESCRIPTOR = C14146c.m50073d("appQualitySessionId");
        private static final C14146c BUILDVERSION_DESCRIPTOR = C14146c.m50073d("buildVersion");
        private static final C14146c DISPLAYVERSION_DESCRIPTOR = C14146c.m50073d("displayVersion");
        private static final C14146c SESSION_DESCRIPTOR = C14146c.m50073d("session");
        private static final C14146c NDKPAYLOAD_DESCRIPTOR = C14146c.m50073d("ndkPayload");
        private static final C14146c APPEXITINFO_DESCRIPTOR = C14146c.m50073d("appExitInfo");

        private CrashlyticsReportEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport crashlyticsReport, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(SDKVERSION_DESCRIPTOR, crashlyticsReport.getSdkVersion());
            interfaceC14148e.mo36454b(GMPAPPID_DESCRIPTOR, crashlyticsReport.getGmpAppId());
            interfaceC14148e.mo36455c(PLATFORM_DESCRIPTOR, crashlyticsReport.getPlatform());
            interfaceC14148e.mo36454b(INSTALLATIONUUID_DESCRIPTOR, crashlyticsReport.getInstallationUuid());
            interfaceC14148e.mo36454b(FIREBASEINSTALLATIONID_DESCRIPTOR, crashlyticsReport.getFirebaseInstallationId());
            interfaceC14148e.mo36454b(FIREBASEAUTHENTICATIONTOKEN_DESCRIPTOR, crashlyticsReport.getFirebaseAuthenticationToken());
            interfaceC14148e.mo36454b(APPQUALITYSESSIONID_DESCRIPTOR, crashlyticsReport.getAppQualitySessionId());
            interfaceC14148e.mo36454b(BUILDVERSION_DESCRIPTOR, crashlyticsReport.getBuildVersion());
            interfaceC14148e.mo36454b(DISPLAYVERSION_DESCRIPTOR, crashlyticsReport.getDisplayVersion());
            interfaceC14148e.mo36454b(SESSION_DESCRIPTOR, crashlyticsReport.getSession());
            interfaceC14148e.mo36454b(NDKPAYLOAD_DESCRIPTOR, crashlyticsReport.getNdkPayload());
            interfaceC14148e.mo36454b(APPEXITINFO_DESCRIPTOR, crashlyticsReport.getAppExitInfo());
        }
    }

    public static final class CrashlyticsReportFilesPayloadEncoder implements InterfaceC14147d {
        static final CrashlyticsReportFilesPayloadEncoder INSTANCE = new CrashlyticsReportFilesPayloadEncoder();
        private static final C14146c FILES_DESCRIPTOR = C14146c.m50073d(AVFSCacheConstants.AVFS_FIlE_PATH_NAME);
        private static final C14146c ORGID_DESCRIPTOR = C14146c.m50073d("orgId");

        private CrashlyticsReportFilesPayloadEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.FilesPayload filesPayload, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(FILES_DESCRIPTOR, filesPayload.getFiles());
            interfaceC14148e.mo36454b(ORGID_DESCRIPTOR, filesPayload.getOrgId());
        }
    }

    public static final class CrashlyticsReportFilesPayloadFileEncoder implements InterfaceC14147d {
        static final CrashlyticsReportFilesPayloadFileEncoder INSTANCE = new CrashlyticsReportFilesPayloadFileEncoder();
        private static final C14146c FILENAME_DESCRIPTOR = C14146c.m50073d("filename");
        private static final C14146c CONTENTS_DESCRIPTOR = C14146c.m50073d("contents");

        private CrashlyticsReportFilesPayloadFileEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.FilesPayload.File file, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(FILENAME_DESCRIPTOR, file.getFilename());
            interfaceC14148e.mo36454b(CONTENTS_DESCRIPTOR, file.getContents());
        }
    }

    public static final class CrashlyticsReportSessionApplicationEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionApplicationEncoder INSTANCE = new CrashlyticsReportSessionApplicationEncoder();
        private static final C14146c IDENTIFIER_DESCRIPTOR = C14146c.m50073d("identifier");
        private static final C14146c VERSION_DESCRIPTOR = C14146c.m50073d("version");
        private static final C14146c DISPLAYVERSION_DESCRIPTOR = C14146c.m50073d("displayVersion");
        private static final C14146c ORGANIZATION_DESCRIPTOR = C14146c.m50073d("organization");
        private static final C14146c INSTALLATIONUUID_DESCRIPTOR = C14146c.m50073d("installationUuid");
        private static final C14146c DEVELOPMENTPLATFORM_DESCRIPTOR = C14146c.m50073d("developmentPlatform");
        private static final C14146c DEVELOPMENTPLATFORMVERSION_DESCRIPTOR = C14146c.m50073d("developmentPlatformVersion");

        private CrashlyticsReportSessionApplicationEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Application application, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(IDENTIFIER_DESCRIPTOR, application.getIdentifier());
            interfaceC14148e.mo36454b(VERSION_DESCRIPTOR, application.getVersion());
            interfaceC14148e.mo36454b(DISPLAYVERSION_DESCRIPTOR, application.getDisplayVersion());
            interfaceC14148e.mo36454b(ORGANIZATION_DESCRIPTOR, application.getOrganization());
            interfaceC14148e.mo36454b(INSTALLATIONUUID_DESCRIPTOR, application.getInstallationUuid());
            interfaceC14148e.mo36454b(DEVELOPMENTPLATFORM_DESCRIPTOR, application.getDevelopmentPlatform());
            interfaceC14148e.mo36454b(DEVELOPMENTPLATFORMVERSION_DESCRIPTOR, application.getDevelopmentPlatformVersion());
        }
    }

    public static final class CrashlyticsReportSessionApplicationOrganizationEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionApplicationOrganizationEncoder INSTANCE = new CrashlyticsReportSessionApplicationOrganizationEncoder();
        private static final C14146c CLSID_DESCRIPTOR = C14146c.m50073d("clsId");

        private CrashlyticsReportSessionApplicationOrganizationEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Application.Organization organization, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(CLSID_DESCRIPTOR, organization.getClsId());
        }
    }

    public static final class CrashlyticsReportSessionDeviceEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionDeviceEncoder INSTANCE = new CrashlyticsReportSessionDeviceEncoder();
        private static final C14146c ARCH_DESCRIPTOR = C14146c.m50073d("arch");
        private static final C14146c MODEL_DESCRIPTOR = C14146c.m50073d("model");
        private static final C14146c CORES_DESCRIPTOR = C14146c.m50073d("cores");
        private static final C14146c RAM_DESCRIPTOR = C14146c.m50073d("ram");
        private static final C14146c DISKSPACE_DESCRIPTOR = C14146c.m50073d("diskSpace");
        private static final C14146c SIMULATOR_DESCRIPTOR = C14146c.m50073d("simulator");
        private static final C14146c STATE_DESCRIPTOR = C14146c.m50073d("state");
        private static final C14146c MANUFACTURER_DESCRIPTOR = C14146c.m50073d(CommonUrlParts.MANUFACTURER);
        private static final C14146c MODELCLASS_DESCRIPTOR = C14146c.m50073d("modelClass");

        private CrashlyticsReportSessionDeviceEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Device device, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36455c(ARCH_DESCRIPTOR, device.getArch());
            interfaceC14148e.mo36454b(MODEL_DESCRIPTOR, device.getModel());
            interfaceC14148e.mo36455c(CORES_DESCRIPTOR, device.getCores());
            interfaceC14148e.mo36456d(RAM_DESCRIPTOR, device.getRam());
            interfaceC14148e.mo36456d(DISKSPACE_DESCRIPTOR, device.getDiskSpace());
            interfaceC14148e.mo36457e(SIMULATOR_DESCRIPTOR, device.isSimulator());
            interfaceC14148e.mo36455c(STATE_DESCRIPTOR, device.getState());
            interfaceC14148e.mo36454b(MANUFACTURER_DESCRIPTOR, device.getManufacturer());
            interfaceC14148e.mo36454b(MODELCLASS_DESCRIPTOR, device.getModelClass());
        }
    }

    public static final class CrashlyticsReportSessionEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEncoder INSTANCE = new CrashlyticsReportSessionEncoder();
        private static final C14146c GENERATOR_DESCRIPTOR = C14146c.m50073d("generator");
        private static final C14146c IDENTIFIER_DESCRIPTOR = C14146c.m50073d("identifier");
        private static final C14146c APPQUALITYSESSIONID_DESCRIPTOR = C14146c.m50073d("appQualitySessionId");
        private static final C14146c STARTEDAT_DESCRIPTOR = C14146c.m50073d("startedAt");
        private static final C14146c ENDEDAT_DESCRIPTOR = C14146c.m50073d("endedAt");
        private static final C14146c CRASHED_DESCRIPTOR = C14146c.m50073d("crashed");
        private static final C14146c APP_DESCRIPTOR = C14146c.m50073d("app");
        private static final C14146c USER_DESCRIPTOR = C14146c.m50073d(DictionaryKeys.V2_USER);
        private static final C14146c OS_DESCRIPTOR = C14146c.m50073d(Constants.KEY_OS_VERSION);
        private static final C14146c DEVICE_DESCRIPTOR = C14146c.m50073d("device");
        private static final C14146c EVENTS_DESCRIPTOR = C14146c.m50073d("events");
        private static final C14146c GENERATORTYPE_DESCRIPTOR = C14146c.m50073d("generatorType");

        private CrashlyticsReportSessionEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session session, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(GENERATOR_DESCRIPTOR, session.getGenerator());
            interfaceC14148e.mo36454b(IDENTIFIER_DESCRIPTOR, session.getIdentifierUtf8Bytes());
            interfaceC14148e.mo36454b(APPQUALITYSESSIONID_DESCRIPTOR, session.getAppQualitySessionId());
            interfaceC14148e.mo36456d(STARTEDAT_DESCRIPTOR, session.getStartedAt());
            interfaceC14148e.mo36454b(ENDEDAT_DESCRIPTOR, session.getEndedAt());
            interfaceC14148e.mo36457e(CRASHED_DESCRIPTOR, session.isCrashed());
            interfaceC14148e.mo36454b(APP_DESCRIPTOR, session.getApp());
            interfaceC14148e.mo36454b(USER_DESCRIPTOR, session.getUser());
            interfaceC14148e.mo36454b(OS_DESCRIPTOR, session.getOs());
            interfaceC14148e.mo36454b(DEVICE_DESCRIPTOR, session.getDevice());
            interfaceC14148e.mo36454b(EVENTS_DESCRIPTOR, session.getEvents());
            interfaceC14148e.mo36455c(GENERATORTYPE_DESCRIPTOR, session.getGeneratorType());
        }
    }

    public static final class CrashlyticsReportSessionEventApplicationEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventApplicationEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationEncoder();
        private static final C14146c EXECUTION_DESCRIPTOR = C14146c.m50073d("execution");
        private static final C14146c CUSTOMATTRIBUTES_DESCRIPTOR = C14146c.m50073d("customAttributes");
        private static final C14146c INTERNALKEYS_DESCRIPTOR = C14146c.m50073d("internalKeys");
        private static final C14146c BACKGROUND_DESCRIPTOR = C14146c.m50073d(C15856P2.f46649g);
        private static final C14146c CURRENTPROCESSDETAILS_DESCRIPTOR = C14146c.m50073d("currentProcessDetails");
        private static final C14146c APPPROCESSDETAILS_DESCRIPTOR = C14146c.m50073d("appProcessDetails");
        private static final C14146c UIORIENTATION_DESCRIPTOR = C14146c.m50073d("uiOrientation");

        private CrashlyticsReportSessionEventApplicationEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Application application, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(EXECUTION_DESCRIPTOR, application.getExecution());
            interfaceC14148e.mo36454b(CUSTOMATTRIBUTES_DESCRIPTOR, application.getCustomAttributes());
            interfaceC14148e.mo36454b(INTERNALKEYS_DESCRIPTOR, application.getInternalKeys());
            interfaceC14148e.mo36454b(BACKGROUND_DESCRIPTOR, application.getBackground());
            interfaceC14148e.mo36454b(CURRENTPROCESSDETAILS_DESCRIPTOR, application.getCurrentProcessDetails());
            interfaceC14148e.mo36454b(APPPROCESSDETAILS_DESCRIPTOR, application.getAppProcessDetails());
            interfaceC14148e.mo36455c(UIORIENTATION_DESCRIPTOR, application.getUiOrientation());
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder */
    public static final class C12035x99c932db implements InterfaceC14147d {
        static final C12035x99c932db INSTANCE = new C12035x99c932db();
        private static final C14146c BASEADDRESS_DESCRIPTOR = C14146c.m50073d("baseAddress");
        private static final C14146c SIZE_DESCRIPTOR = C14146c.m50073d("size");
        private static final C14146c NAME_DESCRIPTOR = C14146c.m50073d("name");
        private static final C14146c UUID_DESCRIPTOR = C14146c.m50073d(CommonUrlParts.UUID);

        private C12035x99c932db() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage binaryImage, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36456d(BASEADDRESS_DESCRIPTOR, binaryImage.getBaseAddress());
            interfaceC14148e.mo36456d(SIZE_DESCRIPTOR, binaryImage.getSize());
            interfaceC14148e.mo36454b(NAME_DESCRIPTOR, binaryImage.getName());
            interfaceC14148e.mo36454b(UUID_DESCRIPTOR, binaryImage.getUuidUtf8Bytes());
        }
    }

    public static final class CrashlyticsReportSessionEventApplicationExecutionEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventApplicationExecutionEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionEncoder();
        private static final C14146c THREADS_DESCRIPTOR = C14146c.m50073d("threads");
        private static final C14146c EXCEPTION_DESCRIPTOR = C14146c.m50073d(UCCore.EVENT_EXCEPTION);
        private static final C14146c APPEXITINFO_DESCRIPTOR = C14146c.m50073d("appExitInfo");
        private static final C14146c SIGNAL_DESCRIPTOR = C14146c.m50073d("signal");
        private static final C14146c BINARIES_DESCRIPTOR = C14146c.m50073d("binaries");

        private CrashlyticsReportSessionEventApplicationExecutionEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Application.Execution execution, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(THREADS_DESCRIPTOR, execution.getThreads());
            interfaceC14148e.mo36454b(EXCEPTION_DESCRIPTOR, execution.getException());
            interfaceC14148e.mo36454b(APPEXITINFO_DESCRIPTOR, execution.getAppExitInfo());
            interfaceC14148e.mo36454b(SIGNAL_DESCRIPTOR, execution.getSignal());
            interfaceC14148e.mo36454b(BINARIES_DESCRIPTOR, execution.getBinaries());
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder */
    public static final class C12036x55689506 implements InterfaceC14147d {
        static final C12036x55689506 INSTANCE = new C12036x55689506();
        private static final C14146c TYPE_DESCRIPTOR = C14146c.m50073d("type");
        private static final C14146c REASON_DESCRIPTOR = C14146c.m50073d("reason");
        private static final C14146c FRAMES_DESCRIPTOR = C14146c.m50073d("frames");
        private static final C14146c CAUSEDBY_DESCRIPTOR = C14146c.m50073d("causedBy");
        private static final C14146c OVERFLOWCOUNT_DESCRIPTOR = C14146c.m50073d("overflowCount");

        private C12036x55689506() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Exception exception, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(TYPE_DESCRIPTOR, exception.getType());
            interfaceC14148e.mo36454b(REASON_DESCRIPTOR, exception.getReason());
            interfaceC14148e.mo36454b(FRAMES_DESCRIPTOR, exception.getFrames());
            interfaceC14148e.mo36454b(CAUSEDBY_DESCRIPTOR, exception.getCausedBy());
            interfaceC14148e.mo36455c(OVERFLOWCOUNT_DESCRIPTOR, exception.getOverflowCount());
        }
    }

    public static final class CrashlyticsReportSessionEventApplicationExecutionSignalEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventApplicationExecutionSignalEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionSignalEncoder();
        private static final C14146c NAME_DESCRIPTOR = C14146c.m50073d("name");
        private static final C14146c CODE_DESCRIPTOR = C14146c.m50073d("code");
        private static final C14146c ADDRESS_DESCRIPTOR = C14146c.m50073d("address");

        private CrashlyticsReportSessionEventApplicationExecutionSignalEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Signal signal, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(NAME_DESCRIPTOR, signal.getName());
            interfaceC14148e.mo36454b(CODE_DESCRIPTOR, signal.getCode());
            interfaceC14148e.mo36456d(ADDRESS_DESCRIPTOR, signal.getAddress());
        }
    }

    public static final class CrashlyticsReportSessionEventApplicationExecutionThreadEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventApplicationExecutionThreadEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationExecutionThreadEncoder();
        private static final C14146c NAME_DESCRIPTOR = C14146c.m50073d("name");
        private static final C14146c IMPORTANCE_DESCRIPTOR = C14146c.m50073d("importance");
        private static final C14146c FRAMES_DESCRIPTOR = C14146c.m50073d("frames");

        private CrashlyticsReportSessionEventApplicationExecutionThreadEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread thread, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(NAME_DESCRIPTOR, thread.getName());
            interfaceC14148e.mo36455c(IMPORTANCE_DESCRIPTOR, thread.getImportance());
            interfaceC14148e.mo36454b(FRAMES_DESCRIPTOR, thread.getFrames());
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder */
    public static final class C12037xc3999712 implements InterfaceC14147d {
        static final C12037xc3999712 INSTANCE = new C12037xc3999712();
        private static final C14146c PC_DESCRIPTOR = C14146c.m50073d("pc");
        private static final C14146c SYMBOL_DESCRIPTOR = C14146c.m50073d("symbol");
        private static final C14146c FILE_DESCRIPTOR = C14146c.m50073d("file");
        private static final C14146c OFFSET_DESCRIPTOR = C14146c.m50073d("offset");
        private static final C14146c IMPORTANCE_DESCRIPTOR = C14146c.m50073d("importance");

        private C12037xc3999712() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36456d(PC_DESCRIPTOR, frame.getPc());
            interfaceC14148e.mo36454b(SYMBOL_DESCRIPTOR, frame.getSymbol());
            interfaceC14148e.mo36454b(FILE_DESCRIPTOR, frame.getFile());
            interfaceC14148e.mo36456d(OFFSET_DESCRIPTOR, frame.getOffset());
            interfaceC14148e.mo36455c(IMPORTANCE_DESCRIPTOR, frame.getImportance());
        }
    }

    /* loaded from: classes5.dex */
    public static final class CrashlyticsReportSessionEventApplicationProcessDetailsEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventApplicationProcessDetailsEncoder INSTANCE = new CrashlyticsReportSessionEventApplicationProcessDetailsEncoder();
        private static final C14146c PROCESSNAME_DESCRIPTOR = C14146c.m50073d("processName");
        private static final C14146c PID_DESCRIPTOR = C14146c.m50073d(IpcMessageConstants.EXTRA_PID);
        private static final C14146c IMPORTANCE_DESCRIPTOR = C14146c.m50073d("importance");
        private static final C14146c DEFAULTPROCESS_DESCRIPTOR = C14146c.m50073d("defaultProcess");

        private CrashlyticsReportSessionEventApplicationProcessDetailsEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(PROCESSNAME_DESCRIPTOR, processDetails.getProcessName());
            interfaceC14148e.mo36455c(PID_DESCRIPTOR, processDetails.getPid());
            interfaceC14148e.mo36455c(IMPORTANCE_DESCRIPTOR, processDetails.getImportance());
            interfaceC14148e.mo36457e(DEFAULTPROCESS_DESCRIPTOR, processDetails.isDefaultProcess());
        }
    }

    public static final class CrashlyticsReportSessionEventDeviceEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventDeviceEncoder INSTANCE = new CrashlyticsReportSessionEventDeviceEncoder();
        private static final C14146c BATTERYLEVEL_DESCRIPTOR = C14146c.m50073d("batteryLevel");
        private static final C14146c BATTERYVELOCITY_DESCRIPTOR = C14146c.m50073d("batteryVelocity");
        private static final C14146c PROXIMITYON_DESCRIPTOR = C14146c.m50073d("proximityOn");
        private static final C14146c ORIENTATION_DESCRIPTOR = C14146c.m50073d("orientation");
        private static final C14146c RAMUSED_DESCRIPTOR = C14146c.m50073d("ramUsed");
        private static final C14146c DISKUSED_DESCRIPTOR = C14146c.m50073d("diskUsed");

        private CrashlyticsReportSessionEventDeviceEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Device device, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(BATTERYLEVEL_DESCRIPTOR, device.getBatteryLevel());
            interfaceC14148e.mo36455c(BATTERYVELOCITY_DESCRIPTOR, device.getBatteryVelocity());
            interfaceC14148e.mo36457e(PROXIMITYON_DESCRIPTOR, device.isProximityOn());
            interfaceC14148e.mo36455c(ORIENTATION_DESCRIPTOR, device.getOrientation());
            interfaceC14148e.mo36456d(RAMUSED_DESCRIPTOR, device.getRamUsed());
            interfaceC14148e.mo36456d(DISKUSED_DESCRIPTOR, device.getDiskUsed());
        }
    }

    public static final class CrashlyticsReportSessionEventEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventEncoder INSTANCE = new CrashlyticsReportSessionEventEncoder();
        private static final C14146c TIMESTAMP_DESCRIPTOR = C14146c.m50073d(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP);
        private static final C14146c TYPE_DESCRIPTOR = C14146c.m50073d("type");
        private static final C14146c APP_DESCRIPTOR = C14146c.m50073d("app");
        private static final C14146c DEVICE_DESCRIPTOR = C14146c.m50073d("device");
        private static final C14146c LOG_DESCRIPTOR = C14146c.m50073d("log");
        private static final C14146c ROLLOUTS_DESCRIPTOR = C14146c.m50073d("rollouts");

        private CrashlyticsReportSessionEventEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event event, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36456d(TIMESTAMP_DESCRIPTOR, event.getTimestamp());
            interfaceC14148e.mo36454b(TYPE_DESCRIPTOR, event.getType());
            interfaceC14148e.mo36454b(APP_DESCRIPTOR, event.getApp());
            interfaceC14148e.mo36454b(DEVICE_DESCRIPTOR, event.getDevice());
            interfaceC14148e.mo36454b(LOG_DESCRIPTOR, event.getLog());
            interfaceC14148e.mo36454b(ROLLOUTS_DESCRIPTOR, event.getRollouts());
        }
    }

    public static final class CrashlyticsReportSessionEventLogEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventLogEncoder INSTANCE = new CrashlyticsReportSessionEventLogEncoder();
        private static final C14146c CONTENT_DESCRIPTOR = C14146c.m50073d("content");

        private CrashlyticsReportSessionEventLogEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.Log log, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(CONTENT_DESCRIPTOR, log.getContent());
        }
    }

    /* loaded from: classes5.dex */
    public static final class CrashlyticsReportSessionEventRolloutAssignmentEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventRolloutAssignmentEncoder INSTANCE = new CrashlyticsReportSessionEventRolloutAssignmentEncoder();
        private static final C14146c ROLLOUTVARIANT_DESCRIPTOR = C14146c.m50073d("rolloutVariant");
        private static final C14146c PARAMETERKEY_DESCRIPTOR = C14146c.m50073d("parameterKey");
        private static final C14146c PARAMETERVALUE_DESCRIPTOR = C14146c.m50073d("parameterValue");
        private static final C14146c TEMPLATEVERSION_DESCRIPTOR = C14146c.m50073d("templateVersion");

        private CrashlyticsReportSessionEventRolloutAssignmentEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.RolloutAssignment rolloutAssignment, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(ROLLOUTVARIANT_DESCRIPTOR, rolloutAssignment.getRolloutVariant());
            interfaceC14148e.mo36454b(PARAMETERKEY_DESCRIPTOR, rolloutAssignment.getParameterKey());
            interfaceC14148e.mo36454b(PARAMETERVALUE_DESCRIPTOR, rolloutAssignment.getParameterValue());
            interfaceC14148e.mo36456d(TEMPLATEVERSION_DESCRIPTOR, rolloutAssignment.getTemplateVersion());
        }
    }

    /* renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder */
    /* loaded from: classes5.dex */
    public static final class C12038x319e1f5b implements InterfaceC14147d {
        static final C12038x319e1f5b INSTANCE = new C12038x319e1f5b();
        private static final C14146c ROLLOUTID_DESCRIPTOR = C14146c.m50073d("rolloutId");
        private static final C14146c VARIANTID_DESCRIPTOR = C14146c.m50073d("variantId");

        private C12038x319e1f5b() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant rolloutVariant, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(ROLLOUTID_DESCRIPTOR, rolloutVariant.getRolloutId());
            interfaceC14148e.mo36454b(VARIANTID_DESCRIPTOR, rolloutVariant.getVariantId());
        }
    }

    /* loaded from: classes5.dex */
    public static final class CrashlyticsReportSessionEventRolloutsStateEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionEventRolloutsStateEncoder INSTANCE = new CrashlyticsReportSessionEventRolloutsStateEncoder();
        private static final C14146c ASSIGNMENTS_DESCRIPTOR = C14146c.m50073d("assignments");

        private CrashlyticsReportSessionEventRolloutsStateEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.Event.RolloutsState rolloutsState, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(ASSIGNMENTS_DESCRIPTOR, rolloutsState.getRolloutAssignments());
        }
    }

    public static final class CrashlyticsReportSessionOperatingSystemEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionOperatingSystemEncoder INSTANCE = new CrashlyticsReportSessionOperatingSystemEncoder();
        private static final C14146c PLATFORM_DESCRIPTOR = C14146c.m50073d("platform");
        private static final C14146c VERSION_DESCRIPTOR = C14146c.m50073d("version");
        private static final C14146c BUILDVERSION_DESCRIPTOR = C14146c.m50073d("buildVersion");
        private static final C14146c JAILBROKEN_DESCRIPTOR = C14146c.m50073d("jailbroken");

        private CrashlyticsReportSessionOperatingSystemEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.OperatingSystem operatingSystem, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36455c(PLATFORM_DESCRIPTOR, operatingSystem.getPlatform());
            interfaceC14148e.mo36454b(VERSION_DESCRIPTOR, operatingSystem.getVersion());
            interfaceC14148e.mo36454b(BUILDVERSION_DESCRIPTOR, operatingSystem.getBuildVersion());
            interfaceC14148e.mo36457e(JAILBROKEN_DESCRIPTOR, operatingSystem.isJailbroken());
        }
    }

    public static final class CrashlyticsReportSessionUserEncoder implements InterfaceC14147d {
        static final CrashlyticsReportSessionUserEncoder INSTANCE = new CrashlyticsReportSessionUserEncoder();
        private static final C14146c IDENTIFIER_DESCRIPTOR = C14146c.m50073d("identifier");

        private CrashlyticsReportSessionUserEncoder() {
        }

        @Override // e40.InterfaceC14145b
        public void encode(CrashlyticsReport.Session.User user, InterfaceC14148e interfaceC14148e) throws IOException {
            interfaceC14148e.mo36454b(IDENTIFIER_DESCRIPTOR, user.getIdentifier());
        }
    }

    private AutoCrashlyticsReportEncoder() {
    }

    @Override // f40.InterfaceC14423a
    public void configure(InterfaceC14424b interfaceC14424b) {
        CrashlyticsReportEncoder crashlyticsReportEncoder = CrashlyticsReportEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.class, crashlyticsReportEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport.class, crashlyticsReportEncoder);
        CrashlyticsReportSessionEncoder crashlyticsReportSessionEncoder = CrashlyticsReportSessionEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.class, crashlyticsReportSessionEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session.class, crashlyticsReportSessionEncoder);
        CrashlyticsReportSessionApplicationEncoder crashlyticsReportSessionApplicationEncoder = CrashlyticsReportSessionApplicationEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Application.class, crashlyticsReportSessionApplicationEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Application.class, crashlyticsReportSessionApplicationEncoder);
        CrashlyticsReportSessionApplicationOrganizationEncoder crashlyticsReportSessionApplicationOrganizationEncoder = CrashlyticsReportSessionApplicationOrganizationEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Application.Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Application_Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        CrashlyticsReportSessionUserEncoder crashlyticsReportSessionUserEncoder = CrashlyticsReportSessionUserEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.User.class, crashlyticsReportSessionUserEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_User.class, crashlyticsReportSessionUserEncoder);
        CrashlyticsReportSessionOperatingSystemEncoder crashlyticsReportSessionOperatingSystemEncoder = CrashlyticsReportSessionOperatingSystemEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        CrashlyticsReportSessionDeviceEncoder crashlyticsReportSessionDeviceEncoder = CrashlyticsReportSessionDeviceEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Device.class, crashlyticsReportSessionDeviceEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Device.class, crashlyticsReportSessionDeviceEncoder);
        CrashlyticsReportSessionEventEncoder crashlyticsReportSessionEventEncoder = CrashlyticsReportSessionEventEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.class, crashlyticsReportSessionEventEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Event.class, crashlyticsReportSessionEventEncoder);
        CrashlyticsReportSessionEventApplicationEncoder crashlyticsReportSessionEventApplicationEncoder = CrashlyticsReportSessionEventApplicationEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Application.class, crashlyticsReportSessionEventApplicationEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Event_Application.class, crashlyticsReportSessionEventApplicationEncoder);
        CrashlyticsReportSessionEventApplicationExecutionEncoder crashlyticsReportSessionEventApplicationExecutionEncoder = CrashlyticsReportSessionEventApplicationExecutionEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Application.Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Event_Application_Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        CrashlyticsReportSessionEventApplicationExecutionThreadEncoder crashlyticsReportSessionEventApplicationExecutionThreadEncoder = CrashlyticsReportSessionEventApplicationExecutionThreadEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Application.Execution.Thread.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        interfaceC14424b.mo36256a(C12055x7e3e3ebd.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        C12037xc3999712 c12037xc3999712 = C12037xc3999712.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.class, c12037xc3999712);
        interfaceC14424b.mo36256a(C12056xce3d994b.class, c12037xc3999712);
        C12036x55689506 c12036x55689506 = C12036x55689506.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Application.Execution.Exception.class, c12036x55689506);
        interfaceC14424b.mo36256a(C12053xc2f5febc.class, c12036x55689506);
        CrashlyticsReportApplicationExitInfoEncoder crashlyticsReportApplicationExitInfoEncoder = CrashlyticsReportApplicationExitInfoEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder = CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.class, crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder);
        interfaceC14424b.mo36256a(C12041xb26d2aa8.class, crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder);
        CrashlyticsReportSessionEventApplicationExecutionSignalEncoder crashlyticsReportSessionEventApplicationExecutionSignalEncoder = CrashlyticsReportSessionEventApplicationExecutionSignalEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Application.Execution.Signal.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        interfaceC14424b.mo36256a(C12054x7c929f5b.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        C12035x99c932db c12035x99c932db = C12035x99c932db.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.class, c12035x99c932db);
        interfaceC14424b.mo36256a(C12052xfe724d07.class, c12035x99c932db);
        CrashlyticsReportCustomAttributeEncoder crashlyticsReportCustomAttributeEncoder = CrashlyticsReportCustomAttributeEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        CrashlyticsReportSessionEventApplicationProcessDetailsEncoder crashlyticsReportSessionEventApplicationProcessDetailsEncoder = CrashlyticsReportSessionEventApplicationProcessDetailsEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Application.ProcessDetails.class, crashlyticsReportSessionEventApplicationProcessDetailsEncoder);
        interfaceC14424b.mo36256a(C12057x94fa915f.class, crashlyticsReportSessionEventApplicationProcessDetailsEncoder);
        CrashlyticsReportSessionEventDeviceEncoder crashlyticsReportSessionEventDeviceEncoder = CrashlyticsReportSessionEventDeviceEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Device.class, crashlyticsReportSessionEventDeviceEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Event_Device.class, crashlyticsReportSessionEventDeviceEncoder);
        CrashlyticsReportSessionEventLogEncoder crashlyticsReportSessionEventLogEncoder = CrashlyticsReportSessionEventLogEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.Log.class, crashlyticsReportSessionEventLogEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Event_Log.class, crashlyticsReportSessionEventLogEncoder);
        CrashlyticsReportSessionEventRolloutsStateEncoder crashlyticsReportSessionEventRolloutsStateEncoder = CrashlyticsReportSessionEventRolloutsStateEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.RolloutsState.class, crashlyticsReportSessionEventRolloutsStateEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Event_RolloutsState.class, crashlyticsReportSessionEventRolloutsStateEncoder);
        CrashlyticsReportSessionEventRolloutAssignmentEncoder crashlyticsReportSessionEventRolloutAssignmentEncoder = CrashlyticsReportSessionEventRolloutAssignmentEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.RolloutAssignment.class, crashlyticsReportSessionEventRolloutAssignmentEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.class, crashlyticsReportSessionEventRolloutAssignmentEncoder);
        C12038x319e1f5b c12038x319e1f5b = C12038x319e1f5b.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.class, c12038x319e1f5b);
        interfaceC14424b.mo36256a(C12061x87204092.class, c12038x319e1f5b);
        CrashlyticsReportFilesPayloadEncoder crashlyticsReportFilesPayloadEncoder = CrashlyticsReportFilesPayloadEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        CrashlyticsReportFilesPayloadFileEncoder crashlyticsReportFilesPayloadFileEncoder = CrashlyticsReportFilesPayloadFileEncoder.INSTANCE;
        interfaceC14424b.mo36256a(CrashlyticsReport.FilesPayload.File.class, crashlyticsReportFilesPayloadFileEncoder);
        interfaceC14424b.mo36256a(AutoValue_CrashlyticsReport_FilesPayload_File.class, crashlyticsReportFilesPayloadFileEncoder);
    }
}
