package com.example.xie.workbench.machine;

import androidx.compose.animation.core.AnimationKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import androidx.core.view.PointerIconCompat;
import com.example.xie.workbench.ModePreferences;
import com.example.xie.workbench.SessionLog;
import com.example.xie.workbench.SessionLogKt;
import com.example.xie.workbench.auth.AuthorizationFailure;
import com.example.xie.workbench.writing.NotePenColor;
import com.google.android.gms.common.Scopes;
import com.google.zxing.pdf417.PDF417Common;
import com.tom_roush.pdfbox.contentstream.operator.OperatorName;
import com.tom_roush.pdfbox.pdmodel.common.PDPageLabelRange;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutKt;
import org.bouncycastle.asn1.BERTags;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.i18n.MessageBundle;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: MotionController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000Ö\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u0000 ÿ\u00022\u00020\u0001:\u0010ø\u0002ù\u0002ú\u0002û\u0002ü\u0002ý\u0002þ\u0002ÿ\u0002B\u008b\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020+H\u0002J\u0007\u0010\u0091\u0001\u001a\u00020\u0010J\t\u0010\u008c\u0002\u001a\u00020\u0010H\u0002J\u0010\u0010\u008d\u0002\u001a\u00020\u00102\u0007\u0010\u008e\u0002\u001a\u00020;J\u0018\u0010\u008f\u0002\u001a\u00020\u00102\u0007\u0010\u0090\u0002\u001a\u00020\u0014H\u0000¢\u0006\u0003\b\u0091\u0002J\"\u0010\u0092\u0002\u001a\u00020\u00102\u0007\u0010\u0093\u0002\u001a\u00020Z2\b\u0010\u0094\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0003\b\u0096\u0002J\u0007\u0010\u0097\u0002\u001a\u00020\u0010J\u0014\u0010\u0097\u0002\u001a\u00020\u00102\t\u0010\u0093\u0002\u001a\u0004\u0018\u00010ZH\u0002J\u0007\u0010\u0098\u0002\u001a\u00020\u0010J\u0007\u0010\u0099\u0002\u001a\u00020\u0010J\u0007\u0010\u009a\u0002\u001a\u00020\u0010J \u0010\u009b\u0002\u001a\u000f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020W0\u009c\u0002H\u0080@¢\u0006\u0006\b\u009d\u0002\u0010\u009e\u0002J\"\u0010\u009f\u0002\u001a\u00020\u00102\u0007\u0010\u0093\u0002\u001a\u00020Z2\b\u0010\u0094\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0003\b \u0002J\"\u0010¡\u0002\u001a\u00020\u00102\u0007\u0010\u0093\u0002\u001a\u00020Z2\b\u0010\u0094\u0002\u001a\u00030\u0095\u0002H\u0000¢\u0006\u0003\b¢\u0002J3\u0010£\u0002\u001a\u00020\u00102\u0007\u0010\u0093\u0002\u001a\u00020Z2\f\b\u0002\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0095\u00022\u000b\b\u0002\u0010¤\u0002\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0003\b¥\u0002J\u0007\u0010¦\u0002\u001a\u00020\u0010J\u0007\u0010§\u0002\u001a\u00020\u0010J\u0012\u0010¨\u0002\u001a\u00020\u00102\u0007\u0010©\u0002\u001a\u00020 H\u0002J?\u0010ª\u0002\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010î\u0001\u0012\u0004\u0012\u00020W0\u009c\u00022\u0007\u0010©\u0002\u001a\u00020 2\b\u0010«\u0002\u001a\u00030é\u00012\n\u0010¬\u0002\u001a\u0005\u0018\u00010ì\u0001H\u0082@¢\u0006\u0003\u0010\u00ad\u0002Jj\u0010®\u0002\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010î\u0001\u0012\u0004\u0012\u00020W0\u009c\u00022\u0007\u0010©\u0002\u001a\u00020 2\b\u0010«\u0002\u001a\u00030é\u00012\n\u0010¬\u0002\u001a\u0005\u0018\u00010ì\u00012\u000b\b\u0002\u0010¯\u0002\u001a\u0004\u0018\u00010 2\u001c\b\u0002\u0010°\u0002\u001a\u0015\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010î\u00010²\u0002\u0018\u00010±\u0002H\u0082@¢\u0006\u0003\u0010³\u0002JP\u0010´\u0002\u001a\u00020\u00102\u0007\u0010©\u0002\u001a\u00020 2\b\u0010«\u0002\u001a\u00030é\u00012\n\u0010¬\u0002\u001a\u0005\u0018\u00010ì\u00012\u001f\u0010µ\u0002\u001a\u001a\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00100·\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010¶\u0002H\u0082@¢\u0006\u0003\u0010¸\u0002J\u0012\u0010¹\u0002\u001a\u00020\u001d2\u0007\u0010©\u0002\u001a\u00020 H\u0002J\u0012\u0010º\u0002\u001a\u00020\u001d2\u0007\u0010©\u0002\u001a\u00020 H\u0002J,\u0010»\u0002\u001a\u00020\u00102\u0007\u0010©\u0002\u001a\u00020 2\u0007\u0010¼\u0002\u001a\u00020+2\b\u0010½\u0002\u001a\u00030\u009d\u0001H\u0082@¢\u0006\u0003\u0010¾\u0002Jk\u0010¿\u0002\u001a\u00020W2\b\u0010«\u0002\u001a\u00030é\u00012\t\b\u0002\u0010À\u0002\u001a\u00020\u00162\t\b\u0002\u0010Á\u0002\u001a\u00020\u001d2\t\b\u0002\u0010Â\u0002\u001a\u00020\u001d2\u000b\b\u0002\u0010Ã\u0002\u001a\u0004\u0018\u00010\u001d2\t\b\u0002\u0010Ä\u0002\u001a\u00020\u001d2\t\b\u0002\u0010Å\u0002\u001a\u00020\u001d2\u000b\b\u0002\u0010¯\u0002\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0003\u0010Æ\u0002J#\u0010Ç\u0002\u001a\u00020W2\b\u0010«\u0002\u001a\u00030é\u00012\u0007\u0010È\u0002\u001a\u00020'H\u0082@¢\u0006\u0003\u0010É\u0002J\u0013\u0010Ê\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u0001H\u0002J\u001d\u0010Ë\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u00012\b\u0010Ì\u0002\u001a\u00030\u0082\u0002H\u0002J\u001a\u0010Í\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u0001H\u0082@¢\u0006\u0003\u0010Î\u0002J-\u0010Ï\u0002\u001a\u00020\u00102\u0007\u0010©\u0002\u001a\u00020 2\b\u0010«\u0002\u001a\u00030é\u00012\b\u0010Ð\u0002\u001a\u00030Ñ\u0002H\u0082@¢\u0006\u0003\u0010Ò\u0002J\u0007\u0010Ó\u0002\u001a\u00020\u0010J\u0007\u0010Ô\u0002\u001a\u00020\u0010J\u0007\u0010Õ\u0002\u001a\u00020\u0010J%\u0010Ö\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u00012\u0007\u0010×\u0002\u001a\u00020 2\u0007\u0010Ø\u0002\u001a\u00020WH\u0002J\u001c\u0010Ù\u0002\u001a\u0005\u0018\u00010Ú\u00022\u0007\u0010×\u0002\u001a\u00020 H\u0082@¢\u0006\u0003\u0010Û\u0002J*\u0010Ü\u0002\u001a\u00020\u00102\u0007\u0010×\u0002\u001a\u00020 2\u0007\u0010Ý\u0002\u001a\u00020 2\r\u0010Þ\u0002\u001a\b0ß\u0002j\u0003`à\u0002H\u0002JC\u0010á\u0002\u001a\u00020\u00102\n\u0010«\u0002\u001a\u0005\u0018\u00010é\u00012\u0007\u0010×\u0002\u001a\u00020 2\u0007\u0010Ý\u0002\u001a\u00020 2\u0013\b\u0002\u0010Þ\u0002\u001a\f\u0018\u00010ß\u0002j\u0005\u0018\u0001`à\u0002H\u0082@¢\u0006\u0003\u0010â\u0002J(\u0010ã\u0002\u001a\u00020\u00102\t\b\u0002\u0010ä\u0002\u001a\u00020+2\t\b\u0002\u0010å\u0002\u001a\u00020\u001d2\t\b\u0002\u0010æ\u0002\u001a\u00020\u001dJH\u0010ç\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u00012\u0007\u0010×\u0002\u001a\u00020 2\u000b\b\u0002\u0010è\u0002\u001a\u0004\u0018\u00010$2\u0016\b\u0002\u0010é\u0002\u001a\u000f\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u00100¶\u0002H\u0082@¢\u0006\u0003\u0010ê\u0002J2\u0010ë\u0002\u001a\u00020\u00102\b\u0010«\u0002\u001a\u00030é\u00012\u0007\u0010Ý\u0002\u001a\u00020 2\r\u0010ì\u0002\u001a\b\u0012\u0004\u0012\u00020\u001d0\rH\u0082@¢\u0006\u0003\u0010í\u0002J\u000f\u0010î\u0002\u001a\u00020\u0010H\u0000¢\u0006\u0003\bï\u0002J\u0018\u0010ð\u0002\u001a\u00020\u00102\u0007\u0010ä\u0002\u001a\u00020+H\u0000¢\u0006\u0003\bñ\u0002J!\u0010ò\u0002\u001a\u00020\u00102\t\b\u0002\u0010ó\u0002\u001a\u00020+2\u000b\b\u0002\u0010ô\u0002\u001a\u0004\u0018\u00010+H\u0002J\u001d\u0010õ\u0002\u001a\u00020\u00102\u0007\u0010ä\u0002\u001a\u00020+2\t\b\u0002\u0010ö\u0002\u001a\u00020\u001dH\u0002J\t\u0010÷\u0002\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010.\u001aB\u0012\f\u0012\n 0*\u0004\u0018\u00010+0+\u0012\f\u0012\n 0*\u0004\u0018\u00010+0+ 0* \u0012\f\u0012\n 0*\u0004\u0018\u00010+0+\u0012\f\u0012\n 0*\u0004\u0018\u00010+0+\u0018\u0001010/X\u0082\u0004¢\u0006\u0002\n\u0000R+\u00104\u001a\u0002032\u0006\u00102\u001a\u0002038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b5\u00106\"\u0004\b7\u00108R/\u0010<\u001a\u0004\u0018\u00010;2\b\u00102\u001a\u0004\u0018\u00010;8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0013\u0010C\u001a\u0004\u0018\u00010;8F¢\u0006\u0006\u001a\u0004\bD\u0010>R+\u0010E\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010B\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR+\u0010K\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bN\u0010B\u001a\u0004\bL\u0010G\"\u0004\bM\u0010IR/\u0010P\u001a\u0004\u0018\u00010O2\b\u00102\u001a\u0004\u0018\u00010O8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010B\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0010\u0010V\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010[\u001a\u0004\u0018\u00010Z2\b\u00102\u001a\u0004\u0018\u00010Z8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010B\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0013\u0010a\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\bb\u0010cR+\u0010d\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bg\u0010B\u001a\u0004\be\u0010G\"\u0004\bf\u0010IR+\u0010h\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bk\u0010B\u001a\u0004\bi\u0010G\"\u0004\bj\u0010IR\u0011\u0010l\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bm\u0010GR\u0011\u0010n\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bn\u0010GR\u0011\u0010o\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\bp\u0010cR\u0011\u0010q\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\br\u0010GR\u0011\u0010s\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bt\u0010GR\u0011\u0010u\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bv\u0010GR\u0011\u0010w\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bx\u0010GR\u0011\u0010y\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bz\u0010GR\u0011\u0010{\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b|\u0010GR,\u0010}\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0013\n\u0005\b\u0080\u0001\u0010B\u001a\u0004\b~\u0010G\"\u0004\b\u007f\u0010IR0\u0010\u0081\u0001\u001a\u00020+2\u0006\u00102\u001a\u00020+8F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0085\u0001\u0010B\u001a\u0005\b\u0082\u0001\u0010c\"\u0006\b\u0083\u0001\u0010\u0084\u0001R0\u0010\u0086\u0001\u001a\u00020+2\u0006\u00102\u001a\u00020+8F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0089\u0001\u0010:\u001a\u0005\b\u0087\u0001\u0010c\"\u0006\b\u0088\u0001\u0010\u0084\u0001R7\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00012\t\u00102\u001a\u0005\u0018\u00010\u008a\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0090\u0001\u0010B\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R7\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00012\t\u00102\u001a\u0005\u0018\u00010\u0092\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b\u0098\u0001\u0010B\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u009a\u00018F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R4\u0010\u009e\u0001\u001a\u00030\u009d\u00012\u0007\u00102\u001a\u00030\u009d\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R4\u0010¥\u0001\u001a\u00030\u009d\u00012\u0007\u00102\u001a\u00030\u009d\u00018F@BX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b¨\u0001\u0010¤\u0001\u001a\u0006\b¦\u0001\u0010 \u0001\"\u0006\b§\u0001\u0010¢\u0001RA\u0010ª\u0001\u001a\n\u0012\u0005\u0012\u00030©\u00010\u009a\u00012\u000e\u00102\u001a\n\u0012\u0005\u0012\u00030©\u00010\u009a\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\b®\u0001\u0010B\u001a\u0006\b«\u0001\u0010\u009c\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R\u0013\u0010¯\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b°\u0001\u0010GR\u0013\u0010±\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b²\u0001\u0010GR\u0013\u0010³\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b´\u0001\u0010GR\u0013\u0010µ\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010GR\u0013\u0010·\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010GR\u0016\u0010¹\u0001\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010GR\u0010\u0010»\u0001\u001a\u00030¼\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010½\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010GR\u0013\u0010¿\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010GR\u0013\u0010Á\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010GR\u0018\u0010Ã\u0001\u001a\u0004\u0018\u00010+8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010cR\u000f\u0010Å\u0001\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Æ\u0001\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010GR\u0013\u0010È\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010GR\u0013\u0010Ê\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bË\u0001\u0010cR\u0013\u0010Ì\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010GR\u0013\u0010Î\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010GR\u0013\u0010Ð\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÑ\u0001\u0010GR\u0015\u0010Ò\u0001\u001a\u00030Ó\u00018F¢\u0006\b\u001a\u0006\bÔ\u0001\u0010Õ\u0001R\u0013\u0010Ö\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\b×\u0001\u0010cR\u0013\u0010Ø\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÙ\u0001\u0010GR\u0013\u0010Ú\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÛ\u0001\u0010GR\u0013\u0010Ü\u0001\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010GR\u0013\u0010Þ\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bß\u0001\u0010cR\u0013\u0010à\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bá\u0001\u0010cR\u0013\u0010â\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bã\u0001\u0010cR\u0013\u0010ä\u0001\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\bå\u0001\u0010cR\u0011\u0010æ\u0001\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ç\u0001\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010è\u0001\u001a\u0005\u0018\u00010é\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010ê\u0001\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010ë\u0001\u001a\u0005\u0018\u00010ì\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010í\u0001\u001a\u0005\u0018\u00010î\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ï\u0001\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010ð\u0001\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010ñ\u0001\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\bô\u0001\u0010B\u001a\u0005\bò\u0001\u0010G\"\u0005\bó\u0001\u0010IR/\u0010õ\u0001\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\bø\u0001\u0010B\u001a\u0005\bö\u0001\u0010G\"\u0005\b÷\u0001\u0010IR/\u0010ù\u0001\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\bü\u0001\u0010B\u001a\u0005\bú\u0001\u0010G\"\u0005\bû\u0001\u0010IR/\u0010ý\u0001\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0015\n\u0005\b\u0080\u0002\u0010B\u001a\u0005\bþ\u0001\u0010G\"\u0005\bÿ\u0001\u0010IR\u0012\u0010\u0081\u0002\u001a\u0005\u0018\u00010\u0082\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0083\u0002\u001a\u0005\u0018\u00010\u0084\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0085\u0002\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b\u0085\u0002\u0010GR\u0013\u0010\u0086\u0002\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b\u0086\u0002\u0010GR\u0013\u0010\u0087\u0002\u001a\u00020\u001d8F¢\u0006\u0007\u001a\u0005\b\u0087\u0002\u0010GR\u0013\u0010\u0088\u0002\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\b\u0089\u0002\u0010cR\u0013\u0010\u008a\u0002\u001a\u00020+8F¢\u0006\u0007\u001a\u0005\b\u008b\u0002\u0010c¨\u0006\u0080\u0003"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "store", "Lcom/example/xie/workbench/machine/MotionJobStore;", "authority", "Lcom/example/xie/workbench/machine/MotionAuthority;", "endpoint", "Lcom/example/xie/workbench/machine/MotionController$Endpoint;", "sessionLog", "Lcom/example/xie/workbench/SessionLog;", "completionOptions", "Lkotlin/Function0;", "Lcom/example/xie/workbench/machine/MotionController$CompletionOptions;", "playCompletionSound", "", "coordinates", "Lcom/example/xie/workbench/machine/CoordinateConfig;", "speedSettings", "Lcom/example/xie/workbench/machine/MotionSettings;", "modeSettings", "Lcom/example/xie/workbench/ModePreferences;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/example/xie/workbench/machine/MotionJobStore;Lcom/example/xie/workbench/machine/MotionAuthority;Lcom/example/xie/workbench/machine/MotionController$Endpoint;Lcom/example/xie/workbench/SessionLog;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "preparedCompletion", "writingOrigin", "Lcom/example/xie/workbench/machine/MotionController$WritingOrigin;", "startNextAtCurrentPosition", "", "recoveryAllowed", "preparingStopPlan", "Lcom/example/xie/workbench/machine/MotionPlan;", "preparingStop", "Lkotlinx/coroutines/Job;", "preparedStopReturn", "Lcom/example/xie/workbench/machine/MotionController$PreparedStopReturn;", "dispatchedStopReturn", "stopRequestedAt", "", "writingRequestedAt", "writingTimings", "", "", "recordWritingTiming", "stage", "diagnosticContext", "", "kotlin.jvm.PlatformType", "", "<set-?>", "Lcom/example/xie/workbench/machine/MotionController$Phase;", "phase", "getPhase", "()Lcom/example/xie/workbench/machine/MotionController$Phase;", "setPhase", "(Lcom/example/xie/workbench/machine/MotionController$Phase;)V", "phase$delegate", "Lkotlin/properties/ReadWriteProperty;", "Lcom/example/xie/workbench/machine/MachineSafety;", "configuredSafety", "getConfiguredSafety", "()Lcom/example/xie/workbench/machine/MachineSafety;", "setConfiguredSafety", "(Lcom/example/xie/workbench/machine/MachineSafety;)V", "configuredSafety$delegate", "Landroidx/compose/runtime/MutableState;", "safety", "getSafety", "configuring", "getConfiguring", "()Z", "setConfiguring", "(Z)V", "configuring$delegate", "manualConfirmation", "getManualConfirmation", "setManualConfirmation", "manualConfirmation$delegate", "Lcom/example/xie/workbench/machine/ManualMotionSession;", "manualSession", "getManualSession", "()Lcom/example/xie/workbench/machine/ManualMotionSession;", "setManualSession", "(Lcom/example/xie/workbench/machine/ManualMotionSession;)V", "manualSession$delegate", "pendingManualFrame", "Lcom/example/xie/workbench/machine/MachineFrame;", "pendingManualConnection", "pendingManualSettings", "Lcom/example/xie/workbench/machine/MotionRequest;", "pendingManualRequest", "getPendingManualRequest", "()Lcom/example/xie/workbench/machine/MotionRequest;", "setPendingManualRequest", "(Lcom/example/xie/workbench/machine/MotionRequest;)V", "pendingManualRequest$delegate", "pendingManualActionTitle", "getPendingManualActionTitle", "()Ljava/lang/String;", "lastWasManual", "getLastWasManual", "setLastWasManual", "lastWasManual$delegate", "lastWasTrial", "getLastWasTrial", "setLastWasTrial", "lastWasTrial$delegate", "manualMode", "getManualMode", "isManualAction", "statusTypeLabel", "getStatusTypeLabel", "canEnableManual", "getCanEnableManual", "needsManualSetup", "getNeedsManualSetup", "canStartManualControl", "getCanStartManualControl", "canRequestJog", "getCanRequestJog", "canRequestPenUp", "getCanRequestPenUp", "canRequestPenDown", "getCanRequestPenDown", "confirmation", "getConfirmation", "setConfirmation", "confirmation$delegate", MessageBundle.TITLE_ENTRY, "getTitle", "setTitle", "(Ljava/lang/String;)V", "title$delegate", "message", "getMessage", "setMessage", "message$delegate", "Lcom/example/xie/workbench/machine/MotionController$ResultNotice;", "resultNotice", "getResultNotice", "()Lcom/example/xie/workbench/machine/MotionController$ResultNotice;", "setResultNotice", "(Lcom/example/xie/workbench/machine/MotionController$ResultNotice;)V", "resultNotice$delegate", "dismissResultNotice", "Lcom/example/xie/workbench/writing/NotePenColor;", "penChange", "getPenChange", "()Lcom/example/xie/workbench/writing/NotePenColor;", "setPenChange", "(Lcom/example/xie/workbench/writing/NotePenColor;)V", "penChange$delegate", "penOrder", "", "getPenOrder", "()Ljava/util/List;", "", "acknowledged", "getAcknowledged", "()I", "setAcknowledged", "(I)V", "acknowledged$delegate", "Landroidx/compose/runtime/MutableIntState;", "total", "getTotal", "setTotal", "total$delegate", "Lcom/example/xie/workbench/machine/MotionRecord;", "history", "getHistory", "setHistory", "(Ljava/util/List;)V", "history$delegate", "available", "getAvailable", "canTrialWrite", "getCanTrialWrite", "canStartTrialWrite", "getCanStartTrialWrite", "canStartWriting", "getCanStartWriting", "canCoordinateMotion", "getCanCoordinateMotion", "executing", "getExecuting$app", "interruptedTasks", "Lcom/example/xie/workbench/machine/InterruptedTaskFinalizer;", "busy", "getBusy", "canPause", "getCanPause", "canResume", "getCanResume", "activeJobId", "getActiveJobId$app", "backgroundTaskAllowed", "canKeepRunningInBackground", "getCanKeepRunningInBackground$app", "canRunInBackground", "getCanRunInBackground", "pauseActionLabel", "getPauseActionLabel", "canStop", "getCanStop", "canTestPath", "getCanTestPath", "canWritePage", "getCanWritePage", "writingStep", "Lcom/example/xie/workbench/machine/MotionController$WritingStep;", "getWritingStep", "()Lcom/example/xie/workbench/machine/MotionController$WritingStep;", "writingHint", "getWritingHint", "manualPenRaised", "getManualPenRaised", "canJog", "getCanJog", "canLowerPen", "getCanLowerPen", "phaseLabel", "getPhaseLabel", "brief", "getBrief", ErrorBundle.DETAIL_ENTRY, "getDetails", "checklist", "getChecklist", "candidate", "preparedControllerGeneration", "reader", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "operation", "lease", "Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "permit", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "pausedRequested", "invalidated", "completedJog", "getCompletedJog", "setCompletedJog", "completedJog$delegate", "completedPen", "getCompletedPen", "setCompletedPen", "completedPen$delegate", "completedPenUp", "getCompletedPenUp", "setCompletedPenUp", "completedPenUp$delegate", "completedPath", "getCompletedPath", "setCompletedPath", "completedPath$delegate", "lastStatus", "Lcom/example/xie/workbench/machine/GrblStatus;", "kind", "Lcom/example/xie/workbench/machine/MotionRequest$Kind;", "isTrialConfirmation", "isWritingConfirmation", "isLaserConfirmation", "laserPowerDescription", "getLaserPowerDescription", "coordinateDescription", "getCoordinateDescription", "resetStages", "configure", "value", "settingsChanged", "settings", "settingsChanged$app", "requestManualMotion", "request", Scopes.PROFILE, "Lcom/example/xie/workbench/machine/WritingProfile;", "requestManualMotion$app", "prepareManualSetup", "dismissManualSetup", "confirmManualSetup", "endManual", "captureWritingAreaPoint", "Lkotlin/Pair;", "captureWritingAreaPoint$app", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWriting", "startWriting$app", "prepareCoordinateMotion", "prepareCoordinateMotion$app", "prepare", "modeOverride", "prepare$app", "dismiss", "confirm", "startPrepared", "plan", "authorizeAfterEndingOldPage", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionAuthority$Lease;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorizeAndCheck", "stoppedParent", "preparedRequest", "Lkotlinx/coroutines/Deferred;", "Lkotlin/Result;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionAuthority$Lease;Lcom/example/xie/workbench/machine/MotionPlan;Lkotlinx/coroutines/Deferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withPermitRenewal", "send", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionAuthority$Lease;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coordinatesUnchanged", "taskStillValid", "publishPageResult", "outcome", "count", "(Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preflight", "mode", "reuseFirmware", "synchronizeModal", "expectedReportInches", "reuseManualInspection", "reuseConfiguration", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/ModePreferences;ZZLjava/lang/Boolean;ZZLcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readCurrentFrame", "controllerGeneration", "(Lcom/example/xie/workbench/machine/GrblReadGateway;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmResumed", "updateMotionStatus", NotificationCompat.CATEGORY_STATUS, "awaitResume", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitPenChange", "stop", "Lcom/example/xie/workbench/machine/PenColorStop;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/PenColorStop;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pause", "resume", "stopWriting", "prepareStopReturn", "parent", "frame", "claimQueuedStopReturn", "Lcom/example/xie/workbench/machine/GrblReadGateway$QueuedStopReturn;", "(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rerecordInterruptedReturn", "recovery", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "completeQueuedStop", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionPlan;Ljava/lang/Exception;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "abort", "reason", "recoverWriting", "userRequested", "finishStoppedWriting", "prepared", "timed", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionController$PreparedStopReturn;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeStopReturn", "valid", "(Lcom/example/xie/workbench/machine/GrblReadGateway;Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishInterruptedTasks", "finishInterruptedTasks$app", "disconnected", "disconnected$app", "recordFailureContext", "atPhase", "communication", "failBeforeSend", "closeConnection", "reloadHistory", "CompletionOptions", "WritingOrigin", "PreparedStopReturn", "Endpoint", "Phase", "ResultNotice", "WritingStep", "Companion", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class MotionController {
    public static final String DIAGNOSTIC_VERSION = "20260927.2";

    /* JADX INFO: renamed from: acknowledged$delegate, reason: from kotlin metadata */
    private final MutableIntState acknowledged;
    private final MotionAuthority authority;
    private boolean backgroundTaskAllowed;
    private MotionPlan candidate;

    /* JADX INFO: renamed from: completedJog$delegate, reason: from kotlin metadata */
    private final MutableState completedJog;

    /* JADX INFO: renamed from: completedPath$delegate, reason: from kotlin metadata */
    private final MutableState completedPath;

    /* JADX INFO: renamed from: completedPen$delegate, reason: from kotlin metadata */
    private final MutableState completedPen;

    /* JADX INFO: renamed from: completedPenUp$delegate, reason: from kotlin metadata */
    private final MutableState completedPenUp;
    private final Function0<CompletionOptions> completionOptions;

    /* JADX INFO: renamed from: configuredSafety$delegate, reason: from kotlin metadata */
    private final MutableState configuredSafety;

    /* JADX INFO: renamed from: configuring$delegate, reason: from kotlin metadata */
    private final MutableState configuring;

    /* JADX INFO: renamed from: confirmation$delegate, reason: from kotlin metadata */
    private final MutableState confirmation;
    private final Function0<CoordinateConfig> coordinates;
    private final Map<String, String> diagnosticContext;
    private MotionPlan dispatchedStopReturn;
    private final Endpoint endpoint;

    /* JADX INFO: renamed from: history$delegate, reason: from kotlin metadata */
    private final MutableState history;
    private final InterruptedTaskFinalizer interruptedTasks;
    private volatile boolean invalidated;
    private MotionRequest.Kind kind;
    private GrblStatus lastStatus;

    /* JADX INFO: renamed from: lastWasManual$delegate, reason: from kotlin metadata */
    private final MutableState lastWasManual;

    /* JADX INFO: renamed from: lastWasTrial$delegate, reason: from kotlin metadata */
    private final MutableState lastWasTrial;
    private MotionAuthority.Lease lease;

    /* JADX INFO: renamed from: manualConfirmation$delegate, reason: from kotlin metadata */
    private final MutableState manualConfirmation;

    /* JADX INFO: renamed from: manualSession$delegate, reason: from kotlin metadata */
    private final MutableState manualSession;

    /* JADX INFO: renamed from: message$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty message;
    private final Function0<ModePreferences> modeSettings;
    private Job operation;
    private volatile boolean pausedRequested;

    /* JADX INFO: renamed from: penChange$delegate, reason: from kotlin metadata */
    private final MutableState penChange;
    private String pendingManualConnection;
    private MachineFrame pendingManualFrame;

    /* JADX INFO: renamed from: pendingManualRequest$delegate, reason: from kotlin metadata */
    private final MutableState pendingManualRequest;
    private MotionSettings pendingManualSettings;
    private WritePermitVerifier.VerifiedPlan permit;

    /* JADX INFO: renamed from: phase$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty phase;
    private final Function0<Unit> playCompletionSound;
    private CompletionOptions preparedCompletion;
    private long preparedControllerGeneration;
    private PreparedStopReturn preparedStopReturn;
    private Job preparingStop;
    private MotionPlan preparingStopPlan;
    private GrblReadGateway reader;
    private volatile boolean recoveryAllowed;

    /* JADX INFO: renamed from: resultNotice$delegate, reason: from kotlin metadata */
    private final MutableState resultNotice;
    private final CoroutineScope scope;
    private final SessionLog sessionLog;
    private final Function0<MotionSettings> speedSettings;
    private boolean startNextAtCurrentPosition;
    private long stopRequestedAt;
    private final MotionJobStore store;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final MutableState title;

    /* JADX INFO: renamed from: total$delegate, reason: from kotlin metadata */
    private final MutableIntState total;
    private WritingOrigin writingOrigin;
    private long writingRequestedAt;
    private final List<String> writingTimings;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MotionController.class, "phase", "getPhase()Lcom/example/xie/workbench/machine/MotionController$Phase;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(MotionController.class, "message", "getMessage()Ljava/lang/String;", 0))};
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "PREPARING", "READY", "AUTHORIZING", "SENDING", "PAUSING", "PAUSED", "RESUMING", "STOPPING", "COMPLETED", "INTERRUPTED", "DENIED", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public enum Phase {
        IDLE,
        PREPARING,
        READY,
        AUTHORIZING,
        SENDING,
        PAUSING,
        PAUSED,
        RESUMING,
        STOPPING,
        COMPLETED,
        INTERRUPTED,
        DENIED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Phase.values().length];
            try {
                iArr[Phase.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Phase.INTERRUPTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Phase.DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Phase.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Phase.PREPARING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Phase.READY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Phase.AUTHORIZING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Phase.SENDING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Phase.PAUSING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Phase.PAUSED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Phase.RESUMING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Phase.STOPPING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$authorizeAfterEndingOldPage$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7}, m457l = {Videoio.CAP_PROP_XI_DEVICE_SN, Videoio.CAP_PROP_XI_COUNTER_SELECTOR, Videoio.CAP_PROP_XI_AVAILABLE_BANDWIDTH, Videoio.CAP_PROP_XI_AVAILABLE_BANDWIDTH, Videoio.CAP_PROP_XI_TRG_DELAY, Videoio.CAP_PROP_XI_TS_RST_SOURCE, Videoio.CAP_PROP_XI_ACQ_BUFFER_SIZE_UNIT, Videoio.CAP_PROP_XI_BUFFERS_QUEUE_SIZE}, m458m = "authorizeAfterEndingOldPage", m459n = {"plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "page", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "page", "record", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "page", "generation", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "e", "page", "generation"}, m460s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
    static final class C21441 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C21441(Continuation<? super C21441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionController.this.authorizeAfterEndingOldPage(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$awaitPenChange$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, m457l = {746, 748, 753, 759, 762}, m458m = "awaitPenChange", m459n = {"plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", "deadline", "stable", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", "deadline", "stable", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", NotificationCompat.CATEGORY_STATUS, "frame", "deadline", "stable", "matches", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", "deadline", "stable", "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "stop", NotificationCompat.CATEGORY_STATUS, "frame", "deadline", "stable"}, m460s = {"L$0", "L$1", "L$2", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "I$0"})
    static final class C21471 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C21471(Continuation<? super C21471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionController.this.awaitPenChange(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$awaitResume$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 1, 2, 2, 3, 3, 3}, m457l = {734, 734, 737, 739}, m458m = "awaitResume", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, PDPageLabelRange.STYLE_ROMAN_LOWER, PDPageLabelRange.STYLE_ROMAN_LOWER, "plan", PDPageLabelRange.STYLE_ROMAN_LOWER, "plan", OperatorName.CLOSE_AND_STROKE}, m460s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C21481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C21481(Continuation<? super C21481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionController.this.awaitResume(null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$completeQueuedStop$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, m457l = {891, 896}, m458m = "completeQueuedStop", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "recovery", "error", "capture", "snapshot", "elapsed", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "recovery", "error", "capture", "elapsed"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
    static final class C21511 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C21511(Continuation<? super C21511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionController.this.completeQueuedStop(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$executeStopReturn$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4}, m457l = {1057, 1058, 1059, 1068, 1071}, m458m = "executeStopReturn", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", OperatorName.SET_FLATNESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", PDPageLabelRange.STYLE_ROMAN_LOWER, "recovery", "valid", "e"}, m460s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class C21551 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C21551(Continuation<? super C21551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionController.this.executeStopReturn(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$finishStoppedWriting$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, m457l = {PointerIconCompat.TYPE_NO_DROP, Imgcodecs.IMWRITE_GIF_TRANSPARENCY, Imgcodecs.IMWRITE_GIF_COLORTABLE, 1043, 1045, 1048, 1051}, m458m = "finishStoppedWriting", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", "current", "recovery", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", "current", "recovery", "authorization", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", "current", "recovery", "authorization", "verified", "checked", PDPageLabelRange.STYLE_ROMAN_LOWER, "parent", "prepared", "timed", "frame", "current", "recovery", "authorization", "verified", "checked"}, m460s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
    static final class C21591 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C21591(Continuation<? super C21591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionController.this.finishStoppedWriting(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$preflight$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8}, m457l = {652, 657, 660, 662, 663, 672, 672, 679, 704}, m458m = "preflight", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reportInches", "laserMode", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reportInches", "laserMode", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reportInches", "laserMode", "firmware", "connection", "originalModal", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", "controllerGeneration", PDPageLabelRange.STYLE_ROMAN_LOWER, "mode", "expectedReportInches", "stoppedParent", "inspection", "settings", "reportInches", "laserMode", "firmware", "connection", "originalModal", "modal", "words", "reuseFirmware", "synchronizeModal", "reuseManualInspection", "reuseConfiguration", "reuse", "controllerGeneration", "cms32"}, m460s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "Z$3", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "Z$0", "Z$1", "Z$2", "Z$3", "I$0", "J$0", "I$1"})
    static final class C21671 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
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
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        boolean Z$3;
        int label;
        /* synthetic */ Object result;

        C21671(Continuation<? super C21671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionController.this.preflight(null, null, false, false, null, false, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$publishPageResult$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1}, m457l = {Imgcodecs.IMWRITE_JPEGXL_QUALITY, Imgcodecs.IMWRITE_JPEGXL_EFFORT}, m458m = "publishPageResult", m459n = {"plan", "outcome", "authorization", "count", "plan", "outcome", "authorization", "count"}, m460s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
    static final class C21711 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C21711(Continuation<? super C21711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionController.this.publishPageResult(null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$readCurrentFrame$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, m457l = {712, 715}, m458m = "readCurrentFrame", m459n = {PDPageLabelRange.STYLE_ROMAN_LOWER, "controllerGeneration", "it", "$i$a$-repeat-MotionController$readCurrentFrame$2", PDPageLabelRange.STYLE_ROMAN_LOWER, OperatorName.CLOSE_AND_STROKE, "controllerGeneration", "it", "$i$a$-repeat-MotionController$readCurrentFrame$2"}, m460s = {"L$0", "J$0", "I$2", "I$3", "L$0", "L$1", "J$0", "I$2", "I$3"})
    static final class C21731 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C21731(Continuation<? super C21731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MotionController.this.readCurrentFrame(null, 0L, this);
        }
    }

    static final String recordFailureContext$lambda$76(String str) {
        return str;
    }

    public MotionController(CoroutineScope scope, MotionJobStore store, MotionAuthority authority, Endpoint endpoint, SessionLog sessionLog, Function0<CompletionOptions> completionOptions, Function0<Unit> playCompletionSound, Function0<CoordinateConfig> function0, Function0<MotionSettings> function1, Function0<ModePreferences> function2) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(completionOptions, "completionOptions");
        Intrinsics.checkNotNullParameter(playCompletionSound, "playCompletionSound");
        this.scope = scope;
        this.store = store;
        this.authority = authority;
        this.endpoint = endpoint;
        this.sessionLog = sessionLog;
        this.completionOptions = completionOptions;
        this.playCompletionSound = playCompletionSound;
        this.coordinates = function0;
        this.speedSettings = function1;
        this.modeSettings = function2;
        boolean z = false;
        this.preparedCompletion = new CompletionOptions(z, z, 3, null);
        this.writingTimings = new ArrayList();
        this.diagnosticContext = Collections.synchronizedMap(new LinkedHashMap());
        this.phase = SessionLogKt.loggedStateOf(Phase.IDLE, new Function2() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MotionController.phase_delegate$lambda$2(this.f$0, (MotionController.Phase) obj, (MotionController.Phase) obj2);
            }
        });
        this.configuredSafety = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.configuring = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.manualConfirmation = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.manualSession = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.pendingManualRequest = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.lastWasManual = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.lastWasTrial = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.confirmation = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.title = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.message = SessionLogKt.loggedStateOf("手动点动可启用小步手动，无需填写整页参数", new Function2() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MotionController.message_delegate$lambda$6(this.f$0, (String) obj, (String) obj2);
            }
        });
        this.resultNotice = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.penChange = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.acknowledged = SnapshotIntStateKt.mutableIntStateOf(0);
        this.total = SnapshotIntStateKt.mutableIntStateOf(0);
        this.history = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.interruptedTasks = new InterruptedTaskFinalizer(scope, store, authority, endpoint, new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(MotionController.interruptedTasks$lambda$8(this.f$0));
            }
        }, sessionLog);
        this.completedJog = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.completedPen = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.completedPenUp = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.completedPath = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        reloadHistory();
    }

    public /* synthetic */ MotionController(CoroutineScope coroutineScope, MotionJobStore motionJobStore, MotionAuthority motionAuthority, Endpoint endpoint, SessionLog sessionLog, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, motionJobStore, motionAuthority, endpoint, (i & 16) != 0 ? null : sessionLog, (i & 32) != 0 ? new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MotionController._init_$lambda$0();
            }
        } : function0, (i & 64) != 0 ? new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function1, (i & 128) != 0 ? null : function2, (i & 256) != 0 ? null : function3, (i & 512) != 0 ? null : function4);
    }

    static final CompletionOptions _init_$lambda$0() {
        boolean z = false;
        return new CompletionOptions(z, z, 3, null);
    }

    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$CompletionOptions;", "", "prompt", "", "sound", "<init>", "(ZZ)V", "getPrompt", "()Z", "getSound", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class CompletionOptions {
        public static final int $stable = 0;
        private final boolean prompt;
        private final boolean sound;

        /* JADX WARN: Illegal instructions before constructor call */
        public CompletionOptions() {
            boolean z = false;
            this(z, z, 3, null);
        }

        public static /* synthetic */ CompletionOptions copy$default(CompletionOptions completionOptions, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = completionOptions.prompt;
            }
            if ((i & 2) != 0) {
                z2 = completionOptions.sound;
            }
            return completionOptions.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getPrompt() {
            return this.prompt;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSound() {
            return this.sound;
        }

        public final CompletionOptions copy(boolean prompt, boolean sound) {
            return new CompletionOptions(prompt, sound);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompletionOptions)) {
                return false;
            }
            CompletionOptions completionOptions = (CompletionOptions) other;
            return this.prompt == completionOptions.prompt && this.sound == completionOptions.sound;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.prompt) * 31) + Boolean.hashCode(this.sound);
        }

        public String toString() {
            return "CompletionOptions(prompt=" + this.prompt + ", sound=" + this.sound + ")";
        }

        public CompletionOptions(boolean z, boolean z2) {
            this.prompt = z;
            this.sound = z2;
        }

        public /* synthetic */ CompletionOptions(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2);
        }

        public final boolean getPrompt() {
            return this.prompt;
        }

        public final boolean getSound() {
            return this.sound;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$WritingOrigin;", "", "connection", "", "offset", "", "", "x", OperatorName.CURVE_TO_REPLICATE_FINAL_POINT, "<init>", "(Ljava/lang/String;Ljava/util/List;DD)V", "getConnection", "()Ljava/lang/String;", "getOffset", "()Ljava/util/List;", "getX", "()D", "getY", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class WritingOrigin {
        private final String connection;
        private final List<Double> offset;
        private final double x;
        private final double y;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WritingOrigin copy$default(WritingOrigin writingOrigin, String str, List list, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = writingOrigin.connection;
            }
            if ((i & 2) != 0) {
                list = writingOrigin.offset;
            }
            if ((i & 4) != 0) {
                d = writingOrigin.x;
            }
            if ((i & 8) != 0) {
                d2 = writingOrigin.y;
            }
            double d3 = d2;
            return writingOrigin.copy(str, list, d, d3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getConnection() {
            return this.connection;
        }

        public final List<Double> component2() {
            return this.offset;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getY() {
            return this.y;
        }

        public final WritingOrigin copy(String connection, List<Double> offset, double x, double y) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(offset, "offset");
            return new WritingOrigin(connection, offset, x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WritingOrigin)) {
                return false;
            }
            WritingOrigin writingOrigin = (WritingOrigin) other;
            return Intrinsics.areEqual(this.connection, writingOrigin.connection) && Intrinsics.areEqual(this.offset, writingOrigin.offset) && Double.compare(this.x, writingOrigin.x) == 0 && Double.compare(this.y, writingOrigin.y) == 0;
        }

        public int hashCode() {
            return (((((this.connection.hashCode() * 31) + this.offset.hashCode()) * 31) + Double.hashCode(this.x)) * 31) + Double.hashCode(this.y);
        }

        public String toString() {
            return "WritingOrigin(connection=" + this.connection + ", offset=" + this.offset + ", x=" + this.x + ", y=" + this.y + ")";
        }

        public WritingOrigin(String connection, List<Double> offset, double d, double d2) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(offset, "offset");
            this.connection = connection;
            this.offset = offset;
            this.x = d;
            this.y = d2;
        }

        public final String getConnection() {
            return this.connection;
        }

        public final List<Double> getOffset() {
            return this.offset;
        }

        public final double getX() {
            return this.x;
        }

        public final double getY() {
            return this.y;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\nHÆ\u0003JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\nHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$PreparedStopReturn;", "", "parent", "Lcom/example/xie/workbench/machine/MotionPlan;", "plan", "authorization", "Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "generation", "", "request", "Lkotlinx/coroutines/Deferred;", "Lkotlin/Result;", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "<init>", "(Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/MotionAuthority$Lease;JLkotlinx/coroutines/Deferred;)V", "getParent", "()Lcom/example/xie/workbench/machine/MotionPlan;", "getPlan", "getAuthorization", "()Lcom/example/xie/workbench/machine/MotionAuthority$Lease;", "getGeneration", "()J", "getRequest", "()Lkotlinx/coroutines/Deferred;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class PreparedStopReturn {
        private final MotionAuthority.Lease authorization;
        private final long generation;
        private final MotionPlan parent;
        private final MotionPlan plan;
        private final Deferred<Result<WritePermitVerifier.VerifiedPlan>> request;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PreparedStopReturn copy$default(PreparedStopReturn preparedStopReturn, MotionPlan motionPlan, MotionPlan motionPlan2, MotionAuthority.Lease lease, long j, Deferred deferred, int i, Object obj) {
            if ((i & 1) != 0) {
                motionPlan = preparedStopReturn.parent;
            }
            if ((i & 2) != 0) {
                motionPlan2 = preparedStopReturn.plan;
            }
            if ((i & 4) != 0) {
                lease = preparedStopReturn.authorization;
            }
            if ((i & 8) != 0) {
                j = preparedStopReturn.generation;
            }
            if ((i & 16) != 0) {
                deferred = preparedStopReturn.request;
            }
            Deferred deferred2 = deferred;
            MotionAuthority.Lease lease2 = lease;
            return preparedStopReturn.copy(motionPlan, motionPlan2, lease2, j, deferred2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MotionPlan getParent() {
            return this.parent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MotionPlan getPlan() {
            return this.plan;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MotionAuthority.Lease getAuthorization() {
            return this.authorization;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        public final Deferred<Result<WritePermitVerifier.VerifiedPlan>> component5() {
            return this.request;
        }

        public final PreparedStopReturn copy(MotionPlan parent, MotionPlan plan, MotionAuthority.Lease authorization, long generation, Deferred<Result<WritePermitVerifier.VerifiedPlan>> request) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(request, "request");
            return new PreparedStopReturn(parent, plan, authorization, generation, request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreparedStopReturn)) {
                return false;
            }
            PreparedStopReturn preparedStopReturn = (PreparedStopReturn) other;
            return Intrinsics.areEqual(this.parent, preparedStopReturn.parent) && Intrinsics.areEqual(this.plan, preparedStopReturn.plan) && Intrinsics.areEqual(this.authorization, preparedStopReturn.authorization) && this.generation == preparedStopReturn.generation && Intrinsics.areEqual(this.request, preparedStopReturn.request);
        }

        public int hashCode() {
            int iHashCode = ((this.parent.hashCode() * 31) + this.plan.hashCode()) * 31;
            MotionAuthority.Lease lease = this.authorization;
            return ((((iHashCode + (lease == null ? 0 : lease.hashCode())) * 31) + Long.hashCode(this.generation)) * 31) + this.request.hashCode();
        }

        public String toString() {
            return "PreparedStopReturn(parent=" + this.parent + ", plan=" + this.plan + ", authorization=" + this.authorization + ", generation=" + this.generation + ", request=" + this.request + ")";
        }

        public PreparedStopReturn(MotionPlan parent, MotionPlan plan, MotionAuthority.Lease lease, long j, Deferred<Result<WritePermitVerifier.VerifiedPlan>> request) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intrinsics.checkNotNullParameter(request, "request");
            this.parent = parent;
            this.plan = plan;
            this.authorization = lease;
            this.generation = j;
            this.request = request;
        }

        public final MotionAuthority.Lease getAuthorization() {
            return this.authorization;
        }

        public final MotionPlan getParent() {
            return this.parent;
        }

        public final MotionPlan getPlan() {
            return this.plan;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final Deferred<Result<WritePermitVerifier.VerifiedPlan>> getRequest() {
            return this.request;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordWritingTiming(String stage) {
        if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}), this.kind)) {
            this.writingTimings.add(stage + "；点击后" + ((System.nanoTime() - this.writingRequestedAt) / AnimationKt.MillisToNanos) + "ms");
        }
    }

    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\u0013\u001a\u00020\u0012H&J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0003H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0016À\u0006\u0003"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$Endpoint;", "", "connectionKey", "", "getConnectionKey", "()Ljava/lang/String;", "dialect", "Lcom/example/xie/workbench/machine/ControllerDialect;", "getDialect", "()Lcom/example/xie/workbench/machine/ControllerDialect;", NotificationCompat.CATEGORY_STATUS, "Lcom/example/xie/workbench/machine/GrblStatus;", "getStatus", "()Lcom/example/xie/workbench/machine/GrblStatus;", "acquire", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatus", "", "release", "invalidate", "reason", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public interface Endpoint {
        Object acquire(Continuation<? super GrblReadGateway> continuation);

        String getConnectionKey();

        ControllerDialect getDialect();

        default GrblStatus getStatus() {
            return null;
        }

        void invalidate(String reason);

        void release();

        void updateStatus(GrblStatus status);

        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static GrblStatus getStatus(Endpoint endpoint) {
                return Endpoint.super.getStatus();
            }
        }
    }

    static final Unit phase_delegate$lambda$2(MotionController motionController, Phase phase, Phase value) {
        SessionLog sessionLog;
        Intrinsics.checkNotNullParameter(phase, "<unused var>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value == Phase.PAUSED && (sessionLog = motionController.sessionLog) != null) {
            sessionLog.record("任务状态", motionController.getTitle() + "：已暂停");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPhase(Phase phase) {
        this.phase.setValue(this, $$delegatedProperties[0], phase);
    }

    public final Phase getPhase() {
        return (Phase) this.phase.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MachineSafety getConfiguredSafety() {
        return (MachineSafety) this.configuredSafety.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConfiguredSafety(MachineSafety machineSafety) {
        this.configuredSafety.setValue(machineSafety);
    }

    public final MachineSafety getSafety() {
        ModePreferences modePreferencesInvoke;
        MachineSafety machineSafetyCopy$default;
        MotionSettings motionSettingsInvoke;
        MachineSafety machineSafetyApplyTo;
        CoordinateConfig coordinateConfigInvoke;
        MachineSafety machineSafetyApplyTo2;
        MachineSafety configuredSafety = getConfiguredSafety();
        if (configuredSafety == null) {
            return null;
        }
        Function0<CoordinateConfig> function0 = this.coordinates;
        if (function0 != null && (coordinateConfigInvoke = function0.invoke()) != null && (machineSafetyApplyTo2 = coordinateConfigInvoke.applyTo(configuredSafety)) != null) {
            configuredSafety = machineSafetyApplyTo2;
        }
        Function0<MotionSettings> function1 = this.speedSettings;
        MachineSafety machineSafety = (function1 == null || (motionSettingsInvoke = function1.invoke()) == null || (machineSafetyApplyTo = motionSettingsInvoke.applyTo(configuredSafety)) == null) ? configuredSafety : machineSafetyApplyTo;
        Function0<ModePreferences> function2 = this.modeSettings;
        return (function2 == null || (modePreferencesInvoke = function2.invoke()) == null || (machineSafetyCopy$default = MachineSafety.copy$default(machineSafety, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, false, false, false, false, false, false, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, null, modePreferencesInvoke, 33554431, null)) == null) ? machineSafety : machineSafetyCopy$default;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getConfiguring() {
        return ((Boolean) this.configuring.getValue()).booleanValue();
    }

    public final void setConfiguring(boolean z) {
        this.configuring.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setManualConfirmation(boolean z) {
        this.manualConfirmation.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getManualConfirmation() {
        return ((Boolean) this.manualConfirmation.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final ManualMotionSession getManualSession() {
        return (ManualMotionSession) this.manualSession.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setManualSession(ManualMotionSession manualMotionSession) {
        this.manualSession.setValue(manualMotionSession);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MotionRequest getPendingManualRequest() {
        return (MotionRequest) this.pendingManualRequest.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPendingManualRequest(MotionRequest motionRequest) {
        this.pendingManualRequest.setValue(motionRequest);
    }

    public final String getPendingManualActionTitle() {
        MotionRequest pendingManualRequest = getPendingManualRequest();
        if (pendingManualRequest != null) {
            return pendingManualRequest.getTitle();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getLastWasManual() {
        return ((Boolean) this.lastWasManual.getValue()).booleanValue();
    }

    private final void setLastWasManual(boolean z) {
        this.lastWasManual.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getLastWasTrial() {
        return ((Boolean) this.lastWasTrial.getValue()).booleanValue();
    }

    private final void setLastWasTrial(boolean z) {
        this.lastWasTrial.setValue(Boolean.valueOf(z));
    }

    public final boolean getManualMode() {
        return getManualSession() != null;
    }

    public final boolean isManualAction() {
        return getLastWasManual();
    }

    public final String getStatusTypeLabel() {
        if (getManualMode() || getLastWasManual()) {
            return "手动控制";
        }
        return getLastWasTrial() ? "固定内容试写" : "真实任务";
    }

    public final boolean getCanEnableManual() {
        return getCanStartManualControl() && !getManualMode();
    }

    public final boolean getNeedsManualSetup() {
        return !getManualMode() && getSafety() == null;
    }

    public final boolean getCanStartManualControl() {
        ModePreferences modePreferencesInvoke;
        if (this.endpoint.getConnectionKey() == null || getBusy() || getConfiguring()) {
            return false;
        }
        Function0<ModePreferences> function0 = this.modeSettings;
        return function0 == null || (modePreferencesInvoke = function0.invoke()) == null || !modePreferencesInvoke.getLaser();
    }

    public final boolean getCanRequestJog() {
        return getCanStartManualControl();
    }

    public final boolean getCanRequestPenUp() {
        return getCanStartManualControl();
    }

    public final boolean getCanRequestPenDown() {
        return getCanStartManualControl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConfirmation(boolean z) {
        this.confirmation.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getConfirmation() {
        return ((Boolean) this.confirmation.getValue()).booleanValue();
    }

    private final void setTitle(String str) {
        this.title.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getTitle() {
        return (String) this.title.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMessage(String str) {
        this.message.setValue(this, $$delegatedProperties[1], str);
    }

    public final String getMessage() {
        return (String) this.message.getValue(this, $$delegatedProperties[1]);
    }

    static final Unit message_delegate$lambda$6(MotionController motionController, String str, String str2) {
        SessionLog sessionLog;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        int i = WhenMappings.$EnumSwitchMapping$0[motionController.getPhase().ordinal()];
        if (i == 1) {
            SessionLog sessionLog2 = motionController.sessionLog;
            if (sessionLog2 != null) {
                sessionLog2.record("机器结果", motionController.getTitle() + "：已完成");
            }
        } else if (i == 2) {
            SessionLog sessionLog3 = motionController.sessionLog;
            if (sessionLog3 != null) {
                sessionLog3.record("机器结果", motionController.getTitle() + "：已结束");
            }
        } else if (i == 3 && (sessionLog = motionController.sessionLog) != null) {
            sessionLog.record("机器结果", motionController.getTitle() + "：未执行");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$ResultNotice;", "", MessageBundle.TITLE_ENTRY, "", "message", "temporary", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getTemporary", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* data */ class ResultNotice {
        public static final int $stable = 0;
        private final String message;
        private final boolean temporary;
        private final String title;

        public static /* synthetic */ ResultNotice copy$default(ResultNotice resultNotice, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resultNotice.title;
            }
            if ((i & 2) != 0) {
                str2 = resultNotice.message;
            }
            if ((i & 4) != 0) {
                z = resultNotice.temporary;
            }
            return resultNotice.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getTemporary() {
            return this.temporary;
        }

        public final ResultNotice copy(String title, String message, boolean temporary) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ResultNotice(title, message, temporary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResultNotice)) {
                return false;
            }
            ResultNotice resultNotice = (ResultNotice) other;
            return Intrinsics.areEqual(this.title, resultNotice.title) && Intrinsics.areEqual(this.message, resultNotice.message) && this.temporary == resultNotice.temporary;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.temporary);
        }

        public String toString() {
            return "ResultNotice(title=" + this.title + ", message=" + this.message + ", temporary=" + this.temporary + ")";
        }

        public ResultNotice(String title, String message, boolean z) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            this.title = title;
            this.message = message;
            this.temporary = z;
        }

        public /* synthetic */ ResultNotice(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z);
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean getTemporary() {
            return this.temporary;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setResultNotice(ResultNotice resultNotice) {
        this.resultNotice.setValue(resultNotice);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ResultNotice getResultNotice() {
        return (ResultNotice) this.resultNotice.getValue();
    }

    public final void dismissResultNotice() {
        setResultNotice(null);
    }

    private final void setPenChange(NotePenColor notePenColor) {
        this.penChange.setValue(notePenColor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final NotePenColor getPenChange() {
        return (NotePenColor) this.penChange.getValue();
    }

    public final List<NotePenColor> getPenOrder() {
        MotionPlan motionPlan = this.candidate;
        List<PenColorStop> colorStops = motionPlan != null ? motionPlan.getColorStops() : null;
        if (colorStops == null) {
            colorStops = CollectionsKt.emptyList();
        }
        List<PenColorStop> list = colorStops;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PenColorStop) it.next()).getColor());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAcknowledged(int i) {
        this.acknowledged.setIntValue(i);
    }

    public final int getAcknowledged() {
        return this.acknowledged.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTotal(int i) {
        this.total.setIntValue(i);
    }

    public final int getTotal() {
        return this.total.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHistory(List<MotionRecord> list) {
        this.history.setValue(list);
    }

    public final List<MotionRecord> getHistory() {
        return (List) this.history.getValue();
    }

    public final boolean getAvailable() {
        if (!this.authority.getAvailable() || this.endpoint.getConnectionKey() == null) {
            return false;
        }
        return ((getSafety() == null && !getManualMode()) || getBusy() || getConfiguring()) ? false : true;
    }

    public final boolean getCanTrialWrite() {
        return (this.endpoint.getConnectionKey() == null || getSafety() == null || getManualMode() || getBusy() || getConfiguring()) ? false : true;
    }

    public final boolean getCanStartTrialWrite() {
        return (this.endpoint.getConnectionKey() == null || getBusy() || getConfiguring()) ? false : true;
    }

    public final boolean getCanStartWriting() {
        return this.authority.getAvailable() && getCanStartTrialWrite();
    }

    public final boolean getCanCoordinateMotion() {
        return getCanStartWriting() && !getManualMode();
    }

    public final boolean getExecuting$app() {
        return CollectionsKt.listOf((Object[]) new Phase[]{Phase.PREPARING, Phase.READY, Phase.AUTHORIZING, Phase.SENDING, Phase.PAUSING, Phase.PAUSED, Phase.RESUMING, Phase.STOPPING}).contains(getPhase());
    }

    static final boolean interruptedTasks$lambda$8(MotionController motionController) {
        return (motionController.getExecuting$app() || motionController.getConfiguring()) ? false : true;
    }

    public final boolean getBusy() {
        return getExecuting$app() || this.interruptedTasks.getBusy();
    }

    public final boolean getCanPause() {
        GrblReadGateway grblReadGateway;
        if (getPhase() != Phase.SENDING || (grblReadGateway = this.reader) == null) {
            return false;
        }
        return grblReadGateway.getSupportsQueuedPause() || grblReadGateway.getSupportsReliablePause();
    }

    public final boolean getCanResume() {
        return getPhase() == Phase.PAUSED;
    }

    public final String getActiveJobId$app() {
        MotionPlan motionPlan = this.candidate;
        String id = motionPlan != null ? motionPlan.getId() : null;
        if (getExecuting$app()) {
            return id;
        }
        return null;
    }

    public final boolean getCanKeepRunningInBackground$app() {
        return getExecuting$app() && this.backgroundTaskAllowed;
    }

    public final boolean getCanRunInBackground() {
        MachineSafety safety;
        ModePreferences mode;
        MotionPlan motionPlan = this.candidate;
        return (motionPlan == null || (safety = motionPlan.getSafety()) == null || (mode = safety.getMode()) == null || !mode.getLaser()) && CollectionsKt.contains(CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}), this.kind) && CollectionsKt.listOf((Object[]) new Phase[]{Phase.SENDING, Phase.PAUSING, Phase.PAUSED, Phase.RESUMING}).contains(getPhase());
    }

    public final String getPauseActionLabel() {
        return CollectionsKt.listOf((Object[]) new Phase[]{Phase.PAUSING, Phase.PAUSED, Phase.RESUMING}).contains(getPhase()) ? "恢复" : "暂停";
    }

    public final boolean getCanStop() {
        if (getExecuting$app()) {
            return getPhase() != Phase.STOPPING || this.recoveryAllowed;
        }
        return false;
    }

    public final boolean getCanTestPath() {
        return getAvailable() && !getManualMode() && getCompletedJog() && getCompletedPen() && getCompletedPenUp();
    }

    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m444d2 = {"Lcom/example/xie/workbench/machine/MotionController$WritingStep;", "", "hint", "", "actionLabel", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getHint", "()Ljava/lang/String;", "getActionLabel", "CONNECT", "LOGIN", "CONFIGURE", "PEN_UP", "JOG", "PEN_DOWN", "SHORT_LINE", "BUSY", "BLOCKED", "READY", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    public enum WritingStep {
        CONNECT("请先连接写字机", "连接设备"),
        LOGIN("请先登录有书写权限的账号", "去登录"),
        CONFIGURE("请先设置书写参数", "书写设置"),
        PEN_UP("请先点击“抬笔”完成测试", "去测试"),
        JOG("请先点击方向键完成点动测试", "去测试"),
        PEN_DOWN("请先点击“落笔”完成测试", "去测试"),
        SHORT_LINE("请先点击“试画短线”完成测试", "去测试"),
        BUSY("请先结束当前操作", "查看机器"),
        BLOCKED("写字机尚未就绪", "查看设备"),
        READY("已准备好", "书写");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String actionLabel;
        private final String hint;

        public static EnumEntries<WritingStep> getEntries() {
            return $ENTRIES;
        }

        WritingStep(String str, String str2) {
            this.hint = str;
            this.actionLabel = str2;
        }

        public final String getActionLabel() {
            return this.actionLabel;
        }

        public final String getHint() {
            return this.hint;
        }
    }

    public final boolean getCanWritePage() {
        return getAvailable() && !getManualMode() && getCompletedPath();
    }

    public final WritingStep getWritingStep() {
        if (getBusy() || getConfiguring()) {
            return WritingStep.BUSY;
        }
        if (this.endpoint.getConnectionKey() == null) {
            return WritingStep.CONNECT;
        }
        if (!this.authority.getAvailable()) {
            return WritingStep.LOGIN;
        }
        GrblStatus status = this.endpoint.getStatus();
        return (status != null ? status.getIdleBlockReason() : null) != null ? WritingStep.BLOCKED : WritingStep.READY;
    }

    public final String getWritingHint() {
        WritingStep writingStep;
        String idleBlockReason;
        if (getWritingStep() == WritingStep.BLOCKED) {
            GrblStatus status = this.endpoint.getStatus();
            if (status != null && (idleBlockReason = status.getIdleBlockReason()) != null) {
                return idleBlockReason;
            }
            writingStep = WritingStep.BLOCKED;
        } else {
            writingStep = getWritingStep();
        }
        return writingStep.getHint();
    }

    public final boolean getManualPenRaised() {
        ManualMotionSession manualSession = getManualSession();
        return manualSession != null && Math.abs(manualSession.getExpected().getWork().get(2).doubleValue() - manualSession.getLimits().getPenUp()) <= 0.05d;
    }

    public final boolean getCanJog() {
        if (!getCanStartManualControl()) {
            return false;
        }
        if (getSafety() != null || getManualMode()) {
            return getManualMode() ? getManualPenRaised() : getCompletedPenUp();
        }
        return false;
    }

    public final boolean getCanLowerPen() {
        if (!getCanStartManualControl()) {
            return false;
        }
        if (getSafety() != null || getManualMode()) {
            return getManualMode() ? getManualPenRaised() : getCompletedPenUp();
        }
        return false;
    }

    public final String getPhaseLabel() {
        switch (WhenMappings.$EnumSwitchMapping$0[getPhase().ordinal()]) {
            case 1:
                return "控制器确认完成";
            case 2:
                return "已中断";
            case 3:
                return "未发送/被拒绝";
            case 4:
                return "待准备";
            case 5:
                return "读取状态/保存任务";
            case 6:
                return "等待现场确认";
            case 7:
                return "校验任务/许可";
            case 8:
                return "发送/等待完成";
            case 9:
                return "正在减速暂停";
            case 10:
                return "已暂停";
            case 11:
                return "正在恢复";
            case 12:
                return "正在停止";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getBrief() {
        String str;
        MotionPlan motionPlan = this.candidate;
        if (motionPlan != null) {
            str = "预计运动 " + (((int) motionPlan.getEstimatedSeconds()) + 1) + " 秒";
        } else {
            str = null;
        }
        return str == null ? "" : str;
    }

    public final String getDetails() {
        String str;
        MotionPlan motionPlan = this.candidate;
        if (motionPlan != null) {
            str = "初始工作坐标：" + CollectionsKt.joinToString$default(motionPlan.getFrame().getWork(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MotionPlan.INSTANCE.format(((Double) obj).doubleValue());
                }
            }, 31, null) + " mm\n结束工作坐标：" + CollectionsKt.joinToString$default(motionPlan.getFinalWork(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MotionPlan.INSTANCE.format(((Double) obj).doubleValue());
                }
            }, 31, null) + " mm\n使用当前G54与已读取偏移，不自动回零。";
        } else {
            str = null;
        }
        return str == null ? "" : str;
    }

    public final String getChecklist() {
        if (!getManualMode()) {
            if (getLastWasTrial()) {
                return "固定内容 · 单页轨迹 · 本机任务校验";
            }
            return "抬笔" + (getCompletedPenUp() ? "✓" : "待测") + " · 点动" + (getCompletedJog() ? "✓" : "待测") + " · 落笔" + (getCompletedPen() ? "✓" : "待测") + " · 短线" + (getCompletedPath() ? "✓" : "待测");
        }
        MotionPlan.Companion companion = MotionPlan.INSTANCE;
        ManualMotionSession manualSession = getManualSession();
        Intrinsics.checkNotNull(manualSession);
        String str = companion.format(manualSession.getLimits().getTravelFeed());
        MotionPlan.Companion companion2 = MotionPlan.INSTANCE;
        ManualMotionSession manualSession2 = getManualSession();
        Intrinsics.checkNotNull(manualSession2);
        String str2 = companion2.format(manualSession2.getLimits().getPenDown());
        MotionPlan.Companion companion3 = MotionPlan.INSTANCE;
        ManualMotionSession manualSession3 = getManualSession();
        Intrinsics.checkNotNull(manualSession3);
        return "小步手动 · XY每次1mm、速度" + str + "mm/min · 落笔Z=" + str2 + "mm、Z速度" + companion3.format(manualSession3.getLimits().getZFeed()) + "mm/min";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getCompletedJog() {
        return ((Boolean) this.completedJog.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getCompletedPath() {
        return ((Boolean) this.completedPath.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getCompletedPen() {
        return ((Boolean) this.completedPen.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getCompletedPenUp() {
        return ((Boolean) this.completedPenUp.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCompletedJog(boolean z) {
        this.completedJog.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCompletedPath(boolean z) {
        this.completedPath.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCompletedPen(boolean z) {
        this.completedPen.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCompletedPenUp(boolean z) {
        this.completedPenUp.setValue(Boolean.valueOf(z));
    }

    public final boolean isTrialConfirmation() {
        MotionPlan motionPlan = this.candidate;
        return motionPlan != null && motionPlan.getIsTrialWrite();
    }

    public final boolean isWritingConfirmation() {
        return this.kind == MotionRequest.Kind.WRITING;
    }

    public final boolean isLaserConfirmation() {
        MachineSafety safety;
        ModePreferences mode;
        MotionPlan motionPlan = this.candidate;
        return (motionPlan == null || (safety = motionPlan.getSafety()) == null || (mode = safety.getMode()) == null || !mode.getLaser()) ? false : true;
    }

    public final String getLaserPowerDescription() {
        String string;
        MachineSafety safety;
        ModePreferences mode;
        int engravingPower;
        StringBuilder sb;
        MotionPlan motionPlan = this.candidate;
        if (motionPlan == null || (safety = motionPlan.getSafety()) == null || (mode = safety.getMode()) == null) {
            string = null;
        } else {
            if (this.kind == MotionRequest.Kind.BOUNDARY) {
                engravingPower = mode.getBoundaryPower();
                sb = new StringBuilder("边界功率：");
            } else {
                engravingPower = mode.getEngravingPower();
                sb = new StringBuilder("雕刻功率：");
            }
            string = sb.append(engravingPower).append(" / 1000").toString();
        }
        return string == null ? "" : string;
    }

    public final String getCoordinateDescription() {
        MachineSafety safety;
        CoordinateConfig coordinates;
        MotionPlan motionPlan = this.candidate;
        String description = (motionPlan == null || (safety = motionPlan.getSafety()) == null || (coordinates = safety.getCoordinates()) == null) ? null : coordinates.getDescription();
        return description == null ? "" : description;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetStages() {
        setCompletedJog(false);
        setCompletedPen(false);
        setCompletedPenUp(false);
        setCompletedPath(false);
    }

    public final void configure(MachineSafety value) {
        MachineSafety machineSafetyValidate;
        MotionSettings motionSettingsInvoke;
        CoordinateConfig coordinateConfigInvoke;
        MachineSafety machineSafetyApplyTo;
        Intrinsics.checkNotNullParameter(value, "value");
        if (getBusy() || this.endpoint.getConnectionKey() == null) {
            throw new IllegalStateException("Check failed.");
        }
        Function0<CoordinateConfig> function0 = this.coordinates;
        if (function0 != null && (coordinateConfigInvoke = function0.invoke()) != null && (machineSafetyApplyTo = coordinateConfigInvoke.applyTo(value)) != null) {
            value = machineSafetyApplyTo;
        }
        Function0<MotionSettings> function1 = this.speedSettings;
        if (function1 == null || (motionSettingsInvoke = function1.invoke()) == null || (machineSafetyValidate = motionSettingsInvoke.applyTo(value)) == null) {
            machineSafetyValidate = value.validate();
        }
        setConfiguredSafety(machineSafetyValidate);
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("机器参数", "保存安全参数：" + getSafety());
        }
        setManualSession(null);
        setLastWasTrial(false);
        setConfiguring(false);
        setMessage("机器范围与抬笔位置已确认；速度、落笔高度和渐变使用速度设置。");
        resetStages();
    }

    public final void settingsChanged$app(MotionSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (getBusy()) {
            throw new IllegalStateException("请等待当前任务结束后修改速度设置".toString());
        }
        settings.validate();
        MachineSafety configuredSafety = getConfiguredSafety();
        MachineSafety machineSafetyApplyTo = configuredSafety != null ? settings.applyTo(configuredSafety) : null;
        ManualMotionSession manualSession = getManualSession();
        if (manualSession == null || manualSession.getLimits().getPenDown() == settings.getPenDown()) {
            if (manualSession != null) {
                setManualSession(manualSession.withSettings(settings));
            }
        } else {
            if (!getManualPenRaised()) {
                throw new IllegalStateException("请先抬笔，再修改落笔高度".toString());
            }
            setManualSession(null);
            setMessage("落笔高度已改变，请重新启用手动控制确认笔位");
        }
        setConfiguredSafety(machineSafetyApplyTo);
        if (configuredSafety == null || machineSafetyApplyTo == null) {
            return;
        }
        if (configuredSafety.getPenDown() == machineSafetyApplyTo.getPenDown() && configuredSafety.getPenDownVariation() == machineSafetyApplyTo.getPenDownVariation() && configuredSafety.getPenDownStart() == machineSafetyApplyTo.getPenDownStart() && configuredSafety.getPenDownEnd() == machineSafetyApplyTo.getPenDownEnd() && Intrinsics.areEqual(configuredSafety.getDynamics(), machineSafetyApplyTo.getDynamics())) {
            return;
        }
        resetStages();
    }

    public final void requestManualMotion$app(MotionRequest request, WritingProfile profile) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.JOG, MotionRequest.Kind.PEN_UP, MotionRequest.Kind.PEN_DOWN}).contains(request.getKind())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (getCanStartManualControl()) {
            prepare$app$default(this, request, profile, null, 4, null);
        }
    }

    public final void prepareManualSetup() {
        prepareManualSetup(null);
    }

    private final void prepareManualSetup(MotionRequest request) {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "开启小步手动；可启用=" + getCanEnableManual());
        }
        if (!getCanEnableManual()) {
            setMessage("请先连接设备，等待当前操作结束");
            return;
        }
        this.diagnosticContext.clear();
        setResultNotice(null);
        setPhase(Phase.PREPARING);
        setTitle("启用小步手动");
        setMessage("正在读取当前笔位，不会移动机器…");
        this.candidate = null;
        this.pendingManualFrame = null;
        this.pendingManualConnection = null;
        this.permit = null;
        this.lease = null;
        this.invalidated = false;
        setAcknowledged(0);
        setTotal(0);
        setPendingManualRequest(request);
        String connectionKey = this.endpoint.getConnectionKey();
        Intrinsics.checkNotNull(connectionKey);
        this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21691(connectionKey, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$prepareManualSetup$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$prepareManualSetup$1", m455f = "MotionController.kt", m456i = {0, 1, 1}, m457l = {199, 200}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER}, m460s = {"L$0", "L$0", "L$1"})
    static final class C21691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $connection;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21691(String str, Continuation<? super C21691> continuation) {
            super(2, continuation);
            this.$connection = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21691 c21691 = MotionController.this.new C21691(this.$connection, continuation);
            c21691.L$0 = obj;
            return c21691;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        
            if (r3 == r2) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 260
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.C21691.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void dismissManualSetup() {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "取消小步手动确认");
        }
        if (getManualConfirmation() && getPhase() == Phase.READY) {
            setManualConfirmation(false);
            this.pendingManualFrame = null;
            this.pendingManualConnection = null;
            setPendingManualRequest(null);
            setPhase(Phase.IDLE);
            this.reader = null;
            this.endpoint.release();
            setMessage("已取消，未启用小步手动，也未移动机器");
        }
    }

    public final void confirmManualSetup() {
        String str;
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "确认当前笔已抬起及空间畅通，启用小步手动");
        }
        MachineFrame machineFrame = this.pendingManualFrame;
        if (machineFrame != null && (str = this.pendingManualConnection) != null && getManualConfirmation() && getPhase() == Phase.READY) {
            MotionRequest pendingManualRequest = getPendingManualRequest();
            setManualConfirmation(false);
            setPhase(Phase.PREPARING);
            this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21531(str, machineFrame, pendingManualRequest, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$confirmManualSetup$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$confirmManualSetup$1", m455f = "MotionController.kt", m456i = {0}, m457l = {BERTags.FLAGS}, m458m = "invokeSuspend", m459n = {"$this$launch"}, m460s = {"L$0"})
    static final class C21531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $connection;
        final /* synthetic */ MachineFrame $initial;
        final /* synthetic */ MotionRequest $request;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21531(String str, MachineFrame machineFrame, MotionRequest motionRequest, Continuation<? super C21531> continuation) {
            super(2, continuation);
            this.$connection = str;
            this.$initial = machineFrame;
            this.$request = motionRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21531 c21531 = MotionController.this.new C21531(this.$connection, this.$initial, this.$request, continuation);
            c21531.L$0 = obj;
            return c21531;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objPreflight$default;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!Intrinsics.areEqual(MotionController.this.endpoint.getConnectionKey(), this.$connection) || MotionController.this.invalidated) {
                        throw new IllegalStateException("Check failed.");
                    }
                    MotionController motionController = MotionController.this;
                    GrblReadGateway grblReadGateway = motionController.reader;
                    if (grblReadGateway == null) {
                        throw new IllegalStateException("设备连接失效".toString());
                    }
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    objPreflight$default = MotionController.preflight$default(motionController, grblReadGateway, null, false, false, null, false, false, null, this, 254, null);
                    if (objPreflight$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objPreflight$default = obj;
                }
                if (!MachineFrame.unchanged$default(this.$initial, (MachineFrame) objPreflight$default, 0.0d, 2, null)) {
                    throw new IllegalStateException("确认期间笔位改变，请重新启用并检查空间".toString());
                }
                CoroutineScopeKt.ensureActive(coroutineScope);
                if (Intrinsics.areEqual(MotionController.this.endpoint.getConnectionKey(), this.$connection) && !MotionController.this.invalidated) {
                    MotionSettings motionSettings = MotionController.this.pendingManualSettings;
                    if (motionSettings != null) {
                        if (MotionController.this.speedSettings != null && !Intrinsics.areEqual(MotionController.this.speedSettings.invoke(), motionSettings)) {
                            throw new IllegalStateException("速度设置已改变，请重新启用手动控制".toString());
                        }
                        MotionController.this.setManualSession(ManualMotionSession.INSTANCE.fromConfirmedReference(this.$initial, this.$connection, motionSettings));
                        MotionController.this.setConfiguredSafety(null);
                        MotionController.this.resetStages();
                        MotionController.this.setPhase(Phase.IDLE);
                        MotionController.this.reader = null;
                        MotionController.this.endpoint.release();
                        MotionController.this.setMessage("小步手动已启用，方向速度" + MotionPlan.INSTANCE.format(motionSettings.getTravelFeed()) + "mm/min；落笔到Z=" + MotionPlan.INSTANCE.format(motionSettings.getPenDown()) + "mm，抬笔回到启用时高度。");
                        MotionController.this.pendingManualFrame = null;
                        MotionController.this.pendingManualConnection = null;
                        MotionController.this.setPendingManualRequest(null);
                        MotionRequest motionRequest = this.$request;
                        if (motionRequest != null) {
                            MotionController.prepare$app$default(MotionController.this, motionRequest, null, null, 6, null);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                throw new IllegalStateException("Check failed.");
            } catch (Exception e) {
                if (!(e instanceof CancellationException)) {
                    MotionController motionController2 = MotionController.this;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "启用失败";
                    }
                    motionController2.failBeforeSend(message, e instanceof IOException);
                } else {
                    throw e;
                }
            }
        }
    }

    public final void endManual() {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "关闭小步手动；已抬笔=" + getManualPenRaised() + "，忙碌=" + getBusy());
        }
        if (getBusy() || !getManualMode()) {
            return;
        }
        if (!getManualPenRaised()) {
            setMessage("请先抬笔，再结束小步手动，以免丢失本次抬笔高度");
            return;
        }
        setManualSession(null);
        resetStages();
        setMessage("小步手动已结束，机器未移动；再次启用需要重新确认笔已抬起和周围空间");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009e A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #0 {all -> 0x004c, blocks: (B:13:0x0037, B:35:0x0090, B:37:0x009e, B:40:0x00ab, B:41:0x00b7, B:18:0x0047, B:31:0x0071, B:27:0x0062), top: B:48:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab A[Catch: all -> 0x004c, TRY_ENTER, TryCatch #0 {all -> 0x004c, blocks: (B:13:0x0037, B:35:0x0090, B:37:0x009e, B:40:0x00ab, B:41:0x00b7, B:18:0x0047, B:31:0x0071, B:27:0x0062), top: B:48:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object captureWritingAreaPoint$app(Continuation<? super Pair<String, MachineFrame>> continuation) {
        MotionController$captureWritingAreaPoint$1 motionController$captureWritingAreaPoint$1;
        String str;
        String str2;
        MachineFrame machineFrame;
        if (continuation instanceof MotionController$captureWritingAreaPoint$1) {
            motionController$captureWritingAreaPoint$1 = (MotionController$captureWritingAreaPoint$1) continuation;
            if ((motionController$captureWritingAreaPoint$1.label & Integer.MIN_VALUE) != 0) {
                motionController$captureWritingAreaPoint$1.label -= Integer.MIN_VALUE;
            } else {
                motionController$captureWritingAreaPoint$1 = new MotionController$captureWritingAreaPoint$1(this, continuation);
            }
        } else {
            motionController$captureWritingAreaPoint$1 = new MotionController$captureWritingAreaPoint$1(this, continuation);
        }
        MotionController$captureWritingAreaPoint$1 motionController$captureWritingAreaPoint$2 = motionController$captureWritingAreaPoint$1;
        Object objPreflight$default = motionController$captureWritingAreaPoint$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = motionController$captureWritingAreaPoint$2.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    String str3 = (String) motionController$captureWritingAreaPoint$2.L$0;
                    ResultKt.throwOnFailure(objPreflight$default);
                    str = str3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) motionController$captureWritingAreaPoint$2.L$0;
                    ResultKt.throwOnFailure(objPreflight$default);
                }
                machineFrame = (MachineFrame) objPreflight$default;
                if (Intrinsics.areEqual(this.endpoint.getConnectionKey(), str2)) {
                    throw new IllegalStateException("设备连接已改变，请重新测量".toString());
                }
                Pair pairM451to = TuplesKt.m451to(str2, machineFrame);
                setConfiguring(false);
                this.endpoint.release();
                return pairM451to;
            }
            ResultKt.throwOnFailure(objPreflight$default);
            if (!getCanStartManualControl()) {
                throw new IllegalStateException("请连接设备并等待停稳".toString());
            }
            String connectionKey = this.endpoint.getConnectionKey();
            if (connectionKey == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            setConfiguring(true);
            Endpoint endpoint = this.endpoint;
            motionController$captureWritingAreaPoint$2.L$0 = connectionKey;
            motionController$captureWritingAreaPoint$2.label = 1;
            Object objAcquire = endpoint.acquire(motionController$captureWritingAreaPoint$2);
            if (objAcquire != coroutine_suspended) {
                str = connectionKey;
                objPreflight$default = objAcquire;
            }
            return coroutine_suspended;
            GrblReadGateway grblReadGateway = (GrblReadGateway) objPreflight$default;
            motionController$captureWritingAreaPoint$2.L$0 = str;
            motionController$captureWritingAreaPoint$2.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
            motionController$captureWritingAreaPoint$2.label = 2;
            objPreflight$default = preflight$default(this, grblReadGateway, null, true, false, null, true, false, null, motionController$captureWritingAreaPoint$2, 210, null);
            if (objPreflight$default != coroutine_suspended) {
                str2 = str;
                machineFrame = (MachineFrame) objPreflight$default;
                if (Intrinsics.areEqual(this.endpoint.getConnectionKey(), str2)) {
                    throw new IllegalStateException("设备连接已改变，请重新测量".toString());
                }
                Pair pairM451to2 = TuplesKt.m451to(str2, machineFrame);
                setConfiguring(false);
                this.endpoint.release();
                return pairM451to2;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            setConfiguring(false);
            this.endpoint.release();
            throw th;
        }
    }

    public final void startWriting$app(MotionRequest request, WritingProfile profile) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}).contains(request.getKind())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "点击书写：" + request.getTitle() + "；连接=" + (this.endpoint.getConnectionKey() != null));
        }
        prepare$app$default(this, request, profile, null, 4, null);
    }

    public final void prepareCoordinateMotion$app(MotionRequest request, WritingProfile profile) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (!CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.RETURN_ORIGIN, MotionRequest.Kind.BOUNDARY}).contains(request.getKind())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (getCanCoordinateMotion()) {
            prepare$app(request, getSafety() == null ? profile : null, profile.getMode());
        }
    }

    public static /* synthetic */ void prepare$app$default(MotionController motionController, MotionRequest motionRequest, WritingProfile writingProfile, ModePreferences modePreferences, int i, Object obj) {
        if ((i & 2) != 0) {
            writingProfile = null;
        }
        if ((i & 4) != 0) {
            modePreferences = null;
        }
        motionController.prepare$app(motionRequest, writingProfile, modePreferences);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0275  */
    /* JADX WARN: Code duplicated, block: B:102:0x027a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0224 A[PHI: r10
      0x0224: PHI (r10v16 com.example.xie.workbench.ModePreferences) = (r10v12 com.example.xie.workbench.ModePreferences), (r10v17 com.example.xie.workbench.ModePreferences) binds: [B:83:0x0230, B:76:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x0254 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0256  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void prepare$app(MotionRequest request, WritingProfile profile, ModePreferences modeOverride) {
        boolean canTrialWrite;
        ModePreferences mode;
        char c;
        boolean z;
        boolean z2;
        MotionRequest.Kind[] kindArr;
        Intrinsics.checkNotNullParameter(request, "request");
        boolean z3 = request.getKind() == MotionRequest.Kind.TRIAL_WRITING;
        boolean zContains = CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.JOG, MotionRequest.Kind.PEN_UP, MotionRequest.Kind.PEN_DOWN}).contains(request.getKind());
        boolean zContains2 = CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.RETURN_ORIGIN, MotionRequest.Kind.BOUNDARY}).contains(request.getKind());
        if (zContains) {
            canTrialWrite = getCanStartManualControl() && !(profile == null && getSafety() == null && !getManualMode());
        } else if (profile != null) {
            canTrialWrite = z3 ? getCanStartTrialWrite() : getCanStartWriting();
        } else {
            canTrialWrite = z3 ? getCanTrialWrite() : getAvailable();
        }
        if (!canTrialWrite) {
            setMessage(z3 ? "请先连接设备并等待当前操作结束" : "请先登录并连接设备，等待当前操作结束");
            return;
        }
        if (profile == null && getManualMode() && (zContains2 || CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.SMALL_PATH, MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}).contains(request.getKind()))) {
            setMessage("请先结束小步手动");
            return;
        }
        if (profile == null && !getManualMode() && CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.JOG, MotionRequest.Kind.PEN_DOWN}).contains(request.getKind()) && !getCompletedPenUp()) {
            setMessage("请先完成抬笔测试，确认Z轴方向正确");
            return;
        }
        if (request.getKind() == MotionRequest.Kind.SMALL_PATH && (!getCompletedJog() || !getCompletedPen() || !getCompletedPenUp())) {
            setMessage("请先完成一次抬笔、点动和落笔位置核对");
            return;
        }
        if (profile == null && request.getKind() == MotionRequest.Kind.WRITING && !getCompletedPath()) {
            setMessage("请先完成2mm小范围测试路径，再开始短文本");
            return;
        }
        this.diagnosticContext.clear();
        Map<String, String> diagnosticContext = this.diagnosticContext;
        Intrinsics.checkNotNullExpressionValue(diagnosticContext, "diagnosticContext");
        diagnosticContext.put("请求", request.getTitle() + "，类型=" + request.getKind() + "，位移X=" + request.getDx() + "mm Y=" + request.getDy() + "mm，第" + (request.getPage() + 1) + "页；参数=" + profile);
        this.writingRequestedAt = System.nanoTime();
        this.writingTimings.clear();
        ModePreferences modePreferencesInvoke = null;
        setResultNotice(null);
        setPhase(Phase.PREPARING);
        setTitle(request.getTitle());
        setMessage("正在读取安全状态并保存完整任务…");
        setAcknowledged(0);
        setTotal(0);
        this.invalidated = false;
        this.kind = request.getKind();
        this.candidate = null;
        this.permit = null;
        this.lease = null;
        String connectionKey = this.endpoint.getConnectionKey();
        Intrinsics.checkNotNull(connectionKey);
        ManualMotionSession manualSession = profile == null ? getManualSession() : null;
        MachineSafety safety = getSafety();
        if (safety == null) {
            safety = null;
        } else if (modeOverride != null) {
            safety = MachineSafety.copy$default(safety, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, false, false, false, false, false, false, 0.0d, false, 0.0d, 0.0d, 0.0d, 0.0d, null, modeOverride, 33554431, null);
        }
        if (profile != null && (mode = profile.getMode()) != null) {
            modePreferencesInvoke = mode;
        } else if (modeOverride == null) {
            mode = safety != null ? safety.getMode() : null;
            if (mode == null) {
                Function0<ModePreferences> function0 = this.modeSettings;
                if (function0 != null) {
                    modePreferencesInvoke = function0.invoke();
                }
            } else {
                modePreferencesInvoke = mode;
            }
        } else {
            modePreferencesInvoke = modeOverride;
        }
        if (modePreferencesInvoke != null) {
            c = 1;
            boolean z4 = modePreferencesInvoke.getLaser();
            this.backgroundTaskAllowed = !z4;
            if (manualSession != null) {
                z = c;
            } else {
                if (profile != null) {
                    kindArr = new MotionRequest.Kind[3];
                    z2 = false;
                    kindArr[0] = MotionRequest.Kind.JOG;
                    kindArr[c] = MotionRequest.Kind.PEN_UP;
                    kindArr[2] = MotionRequest.Kind.PEN_DOWN;
                    if (CollectionsKt.listOf((Object[]) kindArr).contains(request.getKind())) {
                        z = c;
                    }
                } else {
                    z2 = false;
                }
                z = z2;
            }
            setLastWasManual(z);
            setLastWasTrial(z3);
            this.preparedCompletion = this.completionOptions.invoke();
            this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MotionController$prepare$1(this, connectionKey, profile, safety, zContains, request, manualSession, zContains2, null), 3, null);
        }
        c = 1;
        this.backgroundTaskAllowed = !z4;
        if (manualSession != null) {
            z = c;
        } else {
            if (profile != null) {
                kindArr = new MotionRequest.Kind[3];
                z2 = false;
                kindArr[0] = MotionRequest.Kind.JOG;
                kindArr[c] = MotionRequest.Kind.PEN_UP;
                kindArr[2] = MotionRequest.Kind.PEN_DOWN;
                if (CollectionsKt.listOf((Object[]) kindArr).contains(request.getKind())) {
                    z = c;
                }
            } else {
                z2 = false;
            }
            z = z2;
        }
        setLastWasManual(z);
        setLastWasTrial(z3);
        this.preparedCompletion = this.completionOptions.invoke();
        this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MotionController$prepare$1(this, connectionKey, profile, safety, zContains, request, manualSession, zContains2, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$dismiss$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$dismiss$1", m455f = "MotionController.kt", m456i = {}, m457l = {334}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21541 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21541(MotionPlan motionPlan, Continuation<? super C21541> continuation) {
            super(2, continuation);
            this.$plan = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionController.this.new C21541(this.$plan, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21541) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$dismiss$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$dismiss$1$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
            final /* synthetic */ MotionPlan $plan;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MotionController motionController, MotionPlan motionPlan, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$plan, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM8696constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MotionController motionController = this.this$0;
                MotionPlan motionPlan = this.$plan;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    motionController.store.record(motionPlan, "DENIED", 0, "用户取消，未申请许可");
                    objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m8695boximpl(objM8696constructorimpl);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(MotionController.this, this.$plan, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            MotionController.this.reloadHistory();
            return Unit.INSTANCE;
        }
    }

    public final void dismiss() {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "取消机器任务确认");
        }
        if (getPhase() == Phase.READY) {
            MotionPlan motionPlan = this.candidate;
            setConfirmation(false);
            this.candidate = null;
            setPhase(Phase.IDLE);
            setMessage("已取消，未申请许可或移动机器");
            this.reader = null;
            this.endpoint.release();
            if (motionPlan != null) {
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21541(motionPlan, null), 3, null);
            }
        }
    }

    public final void confirm() {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "确认执行机器任务：" + getTitle());
        }
        MotionPlan motionPlan = this.candidate;
        if (motionPlan != null && getPhase() == Phase.READY && getConfirmation()) {
            setConfirmation(false);
            startPrepared(motionPlan);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPrepared(MotionPlan plan) {
        String str;
        if (getPhase() == Phase.READY && this.candidate == plan) {
            setPhase(Phase.AUTHORIZING);
            if (plan.isLocalControl()) {
                str = "正在本机校验手动动作…";
            } else {
                str = plan.getIsTrialWrite() ? "正在校验固定内容试写任务…" : "正在申请并验证本次书写许可…";
            }
            setMessage(str);
            this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21761(plan, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1", m455f = "MotionController.kt", m456i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16}, m457l = {349, 351, 357, 373, Videoio.CAP_PROP_XI_AG_MAX_LIMIT, 425, 473, Videoio.CAP_PROP_XI_IMAGE_IS_COLOR, Videoio.CAP_PROP_XI_CC_MATRIX_03, Videoio.CAP_PROP_XI_CC_MATRIX_31, 496, Videoio.CAP_PROP_XI_TRG_SELECTOR, 502, 512, 513, Videoio.CAP_PROP_XI_LENS_FOCAL_LENGTH, Videoio.CAP_PROP_XI_LENS_FOCAL_LENGTH}, m458m = "invokeSuspend", m459n = {"$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "$this$launch", PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "continuousWriting", "batchedDispatch", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "continuousWriting", "batchedDispatch", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "recovery", "continuousWriting", "batchedDispatch", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "recovery", "continuousWriting", "batchedDispatch", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "waitingAt", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "waitingAt", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", NotificationCompat.CATEGORY_STATUS, "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "waitingAt", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, PDPageLabelRange.STYLE_ROMAN_LOWER, "authorization", "verified", "current", "firstWritingAck", OperatorName.CLOSE_AND_STROKE, "persistedAck", "lastCheckpoint", "queuedReturn", "completion", "continuousWriting", "batchedDispatch", "deadline", "recordedReadOnly", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, "e", "recovery", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, "e", "recovery", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, "e", "recovery", "$this$launch", NotificationCompat.CATEGORY_PROGRESS, "e", "recovery"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "I$2", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "I$2", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "J$0", "I$2", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "J$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class C21761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$WhenMappings */
        /* JADX INFO: compiled from: MotionController.kt */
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
        C21761(MotionPlan motionPlan, Continuation<? super C21761> continuation) {
            super(2, continuation);
            this.$plan = motionPlan;
        }

        static final String invokeSuspend$lambda$14$lambda$13(String str) {
            return str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21761 c21761 = MotionController.this.new C21761(this.$plan, continuation);
            c21761.L$0 = obj;
            return c21761;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:177:0x05fe  */
        /* JADX WARN: Code duplicated, block: B:339:0x0b6c  */
        /* JADX WARN: Code duplicated, block: B:342:0x0b8a A[Catch: all -> 0x0fdf, Exception -> 0x0fe2, TryCatch #12 {Exception -> 0x0fe2, blocks: (B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:290:0x09a2, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:344:0x0ba2 A[Catch: all -> 0x0fdf, Exception -> 0x0fe2, TryCatch #12 {Exception -> 0x0fe2, blocks: (B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:290:0x09a2, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:351:0x0bca A[Catch: Exception -> 0x0bee, all -> 0x0fdf, TryCatch #3 {Exception -> 0x0bee, blocks: (B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2), top: B:601:0x0bc0 }] */
        /* JADX WARN: Code duplicated, block: B:353:0x0bd2 A[Catch: Exception -> 0x0bee, all -> 0x0fdf, TRY_LEAVE, TryCatch #3 {Exception -> 0x0bee, blocks: (B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2), top: B:601:0x0bc0 }] */
        /* JADX WARN: Code duplicated, block: B:359:0x0be8  */
        /* JADX WARN: Code duplicated, block: B:367:0x0c06 A[Catch: Exception -> 0x0fab, all -> 0x0fdf, TRY_LEAVE, TryCatch #28 {all -> 0x0fdf, blocks: (B:584:0x11c2, B:587:0x11cd, B:577:0x1188, B:579:0x1190, B:566:0x1139, B:563:0x110d, B:435:0x0e76, B:447:0x0e9e, B:449:0x0ea7, B:452:0x0ecf, B:455:0x0edc, B:457:0x0ef4, B:459:0x0ef9, B:461:0x0f05, B:466:0x0f22, B:468:0x0f2a, B:470:0x0f30, B:465:0x0f18, B:471:0x0f3b, B:473:0x0f55, B:442:0x0e8f, B:404:0x0dba, B:407:0x0dc4, B:430:0x0e10, B:432:0x0e2c, B:411:0x0dd8, B:425:0x0df6, B:426:0x0dfc, B:427:0x0e03, B:429:0x0e0a, B:415:0x0de1, B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2, B:355:0x0bdb, B:365:0x0bfe, B:367:0x0c06, B:490:0x0f9e, B:491:0x0faa, B:494:0x0fb1, B:495:0x0fc1, B:290:0x09a2, B:319:0x0aad, B:320:0x0ab8, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:371:0x0c5b  */
        /* JADX WARN: Code duplicated, block: B:374:0x0c7e A[Catch: all -> 0x0320, Exception -> 0x0f96, TryCatch #0 {all -> 0x0320, blocks: (B:553:0x10ae, B:555:0x10b2, B:557:0x10ba, B:559:0x10ca, B:570:0x1145, B:573:0x1151, B:589:0x11d4, B:594:0x120c, B:328:0x0afb, B:372:0x0c63, B:374:0x0c7e, B:376:0x0c86, B:379:0x0c8e, B:382:0x0c98, B:387:0x0ca7, B:396:0x0d16, B:398:0x0d1c, B:482:0x0f74, B:483:0x0f86, B:484:0x0f92, B:66:0x0314, B:254:0x08ac, B:272:0x0902, B:274:0x090a, B:171:0x05f0), top: B:598:0x0016 }] */
        /* JADX WARN: Code duplicated, block: B:376:0x0c86 A[Catch: all -> 0x0320, Exception -> 0x0f96, TryCatch #0 {all -> 0x0320, blocks: (B:553:0x10ae, B:555:0x10b2, B:557:0x10ba, B:559:0x10ca, B:570:0x1145, B:573:0x1151, B:589:0x11d4, B:594:0x120c, B:328:0x0afb, B:372:0x0c63, B:374:0x0c7e, B:376:0x0c86, B:379:0x0c8e, B:382:0x0c98, B:387:0x0ca7, B:396:0x0d16, B:398:0x0d1c, B:482:0x0f74, B:483:0x0f86, B:484:0x0f92, B:66:0x0314, B:254:0x08ac, B:272:0x0902, B:274:0x090a, B:171:0x05f0), top: B:598:0x0016 }] */
        /* JADX WARN: Code duplicated, block: B:382:0x0c98 A[Catch: all -> 0x0320, Exception -> 0x0f96, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0320, blocks: (B:553:0x10ae, B:555:0x10b2, B:557:0x10ba, B:559:0x10ca, B:570:0x1145, B:573:0x1151, B:589:0x11d4, B:594:0x120c, B:328:0x0afb, B:372:0x0c63, B:374:0x0c7e, B:376:0x0c86, B:379:0x0c8e, B:382:0x0c98, B:387:0x0ca7, B:396:0x0d16, B:398:0x0d1c, B:482:0x0f74, B:483:0x0f86, B:484:0x0f92, B:66:0x0314, B:254:0x08ac, B:272:0x0902, B:274:0x090a, B:171:0x05f0), top: B:598:0x0016 }] */
        /* JADX WARN: Code duplicated, block: B:384:0x0c9e  */
        /* JADX WARN: Code duplicated, block: B:385:0x0ca1  */
        /* JADX WARN: Code duplicated, block: B:391:0x0d02  */
        /* JADX WARN: Code duplicated, block: B:395:0x0d14  */
        /* JADX WARN: Code duplicated, block: B:398:0x0d1c A[Catch: all -> 0x0320, Exception -> 0x0f96, TRY_LEAVE, TryCatch #0 {all -> 0x0320, blocks: (B:553:0x10ae, B:555:0x10b2, B:557:0x10ba, B:559:0x10ca, B:570:0x1145, B:573:0x1151, B:589:0x11d4, B:594:0x120c, B:328:0x0afb, B:372:0x0c63, B:374:0x0c7e, B:376:0x0c86, B:379:0x0c8e, B:382:0x0c98, B:387:0x0ca7, B:396:0x0d16, B:398:0x0d1c, B:482:0x0f74, B:483:0x0f86, B:484:0x0f92, B:66:0x0314, B:254:0x08ac, B:272:0x0902, B:274:0x090a, B:171:0x05f0), top: B:598:0x0016 }] */
        /* JADX WARN: Code duplicated, block: B:401:0x0d83  */
        /* JADX WARN: Code duplicated, block: B:403:0x0dae  */
        /* JADX WARN: Code duplicated, block: B:407:0x0dc4 A[Catch: Exception -> 0x0dd5, all -> 0x0fdf, TRY_ENTER, TRY_LEAVE, TryCatch #28 {all -> 0x0fdf, blocks: (B:584:0x11c2, B:587:0x11cd, B:577:0x1188, B:579:0x1190, B:566:0x1139, B:563:0x110d, B:435:0x0e76, B:447:0x0e9e, B:449:0x0ea7, B:452:0x0ecf, B:455:0x0edc, B:457:0x0ef4, B:459:0x0ef9, B:461:0x0f05, B:466:0x0f22, B:468:0x0f2a, B:470:0x0f30, B:465:0x0f18, B:471:0x0f3b, B:473:0x0f55, B:442:0x0e8f, B:404:0x0dba, B:407:0x0dc4, B:430:0x0e10, B:432:0x0e2c, B:411:0x0dd8, B:425:0x0df6, B:426:0x0dfc, B:427:0x0e03, B:429:0x0e0a, B:415:0x0de1, B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2, B:355:0x0bdb, B:365:0x0bfe, B:367:0x0c06, B:490:0x0f9e, B:491:0x0faa, B:494:0x0fb1, B:495:0x0fc1, B:290:0x09a2, B:319:0x0aad, B:320:0x0ab8, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:411:0x0dd8 A[Catch: Exception -> 0x0f68, all -> 0x0fdf, TRY_ENTER, TryCatch #8 {Exception -> 0x0f68, blocks: (B:404:0x0dba, B:430:0x0e10, B:411:0x0dd8, B:429:0x0e0a, B:415:0x0de1), top: B:608:0x0dba }] */
        /* JADX WARN: Code duplicated, block: B:413:0x0dde  */
        /* JADX WARN: Code duplicated, block: B:415:0x0de1 A[Catch: Exception -> 0x0f68, all -> 0x0fdf, TRY_LEAVE, TryCatch #8 {Exception -> 0x0f68, blocks: (B:404:0x0dba, B:430:0x0e10, B:411:0x0dd8, B:429:0x0e0a, B:415:0x0de1), top: B:608:0x0dba }] */
        /* JADX WARN: Code duplicated, block: B:418:0x0dec  */
        /* JADX WARN: Code duplicated, block: B:420:0x0def  */
        /* JADX WARN: Code duplicated, block: B:422:0x0df2  */
        /* JADX WARN: Code duplicated, block: B:425:0x0df6 A[Catch: Exception -> 0x0dd5, all -> 0x0fdf, TRY_ENTER, TryCatch #28 {all -> 0x0fdf, blocks: (B:584:0x11c2, B:587:0x11cd, B:577:0x1188, B:579:0x1190, B:566:0x1139, B:563:0x110d, B:435:0x0e76, B:447:0x0e9e, B:449:0x0ea7, B:452:0x0ecf, B:455:0x0edc, B:457:0x0ef4, B:459:0x0ef9, B:461:0x0f05, B:466:0x0f22, B:468:0x0f2a, B:470:0x0f30, B:465:0x0f18, B:471:0x0f3b, B:473:0x0f55, B:442:0x0e8f, B:404:0x0dba, B:407:0x0dc4, B:430:0x0e10, B:432:0x0e2c, B:411:0x0dd8, B:425:0x0df6, B:426:0x0dfc, B:427:0x0e03, B:429:0x0e0a, B:415:0x0de1, B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2, B:355:0x0bdb, B:365:0x0bfe, B:367:0x0c06, B:490:0x0f9e, B:491:0x0faa, B:494:0x0fb1, B:495:0x0fc1, B:290:0x09a2, B:319:0x0aad, B:320:0x0ab8, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:426:0x0dfc A[Catch: Exception -> 0x0dd5, all -> 0x0fdf, TryCatch #28 {all -> 0x0fdf, blocks: (B:584:0x11c2, B:587:0x11cd, B:577:0x1188, B:579:0x1190, B:566:0x1139, B:563:0x110d, B:435:0x0e76, B:447:0x0e9e, B:449:0x0ea7, B:452:0x0ecf, B:455:0x0edc, B:457:0x0ef4, B:459:0x0ef9, B:461:0x0f05, B:466:0x0f22, B:468:0x0f2a, B:470:0x0f30, B:465:0x0f18, B:471:0x0f3b, B:473:0x0f55, B:442:0x0e8f, B:404:0x0dba, B:407:0x0dc4, B:430:0x0e10, B:432:0x0e2c, B:411:0x0dd8, B:425:0x0df6, B:426:0x0dfc, B:427:0x0e03, B:429:0x0e0a, B:415:0x0de1, B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2, B:355:0x0bdb, B:365:0x0bfe, B:367:0x0c06, B:490:0x0f9e, B:491:0x0faa, B:494:0x0fb1, B:495:0x0fc1, B:290:0x09a2, B:319:0x0aad, B:320:0x0ab8, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:427:0x0e03 A[Catch: Exception -> 0x0dd5, all -> 0x0fdf, TRY_LEAVE, TryCatch #28 {all -> 0x0fdf, blocks: (B:584:0x11c2, B:587:0x11cd, B:577:0x1188, B:579:0x1190, B:566:0x1139, B:563:0x110d, B:435:0x0e76, B:447:0x0e9e, B:449:0x0ea7, B:452:0x0ecf, B:455:0x0edc, B:457:0x0ef4, B:459:0x0ef9, B:461:0x0f05, B:466:0x0f22, B:468:0x0f2a, B:470:0x0f30, B:465:0x0f18, B:471:0x0f3b, B:473:0x0f55, B:442:0x0e8f, B:404:0x0dba, B:407:0x0dc4, B:430:0x0e10, B:432:0x0e2c, B:411:0x0dd8, B:425:0x0df6, B:426:0x0dfc, B:427:0x0e03, B:429:0x0e0a, B:415:0x0de1, B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2, B:355:0x0bdb, B:365:0x0bfe, B:367:0x0c06, B:490:0x0f9e, B:491:0x0faa, B:494:0x0fb1, B:495:0x0fc1, B:290:0x09a2, B:319:0x0aad, B:320:0x0ab8, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:429:0x0e0a A[Catch: Exception -> 0x0f68, all -> 0x0fdf, TRY_ENTER, TryCatch #8 {Exception -> 0x0f68, blocks: (B:404:0x0dba, B:430:0x0e10, B:411:0x0dd8, B:429:0x0e0a, B:415:0x0de1), top: B:608:0x0dba }] */
        /* JADX WARN: Code duplicated, block: B:434:0x0e74  */
        /* JADX WARN: Code duplicated, block: B:437:0x0e85  */
        /* JADX WARN: Code duplicated, block: B:442:0x0e8f A[Catch: Exception -> 0x0f65, all -> 0x0fdf, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x0f65, blocks: (B:435:0x0e76, B:447:0x0e9e, B:442:0x0e8f, B:432:0x0e2c), top: B:614:0x0e2c }] */
        /* JADX WARN: Code duplicated, block: B:444:0x0e97  */
        /* JADX WARN: Code duplicated, block: B:446:0x0e9b  */
        /* JADX WARN: Code duplicated, block: B:451:0x0ecd A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:456:0x0ef3  */
        /* JADX WARN: Code duplicated, block: B:459:0x0ef9 A[Catch: Exception -> 0x0fc2, all -> 0x0fdf, TryCatch #28 {all -> 0x0fdf, blocks: (B:584:0x11c2, B:587:0x11cd, B:577:0x1188, B:579:0x1190, B:566:0x1139, B:563:0x110d, B:435:0x0e76, B:447:0x0e9e, B:449:0x0ea7, B:452:0x0ecf, B:455:0x0edc, B:457:0x0ef4, B:459:0x0ef9, B:461:0x0f05, B:466:0x0f22, B:468:0x0f2a, B:470:0x0f30, B:465:0x0f18, B:471:0x0f3b, B:473:0x0f55, B:442:0x0e8f, B:404:0x0dba, B:407:0x0dc4, B:430:0x0e10, B:432:0x0e2c, B:411:0x0dd8, B:425:0x0df6, B:426:0x0dfc, B:427:0x0e03, B:429:0x0e0a, B:415:0x0de1, B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2, B:355:0x0bdb, B:365:0x0bfe, B:367:0x0c06, B:490:0x0f9e, B:491:0x0faa, B:494:0x0fb1, B:495:0x0fc1, B:290:0x09a2, B:319:0x0aad, B:320:0x0ab8, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:468:0x0f2a A[Catch: Exception -> 0x0fc2, all -> 0x0fdf, TryCatch #28 {all -> 0x0fdf, blocks: (B:584:0x11c2, B:587:0x11cd, B:577:0x1188, B:579:0x1190, B:566:0x1139, B:563:0x110d, B:435:0x0e76, B:447:0x0e9e, B:449:0x0ea7, B:452:0x0ecf, B:455:0x0edc, B:457:0x0ef4, B:459:0x0ef9, B:461:0x0f05, B:466:0x0f22, B:468:0x0f2a, B:470:0x0f30, B:465:0x0f18, B:471:0x0f3b, B:473:0x0f55, B:442:0x0e8f, B:404:0x0dba, B:407:0x0dc4, B:430:0x0e10, B:432:0x0e2c, B:411:0x0dd8, B:425:0x0df6, B:426:0x0dfc, B:427:0x0e03, B:429:0x0e0a, B:415:0x0de1, B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2, B:355:0x0bdb, B:365:0x0bfe, B:367:0x0c06, B:490:0x0f9e, B:491:0x0faa, B:494:0x0fb1, B:495:0x0fc1, B:290:0x09a2, B:319:0x0aad, B:320:0x0ab8, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:473:0x0f55 A[Catch: Exception -> 0x0fc2, all -> 0x0fdf, TRY_LEAVE, TryCatch #28 {all -> 0x0fdf, blocks: (B:584:0x11c2, B:587:0x11cd, B:577:0x1188, B:579:0x1190, B:566:0x1139, B:563:0x110d, B:435:0x0e76, B:447:0x0e9e, B:449:0x0ea7, B:452:0x0ecf, B:455:0x0edc, B:457:0x0ef4, B:459:0x0ef9, B:461:0x0f05, B:466:0x0f22, B:468:0x0f2a, B:470:0x0f30, B:465:0x0f18, B:471:0x0f3b, B:473:0x0f55, B:442:0x0e8f, B:404:0x0dba, B:407:0x0dc4, B:430:0x0e10, B:432:0x0e2c, B:411:0x0dd8, B:425:0x0df6, B:426:0x0dfc, B:427:0x0e03, B:429:0x0e0a, B:415:0x0de1, B:340:0x0b78, B:342:0x0b8a, B:344:0x0ba2, B:346:0x0bac, B:349:0x0bc0, B:351:0x0bca, B:353:0x0bd2, B:355:0x0bdb, B:365:0x0bfe, B:367:0x0c06, B:490:0x0f9e, B:491:0x0faa, B:494:0x0fb1, B:495:0x0fc1, B:290:0x09a2, B:319:0x0aad, B:320:0x0ab8, B:324:0x0ac3), top: B:616:0x09a2 }] */
        /* JADX WARN: Code duplicated, block: B:475:0x0f5c  */
        /* JADX WARN: Code duplicated, block: B:483:0x0f86 A[Catch: all -> 0x0320, Exception -> 0x0f93, TryCatch #0 {all -> 0x0320, blocks: (B:553:0x10ae, B:555:0x10b2, B:557:0x10ba, B:559:0x10ca, B:570:0x1145, B:573:0x1151, B:589:0x11d4, B:594:0x120c, B:328:0x0afb, B:372:0x0c63, B:374:0x0c7e, B:376:0x0c86, B:379:0x0c8e, B:382:0x0c98, B:387:0x0ca7, B:396:0x0d16, B:398:0x0d1c, B:482:0x0f74, B:483:0x0f86, B:484:0x0f92, B:66:0x0314, B:254:0x08ac, B:272:0x0902, B:274:0x090a, B:171:0x05f0), top: B:598:0x0016 }] */
        /* JADX WARN: Code duplicated, block: B:601:0x0bc0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:632:0x0afb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:686:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:687:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:688:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x007c: MOVE (r10 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:23:0x007c */
        /* JADX WARN: Path cross not found for [B:601:0x0bc0, B:364:0x0bf8], limit reached: 643 */
        /* JADX WARN: Type inference failed for: r10v0 */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v100 */
        /* JADX WARN: Type inference failed for: r10v101 */
        /* JADX WARN: Type inference failed for: r10v102 */
        /* JADX WARN: Type inference failed for: r10v103 */
        /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v13, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v15, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r10v17 */
        /* JADX WARN: Type inference failed for: r10v18 */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v32 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v43 */
        /* JADX WARN: Type inference failed for: r10v44, types: [boolean] */
        /* JADX WARN: Type inference failed for: r10v46 */
        /* JADX WARN: Type inference failed for: r10v47 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v51, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v56 */
        /* JADX WARN: Type inference failed for: r10v57 */
        /* JADX WARN: Type inference failed for: r10v60 */
        /* JADX WARN: Type inference failed for: r10v63 */
        /* JADX WARN: Type inference failed for: r10v64 */
        /* JADX WARN: Type inference failed for: r10v65 */
        /* JADX WARN: Type inference failed for: r10v66, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r10v67 */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v70 */
        /* JADX WARN: Type inference failed for: r10v73 */
        /* JADX WARN: Type inference failed for: r10v75 */
        /* JADX WARN: Type inference failed for: r10v77, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v80 */
        /* JADX WARN: Type inference failed for: r10v85 */
        /* JADX WARN: Type inference failed for: r10v86 */
        /* JADX WARN: Type inference failed for: r10v87, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v89 */
        /* JADX WARN: Type inference failed for: r10v92 */
        /* JADX WARN: Type inference failed for: r10v93 */
        /* JADX WARN: Type inference failed for: r10v94, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r10v95 */
        /* JADX WARN: Type inference failed for: r10v96 */
        /* JADX WARN: Type inference failed for: r10v97 */
        /* JADX WARN: Type inference failed for: r10v98 */
        /* JADX WARN: Type inference failed for: r10v99 */
        /* JADX WARN: Type inference failed for: r13v0 */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v100 */
        /* JADX WARN: Type inference failed for: r13v101 */
        /* JADX WARN: Type inference failed for: r13v102 */
        /* JADX WARN: Type inference failed for: r13v103 */
        /* JADX WARN: Type inference failed for: r13v104 */
        /* JADX WARN: Type inference failed for: r13v105 */
        /* JADX WARN: Type inference failed for: r13v106 */
        /* JADX WARN: Type inference failed for: r13v107 */
        /* JADX WARN: Type inference failed for: r13v108 */
        /* JADX WARN: Type inference failed for: r13v109 */
        /* JADX WARN: Type inference failed for: r13v110 */
        /* JADX WARN: Type inference failed for: r13v111 */
        /* JADX WARN: Type inference failed for: r13v13, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r13v14 */
        /* JADX WARN: Type inference failed for: r13v16 */
        /* JADX WARN: Type inference failed for: r13v17 */
        /* JADX WARN: Type inference failed for: r13v2 */
        /* JADX WARN: Type inference failed for: r13v20 */
        /* JADX WARN: Type inference failed for: r13v21 */
        /* JADX WARN: Type inference failed for: r13v22 */
        /* JADX WARN: Type inference failed for: r13v23 */
        /* JADX WARN: Type inference failed for: r13v27 */
        /* JADX WARN: Type inference failed for: r13v29 */
        /* JADX WARN: Type inference failed for: r13v30 */
        /* JADX WARN: Type inference failed for: r13v31 */
        /* JADX WARN: Type inference failed for: r13v32 */
        /* JADX WARN: Type inference failed for: r13v33 */
        /* JADX WARN: Type inference failed for: r13v35 */
        /* JADX WARN: Type inference failed for: r13v36 */
        /* JADX WARN: Type inference failed for: r13v4 */
        /* JADX WARN: Type inference failed for: r13v41 */
        /* JADX WARN: Type inference failed for: r13v44 */
        /* JADX WARN: Type inference failed for: r13v47 */
        /* JADX WARN: Type inference failed for: r13v50 */
        /* JADX WARN: Type inference failed for: r13v57 */
        /* JADX WARN: Type inference failed for: r13v58 */
        /* JADX WARN: Type inference failed for: r13v59 */
        /* JADX WARN: Type inference failed for: r13v6 */
        /* JADX WARN: Type inference failed for: r13v60, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r13v64 */
        /* JADX WARN: Type inference failed for: r13v65 */
        /* JADX WARN: Type inference failed for: r13v66, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r13v67 */
        /* JADX WARN: Type inference failed for: r13v7 */
        /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r13v81 */
        /* JADX WARN: Type inference failed for: r13v84 */
        /* JADX WARN: Type inference failed for: r13v85 */
        /* JADX WARN: Type inference failed for: r13v9 */
        /* JADX WARN: Type inference failed for: r13v92 */
        /* JADX WARN: Type inference failed for: r13v93 */
        /* JADX WARN: Type inference failed for: r13v96 */
        /* JADX WARN: Type inference failed for: r13v97 */
        /* JADX WARN: Type inference failed for: r13v98 */
        /* JADX WARN: Type inference failed for: r13v99 */
        /* JADX WARN: Type inference failed for: r15v18 */
        /* JADX WARN: Type inference failed for: r15v19 */
        /* JADX WARN: Type inference failed for: r15v20, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r25v1 */
        /* JADX WARN: Type inference failed for: r25v10 */
        /* JADX WARN: Type inference failed for: r25v11 */
        /* JADX WARN: Type inference failed for: r25v12 */
        /* JADX WARN: Type inference failed for: r25v13 */
        /* JADX WARN: Type inference failed for: r25v14 */
        /* JADX WARN: Type inference failed for: r25v21 */
        /* JADX WARN: Type inference failed for: r25v31 */
        /* JADX WARN: Type inference failed for: r25v32 */
        /* JADX WARN: Type inference failed for: r25v34 */
        /* JADX WARN: Type inference failed for: r25v35 */
        /* JADX WARN: Type inference failed for: r25v36 */
        /* JADX WARN: Type inference failed for: r25v4 */
        /* JADX WARN: Type inference failed for: r25v5 */
        /* JADX WARN: Type inference failed for: r25v6 */
        /* JADX WARN: Type inference failed for: r25v7 */
        /* JADX WARN: Type inference failed for: r25v8 */
        /* JADX WARN: Type inference failed for: r25v9 */
        /* JADX WARN: Type inference failed for: r2v15 */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v58 */
        /* JADX WARN: Type inference failed for: r2v62, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v63 */
        /* JADX WARN: Type inference failed for: r2v82 */
        /* JADX WARN: Type inference failed for: r2v84, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r2v85 */
        /* JADX WARN: Type inference failed for: r3v0, types: [int] */
        /* JADX WARN: Type inference failed for: r3v100 */
        /* JADX WARN: Type inference failed for: r3v105 */
        /* JADX WARN: Type inference failed for: r3v129 */
        /* JADX WARN: Type inference failed for: r3v161 */
        /* JADX WARN: Type inference failed for: r4v69, types: [boolean] */
        /* JADX WARN: Type inference failed for: r5v34, types: [boolean] */
        /* JADX WARN: Type inference failed for: r8v23 */
        /* JADX WARN: Type inference failed for: r8v24 */
        /* JADX WARN: Type inference failed for: r8v25 */
        /* JADX WARN: Type inference failed for: r8v26 */
        /* JADX WARN: Type inference failed for: r8v29 */
        /* JADX WARN: Type inference failed for: r8v30 */
        /* JADX WARN: Type inference failed for: r8v31 */
        /* JADX WARN: Type inference failed for: r8v32 */
        /* JADX WARN: Type inference failed for: r8v34, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v36 */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:391:0x0d02 -> B:392:0x0d08). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:482:0x0f74 -> B:656:0x0af3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r44) {
            /*
                Method dump skipped, instruction units count: 4672
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.C21761.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$2", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionPlan $plan;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(MotionController motionController, MotionPlan motionPlan, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$plan, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.store.verify(this.$plan);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$5", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionPlan $plan;
            final /* synthetic */ WritePermitVerifier.VerifiedPlan $verified;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(MotionController motionController, MotionPlan motionPlan, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
                this.$verified = verifiedPlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.this$0, this.$plan, this.$verified, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                String str2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.store.verify(this.$plan);
                    if (this.$plan.isPageWrite()) {
                        str = "DISPATCHING";
                    } else if (this.$plan.getIsTrialWrite() || this.$plan.isLocalControl()) {
                        str = "VERIFIED";
                    } else {
                        str = "AUTHORIZED";
                    }
                    MotionJobStore motionJobStore = this.this$0.store;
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
                    motionJobStore.record(motionPlan, str, 0, str2);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        static final boolean invokeSuspend$lambda$4(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway) {
            return !motionController.invalidated && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey()) && grblReadGateway.getControllerGeneration() == motionController.preparedControllerGeneration && motionController.coordinatesUnchanged(motionPlan);
        }

        static final boolean invokeSuspend$lambda$5(MotionController motionController, MotionPlan motionPlan) {
            return !motionController.invalidated && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey()) && motionController.coordinatesUnchanged(motionPlan);
        }

        static final boolean invokeSuspend$lambda$8(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, WritePermitVerifier.VerifiedPlan verifiedPlan, MotionAuthority.Lease lease) {
            if (!motionController.invalidated && motionController.candidate == motionPlan && motionController.reader == grblReadGateway && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey()) && grblReadGateway.getControllerGeneration() == motionController.preparedControllerGeneration && motionController.coordinatesUnchanged(motionPlan)) {
                return verifiedPlan.getPageScoped() || lease.getValid();
            }
            return false;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$11, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$11", m455f = "MotionController.kt", m456i = {1, 1, 2, 2}, m457l = {381, 386, 389}, m458m = "invokeSuspend", m459n = {"remaining", "count", "remaining", "count"}, m460s = {"L$0", "I$0", "L$0", "I$0"})
        static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionAuthority.Lease $authorization;
            final /* synthetic */ CompletableDeferred<Unit> $firstWritingAck;
            final /* synthetic */ MotionPlan $plan;

            /* JADX INFO: renamed from: $r */
            final /* synthetic */ GrblReadGateway f337$r;
            final /* synthetic */ WritePermitVerifier.VerifiedPlan $verified;
            int I$0;
            Object L$0;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass11(CompletableDeferred<Unit> completableDeferred, MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionAuthority.Lease lease, WritePermitVerifier.VerifiedPlan verifiedPlan, Continuation<? super AnonymousClass11> continuation) {
                super(2, continuation);
                this.$firstWritingAck = completableDeferred;
                this.this$0 = motionController;
                this.$plan = motionPlan;
                this.f337$r = grblReadGateway;
                this.$authorization = lease;
                this.$verified = verifiedPlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass11(this.$firstWritingAck, this.this$0, this.$plan, this.f337$r, this.$authorization, this.$verified, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass11) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Can't wrap try/catch for region: R(5:23|(1:28)(1:27)|29|46|30) */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x00b9, code lost:
            
                if (r5.reportProgress(r6, r7, r8, r9, r13) == r0) goto L36;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d1 -> B:17:0x003f). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    Method dump skipped, instruction units count: 218
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.C21761.AnonymousClass11.invokeSuspend(java.lang.Object):java.lang.Object");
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
            BuildersKt__Builders_commonKt.launch$default(motionController.scope, null, null, new MotionController$startPrepared$1$12$1(motionController, motionPlan, grblReadGateway, grblStatus, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$13, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$13", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass13 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionPlan $plan;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass13(MotionController motionController, MotionPlan motionPlan, Continuation<? super AnonymousClass13> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass13(this.this$0, this.$plan, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass13) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    MotionJobStore motionJobStore = this.this$0.store;
                    MotionPlan motionPlan = this.$plan;
                    motionJobStore.record(motionPlan, "DISPATCHING", 0, "即将连续发送第1–" + motionPlan.getLines().size() + "行；期间保存的确认数可能滞后，异常退出不得重发或续写");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", ""}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15", m455f = "MotionController.kt", m456i = {2, 2, 2, 3, 4, 5, 6, 7, 7, 8, 8, 9}, m457l = {Videoio.CAP_PROP_XI_BINNING_PATTERN, 453, 457, 458, Videoio.CAP_PROP_XI_LIMIT_BANDWIDTH, Videoio.CAP_PROP_XI_OUTPUT_DATA_BIT_DEPTH, Videoio.CAP_PROP_XI_IMAGE_DATA_BIT_DEPTH, Videoio.CAP_PROP_XI_IMAGE_DATA_BIT_DEPTH, Videoio.CAP_PROP_XI_IMAGE_DATA_BIT_DEPTH, Videoio.CAP_PROP_XI_IS_COOLED}, m458m = "invokeSuspend", m459n = {"it", "index", "$i$a$-let-MotionController$startPrepared$1$15$6", "index", "index", "index", "index", "e", "index", "e", "index", "index"}, m460s = {"L$0", "I$0", "I$2", "I$0", "I$0", "I$0", "I$0", "L$0", "I$0", "L$0", "I$0", "I$0"})
        static final class AnonymousClass15 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ boolean $batchedDispatch;
            final /* synthetic */ boolean $continuousWriting;
            final /* synthetic */ CompletableDeferred<Unit> $firstWritingAck;
            final /* synthetic */ Ref.LongRef $lastCheckpoint;
            final /* synthetic */ Ref.IntRef $persistedAck;
            final /* synthetic */ MotionPlan $plan;
            final /* synthetic */ Ref.BooleanRef $queuedReturn;

            /* JADX INFO: renamed from: $r */
            final /* synthetic */ GrblReadGateway f340$r;
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass15(boolean z, GrblReadGateway grblReadGateway, MotionController motionController, Ref.BooleanRef booleanRef, MotionPlan motionPlan, CoroutineScope coroutineScope, boolean z2, Ref.IntRef intRef, Ref.LongRef longRef, CompletableDeferred<Unit> completableDeferred, Continuation<? super AnonymousClass15> continuation) {
                super(1, continuation);
                this.$continuousWriting = z;
                this.f340$r = grblReadGateway;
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
                return new AnonymousClass15(this.$continuousWriting, this.f340$r, this.this$0, this.$queuedReturn, this.$plan, this.$$this$launch, this.$batchedDispatch, this.$persistedAck, this.$lastCheckpoint, this.$firstWritingAck, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((AnonymousClass15) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:110:0x013d A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:111:0x013a A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:114:0x0127 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:16:0x0051 A[PHI: r0 r5
              0x0051: PHI (r0v21 int) = (r0v8 int), (r0v23 int) binds: [B:15:0x004a, B:69:0x01b0] A[DONT_GENERATE, DONT_INLINE]
              0x0051: PHI (r5v17 int) = (r5v6 int), (r5v20 int) binds: [B:15:0x004a, B:69:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:39:0x00f5  */
            /* JADX WARN: Code duplicated, block: B:41:0x0106  */
            /* JADX WARN: Code duplicated, block: B:43:0x010c  */
            /* JADX WARN: Code duplicated, block: B:44:0x0110  */
            /* JADX WARN: Code duplicated, block: B:47:0x011d  */
            /* JADX WARN: Code duplicated, block: B:50:0x012d  */
            /* JADX WARN: Code duplicated, block: B:57:0x0142  */
            /* JADX WARN: Code duplicated, block: B:60:0x015f A[PHI: r0 r5
              0x015f: PHI (r0v25 int) = (r0v5 int), (r0v26 int), (r0v26 int) binds: [B:19:0x0067, B:56:0x0140, B:58:0x015b] A[DONT_GENERATE, DONT_INLINE]
              0x015f: PHI (r5v22 int) = (r5v3 int), (r5v23 int), (r5v23 int) binds: [B:19:0x0067, B:56:0x0140, B:58:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:63:0x0177 A[PHI: r0 r5
              0x0177: PHI (r0v24 int) = (r0v6 int), (r0v25 int) binds: [B:18:0x005e, B:61:0x0173] A[DONT_GENERATE, DONT_INLINE]
              0x0177: PHI (r5v21 int) = (r5v4 int), (r5v22 int) binds: [B:18:0x005e, B:61:0x0173] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:65:0x017b  */
            /* JADX WARN: Code duplicated, block: B:68:0x019e A[PHI: r0 r5
              0x019e: PHI (r0v23 int) = (r0v7 int), (r0v24 int), (r0v24 int) binds: [B:17:0x0055, B:64:0x0179, B:66:0x019a] A[DONT_GENERATE, DONT_INLINE]
              0x019e: PHI (r5v20 int) = (r5v5 int), (r5v21 int), (r5v21 int) binds: [B:17:0x0055, B:64:0x0179, B:66:0x019a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:74:0x01cc  */
            /* JADX WARN: Code duplicated, block: B:90:0x0232  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0230 -> B:102:0x0298). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x025f -> B:102:0x0298). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x0283 -> B:101:0x0286). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 698
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.C21761.AnonymousClass15.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            static final String invokeSuspend$lambda$0() {
                return "GRBL缓存连续发送，最多120字节在途";
            }

            /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2, reason: invalid class name */
            /* JADX INFO: compiled from: MotionController.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 4, 4}, m457l = {Videoio.CAP_PROP_XI_BPC, 447, Videoio.CAP_PROP_XI_WB_KG, Videoio.CAP_PROP_XI_WIDTH, Videoio.CAP_PROP_XI_WIDTH}, m458m = "invokeSuspend", m459n = {"$this$coroutineScope", "checkpoint", "stops", "stop", "$this$coroutineScope", "checkpoint", "stops", "stop", "$this$coroutineScope", "checkpoint", "stops", "$this$coroutineScope", "checkpoint", "$this$coroutineScope", "checkpoint"}, m460s = {"L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ CompletableDeferred<Unit> $firstWritingAck;
                final /* synthetic */ Ref.IntRef $persistedAck;
                final /* synthetic */ MotionPlan $plan;
                final /* synthetic */ Ref.BooleanRef $queuedReturn;

                /* JADX INFO: renamed from: $r */
                final /* synthetic */ GrblReadGateway f341$r;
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
                    this.f341$r = grblReadGateway;
                    this.this$0 = motionController;
                    this.$persistedAck = intRef;
                    this.$firstWritingAck = completableDeferred;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$plan, this.$queuedReturn, this.f341$r, this.this$0, this.$persistedAck, this.$firstWritingAck, continuation);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:36:0x00e0 A[Catch: all -> 0x0200, TryCatch #0 {all -> 0x0200, blocks: (B:14:0x0049, B:53:0x01c9, B:34:0x00da, B:36:0x00e0, B:40:0x013a, B:42:0x0148, B:48:0x017b, B:50:0x0181, B:27:0x00aa, B:28:0x00bd, B:30:0x00c3, B:32:0x00d0, B:33:0x00d4), top: B:64:0x0013 }] */
                /* JADX WARN: Code duplicated, block: B:38:0x0132  */
                /* JADX WARN: Code duplicated, block: B:39:0x0134  */
                /* JADX WARN: Code duplicated, block: B:42:0x0148 A[Catch: all -> 0x0200, TryCatch #0 {all -> 0x0200, blocks: (B:14:0x0049, B:53:0x01c9, B:34:0x00da, B:36:0x00e0, B:40:0x013a, B:42:0x0148, B:48:0x017b, B:50:0x0181, B:27:0x00aa, B:28:0x00bd, B:30:0x00c3, B:32:0x00d0, B:33:0x00d4), top: B:64:0x0013 }] */
                /* JADX WARN: Code duplicated, block: B:44:0x0171  */
                /* JADX WARN: Code duplicated, block: B:45:0x0173  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0173 -> B:46:0x0175). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r26) {
                    /*
                        Method dump skipped, instruction units count: 558
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.C21761.AnonymousClass15.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: MotionController.kt */
                @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<MotionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn>, Object>, SuspendFunction {
                    AnonymousClass1(Object obj) {
                        super(2, obj, MotionController.class, "claimQueuedStopReturn", "claimQueuedStopReturn(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(MotionPlan motionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn> continuation) {
                        return ((MotionController) this.receiver).claimQueuedStopReturn(motionPlan, continuation);
                    }
                }

                /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: MotionController.kt */
                @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                static final /* synthetic */ class C31852 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
                    final /* synthetic */ CompletableDeferred<Unit> $firstWritingAck;
                    final /* synthetic */ MotionPlan $plan;
                    final /* synthetic */ MotionController this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C31852(MotionController motionController, CompletableDeferred<Unit> completableDeferred, MotionPlan motionPlan) {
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
                        C21761.invokeSuspend$acknowledge(this.this$0, this.$firstWritingAck, this.$plan, i);
                    }
                }

                /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$3, reason: invalid class name */
                /* JADX INFO: compiled from: MotionController.kt */
                @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<MotionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn>, Object>, SuspendFunction {
                    AnonymousClass3(Object obj) {
                        super(2, obj, MotionController.class, "claimQueuedStopReturn", "claimQueuedStopReturn(Lcom/example/xie/workbench/machine/MotionPlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(MotionPlan motionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn> continuation) {
                        return ((MotionController) this.receiver).claimQueuedStopReturn(motionPlan, continuation);
                    }
                }

                /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$4, reason: invalid class name */
                /* JADX INFO: compiled from: MotionController.kt */
                @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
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
                        C21761.invokeSuspend$acknowledge(this.this$0, this.$firstWritingAck, this.$plan, i);
                    }
                }

                /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$5, reason: invalid class name */
                /* JADX INFO: compiled from: MotionController.kt */
                @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
                @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$2$5", m455f = "MotionController.kt", m456i = {}, m457l = {Videoio.CAP_PROP_XI_WIDTH}, m458m = "invokeSuspend", m459n = {}, m460s = {})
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

            /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$3, reason: invalid class name */
            /* JADX INFO: compiled from: MotionController.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$3", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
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
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.store.record(this.$plan, "SENDING", this.this$0.getAcknowledged(), "全部指令已接收，等待实际运动完成；异常退出不得重发或续写");
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$7, reason: invalid class name */
            /* JADX INFO: compiled from: MotionController.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$7", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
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
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.store.record(this.$plan, "DISPATCHING", this.this$0.getAcknowledged(), "即将发送第" + (this.$index + 1) + "行；异常退出不得自动重发");
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$15$8, reason: invalid class name */
            /* JADX INFO: compiled from: MotionController.kt */
            @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
            @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$15$8", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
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
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.store.record(this.$plan, "SENDING", this.this$0.getAcknowledged(), "控制器已接收" + this.this$0.getAcknowledged() + "行，不等于运动完成；后续指令可能已发送，异常退出不得重发或续写");
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        static final boolean invokeSuspend$lambda$12(MotionController motionController, MotionPlan motionPlan) {
            return motionController.recoveryAllowed && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey());
        }

        static final Unit invokeSuspend$lambda$14(MotionController motionController, final String str) {
            SessionLog sessionLog = motionController.sessionLog;
            if (sessionLog != null) {
                sessionLog.recordDiagnostic$app("位置不符", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$startPrepared$1$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MotionController.C21761.invokeSuspend$lambda$14$lambda$13(str);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        static final String invokeSuspend$lambda$16(MotionController motionController) {
            return "全部" + motionController.getAcknowledged() + "条指令已确认，仅查询机器是否完成";
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$21, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$21", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass21 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionPlan $plan;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass21(MotionController motionController, MotionPlan motionPlan, Continuation<? super AnonymousClass21> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass21(this.this$0, this.$plan, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass21) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.store.record(this.$plan, "COMPLETED", this.this$0.getAcknowledged(), "全部输入边界已确认且控制器两次确认Idle/最终位置；仍需检查纸面");
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$24, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$24", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass24 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {

            /* JADX INFO: renamed from: $e */
            final /* synthetic */ Exception f342$e;
            final /* synthetic */ MotionPlan $plan;
            final /* synthetic */ MotionPlan $recovery;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass24(MotionController motionController, MotionPlan motionPlan, MotionPlan motionPlan2, Exception exc, Continuation<? super AnonymousClass24> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
                this.$recovery = motionPlan2;
                this.f342$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass24 anonymousClass24 = new AnonymousClass24(this.this$0, this.$plan, this.$recovery, this.f342$e, continuation);
                anonymousClass24.L$0 = obj;
                return anonymousClass24;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
                return ((AnonymousClass24) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM8696constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MotionController motionController = this.this$0;
                MotionPlan motionPlan = this.$plan;
                MotionPlan motionPlan2 = this.$recovery;
                Exception exc = this.f342$e;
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
                    GrblReadGateway grblReadGateway = motionController2.reader;
                    objM8696constructorimpl = Result.m8696constructorimpl(grblReadGateway != null ? Boxing.boxBoolean(grblReadGateway.abort()) : null);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th2));
                }
                return Result.m8695boximpl(objM8696constructorimpl);
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$startPrepared$1$25, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$startPrepared$1$25", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass25 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {

            /* JADX INFO: renamed from: $e */
            final /* synthetic */ Exception f343$e;
            final /* synthetic */ MotionPlan $plan;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass25(MotionController motionController, MotionPlan motionPlan, Exception exc, Continuation<? super AnonymousClass25> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
                this.f343$e = exc;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass25 anonymousClass25 = new AnonymousClass25(this.this$0, this.$plan, this.f343$e, continuation);
                anonymousClass25.L$0 = obj;
                return anonymousClass25;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return ((AnonymousClass25) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM8696constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MotionController motionController = this.this$0;
                MotionPlan motionPlan = this.$plan;
                Exception exc = this.f343$e;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    MotionJobStore motionJobStore = motionController.store;
                    String message = exc.getMessage();
                    if (message == null) {
                        message = "许可未通过";
                    }
                    motionJobStore.record(motionPlan, "DENIED", 0, message);
                    objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m8695boximpl(objM8696constructorimpl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:53:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x016e  */
    /* JADX WARN: Code duplicated, block: B:56:0x017e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0184  */
    /* JADX WARN: Code duplicated, block: B:60:0x018a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0193  */
    /* JADX WARN: Code duplicated, block: B:64:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x0216 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0217  */
    /* JADX WARN: Code duplicated, block: B:73:0x025a  */
    /* JADX WARN: Code duplicated, block: B:76:0x026e  */
    /* JADX WARN: Code duplicated, block: B:79:0x02a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:82:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ec A[RETURN] */
    public final Object authorizeAfterEndingOldPage(MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionAuthority.Lease lease, Continuation<? super Pair<WritePermitVerifier.VerifiedPlan, MachineFrame>> continuation) throws AuthorizationFailure {
        C21441 c21441;
        MotionPlan motionPlan2;
        GrblReadGateway grblReadGateway2;
        long j;
        MotionAuthority.Lease lease2;
        AuthorizationFailure authorizationFailure;
        PendingPage pendingPage;
        MotionPlan motionPlan3;
        MotionAuthority.Lease lease3;
        long j2;
        InterruptedTaskFinalizer interruptedTaskFinalizer;
        String connectionKey;
        C21454 c21454;
        GrblReadGateway grblReadGateway3;
        MotionAuthority.Lease lease4;
        GrblReadGateway grblReadGateway4;
        MotionPlan motionPlan4;
        PendingPage pendingPage2;
        long j3;
        long j4;
        MotionPlan motionPlan5;
        MotionAuthority.Lease lease5;
        GrblReadGateway grblReadGateway5;
        Object objConfirmPage;
        GrblReadGateway grblReadGateway6;
        PendingPage pendingPage3;
        MotionAuthority.Lease lease6;
        AuthorizationFailure authorizationFailure2;
        MotionPlan motionPlan6;
        long j5;
        InterruptedPageRecord interruptedPageRecord;
        MotionPlan motionPlan7;
        GrblReadGateway grblReadGateway7;
        MotionAuthority.Lease lease7;
        long j6;
        Object objAuthorizeAfterEndingOldPage$request$default;
        Object objAuthorizeAfterEndingOldPage$request;
        boolean zAuthorizeAfterEndingOldPage$current;
        GrblReadGateway grblReadGateway8;
        MotionPlan motionPlan8;
        long j7;
        MotionAuthority.Lease lease8;
        Object objAuthorizeAfterEndingOldPage$request$default2;
        MotionController motionController = this;
        if (continuation instanceof C21441) {
            c21441 = (C21441) continuation;
            if ((c21441.label & Integer.MIN_VALUE) != 0) {
                c21441.label -= Integer.MIN_VALUE;
            } else {
                c21441 = motionController.new C21441(continuation);
            }
        } else {
            c21441 = motionController.new C21441(continuation);
        }
        C21441 c21442 = c21441;
        Object obj = c21442.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c21442.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (!motionPlan.isPageWrite() || lease == null) {
                    c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan);
                    c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway);
                    c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease);
                    c21442.label = 1;
                    Object objAuthorizeAndCheck$default = authorizeAndCheck$default(this, motionPlan, grblReadGateway, lease, null, null, c21442, 24, null);
                    if (objAuthorizeAndCheck$default != coroutine_suspended) {
                        return objAuthorizeAndCheck$default;
                    }
                } else {
                    long j8 = motionController.preparedControllerGeneration;
                    try {
                        c21442.L$0 = motionPlan;
                        c21442.L$1 = grblReadGateway;
                        c21442.L$2 = lease;
                        c21442.J$0 = j8;
                        c21442.label = 2;
                        Object objAuthorizeAfterEndingOldPage$request$default3 = authorizeAfterEndingOldPage$request$default(motionController, grblReadGateway, motionPlan, lease, j8, null, null, c21442, 96, null);
                        if (objAuthorizeAfterEndingOldPage$request$default3 != coroutine_suspended) {
                            return objAuthorizeAfterEndingOldPage$request$default3;
                        }
                    } catch (AuthorizationFailure e) {
                        e = e;
                        motionPlan2 = motionPlan;
                        grblReadGateway2 = grblReadGateway;
                        j = j8;
                        lease2 = lease;
                        if (Intrinsics.areEqual(e.getCode(), "WRITE_TASK_ACTIVE") || motionController.permit != null) {
                            throw e;
                        }
                        if (!authorizeAfterEndingOldPage$current(motionController, motionPlan2, grblReadGateway2, j, lease2)) {
                            throw new IllegalStateException("连接或登录状态已改变，请重新书写".toString());
                        }
                        c21442.L$0 = motionPlan2;
                        c21442.L$1 = grblReadGateway2;
                        c21442.L$2 = lease2;
                        c21442.L$3 = SpillingKt.nullOutSpilledVariable(e);
                        c21442.J$0 = j;
                        c21442.label = 3;
                        Object objPendingPage = lease2.pendingPage(c21442);
                        if (objPendingPage != coroutine_suspended) {
                            authorizationFailure = e;
                            obj = objPendingPage;
                            pendingPage = (PendingPage) obj;
                            if (pendingPage == null) {
                                c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan2);
                                c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway2);
                                c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease2);
                                c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                                c21442.J$0 = j;
                                c21442.label = 4;
                                objAuthorizeAfterEndingOldPage$request$default = authorizeAfterEndingOldPage$request$default(this, grblReadGateway2, motionPlan2, lease2, j, null, null, c21442, 96, null);
                                if (objAuthorizeAfterEndingOldPage$request$default == coroutine_suspended) {
                                    return objAuthorizeAfterEndingOldPage$request$default;
                                }
                            } else {
                                if (!Intrinsics.areEqual(pendingPage.getJobId(), motionPlan2.getId())) {
                                    throw new IllegalStateException("本次任务状态异常，请重新准备".toString());
                                }
                                if (pendingPage.getCanReplaceAtomically()) {
                                    if (pendingPage.getWaitingForStart()) {
                                        setMessage("正在核对原写字机是否停稳…");
                                        InterruptedTaskFinalizer interruptedTaskFinalizer2 = this.interruptedTasks;
                                        String connectionKey2 = motionPlan2.getConnectionKey();
                                        MotionController$authorizeAfterEndingOldPage$record$1 motionController$authorizeAfterEndingOldPage$record$1 = new MotionController$authorizeAfterEndingOldPage$record$1(this, motionPlan2, grblReadGateway2, j, lease2);
                                        j4 = j;
                                        motionPlan5 = motionPlan2;
                                        lease5 = lease2;
                                        c21442.L$0 = motionPlan5;
                                        c21442.L$1 = grblReadGateway2;
                                        c21442.L$2 = lease5;
                                        c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                                        c21442.L$4 = pendingPage;
                                        c21442.J$0 = j4;
                                        c21442.label = 5;
                                        grblReadGateway5 = grblReadGateway2;
                                        objConfirmPage = interruptedTaskFinalizer2.confirmPage(grblReadGateway5, pendingPage, connectionKey2, motionController$authorizeAfterEndingOldPage$record$1, c21442);
                                        if (objConfirmPage != coroutine_suspended) {
                                            grblReadGateway6 = grblReadGateway5;
                                            pendingPage3 = pendingPage;
                                            lease6 = lease5;
                                            authorizationFailure2 = authorizationFailure;
                                            motionPlan6 = motionPlan5;
                                            obj = objConfirmPage;
                                            j5 = j4;
                                            interruptedPageRecord = (InterruptedPageRecord) obj;
                                            authorizationFailure = authorizationFailure2;
                                            GrblReadGateway grblReadGateway9 = grblReadGateway6;
                                            pendingPage = pendingPage3;
                                            lease7 = lease6;
                                            j6 = j5;
                                            grblReadGateway7 = grblReadGateway9;
                                            motionPlan7 = motionPlan6;
                                            InterruptedPageRecord interruptedPageRecord2 = interruptedPageRecord;
                                            c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan7);
                                            c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway7);
                                            c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease7);
                                            c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                                            c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage);
                                            c21442.L$5 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord2);
                                            c21442.J$0 = j6;
                                            c21442.label = 6;
                                            objAuthorizeAfterEndingOldPage$request = authorizeAfterEndingOldPage$request(this, grblReadGateway7, motionPlan7, lease7, j6, pendingPage, interruptedPageRecord2, c21442);
                                            if (objAuthorizeAfterEndingOldPage$request == coroutine_suspended) {
                                                return objAuthorizeAfterEndingOldPage$request;
                                            }
                                        }
                                    } else {
                                        interruptedPageRecord = null;
                                        GrblReadGateway grblReadGateway10 = grblReadGateway2;
                                        motionPlan7 = motionPlan2;
                                        grblReadGateway7 = grblReadGateway10;
                                        long j9 = j;
                                        lease7 = lease2;
                                        j6 = j9;
                                        InterruptedPageRecord interruptedPageRecord3 = interruptedPageRecord;
                                        c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan7);
                                        c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway7);
                                        c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease7);
                                        c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                                        c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage);
                                        c21442.L$5 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord3);
                                        c21442.J$0 = j6;
                                        c21442.label = 6;
                                        objAuthorizeAfterEndingOldPage$request = authorizeAfterEndingOldPage$request(this, grblReadGateway7, motionPlan7, lease7, j6, pendingPage, interruptedPageRecord3, c21442);
                                        if (objAuthorizeAfterEndingOldPage$request == coroutine_suspended) {
                                            return objAuthorizeAfterEndingOldPage$request;
                                        }
                                    }
                                } else {
                                    motionPlan3 = motionPlan2;
                                    lease3 = lease2;
                                    j2 = j;
                                    setMessage("正在结束上次任务…");
                                    interruptedTaskFinalizer = this.interruptedTasks;
                                    connectionKey = motionPlan3.getConnectionKey();
                                    c21454 = new C21454(motionPlan3, grblReadGateway2, j2, lease3);
                                    c21442.L$0 = motionPlan3;
                                    c21442.L$1 = grblReadGateway2;
                                    c21442.L$2 = lease3;
                                    c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                                    c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage);
                                    c21442.J$0 = j2;
                                    c21442.label = 7;
                                    grblReadGateway3 = grblReadGateway2;
                                    if (interruptedTaskFinalizer.finishPage(grblReadGateway3, pendingPage, connectionKey, c21454, c21442) != coroutine_suspended) {
                                        lease4 = lease3;
                                        grblReadGateway4 = grblReadGateway3;
                                        motionPlan4 = motionPlan3;
                                        motionController = this;
                                        pendingPage2 = pendingPage;
                                        j3 = j2;
                                        zAuthorizeAfterEndingOldPage$current = authorizeAfterEndingOldPage$current(motionController, motionPlan4, grblReadGateway4, j3, lease4);
                                        grblReadGateway8 = grblReadGateway4;
                                        motionPlan8 = motionPlan4;
                                        j7 = j3;
                                        lease8 = lease4;
                                        if (!zAuthorizeAfterEndingOldPage$current) {
                                            throw new IllegalStateException("连接或登录状态已改变，请重新书写".toString());
                                        }
                                        c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan8);
                                        c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway8);
                                        c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease8);
                                        c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                                        c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage2);
                                        c21442.J$0 = j7;
                                        c21442.label = 8;
                                        objAuthorizeAfterEndingOldPage$request$default2 = authorizeAfterEndingOldPage$request$default(this, grblReadGateway8, motionPlan8, lease8, j7, null, null, c21442, 96, null);
                                        if (objAuthorizeAfterEndingOldPage$request$default2 == coroutine_suspended) {
                                            return objAuthorizeAfterEndingOldPage$request$default2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(obj);
                return obj;
            case 2:
                long j10 = c21442.J$0;
                MotionAuthority.Lease lease9 = (MotionAuthority.Lease) c21442.L$2;
                GrblReadGateway grblReadGateway11 = (GrblReadGateway) c21442.L$1;
                MotionPlan motionPlan9 = (MotionPlan) c21442.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                } catch (AuthorizationFailure e2) {
                    e = e2;
                    lease2 = lease9;
                    grblReadGateway2 = grblReadGateway11;
                    j = j10;
                    motionPlan2 = motionPlan9;
                    if (Intrinsics.areEqual(e.getCode(), "WRITE_TASK_ACTIVE")) {
                        break;
                    }
                    throw e;
                }
            case 3:
                long j11 = c21442.J$0;
                AuthorizationFailure authorizationFailure3 = (AuthorizationFailure) c21442.L$3;
                MotionAuthority.Lease lease10 = (MotionAuthority.Lease) c21442.L$2;
                GrblReadGateway grblReadGateway12 = (GrblReadGateway) c21442.L$1;
                MotionPlan motionPlan10 = (MotionPlan) c21442.L$0;
                ResultKt.throwOnFailure(obj);
                authorizationFailure = authorizationFailure3;
                lease2 = lease10;
                j = j11;
                grblReadGateway2 = grblReadGateway12;
                motionPlan2 = motionPlan10;
                pendingPage = (PendingPage) obj;
                if (pendingPage == null) {
                    c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan2);
                    c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway2);
                    c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease2);
                    c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                    c21442.J$0 = j;
                    c21442.label = 4;
                    objAuthorizeAfterEndingOldPage$request$default = authorizeAfterEndingOldPage$request$default(this, grblReadGateway2, motionPlan2, lease2, j, null, null, c21442, 96, null);
                    if (objAuthorizeAfterEndingOldPage$request$default == coroutine_suspended) {
                        return objAuthorizeAfterEndingOldPage$request$default;
                    }
                } else {
                    if (!Intrinsics.areEqual(pendingPage.getJobId(), motionPlan2.getId())) {
                        throw new IllegalStateException("本次任务状态异常，请重新准备".toString());
                    }
                    if (pendingPage.getCanReplaceAtomically()) {
                        if (pendingPage.getWaitingForStart()) {
                            setMessage("正在核对原写字机是否停稳…");
                            InterruptedTaskFinalizer interruptedTaskFinalizer3 = this.interruptedTasks;
                            String connectionKey3 = motionPlan2.getConnectionKey();
                            MotionController$authorizeAfterEndingOldPage$record$1 motionController$authorizeAfterEndingOldPage$record$2 = new MotionController$authorizeAfterEndingOldPage$record$1(this, motionPlan2, grblReadGateway2, j, lease2);
                            j4 = j;
                            motionPlan5 = motionPlan2;
                            lease5 = lease2;
                            c21442.L$0 = motionPlan5;
                            c21442.L$1 = grblReadGateway2;
                            c21442.L$2 = lease5;
                            c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                            c21442.L$4 = pendingPage;
                            c21442.J$0 = j4;
                            c21442.label = 5;
                            grblReadGateway5 = grblReadGateway2;
                            objConfirmPage = interruptedTaskFinalizer3.confirmPage(grblReadGateway5, pendingPage, connectionKey3, motionController$authorizeAfterEndingOldPage$record$2, c21442);
                            if (objConfirmPage != coroutine_suspended) {
                                grblReadGateway6 = grblReadGateway5;
                                pendingPage3 = pendingPage;
                                lease6 = lease5;
                                authorizationFailure2 = authorizationFailure;
                                motionPlan6 = motionPlan5;
                                obj = objConfirmPage;
                                j5 = j4;
                                interruptedPageRecord = (InterruptedPageRecord) obj;
                                authorizationFailure = authorizationFailure2;
                                GrblReadGateway grblReadGateway13 = grblReadGateway6;
                                pendingPage = pendingPage3;
                                lease7 = lease6;
                                j6 = j5;
                                grblReadGateway7 = grblReadGateway13;
                                motionPlan7 = motionPlan6;
                                InterruptedPageRecord interruptedPageRecord4 = interruptedPageRecord;
                                c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan7);
                                c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway7);
                                c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease7);
                                c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                                c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage);
                                c21442.L$5 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord4);
                                c21442.J$0 = j6;
                                c21442.label = 6;
                                objAuthorizeAfterEndingOldPage$request = authorizeAfterEndingOldPage$request(this, grblReadGateway7, motionPlan7, lease7, j6, pendingPage, interruptedPageRecord4, c21442);
                                if (objAuthorizeAfterEndingOldPage$request == coroutine_suspended) {
                                    return objAuthorizeAfterEndingOldPage$request;
                                }
                            }
                        } else {
                            interruptedPageRecord = null;
                            GrblReadGateway grblReadGateway14 = grblReadGateway2;
                            motionPlan7 = motionPlan2;
                            grblReadGateway7 = grblReadGateway14;
                            long j12 = j;
                            lease7 = lease2;
                            j6 = j12;
                            InterruptedPageRecord interruptedPageRecord5 = interruptedPageRecord;
                            c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan7);
                            c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway7);
                            c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease7);
                            c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                            c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage);
                            c21442.L$5 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord5);
                            c21442.J$0 = j6;
                            c21442.label = 6;
                            objAuthorizeAfterEndingOldPage$request = authorizeAfterEndingOldPage$request(this, grblReadGateway7, motionPlan7, lease7, j6, pendingPage, interruptedPageRecord5, c21442);
                            if (objAuthorizeAfterEndingOldPage$request == coroutine_suspended) {
                                return objAuthorizeAfterEndingOldPage$request;
                            }
                        }
                    } else {
                        motionPlan3 = motionPlan2;
                        lease3 = lease2;
                        j2 = j;
                        setMessage("正在结束上次任务…");
                        interruptedTaskFinalizer = this.interruptedTasks;
                        connectionKey = motionPlan3.getConnectionKey();
                        c21454 = new C21454(motionPlan3, grblReadGateway2, j2, lease3);
                        c21442.L$0 = motionPlan3;
                        c21442.L$1 = grblReadGateway2;
                        c21442.L$2 = lease3;
                        c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                        c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage);
                        c21442.J$0 = j2;
                        c21442.label = 7;
                        grblReadGateway3 = grblReadGateway2;
                        if (interruptedTaskFinalizer.finishPage(grblReadGateway3, pendingPage, connectionKey, c21454, c21442) != coroutine_suspended) {
                            lease4 = lease3;
                            grblReadGateway4 = grblReadGateway3;
                            motionPlan4 = motionPlan3;
                            motionController = this;
                            pendingPage2 = pendingPage;
                            j3 = j2;
                            zAuthorizeAfterEndingOldPage$current = authorizeAfterEndingOldPage$current(motionController, motionPlan4, grblReadGateway4, j3, lease4);
                            grblReadGateway8 = grblReadGateway4;
                            motionPlan8 = motionPlan4;
                            j7 = j3;
                            lease8 = lease4;
                            if (!zAuthorizeAfterEndingOldPage$current) {
                                throw new IllegalStateException("连接或登录状态已改变，请重新书写".toString());
                            }
                            c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan8);
                            c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway8);
                            c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease8);
                            c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                            c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage2);
                            c21442.J$0 = j7;
                            c21442.label = 8;
                            objAuthorizeAfterEndingOldPage$request$default2 = authorizeAfterEndingOldPage$request$default(this, grblReadGateway8, motionPlan8, lease8, j7, null, null, c21442, 96, null);
                            if (objAuthorizeAfterEndingOldPage$request$default2 == coroutine_suspended) {
                                return objAuthorizeAfterEndingOldPage$request$default2;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 4:
                long j13 = c21442.J$0;
                ResultKt.throwOnFailure(obj);
                return obj;
            case 5:
                j5 = c21442.J$0;
                pendingPage3 = (PendingPage) c21442.L$4;
                authorizationFailure2 = (AuthorizationFailure) c21442.L$3;
                lease6 = (MotionAuthority.Lease) c21442.L$2;
                grblReadGateway6 = (GrblReadGateway) c21442.L$1;
                motionPlan6 = (MotionPlan) c21442.L$0;
                ResultKt.throwOnFailure(obj);
                interruptedPageRecord = (InterruptedPageRecord) obj;
                authorizationFailure = authorizationFailure2;
                GrblReadGateway grblReadGateway15 = grblReadGateway6;
                pendingPage = pendingPage3;
                lease7 = lease6;
                j6 = j5;
                grblReadGateway7 = grblReadGateway15;
                motionPlan7 = motionPlan6;
                InterruptedPageRecord interruptedPageRecord6 = interruptedPageRecord;
                c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan7);
                c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway7);
                c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease7);
                c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage);
                c21442.L$5 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord6);
                c21442.J$0 = j6;
                c21442.label = 6;
                objAuthorizeAfterEndingOldPage$request = authorizeAfterEndingOldPage$request(this, grblReadGateway7, motionPlan7, lease7, j6, pendingPage, interruptedPageRecord6, c21442);
                if (objAuthorizeAfterEndingOldPage$request == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAuthorizeAfterEndingOldPage$request;
            case 6:
                long j14 = c21442.J$0;
                ResultKt.throwOnFailure(obj);
                return obj;
            case 7:
                long j15 = c21442.J$0;
                PendingPage pendingPage4 = (PendingPage) c21442.L$4;
                AuthorizationFailure authorizationFailure4 = (AuthorizationFailure) c21442.L$3;
                lease4 = (MotionAuthority.Lease) c21442.L$2;
                GrblReadGateway grblReadGateway16 = (GrblReadGateway) c21442.L$1;
                MotionPlan motionPlan11 = (MotionPlan) c21442.L$0;
                ResultKt.throwOnFailure(obj);
                pendingPage2 = pendingPage4;
                authorizationFailure = authorizationFailure4;
                j3 = j15;
                grblReadGateway4 = grblReadGateway16;
                motionPlan4 = motionPlan11;
                zAuthorizeAfterEndingOldPage$current = authorizeAfterEndingOldPage$current(motionController, motionPlan4, grblReadGateway4, j3, lease4);
                grblReadGateway8 = grblReadGateway4;
                motionPlan8 = motionPlan4;
                j7 = j3;
                lease8 = lease4;
                if (!zAuthorizeAfterEndingOldPage$current) {
                    throw new IllegalStateException("连接或登录状态已改变，请重新书写".toString());
                }
                c21442.L$0 = SpillingKt.nullOutSpilledVariable(motionPlan8);
                c21442.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway8);
                c21442.L$2 = SpillingKt.nullOutSpilledVariable(lease8);
                c21442.L$3 = SpillingKt.nullOutSpilledVariable(authorizationFailure);
                c21442.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage2);
                c21442.J$0 = j7;
                c21442.label = 8;
                objAuthorizeAfterEndingOldPage$request$default2 = authorizeAfterEndingOldPage$request$default(this, grblReadGateway8, motionPlan8, lease8, j7, null, null, c21442, 96, null);
                if (objAuthorizeAfterEndingOldPage$request$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAuthorizeAfterEndingOldPage$request$default2;
            case 8:
                long j16 = c21442.J$0;
                ResultKt.throwOnFailure(obj);
                return obj;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean authorizeAfterEndingOldPage$current(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, long j, MotionAuthority.Lease lease) {
        return !motionController.invalidated && motionController.candidate == motionPlan && motionController.reader == grblReadGateway && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey()) && grblReadGateway.getControllerGeneration() == j && lease.getValid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:45:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:51:0x023a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0241  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object authorizeAfterEndingOldPage$request(MotionController motionController, GrblReadGateway grblReadGateway, MotionPlan motionPlan, MotionAuthority.Lease lease, long j, PendingPage pendingPage, InterruptedPageRecord interruptedPageRecord, Continuation<? super Pair<WritePermitVerifier.VerifiedPlan, MachineFrame>> continuation) {
        MotionController$authorizeAfterEndingOldPage$request$1 motionController$authorizeAfterEndingOldPage$request$1;
        Object objPreflight$default;
        MotionController motionController2;
        GrblReadGateway grblReadGateway2;
        MotionPlan motionPlan2;
        MotionAuthority.Lease lease2;
        long j2;
        PendingPage pendingPage2;
        InterruptedPageRecord interruptedPageRecord2;
        MachineFrame machineFrame;
        InterruptedPageRecord interruptedPageRecord3;
        long j3;
        PendingPage pendingPage3;
        MotionAuthority.Lease lease3;
        MotionPlan motionPlan3;
        GrblReadGateway grblReadGateway3;
        MotionController motionController3;
        WritePermitVerifier.VerifiedPlan verifiedPlan;
        long j4;
        MotionAuthority.Lease lease4;
        MotionPlan motionPlan4;
        GrblReadGateway grblReadGateway4;
        MotionController motionController4;
        long j5;
        Object currentFrame;
        WritePermitVerifier.VerifiedPlan verifiedPlan2;
        if (continuation instanceof MotionController$authorizeAfterEndingOldPage$request$1) {
            motionController$authorizeAfterEndingOldPage$request$1 = (MotionController$authorizeAfterEndingOldPage$request$1) continuation;
            if ((motionController$authorizeAfterEndingOldPage$request$1.label & Integer.MIN_VALUE) != 0) {
                motionController$authorizeAfterEndingOldPage$request$1.label -= Integer.MIN_VALUE;
            } else {
                motionController$authorizeAfterEndingOldPage$request$1 = new MotionController$authorizeAfterEndingOldPage$request$1(continuation);
            }
        } else {
            motionController$authorizeAfterEndingOldPage$request$1 = new MotionController$authorizeAfterEndingOldPage$request$1(continuation);
        }
        MotionController$authorizeAfterEndingOldPage$request$1 motionController$authorizeAfterEndingOldPage$request$2 = motionController$authorizeAfterEndingOldPage$request$1;
        Object objIssue = motionController$authorizeAfterEndingOldPage$request$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = motionController$authorizeAfterEndingOldPage$request$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objIssue);
            ModePreferences mode = motionPlan.getSafety().getMode();
            Boolean boolBoxBoolean = Boxing.boxBoolean(motionPlan.getFrame().getCoordinateReportInches());
            motionController$authorizeAfterEndingOldPage$request$2.L$0 = motionController;
            motionController$authorizeAfterEndingOldPage$request$2.L$1 = grblReadGateway;
            motionController$authorizeAfterEndingOldPage$request$2.L$2 = motionPlan;
            motionController$authorizeAfterEndingOldPage$request$2.L$3 = lease;
            motionController$authorizeAfterEndingOldPage$request$2.L$4 = pendingPage;
            motionController$authorizeAfterEndingOldPage$request$2.L$5 = interruptedPageRecord;
            motionController$authorizeAfterEndingOldPage$request$2.J$0 = j;
            motionController$authorizeAfterEndingOldPage$request$2.label = 1;
            objPreflight$default = preflight$default(motionController, grblReadGateway, mode, false, false, boolBoxBoolean, false, false, null, motionController$authorizeAfterEndingOldPage$request$2, 228, null);
            if (objPreflight$default != coroutine_suspended) {
                motionController2 = motionController;
                grblReadGateway2 = grblReadGateway;
                motionPlan2 = motionPlan;
                lease2 = lease;
                j2 = j;
                pendingPage2 = pendingPage;
                interruptedPageRecord2 = interruptedPageRecord;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            j2 = motionController$authorizeAfterEndingOldPage$request$2.J$0;
            interruptedPageRecord2 = (InterruptedPageRecord) motionController$authorizeAfterEndingOldPage$request$2.L$5;
            pendingPage2 = (PendingPage) motionController$authorizeAfterEndingOldPage$request$2.L$4;
            lease2 = (MotionAuthority.Lease) motionController$authorizeAfterEndingOldPage$request$2.L$3;
            motionPlan2 = (MotionPlan) motionController$authorizeAfterEndingOldPage$request$2.L$2;
            grblReadGateway2 = (GrblReadGateway) motionController$authorizeAfterEndingOldPage$request$2.L$1;
            motionController2 = (MotionController) motionController$authorizeAfterEndingOldPage$request$2.L$0;
            ResultKt.throwOnFailure(objIssue);
            objPreflight$default = objIssue;
        } else {
            if (i == 2) {
                j3 = motionController$authorizeAfterEndingOldPage$request$2.J$0;
                machineFrame = (MachineFrame) motionController$authorizeAfterEndingOldPage$request$2.L$6;
                interruptedPageRecord3 = (InterruptedPageRecord) motionController$authorizeAfterEndingOldPage$request$2.L$5;
                pendingPage3 = (PendingPage) motionController$authorizeAfterEndingOldPage$request$2.L$4;
                lease3 = (MotionAuthority.Lease) motionController$authorizeAfterEndingOldPage$request$2.L$3;
                motionPlan3 = (MotionPlan) motionController$authorizeAfterEndingOldPage$request$2.L$2;
                grblReadGateway3 = (GrblReadGateway) motionController$authorizeAfterEndingOldPage$request$2.L$1;
                motionController3 = (MotionController) motionController$authorizeAfterEndingOldPage$request$2.L$0;
                ResultKt.throwOnFailure(objIssue);
                verifiedPlan = (WritePermitVerifier.VerifiedPlan) objIssue;
                motionController3.permit = verifiedPlan;
                if (interruptedPageRecord3 != null) {
                    BuildersKt__Builders_commonKt.launch$default(motionController3.scope, Dispatchers.getIO(), null, new MotionController$authorizeAfterEndingOldPage$request$4(motionController3, interruptedPageRecord3, null), 2, null);
                    j4 = j3;
                } else {
                    j4 = j3;
                }
                lease4 = lease3;
                motionPlan4 = motionPlan3;
                grblReadGateway4 = grblReadGateway3;
                motionController4 = motionController3;
                j5 = j4;
                if (authorizeAfterEndingOldPage$current(motionController4, motionPlan4, grblReadGateway4, j4, lease4)) {
                    throw new IllegalStateException("连接、主板或登录状态已改变，请重新书写".toString());
                }
                motionController$authorizeAfterEndingOldPage$request$2.L$0 = SpillingKt.nullOutSpilledVariable(motionController4);
                motionController$authorizeAfterEndingOldPage$request$2.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway4);
                motionController$authorizeAfterEndingOldPage$request$2.L$2 = SpillingKt.nullOutSpilledVariable(motionPlan4);
                motionController$authorizeAfterEndingOldPage$request$2.L$3 = SpillingKt.nullOutSpilledVariable(lease4);
                motionController$authorizeAfterEndingOldPage$request$2.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage3);
                motionController$authorizeAfterEndingOldPage$request$2.L$5 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord3);
                motionController$authorizeAfterEndingOldPage$request$2.L$6 = SpillingKt.nullOutSpilledVariable(machineFrame);
                motionController$authorizeAfterEndingOldPage$request$2.L$7 = SpillingKt.nullOutSpilledVariable(verifiedPlan);
                motionController$authorizeAfterEndingOldPage$request$2.L$8 = verifiedPlan;
                motionController$authorizeAfterEndingOldPage$request$2.J$0 = j5;
                motionController$authorizeAfterEndingOldPage$request$2.label = 4;
                currentFrame = motionController4.readCurrentFrame(grblReadGateway4, j5, motionController$authorizeAfterEndingOldPage$request$2);
                if (currentFrame != coroutine_suspended) {
                    verifiedPlan2 = verifiedPlan;
                    objIssue = currentFrame;
                }
                return coroutine_suspended;
            }
            if (i == 3) {
                j3 = motionController$authorizeAfterEndingOldPage$request$2.J$0;
                machineFrame = (MachineFrame) motionController$authorizeAfterEndingOldPage$request$2.L$6;
                interruptedPageRecord3 = (InterruptedPageRecord) motionController$authorizeAfterEndingOldPage$request$2.L$5;
                pendingPage3 = (PendingPage) motionController$authorizeAfterEndingOldPage$request$2.L$4;
                lease3 = (MotionAuthority.Lease) motionController$authorizeAfterEndingOldPage$request$2.L$3;
                motionPlan3 = (MotionPlan) motionController$authorizeAfterEndingOldPage$request$2.L$2;
                grblReadGateway3 = (GrblReadGateway) motionController$authorizeAfterEndingOldPage$request$2.L$1;
                motionController3 = (MotionController) motionController$authorizeAfterEndingOldPage$request$2.L$0;
                ResultKt.throwOnFailure(objIssue);
                verifiedPlan = (WritePermitVerifier.VerifiedPlan) objIssue;
                motionController3.permit = verifiedPlan;
                if (interruptedPageRecord3 != null) {
                    BuildersKt__Builders_commonKt.launch$default(motionController3.scope, Dispatchers.getIO(), null, new MotionController$authorizeAfterEndingOldPage$request$4(motionController3, interruptedPageRecord3, null), 2, null);
                    j4 = j3;
                } else {
                    j4 = j3;
                }
                lease4 = lease3;
                motionPlan4 = motionPlan3;
                grblReadGateway4 = grblReadGateway3;
                motionController4 = motionController3;
                j5 = j4;
                if (authorizeAfterEndingOldPage$current(motionController4, motionPlan4, grblReadGateway4, j4, lease4)) {
                    throw new IllegalStateException("连接、主板或登录状态已改变，请重新书写".toString());
                }
                motionController$authorizeAfterEndingOldPage$request$2.L$0 = SpillingKt.nullOutSpilledVariable(motionController4);
                motionController$authorizeAfterEndingOldPage$request$2.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway4);
                motionController$authorizeAfterEndingOldPage$request$2.L$2 = SpillingKt.nullOutSpilledVariable(motionPlan4);
                motionController$authorizeAfterEndingOldPage$request$2.L$3 = SpillingKt.nullOutSpilledVariable(lease4);
                motionController$authorizeAfterEndingOldPage$request$2.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage3);
                motionController$authorizeAfterEndingOldPage$request$2.L$5 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord3);
                motionController$authorizeAfterEndingOldPage$request$2.L$6 = SpillingKt.nullOutSpilledVariable(machineFrame);
                motionController$authorizeAfterEndingOldPage$request$2.L$7 = SpillingKt.nullOutSpilledVariable(verifiedPlan);
                motionController$authorizeAfterEndingOldPage$request$2.L$8 = verifiedPlan;
                motionController$authorizeAfterEndingOldPage$request$2.J$0 = j5;
                motionController$authorizeAfterEndingOldPage$request$2.label = 4;
                currentFrame = motionController4.readCurrentFrame(grblReadGateway4, j5, motionController$authorizeAfterEndingOldPage$request$2);
                if (currentFrame != coroutine_suspended) {
                    verifiedPlan2 = verifiedPlan;
                    objIssue = currentFrame;
                }
                return coroutine_suspended;
            }
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j6 = motionController$authorizeAfterEndingOldPage$request$2.J$0;
            verifiedPlan2 = (WritePermitVerifier.VerifiedPlan) motionController$authorizeAfterEndingOldPage$request$2.L$8;
            ResultKt.throwOnFailure(objIssue);
        }
        return TuplesKt.m451to(verifiedPlan2, objIssue);
        machineFrame = (MachineFrame) objPreflight$default;
        if (!authorizeAfterEndingOldPage$current(motionController2, motionPlan2, grblReadGateway2, j2, lease2)) {
            throw new IllegalStateException("连接、主板或登录状态已改变，请重新书写".toString());
        }
        if (!MachineFrame.unchanged$default(motionPlan2.getFrame(), machineFrame, 0.0d, 2, null)) {
            throw new IllegalStateException("确认期间机器位置、坐标偏移或回报单位改变，请重新准备".toString());
        }
        if (pendingPage2 != null) {
            boolean z = interruptedPageRecord2 != null;
            motionController$authorizeAfterEndingOldPage$request$2.L$0 = motionController2;
            motionController$authorizeAfterEndingOldPage$request$2.L$1 = grblReadGateway2;
            motionController$authorizeAfterEndingOldPage$request$2.L$2 = motionPlan2;
            motionController$authorizeAfterEndingOldPage$request$2.L$3 = lease2;
            motionController$authorizeAfterEndingOldPage$request$2.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage2);
            motionController$authorizeAfterEndingOldPage$request$2.L$5 = interruptedPageRecord2;
            motionController$authorizeAfterEndingOldPage$request$2.L$6 = SpillingKt.nullOutSpilledVariable(machineFrame);
            motionController$authorizeAfterEndingOldPage$request$2.J$0 = j2;
            motionController$authorizeAfterEndingOldPage$request$2.label = 2;
            objIssue = lease2.replacePage(motionPlan2, pendingPage2, z, motionController$authorizeAfterEndingOldPage$request$2);
            if (objIssue != coroutine_suspended) {
                interruptedPageRecord3 = interruptedPageRecord2;
                j3 = j2;
                pendingPage3 = pendingPage2;
                lease3 = lease2;
                motionPlan3 = motionPlan2;
                grblReadGateway3 = grblReadGateway2;
                motionController3 = motionController2;
                verifiedPlan = (WritePermitVerifier.VerifiedPlan) objIssue;
                motionController3.permit = verifiedPlan;
                if (interruptedPageRecord3 != null) {
                    BuildersKt__Builders_commonKt.launch$default(motionController3.scope, Dispatchers.getIO(), null, new MotionController$authorizeAfterEndingOldPage$request$4(motionController3, interruptedPageRecord3, null), 2, null);
                    j4 = j3;
                } else {
                    j4 = j3;
                }
                lease4 = lease3;
                motionPlan4 = motionPlan3;
                grblReadGateway4 = grblReadGateway3;
                motionController4 = motionController3;
                j5 = j4;
                if (authorizeAfterEndingOldPage$current(motionController4, motionPlan4, grblReadGateway4, j4, lease4)) {
                    throw new IllegalStateException("连接、主板或登录状态已改变，请重新书写".toString());
                }
                motionController$authorizeAfterEndingOldPage$request$2.L$0 = SpillingKt.nullOutSpilledVariable(motionController4);
                motionController$authorizeAfterEndingOldPage$request$2.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway4);
                motionController$authorizeAfterEndingOldPage$request$2.L$2 = SpillingKt.nullOutSpilledVariable(motionPlan4);
                motionController$authorizeAfterEndingOldPage$request$2.L$3 = SpillingKt.nullOutSpilledVariable(lease4);
                motionController$authorizeAfterEndingOldPage$request$2.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage3);
                motionController$authorizeAfterEndingOldPage$request$2.L$5 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord3);
                motionController$authorizeAfterEndingOldPage$request$2.L$6 = SpillingKt.nullOutSpilledVariable(machineFrame);
                motionController$authorizeAfterEndingOldPage$request$2.L$7 = SpillingKt.nullOutSpilledVariable(verifiedPlan);
                motionController$authorizeAfterEndingOldPage$request$2.L$8 = verifiedPlan;
                motionController$authorizeAfterEndingOldPage$request$2.J$0 = j5;
                motionController$authorizeAfterEndingOldPage$request$2.label = 4;
                currentFrame = motionController4.readCurrentFrame(grblReadGateway4, j5, motionController$authorizeAfterEndingOldPage$request$2);
                if (currentFrame != coroutine_suspended) {
                    verifiedPlan2 = verifiedPlan;
                    objIssue = currentFrame;
                    return TuplesKt.m451to(verifiedPlan2, objIssue);
                }
            }
        } else {
            motionController$authorizeAfterEndingOldPage$request$2.L$0 = motionController2;
            motionController$authorizeAfterEndingOldPage$request$2.L$1 = grblReadGateway2;
            motionController$authorizeAfterEndingOldPage$request$2.L$2 = motionPlan2;
            motionController$authorizeAfterEndingOldPage$request$2.L$3 = lease2;
            motionController$authorizeAfterEndingOldPage$request$2.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage2);
            motionController$authorizeAfterEndingOldPage$request$2.L$5 = interruptedPageRecord2;
            motionController$authorizeAfterEndingOldPage$request$2.L$6 = SpillingKt.nullOutSpilledVariable(machineFrame);
            motionController$authorizeAfterEndingOldPage$request$2.J$0 = j2;
            motionController$authorizeAfterEndingOldPage$request$2.label = 3;
            objIssue = lease2.issue(motionPlan2, motionController$authorizeAfterEndingOldPage$request$2);
            if (objIssue != coroutine_suspended) {
                interruptedPageRecord3 = interruptedPageRecord2;
                j3 = j2;
                pendingPage3 = pendingPage2;
                lease3 = lease2;
                motionPlan3 = motionPlan2;
                grblReadGateway3 = grblReadGateway2;
                motionController3 = motionController2;
                verifiedPlan = (WritePermitVerifier.VerifiedPlan) objIssue;
                motionController3.permit = verifiedPlan;
                if (interruptedPageRecord3 != null) {
                    BuildersKt__Builders_commonKt.launch$default(motionController3.scope, Dispatchers.getIO(), null, new MotionController$authorizeAfterEndingOldPage$request$4(motionController3, interruptedPageRecord3, null), 2, null);
                    j4 = j3;
                } else {
                    j4 = j3;
                }
                lease4 = lease3;
                motionPlan4 = motionPlan3;
                grblReadGateway4 = grblReadGateway3;
                motionController4 = motionController3;
                j5 = j4;
                if (authorizeAfterEndingOldPage$current(motionController4, motionPlan4, grblReadGateway4, j4, lease4)) {
                    throw new IllegalStateException("连接、主板或登录状态已改变，请重新书写".toString());
                }
                motionController$authorizeAfterEndingOldPage$request$2.L$0 = SpillingKt.nullOutSpilledVariable(motionController4);
                motionController$authorizeAfterEndingOldPage$request$2.L$1 = SpillingKt.nullOutSpilledVariable(grblReadGateway4);
                motionController$authorizeAfterEndingOldPage$request$2.L$2 = SpillingKt.nullOutSpilledVariable(motionPlan4);
                motionController$authorizeAfterEndingOldPage$request$2.L$3 = SpillingKt.nullOutSpilledVariable(lease4);
                motionController$authorizeAfterEndingOldPage$request$2.L$4 = SpillingKt.nullOutSpilledVariable(pendingPage3);
                motionController$authorizeAfterEndingOldPage$request$2.L$5 = SpillingKt.nullOutSpilledVariable(interruptedPageRecord3);
                motionController$authorizeAfterEndingOldPage$request$2.L$6 = SpillingKt.nullOutSpilledVariable(machineFrame);
                motionController$authorizeAfterEndingOldPage$request$2.L$7 = SpillingKt.nullOutSpilledVariable(verifiedPlan);
                motionController$authorizeAfterEndingOldPage$request$2.L$8 = verifiedPlan;
                motionController$authorizeAfterEndingOldPage$request$2.J$0 = j5;
                motionController$authorizeAfterEndingOldPage$request$2.label = 4;
                currentFrame = motionController4.readCurrentFrame(grblReadGateway4, j5, motionController$authorizeAfterEndingOldPage$request$2);
                if (currentFrame != coroutine_suspended) {
                    verifiedPlan2 = verifiedPlan;
                    objIssue = currentFrame;
                    return TuplesKt.m451to(verifiedPlan2, objIssue);
                }
            }
        }
        return coroutine_suspended;
    }

    static /* synthetic */ Object authorizeAfterEndingOldPage$request$default(MotionController motionController, GrblReadGateway grblReadGateway, MotionPlan motionPlan, MotionAuthority.Lease lease, long j, PendingPage pendingPage, InterruptedPageRecord interruptedPageRecord, Continuation continuation, int i, Object obj) {
        if ((i & 32) != 0) {
            pendingPage = null;
        }
        if ((i & 64) != 0) {
            interruptedPageRecord = null;
        }
        return authorizeAfterEndingOldPage$request(motionController, grblReadGateway, motionPlan, lease, j, pendingPage, interruptedPageRecord, continuation);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$authorizeAfterEndingOldPage$4 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* synthetic */ class C21454 extends FunctionReferenceImpl implements Function0<Boolean> {
        final /* synthetic */ MotionAuthority.Lease $authorization;
        final /* synthetic */ long $generation;
        final /* synthetic */ MotionPlan $plan;

        /* JADX INFO: renamed from: $r */
        final /* synthetic */ GrblReadGateway f325$r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21454(MotionPlan motionPlan, GrblReadGateway grblReadGateway, long j, MotionAuthority.Lease lease) {
            super(0, Intrinsics.Kotlin.class, "current", "authorizeAfterEndingOldPage$current(Lcom/example/xie/workbench/machine/MotionController;Lcom/example/xie/workbench/machine/MotionPlan;Lcom/example/xie/workbench/machine/GrblReadGateway;JLcom/example/xie/workbench/machine/MotionAuthority$Lease;)Z", 0);
            this.$plan = motionPlan;
            this.f325$r = grblReadGateway;
            this.$generation = j;
            this.$authorization = lease;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(MotionController.authorizeAfterEndingOldPage$current(MotionController.this, this.$plan, this.f325$r, this.$generation, this.$authorization));
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$authorizeAndCheck$2 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/example/xie/workbench/machine/WritePermitVerifier$VerifiedPlan;", "Lcom/example/xie/workbench/machine/MachineFrame;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$authorizeAndCheck$2", m455f = "MotionController.kt", m456i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9}, m457l = {578, Videoio.CAP_PROP_XI_FREE_FFS_SIZE, Videoio.CAP_PROP_XI_SENSOR_FEATURE_SELECTOR, Videoio.CAP_PROP_XI_SENSOR_FEATURE_VALUE, Videoio.CAP_PROP_XI_TEST_PATTERN_GENERATOR_SELECTOR, 597, 597, Videoio.CAP_PROP_XI_REGION_MODE, Videoio.CAP_PROP_XI_SENSOR_BOARD_TEMP, Videoio.CAP_PROP_XI_SENSOR_BOARD_TEMP}, m458m = "invokeSuspend", m459n = {"$this$coroutineScope", "request", "inspection", "generation", "$this$coroutineScope", "request", "inspection", "verified", "generation", "grantedAt", "$this$coroutineScope", "request", "inspection", "verified", "checked", "generation", "grantedAt", "$this$coroutineScope", "request", "inspection", "verified", "checked", "generation", "grantedAt", "$this$coroutineScope", "request", "inspection", "verified", "checked", "generation", "grantedAt", "$this$coroutineScope", "request", "inspection", "generation", "$this$coroutineScope", "request", "inspection", "generation", "$this$coroutineScope", "request", "inspection", "e", "generation", "$this$coroutineScope", "request", "inspection", "generation", "$this$coroutineScope", "request", "inspection", "generation"}, m460s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class C21462 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends WritePermitVerifier.VerifiedPlan, ? extends MachineFrame>>, Object> {
        final /* synthetic */ MotionAuthority.Lease $authorization;
        final /* synthetic */ MotionPlan $plan;
        final /* synthetic */ Deferred<Result<WritePermitVerifier.VerifiedPlan>> $preparedRequest;

        /* JADX INFO: renamed from: $r */
        final /* synthetic */ GrblReadGateway f327$r;
        final /* synthetic */ MotionPlan $stoppedParent;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21462(MotionPlan motionPlan, MotionController motionController, GrblReadGateway grblReadGateway, Deferred<Result<WritePermitVerifier.VerifiedPlan>> deferred, MotionAuthority.Lease lease, MotionPlan motionPlan2, Continuation<? super C21462> continuation) {
            super(2, continuation);
            this.$stoppedParent = motionPlan;
            this.this$0 = motionController;
            this.f327$r = grblReadGateway;
            this.$preparedRequest = deferred;
            this.$authorization = lease;
            this.$plan = motionPlan2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21462 c21462 = new C21462(this.$stoppedParent, this.this$0, this.f327$r, this.$preparedRequest, this.$authorization, this.$plan, continuation);
            c21462.L$0 = obj;
            return c21462;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends WritePermitVerifier.VerifiedPlan, ? extends MachineFrame>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<WritePermitVerifier.VerifiedPlan, MachineFrame>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<WritePermitVerifier.VerifiedPlan, MachineFrame>> continuation) {
            return ((C21462) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0274 A[Catch: all -> 0x0346, Exception -> 0x0349, TRY_ENTER, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:77:0x01e5, B:79:0x01f1, B:81:0x01fb, B:83:0x0203, B:94:0x023a, B:96:0x0248, B:102:0x0274, B:103:0x027c, B:120:0x032c, B:121:0x0338, B:122:0x0339, B:123:0x0345), top: B:151:0x01e5 }] */
        /* JADX WARN: Code duplicated, block: B:103:0x027c A[Catch: all -> 0x0346, Exception -> 0x0349, TRY_LEAVE, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:77:0x01e5, B:79:0x01f1, B:81:0x01fb, B:83:0x0203, B:94:0x023a, B:96:0x0248, B:102:0x0274, B:103:0x027c, B:120:0x032c, B:121:0x0338, B:122:0x0339, B:123:0x0345), top: B:151:0x01e5 }] */
        /* JADX WARN: Code duplicated, block: B:106:0x02ce  */
        /* JADX WARN: Code duplicated, block: B:110:0x02d7  */
        /* JADX WARN: Code duplicated, block: B:113:0x02fd  */
        /* JADX WARN: Code duplicated, block: B:115:0x02ff A[DONT_INVERT, PHI: r0 r3 r6 r7
          0x02ff: PHI (r0v72 kotlin.Pair) = (r0v66 kotlin.Pair), (r0v73 kotlin.Pair) binds: [B:109:0x02d5, B:114:0x02fe] A[DONT_GENERATE, DONT_INLINE]
          0x02ff: PHI (r3v36 long) = (r3v33 long), (r3v37 long) binds: [B:109:0x02d5, B:114:0x02fe] A[DONT_GENERATE, DONT_INLINE]
          0x02ff: PHI (r6v29 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>) = 
          (r6v25 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>)
          (r6v30 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>)
         binds: [B:109:0x02d5, B:114:0x02fe] A[DONT_GENERATE, DONT_INLINE]
          0x02ff: PHI (r7v31 kotlinx.coroutines.Deferred) = (r7v28 kotlinx.coroutines.Deferred), (r7v32 kotlinx.coroutines.Deferred) binds: [B:109:0x02d5, B:114:0x02fe] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:116:0x0301  */
        /* JADX WARN: Code duplicated, block: B:120:0x032c A[Catch: all -> 0x0346, Exception -> 0x0349, TRY_ENTER, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:77:0x01e5, B:79:0x01f1, B:81:0x01fb, B:83:0x0203, B:94:0x023a, B:96:0x0248, B:102:0x0274, B:103:0x027c, B:120:0x032c, B:121:0x0338, B:122:0x0339, B:123:0x0345), top: B:151:0x01e5 }] */
        /* JADX WARN: Code duplicated, block: B:122:0x0339 A[Catch: all -> 0x0346, Exception -> 0x0349, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:77:0x01e5, B:79:0x01f1, B:81:0x01fb, B:83:0x0203, B:94:0x023a, B:96:0x0248, B:102:0x0274, B:103:0x027c, B:120:0x032c, B:121:0x0338, B:122:0x0339, B:123:0x0345), top: B:151:0x01e5 }] */
        /* JADX WARN: Code duplicated, block: B:128:0x034c A[Catch: all -> 0x00da, Exception -> 0x00e0, TRY_ENTER, TryCatch #10 {Exception -> 0x00e0, all -> 0x00da, blocks: (B:24:0x00d3, B:74:0x01d2, B:68:0x01a2, B:71:0x01b4, B:128:0x034c, B:129:0x0358), top: B:147:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:135:0x037d  */
        /* JADX WARN: Code duplicated, block: B:139:0x0383  */
        /* JADX WARN: Code duplicated, block: B:142:0x03a9 A[DONT_INVERT, PHI: r0 r3 r5 r6
          0x03a9: PHI (r0v14 'th' java.lang.Throwable) = (r0v8 'th' java.lang.Throwable), (r0v8 'th' java.lang.Throwable), (r0v81 'th' java.lang.Throwable) binds: [B:138:0x0381, B:140:0x03a6, B:7:0x002a] A[DONT_GENERATE, DONT_INLINE]
          0x03a9: PHI (r3v8 long) = (r3v4 long), (r3v4 long), (r3v40 long) binds: [B:138:0x0381, B:140:0x03a6, B:7:0x002a] A[DONT_GENERATE, DONT_INLINE]
          0x03a9: PHI (r5v8 kotlinx.coroutines.Deferred) = (r5v4 kotlinx.coroutines.Deferred), (r5v4 kotlinx.coroutines.Deferred), (r5v64 kotlinx.coroutines.Deferred) binds: [B:138:0x0381, B:140:0x03a6, B:7:0x002a] A[DONT_GENERATE, DONT_INLINE]
          0x03a9: PHI (r6v6 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>) = 
          (r6v2 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>)
          (r6v2 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>)
          (r6v36 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>)
         binds: [B:138:0x0381, B:140:0x03a6, B:7:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:143:0x03ab  */
        /* JADX WARN: Code duplicated, block: B:145:0x03d4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:70:0x01b2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:71:0x01b4 A[Catch: all -> 0x00da, Exception -> 0x00e0, TryCatch #10 {Exception -> 0x00e0, all -> 0x00da, blocks: (B:24:0x00d3, B:74:0x01d2, B:68:0x01a2, B:71:0x01b4, B:128:0x034c, B:129:0x0358), top: B:147:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:73:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:74:0x01d2 A[Catch: all -> 0x00da, Exception -> 0x00e0, PHI: r0 r3 r5 r7 r10 r11
          0x01d2: PHI (r0v52 com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan) = 
          (r0v35 com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan)
          (r0v54 com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan)
         binds: [B:72:0x01ce, B:25:0x00d6] A[DONT_GENERATE, DONT_INLINE]
          0x01d2: PHI (r3v27 long) = (r3v21 long), (r3v28 long) binds: [B:72:0x01ce, B:25:0x00d6] A[DONT_GENERATE, DONT_INLINE]
          0x01d2: PHI (r5v34 long) = (r5v17 long), (r5v35 long) binds: [B:72:0x01ce, B:25:0x00d6] A[DONT_GENERATE, DONT_INLINE]
          0x01d2: PHI (r7v21 kotlinx.coroutines.Deferred) = (r7v18 kotlinx.coroutines.Deferred), (r7v23 kotlinx.coroutines.Deferred) binds: [B:72:0x01ce, B:25:0x00d6] A[DONT_GENERATE, DONT_INLINE]
          0x01d2: PHI (r10v13 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>) = 
          (r10v10 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>)
          (r10v15 kotlinx.coroutines.Deferred<kotlin.Result<com.example.xie.workbench.machine.WritePermitVerifier$VerifiedPlan>>)
         binds: [B:72:0x01ce, B:25:0x00d6] A[DONT_GENERATE, DONT_INLINE]
          0x01d2: PHI (r11v10 java.lang.Object) = (r11v5 java.lang.Object), (r11v14 java.lang.Object) binds: [B:72:0x01ce, B:25:0x00d6] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #10 {Exception -> 0x00e0, all -> 0x00da, blocks: (B:24:0x00d3, B:74:0x01d2, B:68:0x01a2, B:71:0x01b4, B:128:0x034c, B:129:0x0358), top: B:147:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:76:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:79:0x01f1 A[Catch: all -> 0x0346, Exception -> 0x0349, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:77:0x01e5, B:79:0x01f1, B:81:0x01fb, B:83:0x0203, B:94:0x023a, B:96:0x0248, B:102:0x0274, B:103:0x027c, B:120:0x032c, B:121:0x0338, B:122:0x0339, B:123:0x0345), top: B:151:0x01e5 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x01fb A[Catch: all -> 0x0346, Exception -> 0x0349, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:77:0x01e5, B:79:0x01f1, B:81:0x01fb, B:83:0x0203, B:94:0x023a, B:96:0x0248, B:102:0x0274, B:103:0x027c, B:120:0x032c, B:121:0x0338, B:122:0x0339, B:123:0x0345), top: B:151:0x01e5 }] */
        /* JADX WARN: Code duplicated, block: B:83:0x0203 A[Catch: all -> 0x0346, Exception -> 0x0349, TRY_LEAVE, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:77:0x01e5, B:79:0x01f1, B:81:0x01fb, B:83:0x0203, B:94:0x023a, B:96:0x0248, B:102:0x0274, B:103:0x027c, B:120:0x032c, B:121:0x0338, B:122:0x0339, B:123:0x0345), top: B:151:0x01e5 }] */
        /* JADX WARN: Code duplicated, block: B:86:0x022b  */
        /* JADX WARN: Code duplicated, block: B:93:0x0238 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:94:0x023a A[Catch: all -> 0x0346, Exception -> 0x0349, TRY_ENTER, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:77:0x01e5, B:79:0x01f1, B:81:0x01fb, B:83:0x0203, B:94:0x023a, B:96:0x0248, B:102:0x0274, B:103:0x027c, B:120:0x032c, B:121:0x0338, B:122:0x0339, B:123:0x0345), top: B:151:0x01e5 }] */
        /* JADX WARN: Code duplicated, block: B:96:0x0248 A[Catch: all -> 0x0346, Exception -> 0x0349, TRY_LEAVE, TryCatch #7 {Exception -> 0x0349, all -> 0x0346, blocks: (B:77:0x01e5, B:79:0x01f1, B:81:0x01fb, B:83:0x0203, B:94:0x023a, B:96:0x0248, B:102:0x0274, B:103:0x027c, B:120:0x032c, B:121:0x0338, B:122:0x0339, B:123:0x0345), top: B:151:0x01e5 }] */
        /* JADX WARN: Code duplicated, block: B:99:0x0270  */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x00db: MOVE (r3 I:??[long, double]) = (r5 I:??[long, double]), block:B:27:0x00db */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x00e1: MOVE (r3 I:??[long, double]) = (r5 I:??[long, double]), block:B:30:0x00e1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Deferred deferredAsync$default;
            long j;
            long j2;
            long j3;
            Deferred<Result<WritePermitVerifier.VerifiedPlan>> deferred;
            Object objAwait;
            Deferred<Result<WritePermitVerifier.VerifiedPlan>> deferred2;
            Object objAwait2;
            long j4;
            Deferred<Result<WritePermitVerifier.VerifiedPlan>> deferred3;
            Deferred deferred4;
            WritePermitVerifier.VerifiedPlan verifiedPlan;
            long j5;
            Deferred<Result<WritePermitVerifier.VerifiedPlan>> deferred5;
            long jNanoTime;
            Pair pair;
            Object objAwait3;
            long j6;
            Object objPreflight$default;
            MachineFrame machineFrame;
            Object currentFrame;
            Object currentFrame2;
            Pair pairM451to;
            Deferred deferred6;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    try {
                        try {
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure(obj);
                                    long controllerGeneration = this.$stoppedParent == null ? this.this$0.preparedControllerGeneration : this.f327$r.getControllerGeneration();
                                    Deferred<Result<WritePermitVerifier.VerifiedPlan>> deferredAsync$default2 = this.$preparedRequest;
                                    if (deferredAsync$default2 != null) {
                                        deferred2 = deferredAsync$default2;
                                    } else {
                                        MotionAuthority.Lease lease = this.$authorization;
                                        if (lease != null) {
                                            deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new MotionController$authorizeAndCheck$2$request$1$1(lease, this.$plan, null), 1, null);
                                            deferred2 = deferredAsync$default2;
                                        } else {
                                            deferred2 = null;
                                        }
                                    }
                                    deferredAsync$default = (this.$authorization == null || this.$plan.getSafety().getMode().getLaser()) ? null : BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new MotionController$authorizeAndCheck$2$inspection$1(this.this$0, this.f327$r, this.$plan, this.$stoppedParent, null), 3, null);
                                    if (deferred2 != null) {
                                        try {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = deferred2;
                                            this.L$2 = deferredAsync$default;
                                            this.J$0 = controllerGeneration;
                                            this.label = 1;
                                            objAwait2 = deferred2.await(this);
                                            if (objAwait2 != coroutine_suspended) {
                                                j4 = controllerGeneration;
                                                deferred3 = deferred2;
                                                Object value = ((Result) objAwait2).getValue();
                                                ResultKt.throwOnFailure(value);
                                                verifiedPlan = (WritePermitVerifier.VerifiedPlan) value;
                                                deferred4 = deferredAsync$default;
                                                deferred5 = deferred3;
                                                j5 = j4;
                                                jNanoTime = System.nanoTime();
                                                if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                                    throw new IllegalStateException("连接已改变，请重新准备任务".toString());
                                                }
                                                if (deferred4 != null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred5;
                                                    this.L$2 = deferred4;
                                                    this.L$3 = verifiedPlan;
                                                    this.J$0 = j5;
                                                    this.J$1 = jNanoTime;
                                                    this.label = 2;
                                                    objAwait3 = deferred4.await(this);
                                                    if (objAwait3 != coroutine_suspended) {
                                                        Object value2 = ((Result) objAwait3).getValue();
                                                        ResultKt.throwOnFailure(value2);
                                                        pair = (Pair) value2;
                                                        long j7 = j5;
                                                        j6 = jNanoTime;
                                                        j2 = j7;
                                                        try {
                                                            if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                                                throw new IllegalStateException("连接或任务已改变".toString());
                                                            }
                                                            if (this.f327$r.getControllerGeneration() != j2) {
                                                                throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
                                                            }
                                                            if (this.$plan.isLocalControl()) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = deferred5;
                                                                this.L$2 = deferred4;
                                                                this.L$3 = verifiedPlan;
                                                                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                                this.J$0 = j2;
                                                                this.J$1 = j6;
                                                                this.label = 3;
                                                                currentFrame2 = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                                if (currentFrame2 != coroutine_suspended) {
                                                                    deferred = deferred5;
                                                                    machineFrame = (MachineFrame) currentFrame2;
                                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                                    if (deferred4 == null) {
                                                                        if (deferred != null) {
                                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                            this.L$3 = pairM451to;
                                                                            this.L$4 = null;
                                                                            this.J$0 = j2;
                                                                            this.label = 7;
                                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                            }
                                                                        }
                                                                        return pairM451to;
                                                                    }
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = deferred;
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                    this.L$3 = pairM451to;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 6;
                                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                                        deferred6 = deferred4;
                                                                        deferred4 = deferred6;
                                                                        if (deferred != null) {
                                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                            this.L$3 = pairM451to;
                                                                            this.L$4 = null;
                                                                            this.J$0 = j2;
                                                                            this.label = 7;
                                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                            }
                                                                        }
                                                                        return pairM451to;
                                                                    }
                                                                }
                                                            } else if (pair == null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = deferred5;
                                                                this.L$2 = deferred4;
                                                                this.L$3 = verifiedPlan;
                                                                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                                this.J$0 = j2;
                                                                this.J$1 = j6;
                                                                this.label = 5;
                                                                objPreflight$default = MotionController.preflight$default(this.this$0, this.f327$r, this.$plan.getSafety().getMode(), false, false, Boxing.boxBoolean(this.$plan.getFrame().getCoordinateReportInches()), false, false, this.$stoppedParent, this, 100, null);
                                                                if (objPreflight$default != coroutine_suspended) {
                                                                    deferred = deferred5;
                                                                    machineFrame = (MachineFrame) objPreflight$default;
                                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                                    if (deferred4 == null) {
                                                                        if (deferred != null) {
                                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                            this.L$3 = pairM451to;
                                                                            this.L$4 = null;
                                                                            this.J$0 = j2;
                                                                            this.label = 7;
                                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                            }
                                                                        }
                                                                        return pairM451to;
                                                                    }
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = deferred;
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                    this.L$3 = pairM451to;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 6;
                                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                                        deferred6 = deferred4;
                                                                        deferred4 = deferred6;
                                                                        if (deferred != null) {
                                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                            this.L$3 = pairM451to;
                                                                            this.L$4 = null;
                                                                            this.J$0 = j2;
                                                                            this.label = 7;
                                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                            }
                                                                        }
                                                                        return pairM451to;
                                                                    }
                                                                }
                                                            } else if (((Number) pair.getSecond()).longValue() < j6) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = deferred5;
                                                                this.L$2 = deferred4;
                                                                this.L$3 = verifiedPlan;
                                                                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                                this.J$0 = j2;
                                                                this.J$1 = j6;
                                                                this.label = 4;
                                                                currentFrame = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                                if (currentFrame != coroutine_suspended) {
                                                                    deferred = deferred5;
                                                                    machineFrame = (MachineFrame) currentFrame;
                                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                                    if (deferred4 == null) {
                                                                        if (deferred != null) {
                                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                            this.L$3 = pairM451to;
                                                                            this.L$4 = null;
                                                                            this.J$0 = j2;
                                                                            this.label = 7;
                                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                            }
                                                                        }
                                                                        return pairM451to;
                                                                    }
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = deferred;
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                    this.L$3 = pairM451to;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 6;
                                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                                        deferred6 = deferred4;
                                                                        deferred4 = deferred6;
                                                                        if (deferred != null) {
                                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                            this.L$3 = pairM451to;
                                                                            this.L$4 = null;
                                                                            this.J$0 = j2;
                                                                            this.label = 7;
                                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                            }
                                                                        }
                                                                        return pairM451to;
                                                                    }
                                                                }
                                                            } else {
                                                                machineFrame = (MachineFrame) pair.getFirst();
                                                                deferred = deferred5;
                                                                pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                                if (deferred4 == null) {
                                                                    if (deferred != null) {
                                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                        this.L$3 = pairM451to;
                                                                        this.L$4 = null;
                                                                        this.J$0 = j2;
                                                                        this.label = 7;
                                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                        }
                                                                    }
                                                                    return pairM451to;
                                                                }
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = deferred;
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                this.L$3 = pairM451to;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 6;
                                                                if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                                    deferred6 = deferred4;
                                                                    deferred4 = deferred6;
                                                                    if (deferred != null) {
                                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                        this.L$3 = pairM451to;
                                                                        this.L$4 = null;
                                                                        this.J$0 = j2;
                                                                        this.label = 7;
                                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                        }
                                                                    }
                                                                    return pairM451to;
                                                                }
                                                            }
                                                        } catch (Exception e) {
                                                            e = e;
                                                            deferredAsync$default = deferred4;
                                                            deferred = deferred5;
                                                            if (!(e instanceof CancellationException)) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = deferred;
                                                                this.L$2 = deferredAsync$default;
                                                                this.L$3 = e;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 8;
                                                                objAwait = deferredAsync$default.await(this);
                                                                if (objAwait == coroutine_suspended) {
                                                                }
                                                            }
                                                            throw e;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            deferredAsync$default = deferred4;
                                                            deferred = deferred5;
                                                            if (deferredAsync$default != null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = deferred;
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                                                this.L$3 = th;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 9;
                                                                if (JobKt.cancelAndJoin(deferredAsync$default, this) != coroutine_suspended) {
                                                                    if (deferred == null) {
                                                                        throw th;
                                                                    }
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                                                    this.L$3 = th;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 10;
                                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                        throw th;
                                                                    }
                                                                }
                                                            } else {
                                                                if (deferred == null) {
                                                                    throw th;
                                                                }
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                                                this.L$3 = th;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 10;
                                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                    throw th;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    pair = null;
                                                    long j8 = j5;
                                                    j6 = jNanoTime;
                                                    j2 = j8;
                                                    if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                                        throw new IllegalStateException("连接或任务已改变".toString());
                                                    }
                                                    if (this.f327$r.getControllerGeneration() != j2) {
                                                        throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
                                                    }
                                                    if (this.$plan.isLocalControl()) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = deferred5;
                                                        this.L$2 = deferred4;
                                                        this.L$3 = verifiedPlan;
                                                        this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                        this.J$0 = j2;
                                                        this.J$1 = j6;
                                                        this.label = 3;
                                                        currentFrame2 = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                        if (currentFrame2 != coroutine_suspended) {
                                                            deferred = deferred5;
                                                            machineFrame = (MachineFrame) currentFrame2;
                                                            pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                            if (deferred4 == null) {
                                                                if (deferred != null) {
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                    this.L$3 = pairM451to;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 7;
                                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                    }
                                                                }
                                                                return pairM451to;
                                                            }
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = deferred;
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 6;
                                                            if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                                deferred6 = deferred4;
                                                                deferred4 = deferred6;
                                                                if (deferred != null) {
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                    this.L$3 = pairM451to;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 7;
                                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                    }
                                                                }
                                                                return pairM451to;
                                                            }
                                                        }
                                                    } else if (pair == null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = deferred5;
                                                        this.L$2 = deferred4;
                                                        this.L$3 = verifiedPlan;
                                                        this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                        this.J$0 = j2;
                                                        this.J$1 = j6;
                                                        this.label = 5;
                                                        objPreflight$default = MotionController.preflight$default(this.this$0, this.f327$r, this.$plan.getSafety().getMode(), false, false, Boxing.boxBoolean(this.$plan.getFrame().getCoordinateReportInches()), false, false, this.$stoppedParent, this, 100, null);
                                                        if (objPreflight$default != coroutine_suspended) {
                                                            deferred = deferred5;
                                                            machineFrame = (MachineFrame) objPreflight$default;
                                                            pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                            if (deferred4 == null) {
                                                                if (deferred != null) {
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                    this.L$3 = pairM451to;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 7;
                                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                    }
                                                                }
                                                                return pairM451to;
                                                            }
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = deferred;
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 6;
                                                            if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                                deferred6 = deferred4;
                                                                deferred4 = deferred6;
                                                                if (deferred != null) {
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                    this.L$3 = pairM451to;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 7;
                                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                    }
                                                                }
                                                                return pairM451to;
                                                            }
                                                        }
                                                    } else if (((Number) pair.getSecond()).longValue() < j6) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = deferred5;
                                                        this.L$2 = deferred4;
                                                        this.L$3 = verifiedPlan;
                                                        this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                        this.J$0 = j2;
                                                        this.J$1 = j6;
                                                        this.label = 4;
                                                        currentFrame = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                        if (currentFrame != coroutine_suspended) {
                                                            deferred = deferred5;
                                                            machineFrame = (MachineFrame) currentFrame;
                                                            pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                            if (deferred4 == null) {
                                                                if (deferred != null) {
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                    this.L$3 = pairM451to;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 7;
                                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                    }
                                                                }
                                                                return pairM451to;
                                                            }
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = deferred;
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 6;
                                                            if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                                deferred6 = deferred4;
                                                                deferred4 = deferred6;
                                                                if (deferred != null) {
                                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                    this.L$3 = pairM451to;
                                                                    this.L$4 = null;
                                                                    this.J$0 = j2;
                                                                    this.label = 7;
                                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                    }
                                                                }
                                                                return pairM451to;
                                                            }
                                                        }
                                                    } else {
                                                        machineFrame = (MachineFrame) pair.getFirst();
                                                        deferred = deferred5;
                                                        pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                        if (deferred4 == null) {
                                                            if (deferred != null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                this.L$3 = pairM451to;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 7;
                                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                }
                                                            }
                                                            return pairM451to;
                                                        }
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = deferred;
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 6;
                                                        if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                            deferred6 = deferred4;
                                                            deferred4 = deferred6;
                                                            if (deferred != null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                this.L$3 = pairM451to;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 7;
                                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                }
                                                            }
                                                            return pairM451to;
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            j2 = controllerGeneration;
                                            deferred = deferred2;
                                            if (!(e instanceof CancellationException) && deferredAsync$default != null) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred;
                                                this.L$2 = deferredAsync$default;
                                                this.L$3 = e;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 8;
                                                objAwait = deferredAsync$default.await(this);
                                                if (objAwait == coroutine_suspended) {
                                                }
                                            }
                                            throw e;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j2 = controllerGeneration;
                                            deferred = deferred2;
                                            if (deferredAsync$default != null) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                                this.L$3 = th;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 9;
                                                if (JobKt.cancelAndJoin(deferredAsync$default, this) != coroutine_suspended) {
                                                    if (deferred == null) {
                                                        throw th;
                                                    }
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                                    this.L$3 = th;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 10;
                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        throw th;
                                                    }
                                                }
                                            } else {
                                                if (deferred == null) {
                                                    throw th;
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                                this.L$3 = th;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 10;
                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                    throw th;
                                                }
                                            }
                                        }
                                    } else {
                                        deferred4 = deferredAsync$default;
                                        verifiedPlan = null;
                                        j5 = controllerGeneration;
                                        deferred5 = deferred2;
                                        jNanoTime = System.nanoTime();
                                        if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                            throw new IllegalStateException("连接已改变，请重新准备任务".toString());
                                        }
                                        if (deferred4 != null) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = deferred5;
                                            this.L$2 = deferred4;
                                            this.L$3 = verifiedPlan;
                                            this.J$0 = j5;
                                            this.J$1 = jNanoTime;
                                            this.label = 2;
                                            objAwait3 = deferred4.await(this);
                                            if (objAwait3 != coroutine_suspended) {
                                                Object value3 = ((Result) objAwait3).getValue();
                                                ResultKt.throwOnFailure(value3);
                                                pair = (Pair) value3;
                                                long j9 = j5;
                                                j6 = jNanoTime;
                                                j2 = j9;
                                                if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                                    throw new IllegalStateException("连接或任务已改变".toString());
                                                }
                                                if (this.f327$r.getControllerGeneration() != j2) {
                                                    throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
                                                }
                                                if (this.$plan.isLocalControl()) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred5;
                                                    this.L$2 = deferred4;
                                                    this.L$3 = verifiedPlan;
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                    this.J$0 = j2;
                                                    this.J$1 = j6;
                                                    this.label = 3;
                                                    currentFrame2 = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                    if (currentFrame2 != coroutine_suspended) {
                                                        deferred = deferred5;
                                                        machineFrame = (MachineFrame) currentFrame2;
                                                        pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                        if (deferred4 == null) {
                                                            if (deferred != null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                this.L$3 = pairM451to;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 7;
                                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                }
                                                            }
                                                            return pairM451to;
                                                        }
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = deferred;
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 6;
                                                        if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                            deferred6 = deferred4;
                                                            deferred4 = deferred6;
                                                            if (deferred != null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                this.L$3 = pairM451to;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 7;
                                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                }
                                                            }
                                                            return pairM451to;
                                                        }
                                                    }
                                                } else if (pair == null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred5;
                                                    this.L$2 = deferred4;
                                                    this.L$3 = verifiedPlan;
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                    this.J$0 = j2;
                                                    this.J$1 = j6;
                                                    this.label = 5;
                                                    objPreflight$default = MotionController.preflight$default(this.this$0, this.f327$r, this.$plan.getSafety().getMode(), false, false, Boxing.boxBoolean(this.$plan.getFrame().getCoordinateReportInches()), false, false, this.$stoppedParent, this, 100, null);
                                                    if (objPreflight$default != coroutine_suspended) {
                                                        deferred = deferred5;
                                                        machineFrame = (MachineFrame) objPreflight$default;
                                                        pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                        if (deferred4 == null) {
                                                            if (deferred != null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                this.L$3 = pairM451to;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 7;
                                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                }
                                                            }
                                                            return pairM451to;
                                                        }
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = deferred;
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 6;
                                                        if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                            deferred6 = deferred4;
                                                            deferred4 = deferred6;
                                                            if (deferred != null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                this.L$3 = pairM451to;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 7;
                                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                }
                                                            }
                                                            return pairM451to;
                                                        }
                                                    }
                                                } else if (((Number) pair.getSecond()).longValue() < j6) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred5;
                                                    this.L$2 = deferred4;
                                                    this.L$3 = verifiedPlan;
                                                    this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                    this.J$0 = j2;
                                                    this.J$1 = j6;
                                                    this.label = 4;
                                                    currentFrame = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                    if (currentFrame != coroutine_suspended) {
                                                        deferred = deferred5;
                                                        machineFrame = (MachineFrame) currentFrame;
                                                        pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                        if (deferred4 == null) {
                                                            if (deferred != null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                this.L$3 = pairM451to;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 7;
                                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                }
                                                            }
                                                            return pairM451to;
                                                        }
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = deferred;
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 6;
                                                        if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                            deferred6 = deferred4;
                                                            deferred4 = deferred6;
                                                            if (deferred != null) {
                                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                                this.L$3 = pairM451to;
                                                                this.L$4 = null;
                                                                this.J$0 = j2;
                                                                this.label = 7;
                                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                                }
                                                            }
                                                            return pairM451to;
                                                        }
                                                    }
                                                } else {
                                                    machineFrame = (MachineFrame) pair.getFirst();
                                                    deferred = deferred5;
                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                    if (deferred4 == null) {
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred;
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 6;
                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                        deferred6 = deferred4;
                                                        deferred4 = deferred6;
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                }
                                            }
                                        } else {
                                            pair = null;
                                            long j10 = j5;
                                            j6 = jNanoTime;
                                            j2 = j10;
                                            if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                                throw new IllegalStateException("连接或任务已改变".toString());
                                            }
                                            if (this.f327$r.getControllerGeneration() != j2) {
                                                throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
                                            }
                                            if (this.$plan.isLocalControl()) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred5;
                                                this.L$2 = deferred4;
                                                this.L$3 = verifiedPlan;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                this.J$0 = j2;
                                                this.J$1 = j6;
                                                this.label = 3;
                                                currentFrame2 = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                if (currentFrame2 != coroutine_suspended) {
                                                    deferred = deferred5;
                                                    machineFrame = (MachineFrame) currentFrame2;
                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                    if (deferred4 == null) {
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred;
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 6;
                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                        deferred6 = deferred4;
                                                        deferred4 = deferred6;
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                }
                                            } else if (pair == null) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred5;
                                                this.L$2 = deferred4;
                                                this.L$3 = verifiedPlan;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                this.J$0 = j2;
                                                this.J$1 = j6;
                                                this.label = 5;
                                                objPreflight$default = MotionController.preflight$default(this.this$0, this.f327$r, this.$plan.getSafety().getMode(), false, false, Boxing.boxBoolean(this.$plan.getFrame().getCoordinateReportInches()), false, false, this.$stoppedParent, this, 100, null);
                                                if (objPreflight$default != coroutine_suspended) {
                                                    deferred = deferred5;
                                                    machineFrame = (MachineFrame) objPreflight$default;
                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                    if (deferred4 == null) {
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred;
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 6;
                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                        deferred6 = deferred4;
                                                        deferred4 = deferred6;
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                }
                                            } else if (((Number) pair.getSecond()).longValue() < j6) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred5;
                                                this.L$2 = deferred4;
                                                this.L$3 = verifiedPlan;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                this.J$0 = j2;
                                                this.J$1 = j6;
                                                this.label = 4;
                                                currentFrame = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                if (currentFrame != coroutine_suspended) {
                                                    deferred = deferred5;
                                                    machineFrame = (MachineFrame) currentFrame;
                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                    if (deferred4 == null) {
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred;
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 6;
                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                        deferred6 = deferred4;
                                                        deferred4 = deferred6;
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                }
                                            } else {
                                                machineFrame = (MachineFrame) pair.getFirst();
                                                deferred = deferred5;
                                                pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                if (deferred4 == null) {
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                this.L$3 = pairM451to;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 6;
                                                if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                    deferred6 = deferred4;
                                                    deferred4 = deferred6;
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                            }
                                        }
                                    }
                                    return coroutine_suspended;
                                case 1:
                                    j4 = this.J$0;
                                    deferredAsync$default = (Deferred) this.L$2;
                                    deferred3 = (Deferred) this.L$1;
                                    ResultKt.throwOnFailure(obj);
                                    objAwait2 = obj;
                                    Object value4 = ((Result) objAwait2).getValue();
                                    ResultKt.throwOnFailure(value4);
                                    verifiedPlan = (WritePermitVerifier.VerifiedPlan) value4;
                                    deferred4 = deferredAsync$default;
                                    deferred5 = deferred3;
                                    j5 = j4;
                                    jNanoTime = System.nanoTime();
                                    if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                        throw new IllegalStateException("连接已改变，请重新准备任务".toString());
                                    }
                                    if (deferred4 != null) {
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = deferred5;
                                        this.L$2 = deferred4;
                                        this.L$3 = verifiedPlan;
                                        this.J$0 = j5;
                                        this.J$1 = jNanoTime;
                                        this.label = 2;
                                        objAwait3 = deferred4.await(this);
                                        if (objAwait3 != coroutine_suspended) {
                                            Object value5 = ((Result) objAwait3).getValue();
                                            ResultKt.throwOnFailure(value5);
                                            pair = (Pair) value5;
                                            long j11 = j5;
                                            j6 = jNanoTime;
                                            j2 = j11;
                                            if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                                throw new IllegalStateException("连接或任务已改变".toString());
                                            }
                                            if (this.f327$r.getControllerGeneration() != j2) {
                                                throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
                                            }
                                            if (this.$plan.isLocalControl()) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred5;
                                                this.L$2 = deferred4;
                                                this.L$3 = verifiedPlan;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                this.J$0 = j2;
                                                this.J$1 = j6;
                                                this.label = 3;
                                                currentFrame2 = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                if (currentFrame2 != coroutine_suspended) {
                                                    deferred = deferred5;
                                                    machineFrame = (MachineFrame) currentFrame2;
                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                    if (deferred4 == null) {
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred;
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 6;
                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                        deferred6 = deferred4;
                                                        deferred4 = deferred6;
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                }
                                            } else if (pair == null) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred5;
                                                this.L$2 = deferred4;
                                                this.L$3 = verifiedPlan;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                this.J$0 = j2;
                                                this.J$1 = j6;
                                                this.label = 5;
                                                objPreflight$default = MotionController.preflight$default(this.this$0, this.f327$r, this.$plan.getSafety().getMode(), false, false, Boxing.boxBoolean(this.$plan.getFrame().getCoordinateReportInches()), false, false, this.$stoppedParent, this, 100, null);
                                                if (objPreflight$default != coroutine_suspended) {
                                                    deferred = deferred5;
                                                    machineFrame = (MachineFrame) objPreflight$default;
                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                    if (deferred4 == null) {
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred;
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 6;
                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                        deferred6 = deferred4;
                                                        deferred4 = deferred6;
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                }
                                            } else if (((Number) pair.getSecond()).longValue() < j6) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred5;
                                                this.L$2 = deferred4;
                                                this.L$3 = verifiedPlan;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                                this.J$0 = j2;
                                                this.J$1 = j6;
                                                this.label = 4;
                                                currentFrame = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                                if (currentFrame != coroutine_suspended) {
                                                    deferred = deferred5;
                                                    machineFrame = (MachineFrame) currentFrame;
                                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                    if (deferred4 == null) {
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = deferred;
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 6;
                                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                        deferred6 = deferred4;
                                                        deferred4 = deferred6;
                                                        if (deferred != null) {
                                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                            this.L$3 = pairM451to;
                                                            this.L$4 = null;
                                                            this.J$0 = j2;
                                                            this.label = 7;
                                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                            }
                                                        }
                                                        return pairM451to;
                                                    }
                                                }
                                            } else {
                                                machineFrame = (MachineFrame) pair.getFirst();
                                                deferred = deferred5;
                                                pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                if (deferred4 == null) {
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                this.L$3 = pairM451to;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 6;
                                                if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                    deferred6 = deferred4;
                                                    deferred4 = deferred6;
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                            }
                                        }
                                    } else {
                                        pair = null;
                                        long j12 = j5;
                                        j6 = jNanoTime;
                                        j2 = j12;
                                        if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                            throw new IllegalStateException("连接或任务已改变".toString());
                                        }
                                        if (this.f327$r.getControllerGeneration() != j2) {
                                            throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
                                        }
                                        if (this.$plan.isLocalControl()) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = deferred5;
                                            this.L$2 = deferred4;
                                            this.L$3 = verifiedPlan;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                            this.J$0 = j2;
                                            this.J$1 = j6;
                                            this.label = 3;
                                            currentFrame2 = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                            if (currentFrame2 != coroutine_suspended) {
                                                deferred = deferred5;
                                                machineFrame = (MachineFrame) currentFrame2;
                                                pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                if (deferred4 == null) {
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                this.L$3 = pairM451to;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 6;
                                                if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                    deferred6 = deferred4;
                                                    deferred4 = deferred6;
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                            }
                                        } else if (pair == null) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = deferred5;
                                            this.L$2 = deferred4;
                                            this.L$3 = verifiedPlan;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                            this.J$0 = j2;
                                            this.J$1 = j6;
                                            this.label = 5;
                                            objPreflight$default = MotionController.preflight$default(this.this$0, this.f327$r, this.$plan.getSafety().getMode(), false, false, Boxing.boxBoolean(this.$plan.getFrame().getCoordinateReportInches()), false, false, this.$stoppedParent, this, 100, null);
                                            if (objPreflight$default != coroutine_suspended) {
                                                deferred = deferred5;
                                                machineFrame = (MachineFrame) objPreflight$default;
                                                pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                if (deferred4 == null) {
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                this.L$3 = pairM451to;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 6;
                                                if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                    deferred6 = deferred4;
                                                    deferred4 = deferred6;
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                            }
                                        } else if (((Number) pair.getSecond()).longValue() < j6) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = deferred5;
                                            this.L$2 = deferred4;
                                            this.L$3 = verifiedPlan;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                            this.J$0 = j2;
                                            this.J$1 = j6;
                                            this.label = 4;
                                            currentFrame = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                            if (currentFrame != coroutine_suspended) {
                                                deferred = deferred5;
                                                machineFrame = (MachineFrame) currentFrame;
                                                pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                                if (deferred4 == null) {
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = deferred;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                this.L$3 = pairM451to;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 6;
                                                if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                    deferred6 = deferred4;
                                                    deferred4 = deferred6;
                                                    if (deferred != null) {
                                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                        this.L$3 = pairM451to;
                                                        this.L$4 = null;
                                                        this.J$0 = j2;
                                                        this.label = 7;
                                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                        }
                                                    }
                                                    return pairM451to;
                                                }
                                            }
                                        } else {
                                            machineFrame = (MachineFrame) pair.getFirst();
                                            deferred = deferred5;
                                            pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                            if (deferred4 == null) {
                                                if (deferred != null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 7;
                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                    }
                                                }
                                                return pairM451to;
                                            }
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = deferred;
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 6;
                                            if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                deferred6 = deferred4;
                                                deferred4 = deferred6;
                                                if (deferred != null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 7;
                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                    }
                                                }
                                                return pairM451to;
                                            }
                                        }
                                    }
                                    return coroutine_suspended;
                                case 2:
                                    jNanoTime = this.J$1;
                                    j5 = this.J$0;
                                    verifiedPlan = (WritePermitVerifier.VerifiedPlan) this.L$3;
                                    deferred4 = (Deferred) this.L$2;
                                    deferred5 = (Deferred) this.L$1;
                                    ResultKt.throwOnFailure(obj);
                                    objAwait3 = obj;
                                    Object value6 = ((Result) objAwait3).getValue();
                                    ResultKt.throwOnFailure(value6);
                                    pair = (Pair) value6;
                                    long j13 = j5;
                                    j6 = jNanoTime;
                                    j2 = j13;
                                    if (!invokeSuspend$current(this.this$0, this.$plan, this.$stoppedParent)) {
                                        throw new IllegalStateException("连接或任务已改变".toString());
                                    }
                                    if (this.f327$r.getControllerGeneration() != j2) {
                                        throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
                                    }
                                    if (this.$plan.isLocalControl()) {
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = deferred5;
                                        this.L$2 = deferred4;
                                        this.L$3 = verifiedPlan;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                        this.J$0 = j2;
                                        this.J$1 = j6;
                                        this.label = 3;
                                        currentFrame2 = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                        if (currentFrame2 != coroutine_suspended) {
                                            deferred = deferred5;
                                            machineFrame = (MachineFrame) currentFrame2;
                                            pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                            if (deferred4 == null) {
                                                if (deferred != null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 7;
                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                    }
                                                }
                                                return pairM451to;
                                            }
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = deferred;
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 6;
                                            if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                deferred6 = deferred4;
                                                deferred4 = deferred6;
                                                if (deferred != null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 7;
                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                    }
                                                }
                                                return pairM451to;
                                            }
                                        }
                                    } else if (pair == null) {
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = deferred5;
                                        this.L$2 = deferred4;
                                        this.L$3 = verifiedPlan;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                        this.J$0 = j2;
                                        this.J$1 = j6;
                                        this.label = 5;
                                        objPreflight$default = MotionController.preflight$default(this.this$0, this.f327$r, this.$plan.getSafety().getMode(), false, false, Boxing.boxBoolean(this.$plan.getFrame().getCoordinateReportInches()), false, false, this.$stoppedParent, this, 100, null);
                                        if (objPreflight$default != coroutine_suspended) {
                                            deferred = deferred5;
                                            machineFrame = (MachineFrame) objPreflight$default;
                                            pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                            if (deferred4 == null) {
                                                if (deferred != null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 7;
                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                    }
                                                }
                                                return pairM451to;
                                            }
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = deferred;
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 6;
                                            if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                deferred6 = deferred4;
                                                deferred4 = deferred6;
                                                if (deferred != null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 7;
                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                    }
                                                }
                                                return pairM451to;
                                            }
                                        }
                                    } else if (((Number) pair.getSecond()).longValue() < j6) {
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = deferred5;
                                        this.L$2 = deferred4;
                                        this.L$3 = verifiedPlan;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(pair);
                                        this.J$0 = j2;
                                        this.J$1 = j6;
                                        this.label = 4;
                                        currentFrame = this.this$0.readCurrentFrame(this.f327$r, j2, this);
                                        if (currentFrame != coroutine_suspended) {
                                            deferred = deferred5;
                                            machineFrame = (MachineFrame) currentFrame;
                                            pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                            if (deferred4 == null) {
                                                if (deferred != null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 7;
                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                    }
                                                }
                                                return pairM451to;
                                            }
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = deferred;
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 6;
                                            if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                                deferred6 = deferred4;
                                                deferred4 = deferred6;
                                                if (deferred != null) {
                                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                    this.L$3 = pairM451to;
                                                    this.L$4 = null;
                                                    this.J$0 = j2;
                                                    this.label = 7;
                                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                    }
                                                }
                                                return pairM451to;
                                            }
                                        }
                                    } else {
                                        machineFrame = (MachineFrame) pair.getFirst();
                                        deferred = deferred5;
                                        pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                        if (deferred4 == null) {
                                            if (deferred != null) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                this.L$3 = pairM451to;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 7;
                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                }
                                            }
                                            return pairM451to;
                                        }
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = deferred;
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                        this.L$3 = pairM451to;
                                        this.L$4 = null;
                                        this.J$0 = j2;
                                        this.label = 6;
                                        if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                            deferred6 = deferred4;
                                            deferred4 = deferred6;
                                            if (deferred != null) {
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                                this.L$3 = pairM451to;
                                                this.L$4 = null;
                                                this.J$0 = j2;
                                                this.label = 7;
                                                if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                                }
                                            }
                                            return pairM451to;
                                        }
                                    }
                                    return coroutine_suspended;
                                case 3:
                                    j2 = this.J$0;
                                    verifiedPlan = (WritePermitVerifier.VerifiedPlan) this.L$3;
                                    Deferred deferred7 = (Deferred) this.L$2;
                                    deferred = (Deferred) this.L$1;
                                    ResultKt.throwOnFailure(obj);
                                    deferred4 = deferred7;
                                    currentFrame2 = obj;
                                    machineFrame = (MachineFrame) currentFrame2;
                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                    if (deferred4 == null) {
                                        if (deferred != null) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 7;
                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                            }
                                        }
                                        return pairM451to;
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = deferred;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                    this.L$3 = pairM451to;
                                    this.L$4 = null;
                                    this.J$0 = j2;
                                    this.label = 6;
                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                        deferred6 = deferred4;
                                        deferred4 = deferred6;
                                        if (deferred != null) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 7;
                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                            }
                                        }
                                        return pairM451to;
                                    }
                                    return coroutine_suspended;
                                case 4:
                                    j2 = this.J$0;
                                    verifiedPlan = (WritePermitVerifier.VerifiedPlan) this.L$3;
                                    Deferred deferred8 = (Deferred) this.L$2;
                                    deferred = (Deferred) this.L$1;
                                    ResultKt.throwOnFailure(obj);
                                    deferred4 = deferred8;
                                    currentFrame = obj;
                                    machineFrame = (MachineFrame) currentFrame;
                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                    if (deferred4 == null) {
                                        if (deferred != null) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 7;
                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                            }
                                        }
                                        return pairM451to;
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = deferred;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                    this.L$3 = pairM451to;
                                    this.L$4 = null;
                                    this.J$0 = j2;
                                    this.label = 6;
                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                        deferred6 = deferred4;
                                        deferred4 = deferred6;
                                        if (deferred != null) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 7;
                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                            }
                                        }
                                        return pairM451to;
                                    }
                                    return coroutine_suspended;
                                case 5:
                                    j2 = this.J$0;
                                    verifiedPlan = (WritePermitVerifier.VerifiedPlan) this.L$3;
                                    Deferred deferred9 = (Deferred) this.L$2;
                                    deferred = (Deferred) this.L$1;
                                    ResultKt.throwOnFailure(obj);
                                    deferred4 = deferred9;
                                    objPreflight$default = obj;
                                    machineFrame = (MachineFrame) objPreflight$default;
                                    pairM451to = TuplesKt.m451to(verifiedPlan, machineFrame);
                                    if (deferred4 == null) {
                                        if (deferred != null) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 7;
                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                            }
                                        }
                                        return pairM451to;
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = deferred;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                    this.L$3 = pairM451to;
                                    this.L$4 = null;
                                    this.J$0 = j2;
                                    this.label = 6;
                                    if (JobKt.cancelAndJoin(deferred4, this) != coroutine_suspended) {
                                        deferred6 = deferred4;
                                        deferred4 = deferred6;
                                        if (deferred != null) {
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                            this.L$3 = pairM451to;
                                            this.L$4 = null;
                                            this.J$0 = j2;
                                            this.label = 7;
                                            if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                            }
                                        }
                                        return pairM451to;
                                    }
                                    return coroutine_suspended;
                                case 6:
                                    j2 = this.J$0;
                                    pairM451to = (Pair) this.L$3;
                                    deferred6 = (Deferred) this.L$2;
                                    deferred = (Deferred) this.L$1;
                                    ResultKt.throwOnFailure(obj);
                                    deferred4 = deferred6;
                                    if (deferred != null) {
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                                        this.L$3 = pairM451to;
                                        this.L$4 = null;
                                        this.J$0 = j2;
                                        this.label = 7;
                                        if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                    return pairM451to;
                                case 7:
                                    Pair pair2 = (Pair) this.L$3;
                                    ResultKt.throwOnFailure(obj);
                                    return pair2;
                                case 8:
                                    long j14 = this.J$0;
                                    e = (Exception) this.L$3;
                                    ResultKt.throwOnFailure(obj);
                                    objAwait = obj;
                                    throw e;
                                case 9:
                                    j2 = this.J$0;
                                    th = (Throwable) this.L$3;
                                    deferredAsync$default = (Deferred) this.L$2;
                                    deferred = (Deferred) this.L$1;
                                    ResultKt.throwOnFailure(obj);
                                    if (deferred == null) {
                                        throw th;
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
                                    this.L$3 = th;
                                    this.L$4 = null;
                                    this.J$0 = j2;
                                    this.label = 10;
                                    if (JobKt.cancelAndJoin(deferred, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    throw th;
                                case 10:
                                    Throwable th3 = (Throwable) this.L$3;
                                    ResultKt.throwOnFailure(obj);
                                    throw th3;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e4) {
                    e = e4;
                    j2 = j3;
                } catch (Throwable th5) {
                    th = th5;
                    j2 = j;
                }
            } catch (Exception e5) {
                e = e5;
                deferredAsync$default = deferred4;
            } catch (Throwable th6) {
                th = th6;
                deferredAsync$default = deferred4;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$current(MotionController motionController, MotionPlan motionPlan, MotionPlan motionPlan2) {
            boolean z;
            if (Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey())) {
                if (motionPlan2 == null) {
                    z = !motionController.invalidated;
                } else {
                    z = motionController.recoveryAllowed;
                }
                if (z) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object authorizeAndCheck$default(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionAuthority.Lease lease, MotionPlan motionPlan2, Deferred deferred, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            motionPlan2 = null;
        }
        if ((i & 16) != 0) {
            deferred = null;
        }
        return motionController.authorizeAndCheck(motionPlan, grblReadGateway, lease, motionPlan2, deferred, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object authorizeAndCheck(MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionAuthority.Lease lease, MotionPlan motionPlan2, Deferred<Result<WritePermitVerifier.VerifiedPlan>> deferred, Continuation<? super Pair<WritePermitVerifier.VerifiedPlan, MachineFrame>> continuation) {
        return CoroutineScopeKt.coroutineScope(new C21462(motionPlan2, this, grblReadGateway, deferred, lease, motionPlan, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$withPermitRenewal$2 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$withPermitRenewal$2", m455f = "MotionController.kt", m456i = {0, 0, 1, 1, 2, 2}, m457l = {626, 626, 626}, m458m = "invokeSuspend", m459n = {"$this$coroutineScope", "renewal", "$this$coroutineScope", "renewal", "$this$coroutineScope", "renewal"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C21792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionAuthority.Lease $authorization;
        final /* synthetic */ MotionPlan $plan;

        /* JADX INFO: renamed from: $r */
        final /* synthetic */ GrblReadGateway f347$r;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $send;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C21792(MotionAuthority.Lease lease, MotionPlan motionPlan, MotionController motionController, Function1<? super Continuation<? super Unit>, ? extends Object> function1, GrblReadGateway grblReadGateway, Continuation<? super C21792> continuation) {
            super(2, continuation);
            this.$authorization = lease;
            this.$plan = motionPlan;
            this.this$0 = motionController;
            this.$send = function1;
            this.f347$r = grblReadGateway;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21792 c21792 = new C21792(this.$authorization, this.$plan, this.this$0, this.$send, this.f347$r, continuation);
            c21792.L$0 = obj;
            return c21792;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00bb, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.NonCancellable.INSTANCE, new com.example.xie.workbench.machine.MotionController.C21792.AnonymousClass1(r3, null), r19) == r8) goto L37;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.CoroutineScope] */
        /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 231
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.C21792.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$withPermitRenewal$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$withPermitRenewal$2$1", m455f = "MotionController.kt", m456i = {}, m457l = {626}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Job $renewal;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Job job, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$renewal = job;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$renewal, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Job job = this.$renewal;
                    if (job == null) {
                        return null;
                    }
                    this.label = 1;
                    if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final Object withPermitRenewal(MotionPlan motionPlan, GrblReadGateway grblReadGateway, MotionAuthority.Lease lease, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C21792(lease, motionPlan, this, function1, grblReadGateway, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean coordinatesUnchanged(MotionPlan plan) {
        Function0<CoordinateConfig> function0;
        Function0<ModePreferences> function1 = this.modeSettings;
        ModePreferences modePreferencesInvoke = function1 != null ? function1.invoke() : null;
        if (modePreferencesInvoke != null) {
            if (modePreferencesInvoke.getLaser() != plan.getSafety().getMode().getLaser()) {
                return false;
            }
            if (this.kind == MotionRequest.Kind.WRITING && modePreferencesInvoke.getEngravingPower() != plan.getSafety().getMode().getEngravingPower()) {
                return false;
            }
        }
        return getLastWasManual() || (function0 = this.coordinates) == null || Intrinsics.areEqual(function0.invoke(), plan.getSafety().getCoordinates());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean taskStillValid(MotionPlan plan) {
        MotionAuthority.Lease lease;
        if (this.invalidated || !Intrinsics.areEqual(this.endpoint.getConnectionKey(), plan.getConnectionKey()) || !coordinatesUnchanged(plan)) {
            return false;
        }
        if (!plan.isLocalControl() && !plan.getIsTrialWrite()) {
            WritePermitVerifier.VerifiedPlan verifiedPlan = this.permit;
            if (verifiedPlan == null) {
                return false;
            }
            if ((!verifiedPlan.getPageScoped() && ((lease = this.lease) == null || !lease.getValid())) || !verifiedPlan.executionValid()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r13, r2, r6) == r0) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object publishPageResult(com.example.xie.workbench.machine.MotionPlan r10, java.lang.String r11, int r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.publishPageResult(com.example.xie.workbench.machine.MotionPlan, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$publishPageResult$2 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$publishPageResult$2", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21722 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ MotionPlan $plan;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21722(MotionPlan motionPlan, Continuation<? super C21722> continuation) {
            super(2, continuation);
            this.$plan = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21722 c21722 = MotionController.this.new C21722(this.$plan, continuation);
            c21722.L$0 = obj;
            return c21722;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((C21722) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8696constructorimpl;
            SessionLog sessionLog;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionController motionController = MotionController.this;
            MotionPlan motionPlan = this.$plan;
            try {
                Result.Companion companion = Result.INSTANCE;
                motionController.store.finishRecovery(motionController.store.recoveryRecord(new PendingPage(motionPlan.getId(), motionPlan.getHash(), motionPlan.getLines().size(), false, false, false, 56, null)));
                objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            MotionController motionController2 = MotionController.this;
            if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl) != null && (sessionLog = motionController2.sessionLog) != null) {
                sessionLog.recordDiagnostic$app("本机结束状态", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$publishPageResult$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MotionController.C21722.invokeSuspend$lambda$2$lambda$1();
                    }
                });
            }
            return Result.m8695boximpl(objM8696constructorimpl);
        }

        static final String invokeSuspend$lambda$2$lambda$1() {
            return "保存未完成，下次自动核对";
        }
    }

    static final String publishPageResult$lambda$29() {
        return "本页结果保存未完成";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x054a  */
    /* JADX WARN: Code duplicated, block: B:109:0x056d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x056f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0575  */
    /* JADX WARN: Code duplicated, block: B:115:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:118:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x060a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0654  */
    /* JADX WARN: Code duplicated, block: B:126:0x0683  */
    /* JADX WARN: Code duplicated, block: B:131:0x06a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:143:0x06f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:145:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:147:0x0702  */
    /* JADX WARN: Code duplicated, block: B:150:0x0768  */
    /* JADX WARN: Code duplicated, block: B:152:0x0785  */
    /* JADX WARN: Code duplicated, block: B:155:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:157:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:161:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:165:0x07df  */
    /* JADX WARN: Code duplicated, block: B:168:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:171:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:173:0x0809  */
    /* JADX WARN: Code duplicated, block: B:180:0x081e  */
    /* JADX WARN: Code duplicated, block: B:181:0x082b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0837 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x083c  */
    /* JADX WARN: Code duplicated, block: B:188:0x083f  */
    /* JADX WARN: Code duplicated, block: B:190:0x084b  */
    /* JADX WARN: Code duplicated, block: B:197:0x087a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x0884  */
    /* JADX WARN: Code duplicated, block: B:210:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:211:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:213:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:216:0x0935 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:217:0x0936 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:218:0x0937  */
    /* JADX WARN: Code duplicated, block: B:220:0x07e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0817 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x0444 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x030f  */
    /* JADX WARN: Code duplicated, block: B:53:0x031d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x031f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0324  */
    /* JADX WARN: Code duplicated, block: B:57:0x0327  */
    /* JADX WARN: Code duplicated, block: B:60:0x035f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0376  */
    /* JADX WARN: Code duplicated, block: B:65:0x0381  */
    /* JADX WARN: Code duplicated, block: B:69:0x038d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0398  */
    /* JADX WARN: Code duplicated, block: B:75:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x0428  */
    /* JADX WARN: Code duplicated, block: B:87:0x043a A[LOOP:1: B:73:0x039c->B:87:0x043a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0462  */
    /* JADX WARN: Code duplicated, block: B:98:0x0488  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0272, code lost:
    
        if (r32.synchronizeMode(true, r2, r3) == r4) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object preflight(com.example.xie.workbench.machine.GrblReadGateway r32, com.example.xie.workbench.ModePreferences r33, boolean r34, boolean r35, java.lang.Boolean r36, boolean r37, boolean r38, com.example.xie.workbench.machine.MotionPlan r39, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.MachineFrame> r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.preflight(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.ModePreferences, boolean, boolean, java.lang.Boolean, boolean, boolean, com.example.xie.workbench.machine.MotionPlan, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object preflight$default(MotionController motionController, GrblReadGateway grblReadGateway, ModePreferences modePreferences, boolean z, boolean z2, Boolean bool, boolean z3, boolean z4, MotionPlan motionPlan, Continuation continuation, int i, Object obj) {
        ModePreferences modePreferences2;
        if ((i & 2) != 0) {
            modePreferences2 = new ModePreferences(false, 0, 0, 7, null);
        } else {
            modePreferences2 = modePreferences;
        }
        return motionController.preflight(grblReadGateway, modePreferences2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4, (i & 128) != 0 ? null : motionPlan, continuation);
    }

    static final boolean preflight$lambda$30(MotionController motionController) {
        return (motionController.invalidated || motionController.endpoint.getConnectionKey() == null) ? false : true;
    }

    static final boolean preflight$lambda$31(MotionPlan motionPlan, MotionController motionController) {
        boolean z;
        if (motionPlan != null) {
            z = motionController.recoveryAllowed;
        } else {
            z = !motionController.invalidated;
        }
        return z && motionController.endpoint.getConnectionKey() != null;
    }

    static final boolean preflight$lambda$33(MotionController motionController) {
        return (motionController.invalidated || motionController.endpoint.getConnectionKey() == null) ? false : true;
    }

    private static final Double preflight$setting(Ref.ObjectRef<List<String>> objectRef, String str) {
        Object next;
        String strSubstringAfter$default;
        String strSubstringBefore$default;
        Iterator<T> it = objectRef.element.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.startsWith$default((String) next, "$" + str + "=", false, 2, (Object) null));
        String str2 = (String) next;
        if (str2 == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str2, '=', (String) null, 2, (Object) null)) == null || (strSubstringBefore$default = StringsKt.substringBefore$default(strSubstringAfter$default, ' ', (String) null, 2, (Object) null)) == null) {
            return null;
        }
        return StringsKt.toDoubleOrNull(strSubstringBefore$default);
    }

    static final boolean preflight$lambda$39(MotionPlan motionPlan, MotionController motionController, String str) {
        boolean z;
        if (motionPlan != null) {
            z = motionController.recoveryAllowed;
        } else {
            z = !motionController.invalidated;
        }
        return z && str != null && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit preflight$lambda$40(Ref.ObjectRef objectRef, MotionController motionController, List list, String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (objectRef.element == 0) {
            objectRef.element = raw;
        }
        Map<String, String> diagnosticContext = motionController.diagnosticContext;
        Intrinsics.checkNotNullExpressionValue(diagnosticContext, "diagnosticContext");
        diagnosticContext.put("固件/模式", CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null) + "；原始=" + objectRef.element + "；当前=" + raw);
        return Unit.INSTANCE;
    }

    static final String preflight$lambda$41(Ref.ObjectRef objectRef, GrblMotionModal grblMotionModal) {
        return objectRef.element + " → " + grblMotionModal.getRaw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0076  */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00e0 -> B:29:0x00e7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object readCurrentFrame(com.example.xie.workbench.machine.GrblReadGateway r19, long r20, kotlin.coroutines.Continuation<? super com.example.xie.workbench.machine.MachineFrame> r22) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.readCurrentFrame(com.example.xie.workbench.machine.GrblReadGateway, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void readCurrentFrame$current$46(GrblReadGateway grblReadGateway, long j) {
        if (grblReadGateway.getControllerGeneration() != j) {
            throw new IllegalStateException("主板已重启，请重新连接后操作".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void confirmResumed(GrblReadGateway r) {
        if (getPhase() != Phase.RESUMING || this.pausedRequested || r.getPaused()) {
            return;
        }
        setPhase(Phase.SENDING);
        setMessage("已恢复书写");
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("任务状态", getTitle() + "：已恢复");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMotionStatus(GrblReadGateway r, GrblStatus status) {
        this.lastStatus = status;
        this.endpoint.updateStatus(status);
        if (getPhase() == Phase.PAUSING && this.pausedRequested && r.getPaused() && CollectionsKt.listOf((Object[]) new String[]{"Hold:0", "Idle"}).contains(status.getState())) {
            setPhase(Phase.PAUSED);
            setMessage("已暂停");
            setResultNotice(new ResultNotice("已暂停", "已暂停", true));
        }
        confirmResumed(r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0078 A[PHI: r10 r14
      0x0078: PHI (r10v4 com.example.xie.workbench.machine.GrblReadGateway) = 
      (r10v3 com.example.xie.workbench.machine.GrblReadGateway)
      (r10v3 com.example.xie.workbench.machine.GrblReadGateway)
      (r10v6 com.example.xie.workbench.machine.GrblReadGateway)
      (r10v8 com.example.xie.workbench.machine.GrblReadGateway)
     binds: [B:39:0x00b3, B:37:0x00a7, B:21:0x0077, B:18:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0078: PHI (r14v1 com.example.xie.workbench.machine.MotionController$awaitResume$1) = 
      (r14v0 com.example.xie.workbench.machine.MotionController$awaitResume$1)
      (r14v0 com.example.xie.workbench.machine.MotionController$awaitResume$1)
      (r14v2 com.example.xie.workbench.machine.MotionController$awaitResume$1)
      (r14v4 com.example.xie.workbench.machine.MotionController$awaitResume$1)
     binds: [B:39:0x00b3, B:37:0x00a7, B:21:0x0077, B:18:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x009c A[PHI: r10 r14
      0x009c: PHI (r10v3 com.example.xie.workbench.machine.GrblReadGateway) = (r10v4 com.example.xie.workbench.machine.GrblReadGateway), (r10v7 com.example.xie.workbench.machine.GrblReadGateway) binds: [B:32:0x0098, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x009c: PHI (r14v0 com.example.xie.workbench.machine.MotionController$awaitResume$1) = 
      (r14v1 com.example.xie.workbench.machine.MotionController$awaitResume$1)
      (r14v3 com.example.xie.workbench.machine.MotionController$awaitResume$1)
     binds: [B:32:0x0098, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:57:0x012c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0145  */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:63:0x0166  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00a7 -> B:22:0x0078). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00b3 -> B:22:0x0078). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0145 -> B:21:0x0077). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitResume(com.example.xie.workbench.machine.GrblReadGateway r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.awaitResume(com.example.xie.workbench.machine.GrblReadGateway, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:104:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:109:0x0417  */
    /* JADX WARN: Code duplicated, block: B:112:0x0421  */
    /* JADX WARN: Code duplicated, block: B:115:0x042b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0472  */
    /* JADX WARN: Code duplicated, block: B:130:0x047c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[LOOP:0: B:113:0x0425->B:131:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x047c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[LOOP:1: B:102:0x03d6->B:134:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[LOOP:3: B:47:0x0208->B:140:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x020e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0472 -> B:122:0x0478). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x02bf -> B:20:0x00be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitPenChange(com.example.xie.workbench.machine.MotionPlan r31, com.example.xie.workbench.machine.GrblReadGateway r32, com.example.xie.workbench.machine.PenColorStop r33, kotlin.coroutines.Continuation<? super kotlin.Unit> r34) {
        /*
            Method dump skipped, instruction units count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.awaitPenChange(com.example.xie.workbench.machine.MotionPlan, com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.PenColorStop, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void pause() {
        MotionPlan motionPlan;
        GrblReadGateway grblReadGateway;
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "点击暂停；可暂停=" + getCanPause());
        }
        if (!getCanPause() || (motionPlan = this.candidate) == null || (grblReadGateway = this.reader) == null) {
            return;
        }
        this.pausedRequested = true;
        this.lastStatus = null;
        setPhase(Phase.PAUSING);
        setResultNotice(null);
        if (grblReadGateway.getSupportsQueuedPause()) {
            grblReadGateway.requestQueuedPause();
        } else {
            grblReadGateway.requestHold();
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new C21661(motionPlan, grblReadGateway, null), 1, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$pause$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$pause$1", m455f = "MotionController.kt", m456i = {}, m457l = {773}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;

        /* JADX INFO: renamed from: $r */
        final /* synthetic */ GrblReadGateway f332$r;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21661(MotionPlan motionPlan, GrblReadGateway grblReadGateway, Continuation<? super C21661> continuation) {
            super(2, continuation);
            this.$plan = motionPlan;
            this.f332$r = grblReadGateway;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionController.this.new C21661(this.$plan, this.f332$r, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(MotionController.this, this.$plan, this.f332$r, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (!MotionController.this.invalidated && MotionController.this.candidate == this.$plan && MotionController.this.getPhase() == Phase.PAUSING) {
                    MotionController.this.setMessage("暂停中…");
                }
            } catch (Exception unused) {
                if (!MotionController.this.invalidated && MotionController.this.candidate == this.$plan) {
                    MotionController.abort$default(MotionController.this, "暂停请求失败，请使用物理急停", false, false, 6, null);
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$pause$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$pause$1$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionPlan $plan;

            /* JADX INFO: renamed from: $r */
            final /* synthetic */ GrblReadGateway f333$r;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
                this.f333$r = grblReadGateway;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$plan, this.f333$r, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!this.this$0.invalidated && this.this$0.candidate == this.$plan && this.this$0.getPhase() == Phase.PAUSING) {
                    this.f333$r.hold();
                }
                return Unit.INSTANCE;
            }
        }
    }

    public final void resume() {
        MotionPlan motionPlan;
        GrblReadGateway grblReadGateway;
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "点击恢复；可恢复=" + getCanResume());
        }
        if (!getCanResume() || (motionPlan = this.candidate) == null || (grblReadGateway = this.reader) == null) {
            return;
        }
        if (getPenChange() == null) {
            setPhase(Phase.RESUMING);
            setResultNotice(null);
            setMessage("正在恢复…");
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new C21751(motionPlan, grblReadGateway, null), 1, null);
            return;
        }
        if (!taskStillValid(motionPlan)) {
            abort$default(this, "换色期间任务许可已失效", false, false, 6, null);
            return;
        }
        setPenChange(null);
        setPhase(Phase.SENDING);
        setMessage("继续书写");
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$resume$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$resume$1", m455f = "MotionController.kt", m456i = {}, m457l = {787}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;

        /* JADX INFO: renamed from: $r */
        final /* synthetic */ GrblReadGateway f335$r;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21751(MotionPlan motionPlan, GrblReadGateway grblReadGateway, Continuation<? super C21751> continuation) {
            super(2, continuation);
            this.$plan = motionPlan;
            this.f335$r = grblReadGateway;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionController.this.new C21751(this.$plan, this.f335$r, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (MotionController.this.taskStillValid(this.$plan)) {
                        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"Hold:0", "Idle"});
                        GrblStatus grblStatus = MotionController.this.lastStatus;
                        if (CollectionsKt.contains(listListOf, grblStatus != null ? grblStatus.getState() : null)) {
                            this.label = 1;
                            if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(MotionController.this, this.$plan, this.f335$r, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    throw new IllegalStateException("Check failed.");
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (!MotionController.this.invalidated && MotionController.this.candidate == this.$plan && MotionController.this.getPhase() == Phase.RESUMING) {
                    MotionController.this.pausedRequested = false;
                    MotionController.this.confirmResumed(this.f335$r);
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            } catch (Exception unused) {
                if (!MotionController.this.invalidated && MotionController.this.candidate == this.$plan) {
                    MotionController.abort$default(MotionController.this, "不能恢复：任务许可已失效或连接异常", false, false, 6, null);
                }
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$resume$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$resume$1$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
            final /* synthetic */ MotionPlan $plan;

            /* JADX INFO: renamed from: $r */
            final /* synthetic */ GrblReadGateway f336$r;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$plan = motionPlan;
                this.f336$r = grblReadGateway;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$plan, this.f336$r, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
                return invoke2(coroutineScope, (Continuation<Object>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.this$0.taskStillValid(this.$plan)) {
                    return this.f336$r.resumeVerified();
                }
                throw new IllegalStateException("Check failed.");
            }
        }
    }

    public final void stopWriting() {
        MachineSafety safety;
        Object objM8696constructorimpl;
        MachineSafety safety2;
        ModePreferences mode;
        Deferred<Result<WritePermitVerifier.VerifiedPlan>> request;
        if (getPhase() != Phase.STOPPING) {
            this.stopRequestedAt = System.nanoTime();
        }
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("操作", "点击停止；当前阶段=" + getPhaseLabel() + "，已确认" + getAcknowledged() + "/" + getTotal());
        }
        boolean z = false;
        if (getPhase() == Phase.STOPPING) {
            if (this.preparingStopPlan != null) {
                abort$default(this, "用户再次停止书写", false, true, 2, null);
                return;
            }
            this.recoveryAllowed = false;
            PreparedStopReturn preparedStopReturn = this.preparedStopReturn;
            if (preparedStopReturn != null && (request = preparedStopReturn.getRequest()) != null) {
                Job.DefaultImpls.cancel$default((Job) request, (CancellationException) null, 1, (Object) null);
            }
            GrblReadGateway grblReadGateway = this.reader;
            if (grblReadGateway != null) {
                BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new MotionController$stopWriting$1$1(grblReadGateway, null), 2, null);
                return;
            }
            return;
        }
        boolean zContains = CollectionsKt.contains(CollectionsKt.listOf((Object[]) new MotionRequest.Kind[]{MotionRequest.Kind.WRITING, MotionRequest.Kind.TRIAL_WRITING}), this.kind);
        MotionPlan motionPlan = this.candidate;
        boolean z2 = (motionPlan == null || (safety2 = motionPlan.getSafety()) == null || (mode = safety2.getMode()) == null || !mode.getLaser()) ? false : true;
        MotionPlan motionPlan2 = this.candidate;
        GrblReadGateway grblReadGateway2 = this.reader;
        if (zContains && !z2 && getPhase() == Phase.SENDING && motionPlan2 != null && (safety = motionPlan2.getSafety()) != null && safety.getReturnHome() && grblReadGateway2 != null && grblReadGateway2.getRequiresCommandBoundaryStop() && grblReadGateway2.getSupportsQueuedPause() && taskStillValid(motionPlan2)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MotionController motionController = this;
                grblReadGateway2.requestQueuedPause();
                objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m8703isSuccessimpl(objM8696constructorimpl)) {
                this.preparingStopPlan = motionPlan2;
                this.pausedRequested = true;
                setPhase(Phase.STOPPING);
                setResultNotice(null);
                setMessage("正在停止，正常抬笔后回起点…");
                this.preparingStop = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21783(motionPlan2, grblReadGateway2, null), 3, null);
                return;
            }
        }
        String str = z2 ? "用户停止激光加工" : "用户停止书写";
        if (zContains && !z2) {
            z = true;
        }
        abort(str, z, true);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$stopWriting$3 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$stopWriting$3", m455f = "MotionController.kt", m456i = {0}, m457l = {815}, m458m = "invokeSuspend", m459n = {"preparationAttempted"}, m460s = {"L$0"})
    static final class C21783 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $plan;

        /* JADX INFO: renamed from: $r */
        final /* synthetic */ GrblReadGateway f345$r;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21783(MotionPlan motionPlan, GrblReadGateway grblReadGateway, Continuation<? super C21783> continuation) {
            super(2, continuation);
            this.$plan = motionPlan;
            this.f345$r = grblReadGateway;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionController.this.new C21783(this.$plan, this.f345$r, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21783) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(booleanRef);
                    this.label = 1;
                    if (TimeoutKt.withTimeout(12000L, new AnonymousClass1(this.f345$r, MotionController.this, this.$plan, booleanRef, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (MotionController.this.preparingStopPlan == this.$plan) {
                    MotionController.this.abort("用户停止书写", true, true);
                }
            } catch (Exception unused) {
                if (MotionController.this.preparingStopPlan == this.$plan) {
                    SessionLog sessionLog = MotionController.this.sessionLog;
                    if (sessionLog != null) {
                        sessionLog.recordDiagnostic$app("停止准备", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$stopWriting$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MotionController.C21783.invokeSuspend$lambda$0();
                            }
                        });
                    }
                    MotionController.abort$default(MotionController.this, "用户停止书写；正常抬笔未确认", false, true, 2, null);
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$stopWriting$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$stopWriting$3$1", m455f = "MotionController.kt", m456i = {0}, m457l = {824}, m458m = "invokeSuspend", m459n = {"$this$withTimeout"}, m460s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionPlan $plan;
            final /* synthetic */ Ref.BooleanRef $preparationAttempted;

            /* JADX INFO: renamed from: $r */
            final /* synthetic */ GrblReadGateway f346$r;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(GrblReadGateway grblReadGateway, MotionController motionController, MotionPlan motionPlan, Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.f346$r = grblReadGateway;
                this.this$0 = motionController;
                this.$plan = motionPlan;
                this.$preparationAttempted = booleanRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f346$r, this.this$0, this.$plan, this.$preparationAttempted, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MachineFrame machineFramePlannedStopReturnFrame$app;
                Object objM8696constructorimpl;
                SessionLog sessionLog;
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0 && i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                while (!this.f346$r.getPaused()) {
                    MotionPlan motionPlan = this.this$0.preparingStopPlan;
                    MotionPlan motionPlan2 = this.$plan;
                    if (motionPlan != motionPlan2 || !this.this$0.taskStillValid(motionPlan2)) {
                        throw new IllegalStateException("停止准备期间任务已失效".toString());
                    }
                    if (!this.$preparationAttempted.element && (machineFramePlannedStopReturnFrame$app = this.f346$r.plannedStopReturnFrame$app(this.$plan)) != null) {
                        Ref.BooleanRef booleanRef = this.$preparationAttempted;
                        MotionController motionController = this.this$0;
                        GrblReadGateway grblReadGateway = this.f346$r;
                        MotionPlan motionPlan3 = this.$plan;
                        booleanRef.element = true;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            motionController.prepareStopReturn(grblReadGateway, motionPlan3, machineFramePlannedStopReturnFrame$app);
                            objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m8699exceptionOrNullimpl(objM8696constructorimpl) != null && (sessionLog = motionController.sessionLog) != null) {
                            sessionLog.recordDiagnostic$app("停止回程", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$stopWriting$3$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MotionController.C21783.AnonymousClass1.invokeSuspend$lambda$4$lambda$3$lambda$2();
                                }
                            });
                        }
                        Result.m8695boximpl(objM8696constructorimpl);
                    }
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    if (DelayKt.delay(10L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }

            static final String invokeSuspend$lambda$4$lambda$3$lambda$2() {
                return "提前准备未完成，收笔停稳后核对";
            }
        }

        static final String invokeSuspend$lambda$0() {
            return "正常抬笔未确认，禁止自动回程";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareStopReturn(GrblReadGateway r, MotionPlan parent, MachineFrame frame) {
        MotionPlan motionPlanStopRecovery$app = MotionPlan.INSTANCE.stopRecovery$app(parent, frame);
        MotionAuthority.Lease lease = motionPlanStopRecovery$app.getIsTrialWrite() ? null : this.authority.lease();
        long controllerGeneration = r.getControllerGeneration();
        this.preparedStopReturn = new PreparedStopReturn(parent, motionPlanStopRecovery$app, lease, controllerGeneration, BuildersKt__Builders_commonKt.async$default(this.scope, null, null, new MotionController$prepareStopReturn$request$1(lease, motionPlanStopRecovery$app, this, parent, r, controllerGeneration, null), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prepareStopReturn$current$62(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, long j, MotionAuthority.Lease lease) {
        if (motionController.candidate != motionPlan || !Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey()) || grblReadGateway.getControllerGeneration() != j) {
            return false;
        }
        if (motionController.preparingStopPlan == motionPlan || motionController.recoveryAllowed) {
            return lease != null ? lease.getValid() : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$claimQueuedStopReturn$2 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "Lcom/example/xie/workbench/machine/GrblReadGateway$QueuedStopReturn;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$claimQueuedStopReturn$2", m455f = "MotionController.kt", m456i = {0, 0, 1, 1, 1, 1}, m457l = {866, 871}, m458m = "invokeSuspend", m459n = {"prepared", PDPageLabelRange.STYLE_ROMAN_LOWER, "prepared", PDPageLabelRange.STYLE_ROMAN_LOWER, "grant", "recovery"}, m460s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"})
    static final class C21492 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GrblReadGateway.QueuedStopReturn>, Object> {
        final /* synthetic */ MotionPlan $parent;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21492(MotionPlan motionPlan, Continuation<? super C21492> continuation) {
            super(2, continuation);
            this.$parent = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionController.this.new C21492(this.$parent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GrblReadGateway.QueuedStopReturn> continuation) {
            return ((C21492) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GrblReadGateway grblReadGateway;
            final PreparedStopReturn preparedStopReturn;
            WritePermitVerifier.VerifiedPlan verifiedPlan;
            final GrblReadGateway grblReadGateway2;
            MotionPlan motionPlan;
            Object obj2;
            MotionPlan motionPlan2;
            MotionPlan motionPlan3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    grblReadGateway = (GrblReadGateway) this.L$1;
                    preparedStopReturn = (PreparedStopReturn) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    motionPlan = (MotionPlan) this.L$3;
                    obj2 = this.L$2;
                    grblReadGateway2 = (GrblReadGateway) this.L$1;
                    preparedStopReturn = (PreparedStopReturn) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                motionPlan2 = MotionController.this.preparingStopPlan;
                motionPlan3 = this.$parent;
                if (motionPlan2 != motionPlan3 && invokeSuspend$current(MotionController.this, motionPlan3, grblReadGateway2, preparedStopReturn) && MotionController.this.taskStillValid(this.$parent)) {
                    MotionController.this.preparingStopPlan = null;
                    Job job = MotionController.this.preparingStop;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    MotionController.this.preparingStop = null;
                    MotionController.this.dispatchedStopReturn = motionPlan;
                    MotionController.this.recoveryAllowed = true;
                    MotionController.this.setMessage("已停止发送笔画，正在回起点…");
                    ResultKt.throwOnFailure(obj2);
                    final MotionController motionController = MotionController.this;
                    final MotionPlan motionPlan4 = this.$parent;
                    return new GrblReadGateway.QueuedStopReturn(motionPlan, (WritePermitVerifier.VerifiedPlan) obj2, new Function0() { // from class: com.example.xie.workbench.machine.MotionController$claimQueuedStopReturn$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(MotionController.C21492.invokeSuspend$lambda$1(motionController, motionPlan4, grblReadGateway2, preparedStopReturn));
                        }
                    });
                }
                throw new IllegalStateException("回程前任务或连接已改变".toString());
            }
            ResultKt.throwOnFailure(obj);
            PreparedStopReturn preparedStopReturn2 = MotionController.this.preparedStopReturn;
            if (preparedStopReturn2 == null || (grblReadGateway = MotionController.this.reader) == null || MotionController.this.preparingStopPlan != this.$parent || preparedStopReturn2.getParent() != this.$parent || preparedStopReturn2.getGeneration() != grblReadGateway.getControllerGeneration() || ((!this.$parent.getIsTrialWrite() && ((verifiedPlan = MotionController.this.permit) == null || !verifiedPlan.getPageScoped())) || !preparedStopReturn2.getRequest().isCompleted() || !MotionController.this.taskStillValid(this.$parent))) {
                return null;
            }
            this.L$0 = preparedStopReturn2;
            this.L$1 = grblReadGateway;
            this.label = 1;
            Object objAwait = preparedStopReturn2.getRequest().await(this);
            if (objAwait != coroutine_suspended) {
                preparedStopReturn = preparedStopReturn2;
                obj = objAwait;
            }
            return coroutine_suspended;
            Object value = ((Result) obj).getValue();
            if (Result.m8702isFailureimpl(value)) {
                return null;
            }
            MotionPlan plan = preparedStopReturn.getPlan();
            this.L$0 = preparedStopReturn;
            this.L$1 = grblReadGateway;
            this.L$2 = value;
            this.L$3 = plan;
            this.label = 2;
            if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(MotionController.this, this.$parent, plan, null), this) != coroutine_suspended) {
                grblReadGateway2 = grblReadGateway;
                motionPlan = plan;
                obj2 = value;
                motionPlan2 = MotionController.this.preparingStopPlan;
                motionPlan3 = this.$parent;
                if (motionPlan2 != motionPlan3) {
                }
                throw new IllegalStateException("回程前任务或连接已改变".toString());
            }
            return coroutine_suspended;
        }

        private static final boolean invokeSuspend$current(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, PreparedStopReturn preparedStopReturn) {
            if (motionController.candidate != motionPlan || !Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey()) || grblReadGateway.getControllerGeneration() != preparedStopReturn.getGeneration()) {
                return false;
            }
            MotionAuthority.Lease authorization = preparedStopReturn.getAuthorization();
            return authorization != null ? authorization.getValid() : true;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$claimQueuedStopReturn$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$claimQueuedStopReturn$2$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ MotionPlan $parent;
            final /* synthetic */ MotionPlan $recovery;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MotionController motionController, MotionPlan motionPlan, MotionPlan motionPlan2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$parent = motionPlan;
                this.$recovery = motionPlan2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$parent, this.$recovery, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.store.record(this.$parent, "INTERRUPTED", this.this$0.getAcknowledged(), "用户停止，剩余笔画已作废，已接收运动与收笔仍按原顺序执行");
                    this.this$0.store.verify(this.$recovery);
                    this.this$0.store.record(this.$recovery, "DISPATCHING", 0, "接续已确认收笔的回程");
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        static final boolean invokeSuspend$lambda$1(MotionController motionController, MotionPlan motionPlan, GrblReadGateway grblReadGateway, PreparedStopReturn preparedStopReturn) {
            return invokeSuspend$current(motionController, motionPlan, grblReadGateway, preparedStopReturn) && motionController.recoveryAllowed;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object claimQueuedStopReturn(MotionPlan motionPlan, Continuation<? super GrblReadGateway.QueuedStopReturn> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new C21492(motionPlan, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rerecordInterruptedReturn(MotionPlan parent, MotionPlan recovery, Exception error) {
        this.store.record(parent, "INTERRUPTED", getAcknowledged(), "用户停止，剩余笔画已作废");
        this.store.record(recovery, "INTERRUPTED", 0, "回程未确认完成：" + error.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    /* JADX WARN: Code duplicated, block: B:40:0x012a  */
    /* JADX WARN: Code duplicated, block: B:43:0x013f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0143  */
    /* JADX WARN: Code duplicated, block: B:47:0x015e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0162  */
    /* JADX WARN: Code duplicated, block: B:51:0x0173  */
    /* JADX WARN: Code duplicated, block: B:52:0x0177  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object completeQueuedStop(GrblReadGateway grblReadGateway, MotionPlan motionPlan, MotionPlan motionPlan2, Exception exc, Continuation<? super Unit> continuation) {
        C21511 c21511;
        Long lActiveDiagnosticSession$app;
        MotionPlan motionPlan3;
        long j;
        Exception exc2;
        GrblReadGateway grblReadGateway2;
        MotionPlan motionPlan4;
        long j2;
        Long l;
        int acknowledged;
        Exception exc3;
        GrblReadGateway grblReadGateway3;
        String str;
        String str2;
        Endpoint endpoint;
        if (continuation instanceof C21511) {
            c21511 = (C21511) continuation;
            if ((c21511.label & Integer.MIN_VALUE) != 0) {
                c21511.label -= Integer.MIN_VALUE;
            } else {
                c21511 = new C21511(continuation);
            }
        } else {
            c21511 = new C21511(continuation);
        }
        C21511 c21512 = c21511;
        Object obj = c21512.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c21512.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jNanoTime = (System.nanoTime() - this.stopRequestedAt) / AnimationKt.MillisToNanos;
            SessionLog sessionLog = this.sessionLog;
            lActiveDiagnosticSession$app = sessionLog != null ? sessionLog.activeDiagnosticSession$app() : null;
            if (lActiveDiagnosticSession$app != null) {
                String strDiagnosticSnapshot$default = grblReadGateway != null ? GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null) : null;
                if (strDiagnosticSnapshot$default == null) {
                    strDiagnosticSnapshot$default = "";
                }
                String str3 = strDiagnosticSnapshot$default;
                CoroutineDispatcher io = Dispatchers.getIO();
                motionPlan3 = motionPlan;
                C21522 c21522 = new C21522(lActiveDiagnosticSession$app, motionPlan3, jNanoTime, motionPlan2, str3, null);
                c21512.L$0 = grblReadGateway;
                c21512.L$1 = motionPlan3;
                c21512.L$2 = SpillingKt.nullOutSpilledVariable(motionPlan2);
                c21512.L$3 = exc;
                c21512.L$4 = SpillingKt.nullOutSpilledVariable(lActiveDiagnosticSession$app);
                c21512.L$5 = SpillingKt.nullOutSpilledVariable(str3);
                c21512.J$0 = jNanoTime;
                c21512.label = 1;
                if (BuildersKt.withContext(io, c21522, c21512) != coroutine_suspended) {
                    j2 = jNanoTime;
                    exc2 = exc;
                    grblReadGateway2 = grblReadGateway;
                    motionPlan4 = motionPlan2;
                    l = lActiveDiagnosticSession$app;
                }
            } else {
                motionPlan3 = motionPlan;
                j = jNanoTime;
                exc2 = exc;
                grblReadGateway2 = grblReadGateway;
                motionPlan4 = motionPlan2;
                if (exc2 == null) {
                    acknowledged = getAcknowledged();
                    c21512.L$0 = grblReadGateway2;
                    c21512.L$1 = SpillingKt.nullOutSpilledVariable(motionPlan3);
                    c21512.L$2 = SpillingKt.nullOutSpilledVariable(motionPlan4);
                    c21512.L$3 = exc2;
                    c21512.L$4 = SpillingKt.nullOutSpilledVariable(lActiveDiagnosticSession$app);
                    c21512.L$5 = null;
                    c21512.J$0 = j;
                    c21512.label = 2;
                    if (publishPageResult(motionPlan3, "STOPPED", acknowledged, c21512) != coroutine_suspended) {
                        exc3 = exc2;
                        grblReadGateway3 = grblReadGateway2;
                        exc2 = exc3;
                        grblReadGateway2 = grblReadGateway3;
                    }
                }
                this.recoveryAllowed = false;
                this.dispatchedStopReturn = null;
                this.preparedStopReturn = null;
                this.invalidated = true;
                this.pausedRequested = false;
                if (grblReadGateway2 != null) {
                    grblReadGateway2.setOnStatus(null);
                }
                this.reader = null;
                setConfiguredSafety(null);
                setManualSession(null);
                resetStages();
                setPhase(Phase.INTERRUPTED);
                if (exc2 == null) {
                    str = "已停止，抬笔并回到起点";
                } else {
                    str = "停止后的回程未确认完成：" + exc2.getMessage();
                }
                setMessage(str);
                if (exc2 == null) {
                    str2 = "已停止";
                } else {
                    str2 = "停止未完成";
                }
                setResultNotice(new ResultNotice(str2, getMessage(), true));
                endpoint = this.endpoint;
                if (exc2 == null) {
                    endpoint.release();
                } else {
                    endpoint.invalidate(getMessage());
                }
                reloadHistory();
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            long j3 = c21512.J$0;
            l = (Long) c21512.L$4;
            exc2 = (Exception) c21512.L$3;
            motionPlan4 = (MotionPlan) c21512.L$2;
            MotionPlan motionPlan5 = (MotionPlan) c21512.L$1;
            grblReadGateway2 = (GrblReadGateway) c21512.L$0;
            ResultKt.throwOnFailure(obj);
            j2 = j3;
            motionPlan3 = motionPlan5;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = c21512.J$0;
            exc3 = (Exception) c21512.L$3;
            grblReadGateway3 = (GrblReadGateway) c21512.L$0;
            ResultKt.throwOnFailure(obj);
        }
        exc2 = exc3;
        grblReadGateway2 = grblReadGateway3;
        this.recoveryAllowed = false;
        this.dispatchedStopReturn = null;
        this.preparedStopReturn = null;
        this.invalidated = true;
        this.pausedRequested = false;
        if (grblReadGateway2 != null) {
            grblReadGateway2.setOnStatus(null);
        }
        this.reader = null;
        setConfiguredSafety(null);
        setManualSession(null);
        resetStages();
        setPhase(Phase.INTERRUPTED);
        if (exc2 == null) {
            str = "已停止，抬笔并回到起点";
        } else {
            str = "停止后的回程未确认完成：" + exc2.getMessage();
        }
        setMessage(str);
        if (exc2 == null) {
            str2 = "已停止";
        } else {
            str2 = "停止未完成";
        }
        setResultNotice(new ResultNotice(str2, getMessage(), true));
        endpoint = this.endpoint;
        if (exc2 == null) {
            endpoint.release();
        } else {
            endpoint.invalidate(getMessage());
        }
        reloadHistory();
        return Unit.INSTANCE;
        lActiveDiagnosticSession$app = l;
        j = j2;
        if (exc2 == null) {
            acknowledged = getAcknowledged();
            c21512.L$0 = grblReadGateway2;
            c21512.L$1 = SpillingKt.nullOutSpilledVariable(motionPlan3);
            c21512.L$2 = SpillingKt.nullOutSpilledVariable(motionPlan4);
            c21512.L$3 = exc2;
            c21512.L$4 = SpillingKt.nullOutSpilledVariable(lActiveDiagnosticSession$app);
            c21512.L$5 = null;
            c21512.J$0 = j;
            c21512.label = 2;
            if (publishPageResult(motionPlan3, "STOPPED", acknowledged, c21512) != coroutine_suspended) {
                exc3 = exc2;
                grblReadGateway3 = grblReadGateway2;
                exc2 = exc3;
                grblReadGateway2 = grblReadGateway3;
            }
            return coroutine_suspended;
        }
        this.recoveryAllowed = false;
        this.dispatchedStopReturn = null;
        this.preparedStopReturn = null;
        this.invalidated = true;
        this.pausedRequested = false;
        if (grblReadGateway2 != null) {
            grblReadGateway2.setOnStatus(null);
        }
        this.reader = null;
        setConfiguredSafety(null);
        setManualSession(null);
        resetStages();
        setPhase(Phase.INTERRUPTED);
        if (exc2 == null) {
            str = "已停止，抬笔并回到起点";
        } else {
            str = "停止后的回程未确认完成：" + exc2.getMessage();
        }
        setMessage(str);
        if (exc2 == null) {
            str2 = "已停止";
        } else {
            str2 = "停止未完成";
        }
        setResultNotice(new ResultNotice(str2, getMessage(), true));
        endpoint = this.endpoint;
        if (exc2 == null) {
            endpoint.release();
        } else {
            endpoint.invalidate(getMessage());
        }
        reloadHistory();
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object completeQueuedStop$default(MotionController motionController, GrblReadGateway grblReadGateway, MotionPlan motionPlan, MotionPlan motionPlan2, Exception exc, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            exc = null;
        }
        return motionController.completeQueuedStop(grblReadGateway, motionPlan, motionPlan2, exc, continuation);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$completeQueuedStop$2 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$completeQueuedStop$2", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21522 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Long $capture;
        final /* synthetic */ long $elapsed;
        final /* synthetic */ MotionPlan $parent;
        final /* synthetic */ MotionPlan $recovery;
        final /* synthetic */ String $snapshot;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21522(Long l, MotionPlan motionPlan, long j, MotionPlan motionPlan2, String str, Continuation<? super C21522> continuation) {
            super(2, continuation);
            this.$capture = l;
            this.$parent = motionPlan;
            this.$elapsed = j;
            this.$recovery = motionPlan2;
            this.$snapshot = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21522 c21522 = MotionController.this.new C21522(this.$capture, this.$parent, this.$elapsed, this.$recovery, this.$snapshot, continuation);
            c21522.L$0 = obj;
            return c21522;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21522) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SessionLog sessionLog = MotionController.this.sessionLog;
                if (Intrinsics.areEqual(sessionLog != null ? sessionLog.activeDiagnosticSession$app() : null, this.$capture)) {
                    MotionController motionController = MotionController.this;
                    MotionPlan motionPlan = this.$parent;
                    long j = this.$elapsed;
                    MotionPlan motionPlan2 = this.$recovery;
                    String str = this.$snapshot;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        motionController.store.recordDiagnostic(motionPlan, motionController.getAcknowledged(), "书写分段耗时：" + CollectionsKt.joinToString$default(motionController.writingTimings, "；", null, null, 0, null, null, 62, null) + "\n停止分段耗时：停止处理结束=" + j + "ms\n回程任务=" + motionPlan2.getId() + "\n" + str);
                        Result.m8696constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m8696constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static /* synthetic */ void abort$default(MotionController motionController, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "用户停止任务；需重新连接并核对坐标和笔位";
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        motionController.abort(str, z, z2);
    }

    static final String abort$lambda$63(MotionController motionController) {
        return "当前阶段=" + motionController.getPhaseLabel() + "，已确认" + motionController.getAcknowledged() + "/" + motionController.getTotal() + "条指令";
    }

    /* JADX WARN: Code duplicated, block: B:82:0x012e  */
    public final void abort(String reason, boolean recoverWriting, boolean userRequested) {
        long jNanoTime;
        Deferred<Result<WritePermitVerifier.VerifiedPlan>> request;
        MotionPlan motionPlan;
        String pathHash;
        MotionPlan motionPlan2;
        MachineSafety safety;
        ModePreferences mode;
        Intrinsics.checkNotNullParameter(reason, "reason");
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.recordDiagnostic$app("停止请求", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MotionController.abort$lambda$63(this.f$0);
                }
            });
        }
        boolean z = this.preparingStopPlan != null;
        if (getExecuting$app()) {
            if (getPhase() != Phase.STOPPING || z) {
                this.preparingStopPlan = null;
                Job job = this.preparingStop;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.preparingStop = null;
                boolean z2 = userRequested || z;
                String phaseLabel = getPhaseLabel();
                boolean z3 = z || CollectionsKt.listOf((Object[]) new Phase[]{Phase.SENDING, Phase.PAUSING, Phase.PAUSED, Phase.RESUMING}).contains(getPhase());
                this.recoveryAllowed = recoverWriting && z3 && (motionPlan = this.candidate) != null && (pathHash = motionPlan.getPathHash()) != null && (StringsKt.isBlank(pathHash) ^ true) && ((motionPlan2 = this.candidate) == null || (safety = motionPlan2.getSafety()) == null || (mode = safety.getMode()) == null || !mode.getLaser());
                PreparedStopReturn preparedStopReturn = this.preparedStopReturn;
                PreparedStopReturn preparedStopReturn2 = (preparedStopReturn != null && this.recoveryAllowed && preparedStopReturn.getParent() == this.candidate) ? preparedStopReturn : null;
                if (preparedStopReturn2 == null) {
                    PreparedStopReturn preparedStopReturn3 = this.preparedStopReturn;
                    if (preparedStopReturn3 != null && (request = preparedStopReturn3.getRequest()) != null) {
                        Job.DefaultImpls.cancel$default((Job) request, (CancellationException) null, 1, (Object) null);
                    }
                    this.preparedStopReturn = null;
                }
                this.invalidated = true;
                setPenChange(null);
                setConfirmation(false);
                setManualConfirmation(false);
                this.pendingManualFrame = null;
                this.pendingManualConnection = null;
                setPendingManualRequest(null);
                Job job2 = this.operation;
                if (job2 != null) {
                    Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                }
                this.pausedRequested = true;
                boolean z4 = z2;
                GrblReadGateway grblReadGateway = this.reader;
                SessionLog sessionLog2 = this.sessionLog;
                Long lActiveDiagnosticSession$app = sessionLog2 != null ? sessionLog2.activeDiagnosticSession$app() : null;
                String strDiagnosticSnapshot$default = (!z3 || lActiveDiagnosticSession$app == null || grblReadGateway == null) ? null : GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null);
                String strJoinToString$default = CollectionsKt.joinToString$default(this.writingTimings, "；", null, null, 0, null, null, 62, null);
                if (z4) {
                    jNanoTime = this.stopRequestedAt;
                    if (jNanoTime <= 0) {
                        jNanoTime = System.nanoTime();
                    }
                } else {
                    jNanoTime = System.nanoTime();
                }
                long j = jNanoTime;
                String strDiagnosticSnapshot = (z4 || lActiveDiagnosticSession$app == null || grblReadGateway == null) ? null : grblReadGateway.diagnosticSnapshot(8);
                this.reader = null;
                MotionPlan motionPlan3 = this.candidate;
                setPhase(Phase.STOPPING);
                setResultNotice(null);
                setMessage("正在停止，不再发送新指令…");
                BuildersKt.launch(this.scope, NonCancellable.INSTANCE, CoroutineStart.UNDISPATCHED, new C21432(z4, this, phaseLabel, strDiagnosticSnapshot, grblReadGateway, job2, reason, z3, motionPlan3, preparedStopReturn2, strDiagnosticSnapshot$default, recoverWriting, j, lActiveDiagnosticSession$app, strJoinToString$default, null));
                setConfiguredSafety(null);
                setManualSession(null);
                resetStages();
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$abort$2 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$abort$2", m455f = "MotionController.kt", m456i = {0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7}, m457l = {PDF417Common.NUMBER_OF_CODEWORDS, 935, 947, 956, 962, 968, 975, 979}, m458m = "invokeSuspend", m459n = {"timing", "timing", "stopResult", "stopFailure", "stopped", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "recovered", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "e", "cause", "stopped", "realtime", "recovered", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "recovered", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "recovered", "timing", "stopResult", "stopFailure", "detail", "storageOk", "diagnosticSaved", "stopped", "realtime", "recovered"}, m460s = {"L$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0"})
    static final class C21432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Long $capture;
        final /* synthetic */ String $communication;
        final /* synthetic */ String $diagnostic;
        final /* synthetic */ PreparedStopReturn $earlyReturn;
        final /* synthetic */ String $failurePhase;
        final /* synthetic */ MotionPlan $plan;

        /* JADX INFO: renamed from: $r */
        final /* synthetic */ GrblReadGateway f321$r;
        final /* synthetic */ String $reason;
        final /* synthetic */ boolean $recoverWriting;
        final /* synthetic */ Job $sendingOperation;
        final /* synthetic */ long $stopStarted;
        final /* synthetic */ boolean $stoppedByUser;
        final /* synthetic */ boolean $wasSending;
        final /* synthetic */ String $writingTiming;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21432(boolean z, MotionController motionController, String str, String str2, GrblReadGateway grblReadGateway, Job job, String str3, boolean z2, MotionPlan motionPlan, PreparedStopReturn preparedStopReturn, String str4, boolean z3, long j, Long l, String str5, Continuation<? super C21432> continuation) {
            super(2, continuation);
            this.$stoppedByUser = z;
            this.this$0 = motionController;
            this.$failurePhase = str;
            this.$communication = str2;
            this.f321$r = grblReadGateway;
            this.$sendingOperation = job;
            this.$reason = str3;
            this.$wasSending = z2;
            this.$plan = motionPlan;
            this.$earlyReturn = preparedStopReturn;
            this.$diagnostic = str4;
            this.$recoverWriting = z3;
            this.$stopStarted = j;
            this.$capture = l;
            this.$writingTiming = str5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21432(this.$stoppedByUser, this.this$0, this.$failurePhase, this.$communication, this.f321$r, this.$sendingOperation, this.$reason, this.$wasSending, this.$plan, this.$earlyReturn, this.$diagnostic, this.$recoverWriting, this.$stopStarted, this.$capture, this.$writingTiming, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21432) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0304  */
        /* JADX WARN: Code duplicated, block: B:101:0x0308  */
        /* JADX WARN: Code duplicated, block: B:104:0x031a  */
        /* JADX WARN: Code duplicated, block: B:105:0x031e  */
        /* JADX WARN: Code duplicated, block: B:108:0x0359  */
        /* JADX WARN: Code duplicated, block: B:112:0x03a8  */
        /* JADX WARN: Code duplicated, block: B:118:0x03ce  */
        /* JADX WARN: Code duplicated, block: B:121:0x03de  */
        /* JADX WARN: Code duplicated, block: B:124:0x03e9  */
        /* JADX WARN: Code duplicated, block: B:127:0x03f2  */
        /* JADX WARN: Code duplicated, block: B:138:0x045d  */
        /* JADX WARN: Code duplicated, block: B:143:0x047c  */
        /* JADX WARN: Code duplicated, block: B:145:0x0480  */
        /* JADX WARN: Code duplicated, block: B:157:0x04d0  */
        /* JADX WARN: Code duplicated, block: B:164:0x0511  */
        /* JADX WARN: Code duplicated, block: B:167:0x0526  */
        /* JADX WARN: Code duplicated, block: B:168:0x052a  */
        /* JADX WARN: Code duplicated, block: B:171:0x0545  */
        /* JADX WARN: Code duplicated, block: B:173:0x0549 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:182:0x055b  */
        /* JADX WARN: Code duplicated, block: B:185:0x0567  */
        /* JADX WARN: Code duplicated, block: B:186:0x056c  */
        /* JADX WARN: Code duplicated, block: B:188:0x056f  */
        /* JADX WARN: Code duplicated, block: B:191:0x057b  */
        /* JADX WARN: Code duplicated, block: B:194:0x058e  */
        /* JADX WARN: Code duplicated, block: B:197:0x0594  */
        /* JADX WARN: Code duplicated, block: B:198:0x0599  */
        /* JADX WARN: Code duplicated, block: B:200:0x059c  */
        /* JADX WARN: Code duplicated, block: B:203:0x05a5  */
        /* JADX WARN: Code duplicated, block: B:204:0x05aa  */
        /* JADX WARN: Code duplicated, block: B:207:0x05ae  */
        /* JADX WARN: Code duplicated, block: B:210:0x05bd  */
        /* JADX WARN: Code duplicated, block: B:213:0x05c8  */
        /* JADX WARN: Code duplicated, block: B:216:0x05d2  */
        /* JADX WARN: Code duplicated, block: B:218:0x05e5  */
        /* JADX WARN: Code duplicated, block: B:220:0x05ef  */
        /* JADX WARN: Code duplicated, block: B:226:0x0606  */
        /* JADX WARN: Code duplicated, block: B:227:0x0608 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:228:0x060a  */
        /* JADX WARN: Code duplicated, block: B:229:0x060e A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:230:0x0610  */
        /* JADX WARN: Code duplicated, block: B:231:0x0628  */
        /* JADX WARN: Code duplicated, block: B:233:0x062c  */
        /* JADX WARN: Code duplicated, block: B:234:0x0630 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:235:0x0632  */
        /* JADX WARN: Code duplicated, block: B:237:0x0638  */
        /* JADX WARN: Code duplicated, block: B:239:0x064c  */
        /* JADX WARN: Code duplicated, block: B:241:0x0650  */
        /* JADX WARN: Code duplicated, block: B:242:0x0654 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:243:0x0656  */
        /* JADX WARN: Code duplicated, block: B:244:0x065a  */
        /* JADX WARN: Code duplicated, block: B:248:0x0662  */
        /* JADX WARN: Code duplicated, block: B:24:0x014a  */
        /* JADX WARN: Code duplicated, block: B:250:0x066a  */
        /* JADX WARN: Code duplicated, block: B:253:0x0682  */
        /* JADX WARN: Code duplicated, block: B:262:0x06a1  */
        /* JADX WARN: Code duplicated, block: B:271:0x05ff A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:0x0159  */
        /* JADX WARN: Code duplicated, block: B:28:0x0163 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:29:0x0165  */
        /* JADX WARN: Code duplicated, block: B:31:0x016d  */
        /* JADX WARN: Code duplicated, block: B:32:0x0172  */
        /* JADX WARN: Code duplicated, block: B:36:0x017a  */
        /* JADX WARN: Code duplicated, block: B:40:0x0191 A[PHI: r0 r3 r7 r10 r16
          0x0191: PHI (r0v12 boolean) = (r0v8 boolean), (r0v14 boolean) binds: [B:35:0x0178, B:39:0x018f] A[DONT_GENERATE, DONT_INLINE]
          0x0191: PHI (r3v8 java.lang.Throwable) = (r3v6 java.lang.Throwable), (r3v10 java.lang.Throwable) binds: [B:35:0x0178, B:39:0x018f] A[DONT_GENERATE, DONT_INLINE]
          0x0191: PHI (r7v3 java.lang.Object) = (r7v2 java.lang.Object), (r7v4 java.lang.Object) binds: [B:35:0x0178, B:39:0x018f] A[DONT_GENERATE, DONT_INLINE]
          0x0191: PHI (r10v4 java.util.List) = (r10v3 java.util.List), (r10v6 java.util.List) binds: [B:35:0x0178, B:39:0x018f] A[DONT_GENERATE, DONT_INLINE]
          0x0191: PHI (r16v3 boolean) = (r16v1 boolean), (r16v4 boolean) binds: [B:35:0x0178, B:39:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:42:0x0195  */
        /* JADX WARN: Code duplicated, block: B:45:0x019c  */
        /* JADX WARN: Code duplicated, block: B:48:0x01b5 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:49:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:50:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:51:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:59:0x01d3 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:60:0x01d5  */
        /* JADX WARN: Code duplicated, block: B:61:0x01d9  */
        /* JADX WARN: Code duplicated, block: B:63:0x01df  */
        /* JADX WARN: Code duplicated, block: B:64:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:66:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:68:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:72:0x025e  */
        /* JADX WARN: Code duplicated, block: B:75:0x0277 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:90:0x02df  */
        /* JADX WARN: Code duplicated, block: B:91:0x02e3  */
        /* JADX WARN: Code restructure failed: missing block: B:153:0x0493, code lost:
        
            if (r3 == true) goto L154;
         */
        /* JADX WARN: Code restructure failed: missing block: B:155:0x04cd, code lost:
        
            if (r7.publishPageResult(r34.$plan, "STOPPED", r7.getAcknowledged(), r34) == r2) goto L159;
         */
        /* JADX WARN: Code restructure failed: missing block: B:158:0x0504, code lost:
        
            if (r34.this$0.publishPageResult(r34.$plan, "NOT_STARTED", 0, r34) == r2) goto L159;
         */
        /* JADX WARN: Code restructure failed: missing block: B:160:0x0507, code lost:
        
            r2 = r3;
            r3 = r10;
            r10 = r13;
            r0 = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x018b, code lost:
        
            if (r11.join(r34) == r2) goto L159;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v17 */
        /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v36 */
        /* JADX WARN: Type inference failed for: r0v45, types: [int] */
        /* JADX WARN: Type inference failed for: r0v47 */
        /* JADX WARN: Type inference failed for: r0v48 */
        /* JADX WARN: Type inference failed for: r0v51, types: [int] */
        /* JADX WARN: Type inference failed for: r0v52 */
        /* JADX WARN: Type inference failed for: r0v54 */
        /* JADX WARN: Type inference failed for: r0v64 */
        /* JADX WARN: Type inference failed for: r0v67 */
        /* JADX WARN: Type inference failed for: r0v68 */
        /* JADX WARN: Type inference failed for: r0v69 */
        /* JADX WARN: Type inference failed for: r0v70 */
        /* JADX WARN: Type inference failed for: r0v71 */
        /* JADX WARN: Type inference failed for: r0v72 */
        /* JADX WARN: Type inference failed for: r0v73 */
        /* JADX WARN: Type inference failed for: r0v74 */
        /* JADX WARN: Type inference failed for: r0v75 */
        /* JADX WARN: Type inference failed for: r0v76 */
        /* JADX WARN: Type inference failed for: r0v77 */
        /* JADX WARN: Type inference failed for: r0v78 */
        /* JADX WARN: Type inference failed for: r4v17 */
        /* JADX WARN: Type inference failed for: r4v18, types: [int] */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v34 */
        /* JADX WARN: Type inference failed for: r4v36 */
        /* JADX WARN: Type inference failed for: r4v45 */
        /* JADX WARN: Type inference failed for: r4v46 */
        /* JADX WARN: Type inference failed for: r4v47 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARN: Type inference failed for: r5v22, types: [T] */
        /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v55 */
        /* JADX WARN: Type inference failed for: r5v56 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r35) {
            /*
                Method dump skipped, instruction units count: 1736
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.C21432.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$timed(List<String> list, long j, String str) {
            list.add(str + "=" + ((System.nanoTime() - j) / AnimationKt.MillisToNanos) + "ms");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$abort$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$abort$2$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<String> $detail;
            final /* synthetic */ MotionPlan $plan;
            final /* synthetic */ Ref.BooleanRef $storageOk;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MotionPlan motionPlan, Ref.BooleanRef booleanRef, MotionController motionController, Ref.ObjectRef<String> objectRef, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$plan = motionPlan;
                this.$storageOk = booleanRef;
                this.this$0 = motionController;
                this.$detail = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$plan, this.$storageOk, this.this$0, this.$detail, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM8696constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MotionPlan motionPlan = this.$plan;
                if (motionPlan != null && !motionPlan.isDirectControl()) {
                    Ref.BooleanRef booleanRef = this.$storageOk;
                    MotionController motionController = this.this$0;
                    MotionPlan motionPlan2 = this.$plan;
                    Ref.ObjectRef<String> objectRef = this.$detail;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        motionController.store.record(motionPlan2, "INTERRUPTED", motionController.getAcknowledged(), objectRef.element);
                        objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                    }
                    booleanRef.element = Result.m8703isSuccessimpl(objM8696constructorimpl);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$abort$2$2, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<String, Unit> {
            final /* synthetic */ long $stopStarted;
            final /* synthetic */ List<String> $timing;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(List<String> list, long j) {
                super(1, Intrinsics.Kotlin.class, "timed", "invokeSuspend$timed(Ljava/util/List;JLjava/lang/String;)V", 0);
                this.$timing = list;
                this.$stopStarted = j;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                C21432.invokeSuspend$timed(this.$timing, this.$stopStarted, p0);
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$abort$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$abort$2$3", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Boolean>>, Object> {

            /* JADX INFO: renamed from: $r */
            final /* synthetic */ GrblReadGateway f322$r;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(GrblReadGateway grblReadGateway, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.f322$r = grblReadGateway;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.f322$r, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Boolean>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Result<Boolean>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Boolean>> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM8696constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                GrblReadGateway grblReadGateway = this.f322$r;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(Boxing.boxBoolean(grblReadGateway.abort()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m8695boximpl(objM8696constructorimpl);
            }
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$abort$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$abort$2$4", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Long $capture;
            final /* synthetic */ String $diagnostic;
            final /* synthetic */ Ref.BooleanRef $diagnosticSaved;
            final /* synthetic */ MotionPlan $plan;

            /* JADX INFO: renamed from: $r */
            final /* synthetic */ GrblReadGateway f323$r;
            final /* synthetic */ List<String> $timing;
            final /* synthetic */ String $writingTiming;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(MotionController motionController, Long l, Ref.BooleanRef booleanRef, MotionPlan motionPlan, String str, String str2, List<String> list, GrblReadGateway grblReadGateway, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
                this.$capture = l;
                this.$diagnosticSaved = booleanRef;
                this.$plan = motionPlan;
                this.$writingTiming = str;
                this.$diagnostic = str2;
                this.$timing = list;
                this.f323$r = grblReadGateway;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, this.$capture, this.$diagnosticSaved, this.$plan, this.$writingTiming, this.$diagnostic, this.$timing, this.f323$r, continuation);
                anonymousClass4.L$0 = obj;
                return anonymousClass4;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM8696constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SessionLog sessionLog = this.this$0.sessionLog;
                if (Intrinsics.areEqual(sessionLog != null ? sessionLog.activeDiagnosticSession$app() : null, this.$capture)) {
                    Ref.BooleanRef booleanRef = this.$diagnosticSaved;
                    MotionController motionController = this.this$0;
                    MotionPlan motionPlan = this.$plan;
                    String str = this.$writingTiming;
                    String str2 = this.$diagnostic;
                    List<String> list = this.$timing;
                    GrblReadGateway grblReadGateway = this.f323$r;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        MotionJobStore motionJobStore = motionController.store;
                        int acknowledged = motionController.getAcknowledged();
                        String strJoinToString$default = CollectionsKt.joinToString$default(list, "；", null, null, 0, null, null, 62, null);
                        String strDiagnosticSnapshot$default = grblReadGateway != null ? GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null) : null;
                        if (strDiagnosticSnapshot$default == null) {
                            strDiagnosticSnapshot$default = "";
                        }
                        motionJobStore.recordDiagnostic(motionPlan, acknowledged, "书写分段耗时：" + str + "\n" + str2 + "\n停止分段耗时：" + strJoinToString$default + "\n停止后通信：" + strDiagnosticSnapshot$default);
                        objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                    }
                    booleanRef.element = Result.m8703isSuccessimpl(objM8696constructorimpl);
                }
                return Unit.INSTANCE;
            }
        }

        static final String invokeSuspend$lambda$0() {
            return "通信明细保存失败";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:27:0x0177  */
    /* JADX WARN: Code duplicated, block: B:30:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:33:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:42:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:44:0x022e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0230  */
    /* JADX WARN: Code duplicated, block: B:47:0x0236  */
    /* JADX WARN: Code duplicated, block: B:49:0x023e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0244  */
    /* JADX WARN: Code duplicated, block: B:58:0x0272  */
    /* JADX WARN: Code duplicated, block: B:61:0x0280  */
    /* JADX WARN: Code duplicated, block: B:62:0x0284  */
    /* JADX WARN: Code duplicated, block: B:65:0x028c  */
    /* JADX WARN: Code duplicated, block: B:68:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x02de  */
    /* JADX WARN: Code duplicated, block: B:81:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:85:0x0308  */
    /* JADX WARN: Code duplicated, block: B:88:0x032c  */
    /* JADX WARN: Code duplicated, block: B:90:0x033e  */
    /* JADX WARN: Code duplicated, block: B:93:0x037a  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0262, code lost:
    
        if (com.example.xie.workbench.machine.MachineFrame.unchanged$default(r2.getFrame(), r18, 0.0d, 2, null) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x03dc, code lost:
    
        if (r0.executeStopReturn(r1, r5, r6, r9) == r12) goto L96;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishStoppedWriting(com.example.xie.workbench.machine.GrblReadGateway r24, com.example.xie.workbench.machine.MotionPlan r25, com.example.xie.workbench.machine.MotionController.PreparedStopReturn r26, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.finishStoppedWriting(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.MotionPlan, com.example.xie.workbench.machine.MotionController$PreparedStopReturn, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object finishStoppedWriting$default(MotionController motionController, GrblReadGateway grblReadGateway, MotionPlan motionPlan, PreparedStopReturn preparedStopReturn, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            preparedStopReturn = null;
        }
        PreparedStopReturn preparedStopReturn2 = preparedStopReturn;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MotionController.finishStoppedWriting$lambda$65((String) obj2);
                }
            };
        }
        return motionController.finishStoppedWriting(grblReadGateway, motionPlan, preparedStopReturn2, function1, continuation);
    }

    static final Unit finishStoppedWriting$lambda$65(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean finishStoppedWriting$valid(MotionController motionController, MotionPlan motionPlan) {
        return motionController.recoveryAllowed && Intrinsics.areEqual(motionController.endpoint.getConnectionKey(), motionPlan.getConnectionKey());
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$finishStoppedWriting$4 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$finishStoppedWriting$4", m455f = "MotionController.kt", m456i = {1, 2}, m457l = {PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW, PointerIconCompat.TYPE_ZOOM_OUT, 1025}, m458m = "invokeSuspend", m459n = {NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS}, m460s = {"L$0", "L$0"})
    static final class C21624 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<MachineFrame> $frame;
        final /* synthetic */ MotionPlan $parent;

        /* JADX INFO: renamed from: $r */
        final /* synthetic */ GrblReadGateway f331$r;
        Object L$0;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21624(Ref.ObjectRef<MachineFrame> objectRef, GrblReadGateway grblReadGateway, MotionController motionController, MotionPlan motionPlan, Continuation<? super C21624> continuation) {
            super(2, continuation);
            this.$frame = objectRef;
            this.f331$r = grblReadGateway;
            this.this$0 = motionController;
            this.$parent = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21624(this.$frame, this.f331$r, this.this$0, this.$parent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21624) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0032  */
        /* JADX WARN: Code duplicated, block: B:15:0x0038  */
        /* JADX WARN: Code duplicated, block: B:17:0x0042  */
        /* JADX WARN: Code duplicated, block: B:20:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x0078  */
        /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:38:0x0103  */
        /* JADX WARN: Code duplicated, block: B:40:0x010d  */
        /* JADX WARN: Code duplicated, block: B:43:0x0127  */
        /* JADX WARN: Code duplicated, block: B:46:0x013b  */
        /* JADX WARN: Code duplicated, block: B:50:0x0159  */
        /* JADX WARN: Type inference failed for: r5v8, types: [T, com.example.xie.workbench.machine.MachineFrame] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ac -> B:13:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ae -> B:13:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0125 -> B:13:0x0032). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0138 -> B:13:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 348
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.C21624.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$finishStoppedWriting$4$3, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Boolean> {
            final /* synthetic */ MotionPlan $parent;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(MotionController motionController, MotionPlan motionPlan) {
                super(0, Intrinsics.Kotlin.class, "valid", "finishStoppedWriting$valid(Lcom/example/xie/workbench/machine/MotionController;Lcom/example/xie/workbench/machine/MotionPlan;)Z", 0);
                this.this$0 = motionController;
                this.$parent = motionPlan;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(MotionController.finishStoppedWriting$valid(this.this$0, this.$parent));
            }
        }

        static final String invokeSuspend$lambda$2() {
            return "已核对停稳复位锁定并恢复空闲，旧书写任务保持作废";
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$finishStoppedWriting$6 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* synthetic */ class C21646 extends FunctionReferenceImpl implements Function0<Boolean> {
        final /* synthetic */ MotionPlan $parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21646(MotionPlan motionPlan) {
            super(0, Intrinsics.Kotlin.class, "valid", "finishStoppedWriting$valid(Lcom/example/xie/workbench/machine/MotionController;Lcom/example/xie/workbench/machine/MotionPlan;)Z", 0);
            this.$parent = motionPlan;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(MotionController.finishStoppedWriting$valid(MotionController.this, this.$parent));
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$finishStoppedWriting$8 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$finishStoppedWriting$8", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21658 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $recovery;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21658(MotionPlan motionPlan, Continuation<? super C21658> continuation) {
            super(2, continuation);
            this.$recovery = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionController.this.new C21658(this.$recovery, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21658) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionController.this.store.prepare(this.$recovery);
            MotionController.this.store.verify(this.$recovery);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$finishStoppedWriting$10 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$finishStoppedWriting$10", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C216010 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $recovery;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C216010(MotionPlan motionPlan, Continuation<? super C216010> continuation) {
            super(2, continuation);
            this.$recovery = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionController.this.new C216010(this.$recovery, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C216010) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionController.this.store.verify(this.$recovery);
            MotionController.this.store.record(this.$recovery, "DISPATCHING", 0, "用户停止后的抬笔/回起点，不恢复原书写任务");
            return Unit.INSTANCE;
        }
    }

    static final boolean finishStoppedWriting$lambda$70(MotionAuthority.Lease lease, MotionController motionController, MotionPlan motionPlan) {
        if (finishStoppedWriting$valid(motionController, motionPlan)) {
            return lease != null ? lease.getValid() : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$finishStoppedWriting$12 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* synthetic */ class C216112 extends FunctionReferenceImpl implements Function0<Boolean> {
        final /* synthetic */ MotionPlan $parent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C216112(MotionPlan motionPlan) {
            super(0, Intrinsics.Kotlin.class, "valid", "finishStoppedWriting$valid(Lcom/example/xie/workbench/machine/MotionController;Lcom/example/xie/workbench/machine/MotionPlan;)Z", 0);
            this.$parent = motionPlan;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(MotionController.finishStoppedWriting$valid(MotionController.this, this.$parent));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x011c A[Catch: Exception -> 0x0156, TRY_LEAVE, TryCatch #5 {Exception -> 0x0156, blocks: (B:55:0x0110, B:57:0x011c), top: B:102:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.example.xie.workbench.machine.MotionPlan, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.example.xie.workbench.machine.MotionPlan, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.example.xie.workbench.machine.MotionPlan, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.example.xie.workbench.machine.MotionPlan] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.example.xie.workbench.machine.GrblReadGateway, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x013c -> B:104:0x0143). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object executeStopReturn(com.example.xie.workbench.machine.GrblReadGateway r25, com.example.xie.workbench.machine.MotionPlan r26, kotlin.jvm.functions.Function0<java.lang.Boolean> r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.executeStopReturn(com.example.xie.workbench.machine.GrblReadGateway, com.example.xie.workbench.machine.MotionPlan, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final String executeStopReturn$lambda$71() {
        return "独立回程任务使用120字节缓存连续发送";
    }

    static final Unit executeStopReturn$lambda$72(Function0 function0, int i) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$executeStopReturn$4 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$executeStopReturn$4", m455f = "MotionController.kt", m456i = {0, 1, 1}, m457l = {1063, 1065}, m458m = "invokeSuspend", m459n = {"completion", "completion", NotificationCompat.CATEGORY_STATUS}, m460s = {"L$0", "L$0", "L$1"})
    static final class C21564 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: $r */
        final /* synthetic */ GrblReadGateway f329$r;
        final /* synthetic */ MotionPlan $recovery;
        final /* synthetic */ Function0<Boolean> $valid;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ MotionController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21564(MotionPlan motionPlan, Function0<Boolean> function0, GrblReadGateway grblReadGateway, MotionController motionController, Continuation<? super C21564> continuation) {
            super(2, continuation);
            this.$recovery = motionPlan;
            this.$valid = function0;
            this.f329$r = grblReadGateway;
            this.this$0 = motionController;
        }

        static final String invokeSuspend$lambda$1$lambda$0(String str) {
            return str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21564(this.$recovery, this.$valid, this.f329$r, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21564) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x004d  */
        /* JADX WARN: Code duplicated, block: B:17:0x0062  */
        /* JADX WARN: Code duplicated, block: B:20:0x0074  */
        /* JADX WARN: Code duplicated, block: B:23:0x008a  */
        /* JADX WARN: Code duplicated, block: B:25:0x008d  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0087, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(150, r10) == r0) goto L22;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0087 -> B:7:0x0019). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2b
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r10.L$1
                com.example.xie.workbench.machine.GrblStatus r1 = (com.example.xie.workbench.machine.GrblStatus) r1
                java.lang.Object r1 = r10.L$0
                com.example.xie.workbench.machine.MotionCompletion r1 = (com.example.xie.workbench.machine.MotionCompletion) r1
                kotlin.ResultKt.throwOnFailure(r11)
            L19:
                r4 = r1
                goto L3f
            L1b:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L23:
                java.lang.Object r1 = r10.L$0
                com.example.xie.workbench.machine.MotionCompletion r1 = (com.example.xie.workbench.machine.MotionCompletion) r1
                kotlin.ResultKt.throwOnFailure(r11)
                goto L63
            L2b:
                kotlin.ResultKt.throwOnFailure(r11)
                com.example.xie.workbench.machine.MotionCompletion r4 = new com.example.xie.workbench.machine.MotionCompletion
                com.example.xie.workbench.machine.MotionPlan r5 = r10.$recovery
                com.example.xie.workbench.machine.MotionController r11 = r10.this$0
                com.example.xie.workbench.machine.MotionController$executeStopReturn$4$$ExternalSyntheticLambda1 r7 = new com.example.xie.workbench.machine.MotionController$executeStopReturn$4$$ExternalSyntheticLambda1
                r7.<init>()
                r8 = 2
                r9 = 0
                r6 = 0
                r4.<init>(r5, r6, r7, r8, r9)
            L3f:
                kotlin.jvm.functions.Function0<java.lang.Boolean> r11 = r10.$valid
                java.lang.Object r11 = r11.invoke()
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto L8d
                com.example.xie.workbench.machine.GrblReadGateway r11 = r10.f329$r
                com.example.xie.workbench.machine.MotionPlan r1 = r10.$recovery
                r5 = r10
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r10.L$0 = r4
                r6 = 0
                r10.L$1 = r6
                r10.label = r3
                java.lang.Object r11 = r11.queryCompletionStatus(r1, r5)
                if (r11 != r0) goto L62
                goto L89
            L62:
                r1 = r4
            L63:
                com.example.xie.workbench.machine.GrblStatus r11 = (com.example.xie.workbench.machine.GrblStatus) r11
                com.example.xie.workbench.machine.MotionController r4 = r10.this$0
                com.example.xie.workbench.machine.MotionController$Endpoint r4 = com.example.xie.workbench.machine.MotionController.access$getEndpoint$p(r4)
                r4.updateStatus(r11)
                boolean r4 = r1.observe(r11)
                if (r4 != 0) goto L8a
                r4 = r10
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r10.L$0 = r1
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r10.L$1 = r11
                r10.label = r2
                r5 = 150(0x96, double:7.4E-322)
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.delay(r5, r4)
                if (r11 != r0) goto L19
            L89:
                return r0
            L8a:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            L8d:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "Check failed."
                r10.<init>(r11)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MotionController.C21564.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final Unit invokeSuspend$lambda$1(MotionController motionController, final String str) {
            SessionLog sessionLog = motionController.sessionLog;
            if (sessionLog != null) {
                sessionLog.recordDiagnostic$app("位置不符", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$executeStopReturn$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MotionController.C21564.invokeSuspend$lambda$1$lambda$0(str);
                    }
                });
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$executeStopReturn$5 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$executeStopReturn$5", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21575 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MotionPlan $recovery;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21575(MotionPlan motionPlan, Continuation<? super C21575> continuation) {
            super(2, continuation);
            this.$recovery = motionPlan;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionController.this.new C21575(this.$recovery, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21575) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionJobStore motionJobStore = MotionController.this.store;
            MotionPlan motionPlan = this.$recovery;
            motionJobStore.record(motionPlan, "COMPLETED", motionPlan.getLines().size(), "停止后的抬笔/回起点完成");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$executeStopReturn$6 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$executeStopReturn$6", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21586 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {

        /* JADX INFO: renamed from: $e */
        final /* synthetic */ Exception f330$e;
        final /* synthetic */ MotionPlan $recovery;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21586(MotionPlan motionPlan, Exception exc, Continuation<? super C21586> continuation) {
            super(2, continuation);
            this.$recovery = motionPlan;
            this.f330$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21586 c21586 = MotionController.this.new C21586(this.$recovery, this.f330$e, continuation);
            c21586.L$0 = obj;
            return c21586;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((C21586) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM8696constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MotionController motionController = MotionController.this;
            MotionPlan motionPlan = this.$recovery;
            Exception exc = this.f330$e;
            try {
                Result.Companion companion = Result.INSTANCE;
                motionController.store.record(motionPlan, "INTERRUPTED", 0, "停止恢复中断，不得续写：" + exc.getMessage());
                objM8696constructorimpl = Result.m8696constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m8695boximpl(objM8696constructorimpl);
        }
    }

    public final void finishInterruptedTasks$app() {
        GrblStatus status = this.endpoint.getStatus();
        if (status != null && status.getIdleBlockReason() == null && status.getFeedIsZeroOrAbsent()) {
            this.interruptedTasks.finishPending();
        }
    }

    public final void disconnected$app(String reason) {
        MotionController motionController;
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.writingOrigin = null;
        this.startNextAtCurrentPosition = false;
        this.interruptedTasks.disconnected();
        this.recoveryAllowed = false;
        if (getExecuting$app()) {
            motionController = this;
            abort$default(motionController, reason, false, false, 6, null);
        } else {
            motionController = this;
        }
        motionController.setConfiguredSafety(null);
        motionController.setManualSession(null);
        motionController.setPendingManualRequest(null);
        motionController.setConfiguring(false);
        motionController.resetStages();
    }

    static /* synthetic */ void recordFailureContext$default(MotionController motionController, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = motionController.getPhaseLabel();
        }
        if ((i & 2) != 0) {
            GrblReadGateway grblReadGateway = motionController.reader;
            str2 = grblReadGateway != null ? grblReadGateway.diagnosticSnapshot(8) : null;
        }
        motionController.recordFailureContext(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordFailureContext(final String atPhase, final String communication) {
        SessionLog sessionLog;
        SessionLog sessionLog2 = this.sessionLog;
        if (sessionLog2 != null) {
            sessionLog2.recordDiagnostic$app("异常位置", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MotionController.recordFailureContext$lambda$75(this.f$0, atPhase);
                }
            });
        }
        String str = communication;
        if (str == null || str.length() == 0 || (sessionLog = this.sessionLog) == null) {
            return;
        }
        sessionLog.recordDiagnostic$app("通信诊断", new Function0() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MotionController.recordFailureContext$lambda$76(communication);
            }
        });
    }

    static final String recordFailureContext$lambda$75(MotionController motionController, String str) {
        String strJoinToString$default;
        Map<String, String> diagnosticContext = motionController.diagnosticContext;
        Intrinsics.checkNotNullExpressionValue(diagnosticContext, "diagnosticContext");
        synchronized (diagnosticContext) {
            strJoinToString$default = CollectionsKt.joinToString$default(motionController.diagnosticContext.entrySet(), "；", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MotionController$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MotionController.recordFailureContext$lambda$75$lambda$74$lambda$73((Map.Entry) obj);
                }
            }, 30, null);
        }
        return motionController.getTitle() + "；阶段=" + str + "，已确认" + motionController.getAcknowledged() + "/" + motionController.getTotal() + "；" + strJoinToString$default;
    }

    static final CharSequence recordFailureContext$lambda$75$lambda$74$lambda$73(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + it.getValue();
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$reloadHistory$1 */
    /* JADX INFO: compiled from: MotionController.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$reloadHistory$1", m455f = "MotionController.kt", m456i = {}, m457l = {1088}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C21741(Continuation<? super C21741> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionController.this.new C21741(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MotionController$reloadHistory$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MotionController.kt */
        @Metadata(m443d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m444d2 = {"<anonymous>", "", "Lcom/example/xie/workbench/machine/MotionRecord;", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MotionController$reloadHistory$1$1", m455f = "MotionController.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MotionRecord>>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MotionController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(MotionController motionController, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = motionController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MotionRecord>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super List<MotionRecord>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<MotionRecord>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM8696constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MotionController motionController = this.this$0;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(motionController.store.history());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m8702isFailureimpl(objM8696constructorimpl) ? CollectionsKt.emptyList() : objM8696constructorimpl;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MotionController motionController;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MotionController motionController2 = MotionController.this;
                this.L$0 = motionController2;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(MotionController.this, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithContext;
                motionController = motionController2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                motionController = (MotionController) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            motionController.setHistory((List) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failBeforeSend(String reason, boolean closeConnection) {
        recordFailureContext$default(this, null, null, 3, null);
        setPhase(Phase.DENIED);
        setMessage(reason);
        setResultNotice(new ResultNotice("未执行", reason, false, 4, null));
        setConfirmation(false);
        setManualConfirmation(false);
        this.pendingManualFrame = null;
        this.pendingManualConnection = null;
        setPendingManualRequest(null);
        GrblReadGateway grblReadGateway = this.reader;
        if (grblReadGateway != null) {
            grblReadGateway.setOnStatus(null);
        }
        this.reader = null;
        Endpoint endpoint = this.endpoint;
        if (closeConnection) {
            endpoint.invalidate(reason);
        } else {
            endpoint.release();
        }
        reloadHistory();
    }

    static /* synthetic */ void failBeforeSend$default(MotionController motionController, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        motionController.failBeforeSend(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reloadHistory() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21741(null), 3, null);
    }
}
