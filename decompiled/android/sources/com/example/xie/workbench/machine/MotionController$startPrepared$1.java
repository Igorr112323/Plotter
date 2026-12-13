package com.example.xie.workbench.machine;

import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.SessionLog;
import com.example.xie.workbench.machine.GrblReadGateway;
import com.example.xie.workbench.machine.MotionAuthority;
import com.example.xie.workbench.machine.MotionController;
import com.example.xie.workbench.machine.MotionRequest;
import com.example.xie.workbench.machine.WritePermitVerifier;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import org.opencv.videoio.Videoio;

/* compiled from: MotionController.kt */
@Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
@DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1", m455f = "MotionController.kt", m456i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16}, m457l = {349, 351, 357, 373, Videoio.CAP_PROP_XI_AG_MAX_LIMIT, 425, 473, Videoio.CAP_PROP_XI_IMAGE_IS_COLOR, Videoio.CAP_PROP_XI_CC_MATRIX_03, Videoio.CAP_PROP_XI_CC_MATRIX_31, 496, Videoio.CAP_PROP_XI_TRG_SELECTOR, 502, 512, 513, Videoio.CAP_PROP_XI_LENS_FOCAL_LENGTH, Videoio.CAP_PROP_XI_LENS_FOCAL_LENGTH}, m458m = "invokeSuspend", m459n = {"$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "continuousWriting", "batchedDispatch", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "continuousWriting", "batchedDispatch", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "recovery", "continuousWriting", "batchedDispatch", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "recovery", "continuousWriting", "batchedDispatch", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "waitingAt", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "waitingAt", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", NotificationCompat.CATEGORY_STATUS, "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "waitingAt", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, "e", "recovery", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, "e", "recovery", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, "e", "recovery", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, "e", "recovery"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "I$2", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "I$2", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "J$0", "I$2", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes2.dex */
final class MotionController$startPrepared$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MotionPlan $plan;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ MotionController this$0;

    /* compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MotionRequest.Kind.values().length];
            try {
                iArr[MotionRequest.Kind.JOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MotionRequest.Kind.PEN_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MotionRequest.Kind.PEN_DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MotionRequest.Kind.SMALL_PATH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MotionController$startPrepared$1(MotionController motionController, MotionPlan motionPlan, Continuation<? super MotionController$startPrepared$1> continuation) {
        super(2, continuation);
        this.this$0 = motionController;
        this.$plan = motionPlan;
    }

    static final String invokeSuspend$lambda$14$lambda$13(String str) {
        return str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MotionController$startPrepared$1 motionController$startPrepared$1 = new MotionController$startPrepared$1(this.this$0, this.$plan, continuation);
        motionController$startPrepared$1.L$0 = obj;
        return motionController$startPrepared$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MotionController$startPrepared$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(25:(1:557)(2:559|(1:561)(2:562|(5:564|(1:566)|392|393|(42:395|396|397|(1:543)(1:401)|(2:403|404)(1:542)|405|406|407|(3:523|524|(35:526|527|528|410|(1:412)(1:522)|413|414|415|416|(6:469|470|471|(15:487|488|489|490|491|492|493|494|495|496|497|498|499|500|501)(6:473|474|475|476|(2:478|479)(1:484)|480)|481|482)(1:418)|419|420|421|422|(2:424|(20:426|427|(3:430|431|(9:435|436|437|438|439|440|441|442|(2:444|445)(20:446|352|353|354|355|356|357|(1:361)|363|(1:365)(1:381)|366|367|(1:369)(1:379)|370|371|372|373|(5:375|324|325|326|(3:331|332|(2:334|(4:336|307|308|(4:310|293|(1:295)|296)))(4:337|338|339|340))(12:328|329|330|169|170|(2:272|273)|172|173|174|175|176|(5:178|179|(2:181|(2:183|(5:(3:245|246|(6:248|(4:250|251|252|253)(1:258)|254|189|190|(3:192|193|(1:238)(8:195|196|197|(14:199|(3:204|205|(3:221|222|(2:224|(1:227)(28:226|128|129|130|131|132|(1:134)(24:145|(1:147)(1:160)|148|(2:150|(2:152|(2:154|(1:156))(1:157))(1:158))(1:159)|136|137|138|139|(2:141|142)|58|59|(1:61)(2:115|(1:117)(1:118))|62|63|64|(9:(2:67|(1:69))|70|71|(2:73|(5:75|76|77|78|(1:82)))|86|(1:88)|(2:90|18)|19|20)|91|71|(0)|86|(0)|(0)|19|20)|135|136|137|138|139|(0)|58|59|(0)(0)|62|63|64|(0)|91|71|(0)|86|(0)|(0)|19|20))(27:229|129|130|131|132|(0)(0)|135|136|137|138|139|(0)|58|59|(0)(0)|62|63|64|(0)|91|71|(0)|86|(0)|(0)|19|20))(7:207|(1:209)(1:220)|210|211|212|213|(1:216)(11:215|168|169|170|(0)|172|173|174|175|176|(0))))|230|231|232|169|170|(0)|172|173|174|175|176|(0))(2:234|235)|233|124|96|(2:98|(3:106|107|(2:109|(1:112)(10:111|30|(2:32|(1:35)(2:34|10))|11|(1:13)|14|15|(2:17|18)|19|20))(4:113|(0)|19|20))(2:102|(1:105)(6:104|50|(2:52|53)|40|(1:42)|43)))(1:114)))(3:239|240|241)))|188|189|190|(0)(0))))|262|263)))|267|268)))|429|355|356|357|(2:359|361)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268))|464|427|(0)|429|355|356|357|(0)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268))|409|410|(0)(0)|413|414|415|416|(0)(0)|419|420|421|422|(0)|464|427|(0)|429|355|356|357|(0)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268)(3:548|549|550))(2:570|571)))|420|421|422|(0)|464|427|(0)|429|355|356|357|(0)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268)|406|407|(0)|409|410|(0)(0)|413|414|415|416|(0)(0)|419) */
    /* JADX WARN: Can't wrap try/catch for region: R(25:(1:557)(2:559|(1:561)(2:562|(5:564|(1:566)|392|393|(42:395|396|397|(1:543)(1:401)|(2:403|404)(1:542)|405|406|407|(3:523|524|(35:526|527|528|410|(1:412)(1:522)|413|414|415|416|(6:469|470|471|(15:487|488|489|490|491|492|493|494|495|496|497|498|499|500|501)(6:473|474|475|476|(2:478|479)(1:484)|480)|481|482)(1:418)|419|420|421|422|(2:424|(20:426|427|(3:430|431|(9:435|436|437|438|439|440|441|442|(2:444|445)(20:446|352|353|354|355|356|357|(1:361)|363|(1:365)(1:381)|366|367|(1:369)(1:379)|370|371|372|373|(5:375|324|325|326|(3:331|332|(2:334|(4:336|307|308|(4:310|293|(1:295)|296)))(4:337|338|339|340))(12:328|329|330|169|170|(2:272|273)|172|173|174|175|176|(5:178|179|(2:181|(2:183|(5:(3:245|246|(6:248|(4:250|251|252|253)(1:258)|254|189|190|(3:192|193|(1:238)(8:195|196|197|(14:199|(3:204|205|(3:221|222|(2:224|(1:227)(28:226|128|129|130|131|132|(1:134)(24:145|(1:147)(1:160)|148|(2:150|(2:152|(2:154|(1:156))(1:157))(1:158))(1:159)|136|137|138|139|(2:141|142)|58|59|(1:61)(2:115|(1:117)(1:118))|62|63|64|(9:(2:67|(1:69))|70|71|(2:73|(5:75|76|77|78|(1:82)))|86|(1:88)|(2:90|18)|19|20)|91|71|(0)|86|(0)|(0)|19|20)|135|136|137|138|139|(0)|58|59|(0)(0)|62|63|64|(0)|91|71|(0)|86|(0)|(0)|19|20))(27:229|129|130|131|132|(0)(0)|135|136|137|138|139|(0)|58|59|(0)(0)|62|63|64|(0)|91|71|(0)|86|(0)|(0)|19|20))(7:207|(1:209)(1:220)|210|211|212|213|(1:216)(11:215|168|169|170|(0)|172|173|174|175|176|(0))))|230|231|232|169|170|(0)|172|173|174|175|176|(0))(2:234|235)|233|124|96|(2:98|(3:106|107|(2:109|(1:112)(10:111|30|(2:32|(1:35)(2:34|10))|11|(1:13)|14|15|(2:17|18)|19|20))(4:113|(0)|19|20))(2:102|(1:105)(6:104|50|(2:52|53)|40|(1:42)|43)))(1:114)))(3:239|240|241)))|188|189|190|(0)(0))))|262|263)))|267|268)))|429|355|356|357|(2:359|361)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268))|464|427|(0)|429|355|356|357|(0)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268))|409|410|(0)(0)|413|414|415|416|(0)(0)|419|420|421|422|(0)|464|427|(0)|429|355|356|357|(0)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268)(3:548|549|550))(2:570|571)))|420|421|422|(0)|464|427|(0)|429|355|356|357|(0)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268) */
    /* JADX WARN: Can't wrap try/catch for region: R(28:226|128|129|130|131|(1:132)|(1:134)(24:145|(1:147)(1:160)|148|(2:150|(2:152|(2:154|(1:156))(1:157))(1:158))(1:159)|136|137|138|139|(2:141|142)|58|59|(1:61)(2:115|(1:117)(1:118))|62|63|64|(9:(2:67|(1:69))|70|71|(2:73|(5:75|76|77|78|(1:82)))|86|(1:88)|(2:90|18)|19|20)|91|71|(0)|86|(0)|(0)|19|20)|135|136|137|138|139|(0)|58|59|(0)(0)|62|63|64|(0)|91|71|(0)|86|(0)|(0)|19|20) */
    /* JADX WARN: Can't wrap try/catch for region: R(48:586|(1:588)(1:591)|590|554|555|(1:557)(2:559|(1:561)(2:562|(5:564|(1:566)|392|393|(42:395|396|397|(1:543)(1:401)|(2:403|404)(1:542)|405|406|407|(3:523|524|(35:526|527|528|410|(1:412)(1:522)|413|414|415|416|(6:469|470|471|(15:487|488|489|490|491|492|493|494|495|496|497|498|499|500|501)(6:473|474|475|476|(2:478|479)(1:484)|480)|481|482)(1:418)|419|420|421|422|(2:424|(20:426|427|(3:430|431|(9:435|436|437|438|439|440|441|442|(2:444|445)(20:446|352|353|354|355|356|357|(1:361)|363|(1:365)(1:381)|366|367|(1:369)(1:379)|370|371|372|373|(5:375|324|325|326|(3:331|332|(2:334|(4:336|307|308|(4:310|293|(1:295)|296)))(4:337|338|339|340))(12:328|329|330|169|170|(2:272|273)|172|173|174|175|176|(5:178|179|(2:181|(2:183|(5:(3:245|246|(6:248|(4:250|251|252|253)(1:258)|254|189|190|(3:192|193|(1:238)(8:195|196|197|(14:199|(3:204|205|(3:221|222|(2:224|(1:227)(28:226|128|129|130|131|132|(1:134)(24:145|(1:147)(1:160)|148|(2:150|(2:152|(2:154|(1:156))(1:157))(1:158))(1:159)|136|137|138|139|(2:141|142)|58|59|(1:61)(2:115|(1:117)(1:118))|62|63|64|(9:(2:67|(1:69))|70|71|(2:73|(5:75|76|77|78|(1:82)))|86|(1:88)|(2:90|18)|19|20)|91|71|(0)|86|(0)|(0)|19|20)|135|136|137|138|139|(0)|58|59|(0)(0)|62|63|64|(0)|91|71|(0)|86|(0)|(0)|19|20))(27:229|129|130|131|132|(0)(0)|135|136|137|138|139|(0)|58|59|(0)(0)|62|63|64|(0)|91|71|(0)|86|(0)|(0)|19|20))(7:207|(1:209)(1:220)|210|211|212|213|(1:216)(11:215|168|169|170|(0)|172|173|174|175|176|(0))))|230|231|232|169|170|(0)|172|173|174|175|176|(0))(2:234|235)|233|124|96|(2:98|(3:106|107|(2:109|(1:112)(10:111|30|(2:32|(1:35)(2:34|10))|11|(1:13)|14|15|(2:17|18)|19|20))(4:113|(0)|19|20))(2:102|(1:105)(6:104|50|(2:52|53)|40|(1:42)|43)))(1:114)))(3:239|240|241)))|188|189|190|(0)(0))))|262|263)))|267|268)))|429|355|356|357|(2:359|361)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268))|464|427|(0)|429|355|356|357|(0)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268))|409|410|(0)(0)|413|414|415|416|(0)(0)|419|420|421|422|(0)|464|427|(0)|429|355|356|357|(0)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268)(3:548|549|550))(2:570|571)))|558|397|(1:399)|543|(0)(0)|405|406|407|(0)|409|410|(0)(0)|413|414|415|416|(0)(0)|419|420|421|422|(0)|464|427|(0)|429|355|356|357|(0)|363|(0)(0)|366|367|(0)(0)|370|371|372|373|(0)|267|268) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:(3:245|246|(6:248|(4:250|251|252|253)(1:258)|254|189|190|(3:192|193|(1:238)(8:195|196|197|(14:199|(3:204|205|(3:221|222|(2:224|(1:227)(28:226|128|129|130|131|132|(1:134)(24:145|(1:147)(1:160)|148|(2:150|(2:152|(2:154|(1:156))(1:157))(1:158))(1:159)|136|137|138|139|(2:141|142)|58|59|(1:61)(2:115|(1:117)(1:118))|62|63|64|(9:(2:67|(1:69))|70|71|(2:73|(5:75|76|77|78|(1:82)))|86|(1:88)|(2:90|18)|19|20)|91|71|(0)|86|(0)|(0)|19|20)|135|136|137|138|139|(0)|58|59|(0)(0)|62|63|64|(0)|91|71|(0)|86|(0)|(0)|19|20))(27:229|129|130|131|132|(0)(0)|135|136|137|138|139|(0)|58|59|(0)(0)|62|63|64|(0)|91|71|(0)|86|(0)|(0)|19|20))(7:207|(1:209)(1:220)|210|211|212|213|(1:216)(11:215|168|169|170|(0)|172|173|174|175|176|(0))))|230|231|232|169|170|(0)|172|173|174|175|176|(0))(2:234|235)|233|124|96|(2:98|(3:106|107|(2:109|(1:112)(10:111|30|(2:32|(1:35)(2:34|10))|11|(1:13)|14|15|(2:17|18)|19|20))(4:113|(0)|19|20))(2:102|(1:105)(6:104|50|(2:52|53)|40|(1:42)|43)))(1:114)))(3:239|240|241)))|188|189|190|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0fab, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0fac, code lost:
    
        r18 = r9;
        r14 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0aff, code lost:
    
        if (r3.getPaused() != false) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0feb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0fec, code lost:
    
        r18 = r9;
        r14 = r27;
        r4 = 0;
        r9 = r0;
        r13 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0ff9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0ffa, code lost:
    
        r18 = r9;
        r14 = r15;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0ff5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0ff6, code lost:
    
        r15 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0291, code lost:
    
        r10 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x1005, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x1006, code lost:
    
        r18 = r23;
        r14 = r27;
        r4 = 0;
        r9 = r0;
        r13 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x1011, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x1012, code lost:
    
        r14 = r2;
        r4 = r5 ? 1 : 0;
        r18 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x101e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x101f, code lost:
    
        r14 = r2;
        r18 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x050b, code lost:
    
        if (r6.startPage(r8, r4, r1) == r2) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x11bf, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x04a7, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.MotionController$startPrepared$1.C14025(r1.this$0, r1.$plan, r4, null), r1) == r2) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:611:0x040d, code lost:
    
        if (r6 == r2) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x03bf, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.MotionController$startPrepared$1.C13982(r1.this$0, r1.$plan, null), r1) == r2) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0f2a, code lost:
    
        r0 = r3.sessionLog;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0f65, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x007c: MOVE (r10 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:637:0x007c */
    /* JADX WARN: Removed duplicated region for block: B:114:0x120c A[Catch: all -> 0x0320, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0320, blocks: (B:96:0x10ae, B:98:0x10b2, B:100:0x10ba, B:102:0x10ca, B:106:0x1145, B:109:0x1151, B:113:0x11d4, B:114:0x120c, B:273:0x0afb, B:197:0x0c63, B:199:0x0c7e, B:201:0x0c86, B:204:0x0c8e, B:207:0x0c98, B:212:0x0ca7, B:222:0x0d16, B:224:0x0d1c, B:232:0x0f74, B:234:0x0f86, B:235:0x0f92, B:350:0x0314, B:353:0x08ac, B:359:0x0902, B:361:0x090a, B:528:0x05f0), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0e8f A[Catch: Exception -> 0x0f65, all -> 0x0fdf, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x0f65, blocks: (B:59:0x0e76, B:62:0x0e9e, B:115:0x0e8f, B:139:0x0e2c), top: B:138:0x0e2c }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0dc4 A[Catch: Exception -> 0x0dd5, all -> 0x0fdf, TRY_ENTER, TRY_LEAVE, TryCatch #28 {all -> 0x0fdf, blocks: (B:11:0x11c2, B:14:0x11cd, B:30:0x1188, B:32:0x1190, B:40:0x1139, B:50:0x110d, B:59:0x0e76, B:62:0x0e9e, B:64:0x0ea7, B:67:0x0ecf, B:70:0x0edc, B:71:0x0ef4, B:73:0x0ef9, B:75:0x0f05, B:78:0x0f22, B:80:0x0f2a, B:82:0x0f30, B:85:0x0f18, B:86:0x0f3b, B:88:0x0f55, B:115:0x0e8f, B:130:0x0dba, B:134:0x0dc4, B:136:0x0e10, B:139:0x0e2c, B:145:0x0dd8, B:156:0x0df6, B:157:0x0dfc, B:158:0x0e03, B:159:0x0e0a, B:160:0x0de1, B:179:0x0b78, B:181:0x0b8a, B:183:0x0ba2, B:185:0x0bac, B:246:0x0bc0, B:248:0x0bca, B:250:0x0bd2, B:253:0x0bdb, B:190:0x0bfe, B:192:0x0c06, B:240:0x0f9e, B:241:0x0faa, B:262:0x0fb1, B:263:0x0fc1, B:325:0x09a2, B:339:0x0aad, B:340:0x0ab8, B:329:0x0ac3), top: B:324:0x09a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x11ca  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0e74  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0dd8 A[Catch: Exception -> 0x0f68, all -> 0x0fdf, TRY_ENTER, TryCatch #8 {Exception -> 0x0f68, blocks: (B:130:0x0dba, B:136:0x0e10, B:145:0x0dd8, B:159:0x0e0a, B:160:0x0de1), top: B:129:0x0dba }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0b6c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x1202  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0b8a A[Catch: all -> 0x0fdf, Exception -> 0x0fe2, TryCatch #12 {Exception -> 0x0fe2, blocks: (B:179:0x0b78, B:181:0x0b8a, B:183:0x0ba2, B:185:0x0bac, B:325:0x09a2, B:329:0x0ac3), top: B:324:0x09a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0c06 A[Catch: Exception -> 0x0fab, all -> 0x0fdf, TRY_LEAVE, TryCatch #28 {all -> 0x0fdf, blocks: (B:11:0x11c2, B:14:0x11cd, B:30:0x1188, B:32:0x1190, B:40:0x1139, B:50:0x110d, B:59:0x0e76, B:62:0x0e9e, B:64:0x0ea7, B:67:0x0ecf, B:70:0x0edc, B:71:0x0ef4, B:73:0x0ef9, B:75:0x0f05, B:78:0x0f22, B:80:0x0f2a, B:82:0x0f30, B:85:0x0f18, B:86:0x0f3b, B:88:0x0f55, B:115:0x0e8f, B:130:0x0dba, B:134:0x0dc4, B:136:0x0e10, B:139:0x0e2c, B:145:0x0dd8, B:156:0x0df6, B:157:0x0dfc, B:158:0x0e03, B:159:0x0e0a, B:160:0x0de1, B:179:0x0b78, B:181:0x0b8a, B:183:0x0ba2, B:185:0x0bac, B:246:0x0bc0, B:248:0x0bca, B:250:0x0bd2, B:253:0x0bdb, B:190:0x0bfe, B:192:0x0c06, B:240:0x0f9e, B:241:0x0faa, B:262:0x0fb1, B:263:0x0fc1, B:325:0x09a2, B:339:0x0aad, B:340:0x0ab8, B:329:0x0ac3), top: B:324:0x09a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0c7e A[Catch: all -> 0x0320, Exception -> 0x0f96, TryCatch #0 {all -> 0x0320, blocks: (B:96:0x10ae, B:98:0x10b2, B:100:0x10ba, B:102:0x10ca, B:106:0x1145, B:109:0x1151, B:113:0x11d4, B:114:0x120c, B:273:0x0afb, B:197:0x0c63, B:199:0x0c7e, B:201:0x0c86, B:204:0x0c8e, B:207:0x0c98, B:212:0x0ca7, B:222:0x0d16, B:224:0x0d1c, B:232:0x0f74, B:234:0x0f86, B:235:0x0f92, B:350:0x0314, B:353:0x08ac, B:359:0x0902, B:361:0x090a, B:528:0x05f0), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0f86 A[Catch: all -> 0x0320, Exception -> 0x0f93, TryCatch #0 {all -> 0x0320, blocks: (B:96:0x10ae, B:98:0x10b2, B:100:0x10ba, B:102:0x10ca, B:106:0x1145, B:109:0x1151, B:113:0x11d4, B:114:0x120c, B:273:0x0afb, B:197:0x0c63, B:199:0x0c7e, B:201:0x0c86, B:204:0x0c8e, B:207:0x0c98, B:212:0x0ca7, B:222:0x0d16, B:224:0x0d1c, B:232:0x0f74, B:234:0x0f86, B:235:0x0f92, B:350:0x0314, B:353:0x08ac, B:359:0x0902, B:361:0x090a, B:528:0x05f0), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0f99  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x120f  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0afb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0a89  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0a84  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0abb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x1190 A[Catch: all -> 0x0fdf, TryCatch #28 {all -> 0x0fdf, blocks: (B:11:0x11c2, B:14:0x11cd, B:30:0x1188, B:32:0x1190, B:40:0x1139, B:50:0x110d, B:59:0x0e76, B:62:0x0e9e, B:64:0x0ea7, B:67:0x0ecf, B:70:0x0edc, B:71:0x0ef4, B:73:0x0ef9, B:75:0x0f05, B:78:0x0f22, B:80:0x0f2a, B:82:0x0f30, B:85:0x0f18, B:86:0x0f3b, B:88:0x0f55, B:115:0x0e8f, B:130:0x0dba, B:134:0x0dc4, B:136:0x0e10, B:139:0x0e2c, B:145:0x0dd8, B:156:0x0df6, B:157:0x0dfc, B:158:0x0e03, B:159:0x0e0a, B:160:0x0de1, B:179:0x0b78, B:181:0x0b8a, B:183:0x0ba2, B:185:0x0bac, B:246:0x0bc0, B:248:0x0bca, B:250:0x0bd2, B:253:0x0bdb, B:190:0x0bfe, B:192:0x0c06, B:240:0x0f9e, B:241:0x0faa, B:262:0x0fb1, B:263:0x0fc1, B:325:0x09a2, B:339:0x0aad, B:340:0x0ab8, B:329:0x0ac3), top: B:324:0x09a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x09aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0902 A[Catch: all -> 0x0320, Exception -> 0x08bf, TRY_ENTER, TryCatch #0 {all -> 0x0320, blocks: (B:96:0x10ae, B:98:0x10b2, B:100:0x10ba, B:102:0x10ca, B:106:0x1145, B:109:0x1151, B:113:0x11d4, B:114:0x120c, B:273:0x0afb, B:197:0x0c63, B:199:0x0c7e, B:201:0x0c86, B:204:0x0c8e, B:207:0x0c98, B:212:0x0ca7, B:222:0x0d16, B:224:0x0d1c, B:232:0x0f74, B:234:0x0f86, B:235:0x0f92, B:350:0x0314, B:353:0x08ac, B:359:0x0902, B:361:0x090a, B:528:0x05f0), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0927  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0995  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x051e A[Catch: all -> 0x10a2, Exception -> 0x10a6, TRY_LEAVE, TryCatch #2 {all -> 0x10a2, blocks: (B:390:0x033d, B:393:0x0515, B:395:0x051e, B:399:0x0542, B:401:0x0548, B:403:0x0555, B:549:0x102a, B:550:0x1033, B:552:0x0355, B:554:0x04ae, B:557:0x04bb, B:559:0x04c6, B:561:0x04cc, B:562:0x04dd, B:564:0x04e6, B:566:0x04ee, B:570:0x1034, B:571:0x1042, B:573:0x0365, B:575:0x0412, B:576:0x0414, B:578:0x0437, B:580:0x044d, B:582:0x0457, B:584:0x0467, B:586:0x0475, B:588:0x047d, B:592:0x1043, B:593:0x1051, B:594:0x1052, B:595:0x1069, B:596:0x106a, B:597:0x107b, B:599:0x0372, B:601:0x03c3, B:603:0x03cb, B:606:0x03d4, B:607:0x03e5, B:609:0x03ed, B:610:0x03f9, B:615:0x0385, B:617:0x038f, B:619:0x0397, B:621:0x039f, B:623:0x107c, B:624:0x108d, B:625:0x108e, B:626:0x109f), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0542 A[Catch: Exception -> 0x0376, all -> 0x10a2, TRY_ENTER, TryCatch #2 {all -> 0x10a2, blocks: (B:390:0x033d, B:393:0x0515, B:395:0x051e, B:399:0x0542, B:401:0x0548, B:403:0x0555, B:549:0x102a, B:550:0x1033, B:552:0x0355, B:554:0x04ae, B:557:0x04bb, B:559:0x04c6, B:561:0x04cc, B:562:0x04dd, B:564:0x04e6, B:566:0x04ee, B:570:0x1034, B:571:0x1042, B:573:0x0365, B:575:0x0412, B:576:0x0414, B:578:0x0437, B:580:0x044d, B:582:0x0457, B:584:0x0467, B:586:0x0475, B:588:0x047d, B:592:0x1043, B:593:0x1051, B:594:0x1052, B:595:0x1069, B:596:0x106a, B:597:0x107b, B:599:0x0372, B:601:0x03c3, B:603:0x03cb, B:606:0x03d4, B:607:0x03e5, B:609:0x03ed, B:610:0x03f9, B:615:0x0385, B:617:0x038f, B:619:0x0397, B:621:0x039f, B:623:0x107c, B:624:0x108d, B:625:0x108e, B:626:0x109f), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0555 A[Catch: Exception -> 0x0376, all -> 0x10a2, TRY_LEAVE, TryCatch #2 {all -> 0x10a2, blocks: (B:390:0x033d, B:393:0x0515, B:395:0x051e, B:399:0x0542, B:401:0x0548, B:403:0x0555, B:549:0x102a, B:550:0x1033, B:552:0x0355, B:554:0x04ae, B:557:0x04bb, B:559:0x04c6, B:561:0x04cc, B:562:0x04dd, B:564:0x04e6, B:566:0x04ee, B:570:0x1034, B:571:0x1042, B:573:0x0365, B:575:0x0412, B:576:0x0414, B:578:0x0437, B:580:0x044d, B:582:0x0457, B:584:0x0467, B:586:0x0475, B:588:0x047d, B:592:0x1043, B:593:0x1051, B:594:0x1052, B:595:0x1069, B:596:0x106a, B:597:0x107b, B:599:0x0372, B:601:0x03c3, B:603:0x03cb, B:606:0x03d4, B:607:0x03e5, B:609:0x03ed, B:610:0x03f9, B:615:0x0385, B:617:0x038f, B:619:0x0397, B:621:0x039f, B:623:0x107c, B:624:0x108d, B:625:0x108e, B:626:0x109f), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0821 A[Catch: Exception -> 0x082c, all -> 0x0fc4, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x0fc4, blocks: (B:176:0x0b21, B:497:0x0670, B:500:0x0676, B:482:0x07e0, B:424:0x0821, B:475:0x06da, B:479:0x0703, B:480:0x072f), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x113d  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0842 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:469:0x063c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x05a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x1137  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x1025  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x04bb A[Catch: Exception -> 0x0376, all -> 0x10a2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x10a2, blocks: (B:390:0x033d, B:393:0x0515, B:395:0x051e, B:399:0x0542, B:401:0x0548, B:403:0x0555, B:549:0x102a, B:550:0x1033, B:552:0x0355, B:554:0x04ae, B:557:0x04bb, B:559:0x04c6, B:561:0x04cc, B:562:0x04dd, B:564:0x04e6, B:566:0x04ee, B:570:0x1034, B:571:0x1042, B:573:0x0365, B:575:0x0412, B:576:0x0414, B:578:0x0437, B:580:0x044d, B:582:0x0457, B:584:0x0467, B:586:0x0475, B:588:0x047d, B:592:0x1043, B:593:0x1051, B:594:0x1052, B:595:0x1069, B:596:0x106a, B:597:0x107b, B:599:0x0372, B:601:0x03c3, B:603:0x03cb, B:606:0x03d4, B:607:0x03e5, B:609:0x03ed, B:610:0x03f9, B:615:0x0385, B:617:0x038f, B:619:0x0397, B:621:0x039f, B:623:0x107c, B:624:0x108d, B:625:0x108e, B:626:0x109f), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:559:0x04c6 A[Catch: all -> 0x10a2, Exception -> 0x10a6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x10a2, blocks: (B:390:0x033d, B:393:0x0515, B:395:0x051e, B:399:0x0542, B:401:0x0548, B:403:0x0555, B:549:0x102a, B:550:0x1033, B:552:0x0355, B:554:0x04ae, B:557:0x04bb, B:559:0x04c6, B:561:0x04cc, B:562:0x04dd, B:564:0x04e6, B:566:0x04ee, B:570:0x1034, B:571:0x1042, B:573:0x0365, B:575:0x0412, B:576:0x0414, B:578:0x0437, B:580:0x044d, B:582:0x0457, B:584:0x0467, B:586:0x0475, B:588:0x047d, B:592:0x1043, B:593:0x1051, B:594:0x1052, B:595:0x1069, B:596:0x106a, B:597:0x107b, B:599:0x0372, B:601:0x03c3, B:603:0x03cb, B:606:0x03d4, B:607:0x03e5, B:609:0x03ed, B:610:0x03f9, B:615:0x0385, B:617:0x038f, B:619:0x0397, B:621:0x039f, B:623:0x107c, B:624:0x108d, B:625:0x108e, B:626:0x109f), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0437 A[Catch: all -> 0x10a2, Exception -> 0x10a6, TryCatch #2 {all -> 0x10a2, blocks: (B:390:0x033d, B:393:0x0515, B:395:0x051e, B:399:0x0542, B:401:0x0548, B:403:0x0555, B:549:0x102a, B:550:0x1033, B:552:0x0355, B:554:0x04ae, B:557:0x04bb, B:559:0x04c6, B:561:0x04cc, B:562:0x04dd, B:564:0x04e6, B:566:0x04ee, B:570:0x1034, B:571:0x1042, B:573:0x0365, B:575:0x0412, B:576:0x0414, B:578:0x0437, B:580:0x044d, B:582:0x0457, B:584:0x0467, B:586:0x0475, B:588:0x047d, B:592:0x1043, B:593:0x1051, B:594:0x1052, B:595:0x1069, B:596:0x106a, B:597:0x107b, B:599:0x0372, B:601:0x03c3, B:603:0x03cb, B:606:0x03d4, B:607:0x03e5, B:609:0x03ed, B:610:0x03f9, B:615:0x0385, B:617:0x038f, B:619:0x0397, B:621:0x039f, B:623:0x107c, B:624:0x108d, B:625:0x108e, B:626:0x109f), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:609:0x03ed A[Catch: Exception -> 0x0376, all -> 0x10a2, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x10a2, blocks: (B:390:0x033d, B:393:0x0515, B:395:0x051e, B:399:0x0542, B:401:0x0548, B:403:0x0555, B:549:0x102a, B:550:0x1033, B:552:0x0355, B:554:0x04ae, B:557:0x04bb, B:559:0x04c6, B:561:0x04cc, B:562:0x04dd, B:564:0x04e6, B:566:0x04ee, B:570:0x1034, B:571:0x1042, B:573:0x0365, B:575:0x0412, B:576:0x0414, B:578:0x0437, B:580:0x044d, B:582:0x0457, B:584:0x0467, B:586:0x0475, B:588:0x047d, B:592:0x1043, B:593:0x1051, B:594:0x1052, B:595:0x1069, B:596:0x106a, B:597:0x107b, B:599:0x0372, B:601:0x03c3, B:603:0x03cb, B:606:0x03d4, B:607:0x03e5, B:609:0x03ed, B:610:0x03f9, B:615:0x0385, B:617:0x038f, B:619:0x0397, B:621:0x039f, B:623:0x107c, B:624:0x108d, B:625:0x108e, B:626:0x109f), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:610:0x03f9 A[Catch: all -> 0x10a2, Exception -> 0x10a6, TRY_ENTER, TryCatch #2 {all -> 0x10a2, blocks: (B:390:0x033d, B:393:0x0515, B:395:0x051e, B:399:0x0542, B:401:0x0548, B:403:0x0555, B:549:0x102a, B:550:0x1033, B:552:0x0355, B:554:0x04ae, B:557:0x04bb, B:559:0x04c6, B:561:0x04cc, B:562:0x04dd, B:564:0x04e6, B:566:0x04ee, B:570:0x1034, B:571:0x1042, B:573:0x0365, B:575:0x0412, B:576:0x0414, B:578:0x0437, B:580:0x044d, B:582:0x0457, B:584:0x0467, B:586:0x0475, B:588:0x047d, B:592:0x1043, B:593:0x1051, B:594:0x1052, B:595:0x1069, B:596:0x106a, B:597:0x107b, B:599:0x0372, B:601:0x03c3, B:603:0x03cb, B:606:0x03d4, B:607:0x03e5, B:609:0x03ed, B:610:0x03f9, B:615:0x0385, B:617:0x038f, B:619:0x0397, B:621:0x039f, B:623:0x107c, B:624:0x108d, B:625:0x108e, B:626:0x109f), top: B:2:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0e85  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0ecd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0ef9 A[Catch: Exception -> 0x0fc2, all -> 0x0fdf, TryCatch #28 {all -> 0x0fdf, blocks: (B:11:0x11c2, B:14:0x11cd, B:30:0x1188, B:32:0x1190, B:40:0x1139, B:50:0x110d, B:59:0x0e76, B:62:0x0e9e, B:64:0x0ea7, B:67:0x0ecf, B:70:0x0edc, B:71:0x0ef4, B:73:0x0ef9, B:75:0x0f05, B:78:0x0f22, B:80:0x0f2a, B:82:0x0f30, B:85:0x0f18, B:86:0x0f3b, B:88:0x0f55, B:115:0x0e8f, B:130:0x0dba, B:134:0x0dc4, B:136:0x0e10, B:139:0x0e2c, B:145:0x0dd8, B:156:0x0df6, B:157:0x0dfc, B:158:0x0e03, B:159:0x0e0a, B:160:0x0de1, B:179:0x0b78, B:181:0x0b8a, B:183:0x0ba2, B:185:0x0bac, B:246:0x0bc0, B:248:0x0bca, B:250:0x0bd2, B:253:0x0bdb, B:190:0x0bfe, B:192:0x0c06, B:240:0x0f9e, B:241:0x0faa, B:262:0x0fb1, B:263:0x0fc1, B:325:0x09a2, B:339:0x0aad, B:340:0x0ab8, B:329:0x0ac3), top: B:324:0x09a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0f55 A[Catch: Exception -> 0x0fc2, all -> 0x0fdf, TRY_LEAVE, TryCatch #28 {all -> 0x0fdf, blocks: (B:11:0x11c2, B:14:0x11cd, B:30:0x1188, B:32:0x1190, B:40:0x1139, B:50:0x110d, B:59:0x0e76, B:62:0x0e9e, B:64:0x0ea7, B:67:0x0ecf, B:70:0x0edc, B:71:0x0ef4, B:73:0x0ef9, B:75:0x0f05, B:78:0x0f22, B:80:0x0f2a, B:82:0x0f30, B:85:0x0f18, B:86:0x0f3b, B:88:0x0f55, B:115:0x0e8f, B:130:0x0dba, B:134:0x0dc4, B:136:0x0e10, B:139:0x0e2c, B:145:0x0dd8, B:156:0x0df6, B:157:0x0dfc, B:158:0x0e03, B:159:0x0e0a, B:160:0x0de1, B:179:0x0b78, B:181:0x0b8a, B:183:0x0ba2, B:185:0x0bac, B:246:0x0bc0, B:248:0x0bca, B:250:0x0bd2, B:253:0x0bdb, B:190:0x0bfe, B:192:0x0c06, B:240:0x0f9e, B:241:0x0faa, B:262:0x0fb1, B:263:0x0fc1, B:325:0x09a2, B:339:0x0aad, B:340:0x0ab8, B:329:0x0ac3), top: B:324:0x09a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0f5c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x10b2 A[Catch: all -> 0x0320, TryCatch #0 {all -> 0x0320, blocks: (B:96:0x10ae, B:98:0x10b2, B:100:0x10ba, B:102:0x10ca, B:106:0x1145, B:109:0x1151, B:113:0x11d4, B:114:0x120c, B:273:0x0afb, B:197:0x0c63, B:199:0x0c7e, B:201:0x0c86, B:204:0x0c8e, B:207:0x0c98, B:212:0x0ca7, B:222:0x0d16, B:224:0x0d1c, B:232:0x0f74, B:234:0x0f86, B:235:0x0f92, B:350:0x0314, B:353:0x08ac, B:359:0x0902, B:361:0x090a, B:528:0x05f0), top: B:2:0x0016 }] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:211:0x0d02 -> B:164:0x0d08). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:226:0x0f74 -> B:165:0x0af3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r44) {
        /*
            Method dump skipped, instructions count: 4672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$startPrepared$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$2", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$2 */
    static final class C13982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13982(MotionController motionController, MotionPlan motionPlan, Continuation<? super C13982> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13982(this.this$0, this.$plan, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13982) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MotionJobStore motionJobStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            motionJobStore = this.this$0.store;
            motionJobStore.verify(this.$plan);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$5", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$5 */
    static final class C14025 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;
        final /* synthetic */ WritePermitVerifier.VerifiedPlan $verified;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14025(MotionController motionController, MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super C14025> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
            this.$verified = verifiedPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14025(this.this$0, this.$plan, this.$verified, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14025) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MotionJobStore motionJobStore;
            String str;
            MotionJobStore motionJobStore2;
            String str2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                motionJobStore = this.this$0.store;
                motionJobStore.verify(this.$plan);
                if (this.$plan.isPageWrite()) {
                    str = "DISPATCHING";
                } else if (this.$plan.getIsTrialWrite() || this.$plan.isLocalControl()) {
                    str = "VERIFIED";
                } else {
                    str = "AUTHORIZED";
                }
                motionJobStore2 = this.this$0.store;
                MotionPlan motionPlan = this.$plan;
                if (motionPlan.isPageWrite()) {
                    str2 = "已验签，等待启动确认；异常退出不得重发或续写";
                } else if (this.$plan.getIsTrialWrite() || this.$plan.isLocalControl()) {
                    str2 = "本机任务已校验，尚未发送";
                } else {
                    WritePermitVerifier.VerifiedPlan verifiedPlan = this.$verified;
                    Intrinsics.checkNotNull(verifiedPlan);
                    str2 = "许可" + verifiedPlan.getPermitId() + "已验签，尚未发送";
                }
                motionJobStore2.record(motionPlan, str, 0, str2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static final boolean invokeSuspend$lambda$4(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway) {
        boolean z;
        MotionController.Endpoint endpoint;
        long j;
        boolean coordinatesUnchanged;
        z = motionController.invalidated;
        if (z) {
            return false;
        }
        endpoint = motionController.endpoint;
        if (!Intrinsics.areEqual(endpoint.getConnectionKey(), motionPlan.getConnectionKey())) {
            return false;
        }
        long controllerGeneration = grblReadGateway.getControllerGeneration();
        j = motionController.preparedControllerGeneration;
        if (controllerGeneration != j) {
            return false;
        }
        coordinatesUnchanged = motionController.coordinatesUnchanged(motionPlan);
        return coordinatesUnchanged;
    }

    static final boolean invokeSuspend$lambda$5(MotionController motionController, MotionPlan motionPlan) {
        boolean z;
        MotionController.Endpoint endpoint;
        boolean coordinatesUnchanged;
        z = motionController.invalidated;
        if (z) {
            return false;
        }
        endpoint = motionController.endpoint;
        if (!Intrinsics.areEqual(endpoint.getConnectionKey(), motionPlan.getConnectionKey())) {
            return false;
        }
        coordinatesUnchanged = motionController.coordinatesUnchanged(motionPlan);
        return coordinatesUnchanged;
    }

    static final boolean invokeSuspend$lambda$8(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, WritePermitVerifier.VerifiedPlan verifiedPlan, MotionAuthority.Lease lease) {
        boolean z;
        MotionPlan motionPlan2;
        GrblReadGateway grblReadGateway2;
        MotionController.Endpoint endpoint;
        long j;
        boolean coordinatesUnchanged;
        z = motionController.invalidated;
        if (z) {
            return false;
        }
        motionPlan2 = motionController.candidate;
        if (motionPlan2 != motionPlan) {
            return false;
        }
        grblReadGateway2 = motionController.reader;
        if (grblReadGateway2 != grblReadGateway) {
            return false;
        }
        endpoint = motionController.endpoint;
        if (!Intrinsics.areEqual(endpoint.getConnectionKey(), motionPlan.getConnectionKey())) {
            return false;
        }
        long controllerGeneration = grblReadGateway.getControllerGeneration();
        j = motionController.preparedControllerGeneration;
        if (controllerGeneration != j) {
            return false;
        }
        coordinatesUnchanged = motionController.coordinatesUnchanged(motionPlan);
        if (coordinatesUnchanged) {
            return verifiedPlan.getPageScoped() || lease.getValid();
        }
        return false;
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$11", m455f = "MotionController.kt", m456i = {1, 1, 2, 2}, m457l = {381, 386, 389}, m458m = "invokeSuspend", m459n = {"remaining", "count", "remaining", "count"}, m460s = {"L$0", "I$0", "L$0", "I$0"})
    /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$11 */
    static final class C139411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionAuthority.Lease $authorization;
        final /* synthetic */ CompletableDeferred<Unit> $firstWritingAck;
        final /* synthetic */ MotionPlan $plan;

        /* renamed from: $r */
        final /* synthetic */ GrblReadGateway f335$r;
        final /* synthetic */ WritePermitVerifier.VerifiedPlan $verified;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C139411(CompletableDeferred<Unit> completableDeferred, MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionAuthority.Lease lease, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super C139411> continuation) {
            super(2, continuation);
            this.$firstWritingAck = completableDeferred;
            this.this$0 = motionController;
            this.$plan = motionPlan;
            this.f335$r = grblReadGateway;
            this.$authorization = lease;
            this.$verified = verifiedPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C139411(this.$firstWritingAck, this.this$0, this.$plan, this.f335$r, this.$authorization, this.$verified, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C139411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(5:21|(1:33)(1:25)|26|27|28) */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x00d1, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(15000, r13) != r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00b9, code lost:
        
            if (r5.reportProgress(r6, r7, r8, r9, r13) == r0) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00d3, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x003b, code lost:
        
            if (r13.$firstWritingAck.await(r13) == r0) goto L36;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00d1 -> B:15:0x003f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 218
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$startPrepared$1.C139411.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$acknowledge(MotionController motionController, CompletableDeferred<Unit> completableDeferred, MotionPlan motionPlan, int i) {
        motionController.setAcknowledged(i);
        if (completableDeferred == null || completableDeferred.isCompleted()) {
            return;
        }
        String str = motionPlan.getLines().get(i - 1);
        if (StringsKt.startsWith$default(str, "G0 ", false, 2, (Object) null) || StringsKt.startsWith$default(str, "G1 ", false, 2, (Object) null) || StringsKt.startsWith$default(str, "M4 ", false, 2, (Object) null)) {
            completableDeferred.complete(Unit.INSTANCE);
        }
    }

    static final Unit invokeSuspend$lambda$10(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, GrblStatus grblStatus) {
        CoroutineScope coroutineScope;
        coroutineScope = motionController.scope;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MotionController$startPrepared$1$12$1(motionController, motionPlan, grblReadGateway, grblStatus, null), 3, null);
        return Unit.INSTANCE;
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$13", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$13 */
    static final class C139513 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C139513(MotionController motionController, MotionPlan motionPlan, Continuation<? super C139513> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C139513(this.this$0, this.$plan, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C139513) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MotionJobStore motionJobStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                motionJobStore = this.this$0.store;
                MotionPlan motionPlan = this.$plan;
                motionJobStore.record(motionPlan, "DISPATCHING", 0, "即将连续发送第1–" + motionPlan.getLines().size() + "行；期间保存的确认数可能滞后，异常退出不得重发或续写");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static final String invokeSuspend$lambda$11(MotionController motionController) {
        List list;
        list = motionController.writingTimings;
        return CollectionsKt.joinToString$default(list, "；", null, null, 0, null, null, 62, null);
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15", m455f = "MotionController.kt", m456i = {2, 2, 2, 3, 4, 5, 6, 7, 7, 8, 8, 9}, m457l = {Videoio.CAP_PROP_XI_BINNING_PATTERN, 453, 457, 458, Videoio.CAP_PROP_XI_LIMIT_BANDWIDTH, Videoio.CAP_PROP_XI_OUTPUT_DATA_BIT_DEPTH, Videoio.CAP_PROP_XI_IMAGE_DATA_BIT_DEPTH, Videoio.CAP_PROP_XI_IMAGE_DATA_BIT_DEPTH, Videoio.CAP_PROP_XI_IMAGE_DATA_BIT_DEPTH, Videoio.CAP_PROP_XI_IS_COOLED}, m458m = "invokeSuspend", m459n = {"it", "index", "$i$a$-let-MotionController$startPrepared$1$15$6", "index", "index", "index", "index", "e", "index", "e", "index", "index"}, m460s = {"L$0", "I$0", "I$2", "I$0", "I$0", "I$0", "I$0", "L$0", "I$0", "L$0", "I$0", "I$0"})
    /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15 */
    static final class C139615 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ boolean $batchedDispatch;
        final /* synthetic */ boolean $continuousWriting;
        final /* synthetic */ CompletableDeferred<Unit> $firstWritingAck;
        final /* synthetic */ Ref.LongRef $lastCheckpoint;
        final /* synthetic */ Ref.IntRef $persistedAck;
        final /* synthetic */ MotionPlan $plan;
        final /* synthetic */ Ref.BooleanRef $queuedReturn;

        /* renamed from: $r */
        final /* synthetic */ GrblReadGateway f338$r;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C139615(boolean z, GrblReadGateway grblReadGateway, MotionController motionController, Ref.BooleanRef booleanRef, MotionPlan motionPlan, CoroutineScope coroutineScope, boolean z2, Ref.IntRef intRef, Ref.LongRef longRef, CompletableDeferred<Unit> completableDeferred, Continuation<? super C139615> continuation) {
            super(1, continuation);
            this.$continuousWriting = z;
            this.f338$r = grblReadGateway;
            this.this$0 = motionController;
            this.$queuedReturn = booleanRef;
            this.$plan = motionPlan;
            this.$$this$launch = coroutineScope;
            this.$batchedDispatch = z2;
            this.$persistedAck = intRef;
            this.$lastCheckpoint = longRef;
            this.$firstWritingAck = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C139615(this.$continuousWriting, this.f338$r, this.this$0, this.$queuedReturn, this.$plan, this.$$this$launch, this.$batchedDispatch, this.$persistedAck, this.$lastCheckpoint, this.$firstWritingAck, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C139615) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:103:0x00bc, code lost:
        
            if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(new com.example.xie.workbench.machine.MotionController$startPrepared$1.C139615.AnonymousClass2(r14.$plan, r14.$queuedReturn, r14.f338$r, r14.this$0, r14.$persistedAck, r14.$firstWritingAck, null), r14) == r1) goto L100;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x015b, code lost:
        
            if (r15 == r1) goto L100;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0173, code lost:
        
            if (r15 != r1) goto L63;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x019a, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.MotionController$startPrepared$1.C139615.AnonymousClass7(r14.this$0, r14.$plan, r5, null), r14) == r1) goto L100;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x01b0, code lost:
        
            if (r15 != r1) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0283, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.MotionController$startPrepared$1.C139615.AnonymousClass8(r14.this$0, r14.$plan, null), r14) != r1) goto L101;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x021c, code lost:
        
            if (com.example.xie.workbench.machine.GrblReadGateway.sendNext$default(r14.f338$r, r6, 0, r14, 2, null) != r1) goto L76;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x00e1, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.MotionController$startPrepared$1.C139615.AnonymousClass3(r14.this$0, r14.$plan, null), r14) == r1) goto L100;
         */
        /* JADX WARN: Removed duplicated region for block: B:10:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0232  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01e1  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x029b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0230 -> B:8:0x0298). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x025f -> B:8:0x0298). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0283 -> B:7:0x0286). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 698
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$startPrepared$1.C139615.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final String invokeSuspend$lambda$0() {
            return "GRBL缓存连续发送，最多120字节在途";
        }

        /* compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 4, 4}, m457l = {Videoio.CAP_PROP_XI_BPC, 447, Videoio.CAP_PROP_XI_WB_KG, Videoio.CAP_PROP_XI_WIDTH, Videoio.CAP_PROP_XI_WIDTH}, m458m = "invokeSuspend", m459n = {"$this$coroutineScope", "checkpoint", "stops", "stop", "$this$coroutineScope", "checkpoint", "stops", "stop", "$this$coroutineScope", "checkpoint", "stops", "$this$coroutineScope", "checkpoint", "$this$coroutineScope", "checkpoint"}, m460s = {"L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
        /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2, reason: invalid class name */
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CompletableDeferred<Unit> $firstWritingAck;
            final /* synthetic */ Ref.IntRef $persistedAck;
            final /* synthetic */ MotionPlan $plan;
            final /* synthetic */ Ref.BooleanRef $queuedReturn;

            /* renamed from: $r */
            final /* synthetic */ GrblReadGateway f339$r;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(MotionPlan motionPlan, Ref.BooleanRef booleanRef, GrblReadGateway grblReadGateway, MotionController motionController, Ref.IntRef intRef, CompletableDeferred<Unit> completableDeferred, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$plan = motionPlan;
                this.$queuedReturn = booleanRef;
                this.f339$r = grblReadGateway;
                this.this$0 = motionController;
                this.$persistedAck = intRef;
                this.$firstWritingAck = completableDeferred;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$plan, this.$queuedReturn, this.f339$r, this.this$0, this.$persistedAck, this.$firstWritingAck, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:22:0x01fa, code lost:
            
                if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.NonCancellable.INSTANCE, new com.example.xie.workbench.machine.MotionController$startPrepared$1.C139615.AnonymousClass2.AnonymousClass5(r3, null), r25) == r8) goto L62;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:32:0x00e0 A[Catch: all -> 0x0200, TryCatch #0 {all -> 0x0200, blocks: (B:18:0x0049, B:20:0x01c9, B:30:0x00da, B:32:0x00e0, B:36:0x013a, B:38:0x0148, B:43:0x017b, B:45:0x0181, B:62:0x00aa, B:63:0x00bd, B:65:0x00c3, B:68:0x00d0, B:73:0x00d4), top: B:2:0x0013 }] */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0148 A[Catch: all -> 0x0200, TryCatch #0 {all -> 0x0200, blocks: (B:18:0x0049, B:20:0x01c9, B:30:0x00da, B:32:0x00e0, B:36:0x013a, B:38:0x0148, B:43:0x017b, B:45:0x0181, B:62:0x00aa, B:63:0x00bd, B:65:0x00c3, B:68:0x00d0, B:73:0x00d4), top: B:2:0x0013 }] */
            /* JADX WARN: Removed duplicated region for block: B:42:0x017a  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0181 A[Catch: all -> 0x0200, TryCatch #0 {all -> 0x0200, blocks: (B:18:0x0049, B:20:0x01c9, B:30:0x00da, B:32:0x00e0, B:36:0x013a, B:38:0x0148, B:43:0x017b, B:45:0x0181, B:62:0x00aa, B:63:0x00bd, B:65:0x00c3, B:68:0x00d0, B:73:0x00d4), top: B:2:0x0013 }] */
            /* JADX WARN: Type inference failed for: r3v16, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r5v17, types: [java.util.List] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0173 -> B:29:0x0175). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r26) {
                /*
                    Method dump skipped, instructions count: 558
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController$startPrepared$1.C139615.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* compiled from: MotionController.kt */
            @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$1, reason: invalid class name */
            static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<MotionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn>, Object>, SuspendFunction {
                AnonymousClass1(Object obj) {
                    super(2, obj, MotionController.class, "claimQueuedStopReturn", "claimQueuedStopReturn(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(MotionPlan motionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn> continuation) {
                    Object claimQueuedStopReturn;
                    claimQueuedStopReturn = ((MotionController) this.receiver).claimQueuedStopReturn(motionPlan, continuation);
                    return claimQueuedStopReturn;
                }
            }

            /* compiled from: MotionController.kt */
            @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$2, reason: invalid class name and collision with other inner class name */
            static final /* synthetic */ class C21862 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
                final /* synthetic */ CompletableDeferred<Unit> $firstWritingAck;
                final /* synthetic */ MotionPlan $plan;
                final /* synthetic */ MotionController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C21862(MotionController motionController, CompletableDeferred<Unit> completableDeferred, MotionPlan motionPlan) {
                    super(1, Intrinsics.Kotlin.class, "acknowledge", "invokeSuspend$acknowledge(Lcom/example/xie/workbench/machine/MotionController;Lkotlinx/coroutines/CompletableDeferred;Lcom/example/xie/workbench/machine/MotionPlan;I)V", 0);
                    this.this$0 = motionController;
                    this.$firstWritingAck = completableDeferred;
                    this.$plan = motionPlan;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    MotionController$startPrepared$1.invokeSuspend$acknowledge(this.this$0, this.$firstWritingAck, this.$plan, i);
                }
            }

            /* compiled from: MotionController.kt */
            @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$3, reason: invalid class name */
            static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<MotionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn>, Object>, SuspendFunction {
                AnonymousClass3(Object obj) {
                    super(2, obj, MotionController.class, "claimQueuedStopReturn", "claimQueuedStopReturn(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(MotionPlan motionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn> continuation) {
                    Object claimQueuedStopReturn;
                    claimQueuedStopReturn = ((MotionController) this.receiver).claimQueuedStopReturn(motionPlan, continuation);
                    return claimQueuedStopReturn;
                }
            }

            /* compiled from: MotionController.kt */
            @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$4, reason: invalid class name */
            static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
                final /* synthetic */ CompletableDeferred<Unit> $firstWritingAck;
                final /* synthetic */ MotionPlan $plan;
                final /* synthetic */ MotionController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(MotionController motionController, CompletableDeferred<Unit> completableDeferred, MotionPlan motionPlan) {
                    super(1, Intrinsics.Kotlin.class, "acknowledge", "invokeSuspend$acknowledge(Lcom/example/xie/workbench/machine/MotionController;Lkotlinx/coroutines/CompletableDeferred;Lcom/example/xie/workbench/machine/MotionPlan;I)V", 0);
                    this.this$0 = motionController;
                    this.$firstWritingAck = completableDeferred;
                    this.$plan = motionPlan;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    invoke(num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(int i) {
                    MotionController$startPrepared$1.invokeSuspend$acknowledge(this.this$0, this.$firstWritingAck, this.$plan, i);
                }
            }

            /* compiled from: MotionController.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$5", m455f = "MotionController.kt", m456i = {}, m457l = {Videoio.CAP_PROP_XI_WIDTH}, m458m = "invokeSuspend", m459n = {}, m460s = {})
            /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$5, reason: invalid class name */
            static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Job $checkpoint;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(Job job, Continuation<? super AnonymousClass5> continuation) {
                    super(2, continuation);
                    this.$checkpoint = job;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass5(this.$checkpoint, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (JobKt.cancelAndJoin(this.$checkpoint, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }
        }

        /* compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$3", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$3, reason: invalid class name */
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionPlan $plan;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(MotionController motionController, MotionPlan motionPlan, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$plan, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MotionJobStore motionJobStore;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    motionJobStore = this.this$0.store;
                    motionJobStore.record(this.$plan, "SENDING", this.this$0.getAcknowledged(), "全部指令已接收，等待实际运动完成；异常退出不得重发或续写");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$7", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$7, reason: invalid class name */
        static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $index;
            final /* synthetic */ MotionPlan $plan;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(MotionController motionController, MotionPlan motionPlan, int i, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
                this.$index = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass7(this.this$0, this.$plan, this.$index, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MotionJobStore motionJobStore;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                motionJobStore = this.this$0.store;
                motionJobStore.record(this.$plan, "DISPATCHING", this.this$0.getAcknowledged(), "即将发送第" + (this.$index + 1) + "行；异常退出不得自动重发");
                return Unit.INSTANCE;
            }
        }

        /* compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$8", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$8, reason: invalid class name */
        static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionPlan $plan;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass8(MotionController motionController, MotionPlan motionPlan, Continuation<? super AnonymousClass8> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass8(this.this$0, this.$plan, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MotionJobStore motionJobStore;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    motionJobStore = this.this$0.store;
                    motionJobStore.record(this.$plan, "SENDING", this.this$0.getAcknowledged(), "控制器已接收" + this.this$0.getAcknowledged() + "行，不等于运动完成；后续指令可能已发送，异常退出不得重发或续写");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    static final boolean invokeSuspend$lambda$12(MotionController motionController, MotionPlan motionPlan) {
        boolean z;
        MotionController.Endpoint endpoint;
        z = motionController.recoveryAllowed;
        if (!z) {
            return false;
        }
        endpoint = motionController.endpoint;
        return Intrinsics.areEqual(endpoint.getConnectionKey(), motionPlan.getConnectionKey());
    }

    static final Unit invokeSuspend$lambda$14(MotionController motionController, final String str) {
        SessionLog sessionLog;
        sessionLog = motionController.sessionLog;
        if (sessionLog != null) {
            sessionLog.recordDiagnostic$app("位置不符", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$startPrepared$1$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MotionController$startPrepared$1.invokeSuspend$lambda$14$lambda$13(str);
                }
            });
        }
        return Unit.INSTANCE;
    }

    static final String invokeSuspend$lambda$16(MotionController motionController) {
        return "全部" + motionController.getAcknowledged() + "条指令已确认，仅查询机器是否完成";
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$21", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$21 */
    static final class C139921 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C139921(MotionController motionController, MotionPlan motionPlan, Continuation<? super C139921> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C139921(this.this$0, this.$plan, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C139921) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MotionJobStore motionJobStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            motionJobStore = this.this$0.store;
            motionJobStore.record(this.$plan, "COMPLETED", this.this$0.getAcknowledged(), "全部输入边界已确认且控制器两次确认Idle/最终位置；仍需检查纸面");
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$24", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$24 */
    static final class C140024 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {

        /* renamed from: $e */
        final /* synthetic */ Exception f340$e;
        final /* synthetic */ MotionPlan $plan;
        final /* synthetic */ MotionPlan $recovery;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C140024(MotionController motionController, MotionPlan motionPlan, MotionPlan motionPlan2, Exception exc, Continuation<? super C140024> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
            this.$recovery = motionPlan2;
            this.f340$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C140024 c140024 = new C140024(this.this$0, this.$plan, this.$recovery, this.f340$e, continuation);
            c140024.L$0 = obj;
            return c140024;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
            return ((C140024) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object m8696constructorimpl;
            GrblReadGateway grblReadGateway;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionController motionController = this.this$0;
            MotionPlan motionPlan = this.$plan;
            MotionPlan motionPlan2 = this.$recovery;
            Exception exc = this.f340$e;
            try {
                Result.Companion companion = Result.INSTANCE;
                motionController.rerecordInterruptedReturn(motionPlan, motionPlan2, exc);
                Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            MotionController motionController2 = this.this$0;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                grblReadGateway = motionController2.reader;
                m8696constructorimpl = Result.m8696constructorimpl(grblReadGateway != null ? Boxing.boxBoolean(grblReadGateway.abort()) : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th2));
            }
            return Result.m8695boximpl(m8696constructorimpl);
        }
    }

    /* compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$25", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    /* renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$25 */
    static final class C140125 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {

        /* renamed from: $e */
        final /* synthetic */ Exception f341$e;
        final /* synthetic */ MotionPlan $plan;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C140125(MotionController motionController, MotionPlan motionPlan, Exception exc, Continuation<? super C140125> continuation) {
            super(2, continuation);
            this.this$0 = motionController;
            this.$plan = motionPlan;
            this.f341$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C140125 c140125 = new C140125(this.this$0, this.$plan, this.f341$e, continuation);
            c140125.L$0 = obj;
            return c140125;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((C140125) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object m8696constructorimpl;
            MotionJobStore motionJobStore;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionController motionController = this.this$0;
            MotionPlan motionPlan = this.$plan;
            Exception exc = this.f341$e;
            try {
                Result.Companion companion = Result.INSTANCE;
                motionJobStore = motionController.store;
                String message = exc.getMessage();
                if (message == null) {
                    message = "许可未通过";
                }
                motionJobStore.record(motionPlan, "DENIED", 0, message);
                m8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m8695boximpl(m8696constructorimpl);
        }
    }
}
