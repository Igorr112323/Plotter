package com.example.xie.workbench.machine;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.ModePreferences;
import com.example.xie.workbench.SessionLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.opencv.videoio.Videoio;

/* JADX INFO: compiled from: MachineConnectionState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B[\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00122\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0002\b&J\b\u0010'\u001a\u00020\u001eH\u0002J=\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002080\t2\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020\u001e0\tH\u0000¢\u0006\u0002\b:J\u0015\u0010o\u001a\u00020\u00122\u0006\u0010p\u001a\u00020\u0017H\u0000¢\u0006\u0002\bqJ\u0015\u0010r\u001a\u00020\u001e2\u0006\u0010p\u001a\u00020\u0017H\u0000¢\u0006\u0002\bsJ\u0015\u0010u\u001a\u00020\u00122\u0006\u0010v\u001a\u00020\u0017H\u0000¢\u0006\u0002\bwJ\u0015\u0010x\u001a\u00020\u001e2\u0006\u0010v\u001a\u00020\u0017H\u0000¢\u0006\u0002\byJ\u0018\u0010\u008c\u0001\u001a\u00020\u001e2\u0007\u0010\u008d\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0003\b\u008e\u0001J\u0007\u0010\u009e\u0001\u001a\u00020\u001eJ\u0007\u0010µ\u0001\u001a\u00020\u001eJ\u001e\u0010¶\u0001\u001a\u00020\u001e2\u0015\u0010·\u0001\u001a\u0010\u0012\u0005\u0012\u00030¹\u0001\u0012\u0004\u0012\u00020\u00170¸\u0001J\"\u0010º\u0001\u001a\u00020\u001e2\u0017\u0010·\u0001\u001a\u0012\u0012\u0005\u0012\u00030¹\u0001\u0012\u0004\u0012\u00020\u0017\u0018\u00010¸\u0001H\u0002J\u0013\u0010ï\u0001\u001a\u00020\u001e2\n\b\u0002\u0010ð\u0001\u001a\u00030¼\u0001J\u0012\u0010ñ\u0001\u001a\u00020\u001e2\t\b\u0002\u0010ò\u0001\u001a\u00020\u0012J\u0007\u0010ó\u0001\u001a\u00020\u001eJ\u001a\u0010ô\u0001\u001a\u00020\u001e2\u000f\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u0001H\u0002J$\u0010ö\u0001\u001a\u00020\u001e2\u000f\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00012\b\u0010÷\u0001\u001a\u00030¹\u0001H\u0002J\"\u0010ø\u0001\u001a\u00020\u001e2\b\u0010ð\u0001\u001a\u00030¼\u00012\r\u0010ù\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0;H\u0002J\u001a\u0010ú\u0001\u001a\u00020\u001e2\u000f\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u0001H\u0002J\u001a\u0010û\u0001\u001a\u00020\u001e2\b\u0010ð\u0001\u001a\u00030¼\u00012\u0007\u0010ü\u0001\u001a\u00020\u0017J\u000f\u0010ý\u0001\u001a\u00020\u001e2\u0006\u0010c\u001a\u00020\u0012J\u0007\u0010þ\u0001\u001a\u00020\u001eJ\u0010\u0010ÿ\u0001\u001a\u00020\u001e2\u0007\u0010\u0080\u0002\u001a\u00020\u001dJ\t\u0010\u0081\u0002\u001a\u00020\u001eH\u0002J$\u0010\u0082\u0002\u001a\u00020\u001e2\b\u0010\u0083\u0002\u001a\u00030ì\u00012\b\u0010÷\u0001\u001a\u00030¹\u0001H\u0082@¢\u0006\u0003\u0010\u0084\u0002J\u001b\u0010\u0085\u0002\u001a\u00020\u001e2\u0007\u0010\u0080\u0002\u001a\u00020\u001d2\u0007\u0010\u0086\u0002\u001a\u00020\u0012H\u0002J\u001d\u0010\u0087\u0002\u001a\u00020\u001e2\b\u0010\u0083\u0002\u001a\u00030ì\u00012\b\u0010÷\u0001\u001a\u00030¹\u0001H\u0002J\u0012\u0010\u0088\u0002\u001a\u00020\u001e2\t\b\u0002\u0010ü\u0001\u001a\u00020\u0017J\u0007\u0010\u0089\u0002\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R/\u0010*\u001a\u0004\u0018\u00010)2\b\u0010(\u001a\u0004\u0018\u00010)8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u00101\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001d0;2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0;8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bA\u00100\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R/\u0010B\u001a\u0004\u0018\u00010\u001d2\b\u0010(\u001a\u0004\u0018\u00010\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u00100\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR/\u0010I\u001a\u0004\u0018\u00010H2\b\u0010(\u001a\u0004\u0018\u00010H8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bN\u00100\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR7\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00170;2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170;8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u00100\u001a\u0004\bP\u0010>\"\u0004\bQ\u0010@R+\u0010S\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bX\u00100\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR+\u0010Y\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\\\u00100\u001a\u0004\bZ\u0010U\"\u0004\b[\u0010WR+\u0010]\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b`\u00100\u001a\u0004\b^\u0010U\"\u0004\b_\u0010WR\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00120bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010c\u001a\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bd\u0010UR\u0016\u0010e\u001a\u0004\u0018\u00010\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR+\u0010h\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bk\u00100\u001a\u0004\bi\u0010U\"\u0004\bj\u0010WR\u000e\u0010l\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010m\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010n\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010t\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010z\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b{\u0010gR\u0011\u0010|\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b}\u0010UR-\u0010~\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0014\n\u0005\b\u0081\u0001\u00100\u001a\u0004\b\u007f\u0010U\"\u0005\b\u0080\u0001\u0010WR4\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0086\u0001\u00100\u001a\u0005\b\u0083\u0001\u0010g\"\u0006\b\u0084\u0001\u0010\u0085\u0001R/\u0010\u0087\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008a\u0001\u00100\u001a\u0005\b\u0088\u0001\u0010U\"\u0005\b\u0089\u0001\u0010WR\u0011\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\u008f\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0092\u0001\u00100\u001a\u0005\b\u0090\u0001\u0010U\"\u0005\b\u0091\u0001\u0010WR4\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0096\u0001\u00100\u001a\u0005\b\u0094\u0001\u0010g\"\u0006\b\u0095\u0001\u0010\u0085\u0001R/\u0010\u0097\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u009a\u0001\u00100\u001a\u0005\b\u0098\u0001\u0010U\"\u0005\b\u0099\u0001\u0010WR\u0011\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u009c\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010UR/\u0010\u009f\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¢\u0001\u00100\u001a\u0005\b \u0001\u0010U\"\u0005\b¡\u0001\u0010WR=\u0010¤\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010;2\r\u0010(\u001a\t\u0012\u0005\u0012\u00030£\u00010;8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b§\u0001\u00100\u001a\u0005\b¥\u0001\u0010>\"\u0005\b¦\u0001\u0010@R4\u0010¨\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b«\u0001\u00100\u001a\u0005\b©\u0001\u0010g\"\u0006\bª\u0001\u0010\u0085\u0001R/\u0010¬\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¯\u0001\u00100\u001a\u0005\b\u00ad\u0001\u0010U\"\u0005\b®\u0001\u0010WR\u0011\u0010°\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010±\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\b²\u0001\u0010UR\u0013\u0010³\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\b´\u0001\u0010URA\u0010½\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00012\u000e\u0010(\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÂ\u0001\u00100\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R\u0013\u0010Ã\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010URA\u0010Å\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00012\u000e\u0010(\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÈ\u0001\u00100\u001a\u0006\bÆ\u0001\u0010¿\u0001\"\u0006\bÇ\u0001\u0010Á\u0001R\u0017\u0010É\u0001\u001a\u0005\u0018\u00010¼\u00018F¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ë\u0001R7\u0010Ì\u0001\u001a\u0005\u0018\u00010¼\u00012\t\u0010(\u001a\u0005\u0018\u00010¼\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÐ\u0001\u00100\u001a\u0006\bÍ\u0001\u0010Ë\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R4\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\bÔ\u0001\u00100\u001a\u0005\bÒ\u0001\u0010g\"\u0006\bÓ\u0001\u0010\u0085\u0001R0\u0010Õ\u0001\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\bØ\u0001\u00100\u001a\u0005\bÖ\u0001\u0010g\"\u0006\b×\u0001\u0010\u0085\u0001R\u0013\u0010Ù\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010UR\u0013\u0010Û\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bÜ\u0001\u0010UR\u0013\u0010Ý\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bÞ\u0001\u0010UR\u0013\u0010ß\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bà\u0001\u0010UR\u0013\u0010á\u0001\u001a\u00020\u00178F¢\u0006\u0007\u001a\u0005\bâ\u0001\u0010gR\u0013\u0010ã\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bä\u0001\u0010UR\u0013\u0010å\u0001\u001a\u00020\u00178F¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010gR\u0011\u0010ç\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010è\u0001\u001a\u0010\u0012\u0005\u0012\u00030¼\u0001\u0012\u0004\u0012\u00020\u00150é\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010ê\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010ë\u0001\u001a\u0005\u0018\u00010ì\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010í\u0001\u001a\u00030¹\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010î\u0001\u001a\u00030¹\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008a\u0002"}, m444d2 = {"Lcom/example/xie/workbench/machine/MachineConnectionState;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "backend", "Lcom/example/xie/workbench/machine/UsbBackend;", "sessionLog", "Lcom/example/xie/workbench/SessionLog;", "coordinates", "Lkotlin/Function0;", "Lcom/example/xie/workbench/machine/CoordinateConfig;", "speedSettings", "Lcom/example/xie/workbench/machine/MotionSettings;", "modeSettings", "Lcom/example/xie/workbench/ModePreferences;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/example/xie/workbench/machine/UsbBackend;Lcom/example/xie/workbench/SessionLog;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "autoEnabled", "", "autoSuppressed", "autoJob", "Lkotlinx/coroutines/Job;", "preferredDevice", "", "autoAttempts", "", "automaticAttempt", "onConnectedDevice", "Lkotlin/Function1;", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "", "getOnConnectedDevice$app", "()Lkotlin/jvm/functions/Function1;", "setOnConnectedDevice$app", "(Lkotlin/jvm/functions/Function1;)V", "configureAutomaticConnection", "enabled", "preferred", "configureAutomaticConnection$app", "startAutomaticConnection", "<set-?>", "Lcom/example/xie/workbench/machine/MotionController;", "motion", "getMotion", "()Lcom/example/xie/workbench/machine/MotionController;", "setMotion", "(Lcom/example/xie/workbench/machine/MotionController;)V", "motion$delegate", "Landroidx/compose/runtime/MutableState;", "closeRequested", "enableMotion", "store", "Lcom/example/xie/workbench/machine/MotionJobStore;", "authority", "Lcom/example/xie/workbench/machine/MotionAuthority;", "completionOptions", "Lcom/example/xie/workbench/machine/MotionController$CompletionOptions;", "playCompletionSound", "enableMotion$app", "", "ports", "getPorts", "()Ljava/util/List;", "setPorts", "(Ljava/util/List;)V", "ports$delegate", "selected", "getSelected", "()Lcom/example/xie/workbench/machine/UsbPortInfo;", "setSelected", "(Lcom/example/xie/workbench/machine/UsbPortInfo;)V", "selected$delegate", "Lcom/example/xie/workbench/machine/GrblStatus;", NotificationCompat.CATEGORY_STATUS, "getStatus", "()Lcom/example/xie/workbench/machine/GrblStatus;", "setStatus", "(Lcom/example/xie/workbench/machine/GrblStatus;)V", "status$delegate", "firmware", "getFirmware", "setFirmware", "firmware$delegate", "connectionBusy", "getConnectionBusy", "()Z", "setConnectionBusy", "(Z)V", "connectionBusy$delegate", "awaitingBluetoothPairing", "getAwaitingBluetoothPairing", "setAwaitingBluetoothPairing", "awaitingBluetoothPairing$delegate", "waitingForForeground", "getWaitingForForeground", "setWaitingForForeground", "waitingForForeground$delegate", "foreground", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isForeground", "isForeground$app", "connectionIdentity", "getConnectionIdentity$app", "()Ljava/lang/String;", "inspectionReady", "getInspectionReady", "setInspectionReady", "inspectionReady$delegate", "inspectionRejected", "retainedBluetooth", "resumeBluetoothPort", "retainBluetoothConnection", "key", "retainBluetoothConnection$app", "releaseBluetoothConnection", "releaseBluetoothConnection$app", "backgroundJobId", "retainForBackground", "jobId", "retainForBackground$app", "releaseBackground", "releaseBackground$app", "connectionStatusLabel", "getConnectionStatusLabel", "busy", "getBusy", "modeBusy", "getModeBusy", "setModeBusy", "modeBusy$delegate", "modeMessage", "getModeMessage", "setModeMessage", "(Ljava/lang/String;)V", "modeMessage$delegate", "modeError", "getModeError", "setModeError", "modeError$delegate", "modeJob", "applyModeSettings", "settings", "applyModeSettings$app", "alarmBusy", "getAlarmBusy", "setAlarmBusy", "alarmBusy$delegate", "alarmMessage", "getAlarmMessage", "setAlarmMessage", "alarmMessage$delegate", "alarmError", "getAlarmError", "setAlarmError", "alarmError$delegate", "alarmJob", "canUnlockAlarm", "getCanUnlockAlarm", "unlockAlarm", "boardBusy", "getBoardBusy", "setBoardBusy", "boardBusy$delegate", "Lcom/example/xie/workbench/machine/BoardParameter;", "boardParameters", "getBoardParameters", "setBoardParameters", "boardParameters$delegate", "boardMessage", "getBoardMessage", "setBoardMessage", "boardMessage$delegate", "boardError", "getBoardError", "setBoardError", "boardError$delegate", "boardJob", "canReadBoardParameters", "getCanReadBoardParameters", "canSaveBoardParameters", "getCanSaveBoardParameters", "readBoardParameters", "saveBoardParameters", "edited", "", "", "operateBoardParameters", "", "Lcom/example/xie/workbench/machine/DeviceTransport;", "searchedTransports", "getSearchedTransports", "()Ljava/util/Set;", "setSearchedTransports", "(Ljava/util/Set;)V", "searchedTransports$delegate", "searched", "getSearched", "searchingTransports", "getSearchingTransports", "setSearchingTransports", "searchingTransports$delegate", "searchingTransport", "getSearchingTransport", "()Lcom/example/xie/workbench/machine/DeviceTransport;", "errorTransport", "getErrorTransport", "setErrorTransport", "(Lcom/example/xie/workbench/machine/DeviceTransport;)V", "errorTransport$delegate", "error", "getError", "setError", "error$delegate", "message", "getMessage", "setMessage", "message$delegate", "hostSupported", "getHostSupported", "bluetoothSupported", "getBluetoothSupported", "bluetoothEnabled", "getBluetoothEnabled", "connected", "getConnected", "protocolLabel", "getProtocolLabel", "protocolSupportsRealtimeControl", "getProtocolSupportsRealtimeControl", "authorizationMessage", "getAuthorizationMessage", "operation", "searchJobs", "", "poller", "gateway", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "generation", "searchGeneration", "search", NotificationCompat.CATEGORY_TRANSPORT, "searchAll", "includeBluetooth", "continueBluetoothSearch", "startSearch", "transports", "launchSearches", "session", "replacePorts", "found", "replacePortsForSearch", "reportConnectionError", "reason", "onForegroundChanged", "cancelSearch", "connect", "port", "confirmRetainedConnection", "inspectConnection", "reader", "(Lcom/example/xie/workbench/machine/GrblReadGateway;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectPort", "automatic", "startPolling", "disconnect", "close", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class MachineConnectionState {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: alarmBusy$delegate, reason: from kotlin metadata */
    private final MutableState alarmBusy;

    /* JADX INFO: renamed from: alarmError$delegate, reason: from kotlin metadata */
    private final MutableState alarmError;
    private Job alarmJob;

    /* JADX INFO: renamed from: alarmMessage$delegate, reason: from kotlin metadata */
    private final MutableState alarmMessage;
    private final Set<String> autoAttempts;
    private boolean autoEnabled;
    private Job autoJob;
    private boolean autoSuppressed;
    private boolean automaticAttempt;

    /* JADX INFO: renamed from: awaitingBluetoothPairing$delegate, reason: from kotlin metadata */
    private final MutableState awaitingBluetoothPairing;
    private final UsbBackend backend;
    private String backgroundJobId;

    /* JADX INFO: renamed from: boardBusy$delegate, reason: from kotlin metadata */
    private final MutableState boardBusy;

    /* JADX INFO: renamed from: boardError$delegate, reason: from kotlin metadata */
    private final MutableState boardError;
    private Job boardJob;

    /* JADX INFO: renamed from: boardMessage$delegate, reason: from kotlin metadata */
    private final MutableState boardMessage;

    /* JADX INFO: renamed from: boardParameters$delegate, reason: from kotlin metadata */
    private final MutableState boardParameters;
    private boolean closeRequested;

    /* JADX INFO: renamed from: connectionBusy$delegate, reason: from kotlin metadata */
    private final MutableState connectionBusy;
    private final Function0<CoordinateConfig> coordinates;

    /* JADX INFO: renamed from: error$delegate, reason: from kotlin metadata */
    private final MutableState error;

    /* JADX INFO: renamed from: errorTransport$delegate, reason: from kotlin metadata */
    private final MutableState errorTransport;

    /* JADX INFO: renamed from: firmware$delegate, reason: from kotlin metadata */
    private final MutableState firmware;
    private final MutableStateFlow<Boolean> foreground;
    private GrblReadGateway gateway;
    private volatile int generation;

    /* JADX INFO: renamed from: inspectionReady$delegate, reason: from kotlin metadata */
    private final MutableState inspectionReady;
    private boolean inspectionRejected;

    /* JADX INFO: renamed from: message$delegate, reason: from kotlin metadata */
    private final MutableState message;

    /* JADX INFO: renamed from: modeBusy$delegate, reason: from kotlin metadata */
    private final MutableState modeBusy;

    /* JADX INFO: renamed from: modeError$delegate, reason: from kotlin metadata */
    private final MutableState modeError;
    private Job modeJob;

    /* JADX INFO: renamed from: modeMessage$delegate, reason: from kotlin metadata */
    private final MutableState modeMessage;
    private final Function0<ModePreferences> modeSettings;

    /* JADX INFO: renamed from: motion$delegate, reason: from kotlin metadata */
    private final MutableState motion;
    private Function1<? super UsbPortInfo, Unit> onConnectedDevice;
    private Job operation;
    private Job poller;

    /* JADX INFO: renamed from: ports$delegate, reason: from kotlin metadata */
    private final MutableState ports;
    private String preferredDevice;
    private UsbPortInfo resumeBluetoothPort;
    private String retainedBluetooth;
    private final CoroutineScope scope;
    private volatile int searchGeneration;
    private final Map<DeviceTransport, Job> searchJobs;

    /* JADX INFO: renamed from: searchedTransports$delegate, reason: from kotlin metadata */
    private final MutableState searchedTransports;

    /* JADX INFO: renamed from: searchingTransports$delegate, reason: from kotlin metadata */
    private final MutableState searchingTransports;

    /* JADX INFO: renamed from: selected$delegate, reason: from kotlin metadata */
    private final MutableState selected;
    private final SessionLog sessionLog;
    private final Function0<MotionSettings> speedSettings;

    /* JADX INFO: renamed from: status$delegate, reason: from kotlin metadata */
    private final MutableState status;

    /* JADX INFO: renamed from: waitingForForeground$delegate, reason: from kotlin metadata */
    private final MutableState waitingForForeground;

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MachineConnectionState$inspectConnection$1 */
    /* JADX INFO: compiled from: MachineConnectionState.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState", m455f = "MachineConnectionState.kt", m456i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, m457l = {394, Videoio.CAP_PROP_XI_TRG_SOFTWARE, Videoio.CAP_PROP_XI_GPI_SELECTOR, Videoio.CAP_PROP_XI_GPO_SELECTOR, Videoio.CAP_PROP_XI_AE_MAX_LIMIT}, m458m = "inspectConnection", m459n = {"reader", "session", "reader", "initial", "fresh", "session", "reader", "initial", "fresh", "session", "reader", "initial", "fresh", "settings", "session", "reader", "initial", "fresh", "e", "session"}, m460s = {"L$0", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class C21341 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C21341(Continuation<? super C21341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MachineConnectionState.this.inspectConnection(null, 0, this);
        }
    }

    public MachineConnectionState(CoroutineScope scope, UsbBackend backend, SessionLog sessionLog, Function0<CoordinateConfig> function0, Function0<MotionSettings> function1, Function0<ModePreferences> function2) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.scope = scope;
        this.backend = backend;
        this.sessionLog = sessionLog;
        this.coordinates = function0;
        this.speedSettings = function1;
        this.modeSettings = function2;
        this.autoAttempts = new LinkedHashSet();
        this.motion = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.ports = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.selected = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.status = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.firmware = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.connectionBusy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.awaitingBluetoothPairing = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.waitingForForeground = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.foreground = StateFlowKt.MutableStateFlow(true);
        this.inspectionReady = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.modeBusy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.modeMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.modeError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.alarmBusy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.alarmMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.alarmError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.boardBusy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.boardParameters = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.boardMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.boardError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.searchedTransports = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
        this.searchingTransports = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
        this.errorTransport = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.error = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.message = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("用USB/OTG连接写字机，再搜索实际串口", null, 2, null);
        this.searchJobs = new LinkedHashMap();
        backend.setOnDetached(new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MachineConnectionState._init_$lambda$4(this.f$0, ((Integer) obj).intValue());
            }
        });
    }

    public /* synthetic */ MachineConnectionState(CoroutineScope coroutineScope, UsbBackend usbBackend, SessionLog sessionLog, Function0 function0, Function0 function1, Function0 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, usbBackend, (i & 4) != 0 ? null : sessionLog, (i & 8) != 0 ? null : function0, (i & 16) != 0 ? null : function1, (i & 32) != 0 ? null : function2);
    }

    public final Function1<UsbPortInfo, Unit> getOnConnectedDevice$app() {
        return this.onConnectedDevice;
    }

    public final void setOnConnectedDevice$app(Function1<? super UsbPortInfo, Unit> function1) {
        this.onConnectedDevice = function1;
    }

    public static /* synthetic */ void configureAutomaticConnection$app$default(MachineConnectionState machineConnectionState, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        machineConnectionState.configureAutomaticConnection$app(z, str);
    }

    public final void configureAutomaticConnection$app(boolean enabled, String preferred) {
        this.preferredDevice = preferred;
        if (this.autoEnabled == enabled) {
            return;
        }
        this.autoEnabled = enabled;
        this.autoSuppressed = false;
        this.autoAttempts.clear();
        Job job = this.autoJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.autoJob = null;
        if (!enabled && this.automaticAttempt && !getConnected()) {
            disconnect("自动连接已关闭");
        }
        if (enabled) {
            startAutomaticConnection();
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MachineConnectionState$startAutomaticConnection$1 */
    /* JADX INFO: compiled from: MachineConnectionState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$startAutomaticConnection$1", m455f = "MachineConnectionState.kt", m456i = {0, 1}, m457l = {33, 44}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch"}, m460s = {"L$0", "L$0"})
    static final class C21401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C21401(Continuation<? super C21401> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21401 c21401 = MachineConnectionState.this.new C21401(continuation);
            c21401.L$0 = obj;
            return c21401;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0024  */
        /* JADX WARN: Code duplicated, block: B:13:0x002a  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008e, code lost:
        
            if (r11 == r1) goto L88;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x01e4 -> B:11:0x0024). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 490
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState.C21401.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAutomaticConnection() {
        Job job = this.autoJob;
        if ((job == null || !job.isActive()) && this.autoEnabled && this.foreground.getValue().booleanValue() && !this.closeRequested) {
            this.autoJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21401(null), 3, null);
        }
    }

    private final void setMotion(MotionController motionController) {
        this.motion.setValue(motionController);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MotionController getMotion() {
        return (MotionController) this.motion.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void enableMotion$app$default(MachineConnectionState machineConnectionState, MotionJobStore motionJobStore, MotionAuthority motionAuthority, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MachineConnectionState.enableMotion$lambda$0();
                }
            };
        }
        if ((i & 8) != 0) {
            function1 = new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        machineConnectionState.enableMotion$app(motionJobStore, motionAuthority, function0, function1);
    }

    static final MotionController.CompletionOptions enableMotion$lambda$0() {
        boolean z = false;
        return new MotionController.CompletionOptions(z, z, 3, null);
    }

    public final void enableMotion$app(MotionJobStore store, MotionAuthority authority, Function0<MotionController.CompletionOptions> completionOptions, Function0<Unit> playCompletionSound) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(completionOptions, "completionOptions");
        Intrinsics.checkNotNullParameter(playCompletionSound, "playCompletionSound");
        if (getMotion() != null) {
            return;
        }
        setMotion(new MotionController(this.scope, store, authority, new MachineConnectionState$enableMotion$3(this), this.sessionLog, completionOptions, playCompletionSound, this.coordinates, this.speedSettings, this.modeSettings));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPorts(List<UsbPortInfo> list) {
        this.ports.setValue(list);
    }

    public final List<UsbPortInfo> getPorts() {
        return (List) this.ports.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelected(UsbPortInfo usbPortInfo) {
        this.selected.setValue(usbPortInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final UsbPortInfo getSelected() {
        return (UsbPortInfo) this.selected.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatus(GrblStatus grblStatus) {
        this.status.setValue(grblStatus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GrblStatus getStatus() {
        return (GrblStatus) this.status.getValue();
    }

    private final void setFirmware(List<String> list) {
        this.firmware.setValue(list);
    }

    public final List<String> getFirmware() {
        return (List) this.firmware.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getConnectionBusy() {
        return ((Boolean) this.connectionBusy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConnectionBusy(boolean z) {
        this.connectionBusy.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAwaitingBluetoothPairing(boolean z) {
        this.awaitingBluetoothPairing.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getAwaitingBluetoothPairing() {
        return ((Boolean) this.awaitingBluetoothPairing.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setWaitingForForeground(boolean z) {
        this.waitingForForeground.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getWaitingForForeground() {
        return ((Boolean) this.waitingForForeground.getValue()).booleanValue();
    }

    public final boolean isForeground$app() {
        return this.foreground.getValue().booleanValue();
    }

    public final String getConnectionIdentity$app() {
        if (!getConnected()) {
            return null;
        }
        int i = this.generation;
        UsbPortInfo selected = getSelected();
        Intrinsics.checkNotNull(selected);
        return i + ":" + selected.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getInspectionReady() {
        return ((Boolean) this.inspectionReady.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInspectionReady(boolean z) {
        this.inspectionReady.setValue(Boolean.valueOf(z));
    }

    public final boolean retainBluetoothConnection$app(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!Intrinsics.areEqual(getConnectionIdentity$app(), key)) {
            return false;
        }
        UsbPortInfo selected = getSelected();
        if ((selected != null ? selected.getTransport() : null) != DeviceTransport.BLUETOOTH) {
            return false;
        }
        this.retainedBluetooth = key;
        return true;
    }

    public final void releaseBluetoothConnection$app(String key) {
        MotionController motion;
        MotionController motion2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(this.retainedBluetooth, key)) {
            this.retainedBluetooth = null;
            SessionLog sessionLog = this.sessionLog;
            if (sessionLog != null) {
                sessionLog.record("蓝牙保持", "连接保持服务已停止；保留现有连接，返回前台后重新建立保持服务");
            }
            if (this.foreground.getValue().booleanValue() || this.backgroundJobId != null || (motion = getMotion()) == null || !motion.getExecuting$app() || (motion2 = getMotion()) == null) {
                return;
            }
            MotionController.abort$default(motion2, "后台连接服务已停止，当前任务无法继续", false, false, 6, null);
        }
    }

    public final boolean retainForBackground$app(String jobId) {
        MotionController motion;
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        if (!getConnected()) {
            return false;
        }
        MotionController motion2 = getMotion();
        if (!Intrinsics.areEqual(motion2 != null ? motion2.getActiveJobId$app() : null, jobId) || (motion = getMotion()) == null || !motion.getCanRunInBackground()) {
            return false;
        }
        this.backgroundJobId = jobId;
        return true;
    }

    public final void releaseBackground$app(String jobId) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        if (Intrinsics.areEqual(this.backgroundJobId, jobId)) {
            this.backgroundJobId = null;
            if (this.foreground.getValue().booleanValue() || Intrinsics.areEqual(this.retainedBluetooth, getConnectionIdentity$app())) {
                return;
            }
            MotionController motion = getMotion();
            disconnect((motion == null || !motion.getBusy()) ? "后台任务已结束" : "后台服务已停止，任务中断");
        }
    }

    public final String getConnectionStatusLabel() {
        if (getConnected() && getConnectionBusy()) {
            return "连接状态：正在确认机器状态…";
        }
        if (getWaitingForForeground()) {
            return "连接状态：等待返回软件";
        }
        if (getAwaitingBluetoothPairing()) {
            return "连接状态：请确认系统配对";
        }
        return (!getConnected() || getConnectionBusy()) ? "连接状态：连接中…" : "连接状态：已连接";
    }

    public final boolean getBusy() {
        return getConnectionBusy() || getBoardBusy() || getAlarmBusy() || getModeBusy() || !getSearchingTransports().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setModeBusy(boolean z) {
        this.modeBusy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getModeBusy() {
        return ((Boolean) this.modeBusy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setModeMessage(String str) {
        this.modeMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getModeMessage() {
        return (String) this.modeMessage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setModeError(boolean z) {
        this.modeError.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getModeError() {
        return ((Boolean) this.modeError.getValue()).booleanValue();
    }

    public final void applyModeSettings$app(ModePreferences settings) {
        GrblReadGateway grblReadGateway;
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (!getConnected()) {
            setModeError(false);
            setModeMessage("已保存，设备操作时同步");
            return;
        }
        if (getBusy()) {
            return;
        }
        MotionController motion = getMotion();
        if ((motion == null || !motion.getBusy()) && (grblReadGateway = this.gateway) != null) {
            int i = this.generation;
            setModeBusy(true);
            setModeError(false);
            setModeMessage("正在同步主板…");
            this.modeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MachineConnectionState$applyModeSettings$1(this, grblReadGateway, settings, i, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlarmBusy(boolean z) {
        this.alarmBusy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getAlarmBusy() {
        return ((Boolean) this.alarmBusy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlarmMessage(String str) {
        this.alarmMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getAlarmMessage() {
        return (String) this.alarmMessage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlarmError(boolean z) {
        this.alarmError.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getAlarmError() {
        return ((Boolean) this.alarmError.getValue()).booleanValue();
    }

    public final boolean getCanUnlockAlarm() {
        MotionController motion;
        MotionController motion2;
        if (getConnected() && !getBusy() && (((motion = getMotion()) == null || !motion.getBusy()) && ((motion2 = getMotion()) == null || !motion2.getConfiguring()))) {
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"Idle", "Alarm"});
            GrblStatus status = getStatus();
            if (CollectionsKt.contains(listListOf, status != null ? status.getState() : null)) {
                GrblReadGateway grblReadGateway = this.gateway;
                if ((grblReadGateway != null ? grblReadGateway.getDialect() : null) == ControllerDialect.GRBL) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void unlockAlarm() {
        GrblReadGateway grblReadGateway;
        if (getCanUnlockAlarm() && (grblReadGateway = this.gateway) != null) {
            int i = this.generation;
            setAlarmBusy(true);
            setAlarmMessage(null);
            setAlarmError(false);
            SessionLog sessionLog = this.sessionLog;
            if (sessionLog != null) {
                sessionLog.record("解除警报", "点击解除警报");
            }
            this.alarmJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21421(grblReadGateway, i, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MachineConnectionState$unlockAlarm$1 */
    /* JADX INFO: compiled from: MachineConnectionState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$unlockAlarm$1", m455f = "MachineConnectionState.kt", m456i = {0, 1, 1}, m457l = {152, 157}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "current"}, m460s = {"L$0", "L$0", "L$1"})
    static final class C21421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GrblReadGateway $reader;
        final /* synthetic */ int $session;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21421(GrblReadGateway grblReadGateway, int i, Continuation<? super C21421> continuation) {
            super(2, continuation);
            this.$reader = grblReadGateway;
            this.$session = i;
        }

        static final String invokeSuspend$lambda$3(String str) {
            return str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21421 c21421 = MachineConnectionState.this.new C21421(this.$reader, this.$session, continuation);
            c21421.L$0 = obj;
            return c21421;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00b7 A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_LEAVE, TryCatch #1 {Exception -> 0x0036, blocks: (B:7:0x0020, B:32:0x00a2, B:34:0x00b7, B:39:0x00c3, B:41:0x00ce, B:47:0x00fd, B:48:0x0104, B:11:0x002f, B:23:0x0052, B:25:0x006e, B:27:0x0082, B:28:0x0088, B:49:0x0105, B:50:0x0111, B:18:0x003c, B:20:0x0044), top: B:82:0x0016, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00be  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:41:0x00ce A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_LEAVE, TryCatch #1 {Exception -> 0x0036, blocks: (B:7:0x0020, B:32:0x00a2, B:34:0x00b7, B:39:0x00c3, B:41:0x00ce, B:47:0x00fd, B:48:0x0104, B:11:0x002f, B:23:0x0052, B:25:0x006e, B:27:0x0082, B:28:0x0088, B:49:0x0105, B:50:0x0111, B:18:0x003c, B:20:0x0044), top: B:82:0x0016, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:47:0x00fd A[Catch: all -> 0x0033, Exception -> 0x0036, TRY_ENTER, TryCatch #1 {Exception -> 0x0036, blocks: (B:7:0x0020, B:32:0x00a2, B:34:0x00b7, B:39:0x00c3, B:41:0x00ce, B:47:0x00fd, B:48:0x0104, B:11:0x002f, B:23:0x0052, B:25:0x006e, B:27:0x0082, B:28:0x0088, B:49:0x0105, B:50:0x0111, B:18:0x003c, B:20:0x0044), top: B:82:0x0016, outer: #0 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objUnlockAlarm$default;
            Function0 function0;
            boolean zBooleanValue;
            String str;
            SessionLog sessionLog;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Job job = MachineConnectionState.this.poller;
                        if (job != null) {
                            this.L$0 = coroutineScope;
                            this.label = 1;
                            if (job.join(this) == coroutine_suspended) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        function0 = (Function0) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        objUnlockAlarm$default = obj;
                    }
                    zBooleanValue = ((Boolean) objUnlockAlarm$default).booleanValue();
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    MachineConnectionState machineConnectionState = MachineConnectionState.this;
                    if (zBooleanValue) {
                        str = "警报已解除";
                    } else {
                        str = "当前无警报";
                    }
                    machineConnectionState.setAlarmMessage(str);
                    sessionLog = MachineConnectionState.this.sessionLog;
                    if (sessionLog != null) {
                        sessionLog.record("解除警报", "警报已解除");
                    }
                    this.$reader.setOnStatus(null);
                    if (this.$session == MachineConnectionState.this.generation) {
                        MachineConnectionState.this.setAlarmBusy(false);
                        MachineConnectionState.this.alarmJob = null;
                        if (MachineConnectionState.this.getConnected()) {
                            MachineConnectionState.this.startPolling(this.$reader, this.$session);
                        }
                    }
                    return Unit.INSTANCE;
                    MachineConnectionState.this.poller = null;
                    final int i2 = this.$session;
                    final MachineConnectionState machineConnectionState2 = MachineConnectionState.this;
                    final GrblReadGateway grblReadGateway = this.$reader;
                    final Function0 function1 = new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$unlockAlarm$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(MachineConnectionState.C21421.invokeSuspend$lambda$0(i2, machineConnectionState2, grblReadGateway));
                        }
                    };
                    if (!((Boolean) function1.invoke()).booleanValue()) {
                        throw new IllegalStateException("设备连接已改变，请重新连接".toString());
                    }
                    GrblReadGateway grblReadGateway2 = this.$reader;
                    final MachineConnectionState machineConnectionState3 = MachineConnectionState.this;
                    grblReadGateway2.setOnStatus(new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$unlockAlarm$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return MachineConnectionState.C21421.invokeSuspend$lambda$2(function1, machineConnectionState3, (GrblStatus) obj2);
                        }
                    });
                    MotionController motion = MachineConnectionState.this.getMotion();
                    if (motion != null) {
                        motion.disconnected$app("手动解除警报，重新读取笔位后再操作");
                    }
                    this.L$0 = coroutineScope;
                    this.L$1 = function1;
                    this.label = 2;
                    objUnlockAlarm$default = GrblReadGateway.unlockAlarm$default(this.$reader, function1, 0L, this, 2, null);
                    if (objUnlockAlarm$default != coroutine_suspended) {
                        function0 = function1;
                        zBooleanValue = ((Boolean) objUnlockAlarm$default).booleanValue();
                        CoroutineScopeKt.ensureActive(coroutineScope);
                        if (((Boolean) function0.invoke()).booleanValue()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        MachineConnectionState machineConnectionState4 = MachineConnectionState.this;
                        if (zBooleanValue) {
                            str = "警报已解除";
                        } else {
                            str = "当前无警报";
                        }
                        machineConnectionState4.setAlarmMessage(str);
                        sessionLog = MachineConnectionState.this.sessionLog;
                        if (sessionLog != null) {
                            sessionLog.record("解除警报", "警报已解除");
                        }
                        this.$reader.setOnStatus(null);
                        if (this.$session == MachineConnectionState.this.generation) {
                            MachineConnectionState.this.setAlarmBusy(false);
                            MachineConnectionState.this.alarmJob = null;
                            if (MachineConnectionState.this.getConnected()) {
                                MachineConnectionState.this.startPolling(this.$reader, this.$session);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    if (!(e instanceof CancellationException)) {
                        if (this.$session == MachineConnectionState.this.generation) {
                            String message = e.getMessage();
                            if (message == null) {
                                message = "设备异常";
                            }
                            final String str2 = "解除未完成：" + message;
                            SessionLog sessionLog2 = MachineConnectionState.this.sessionLog;
                            if (sessionLog2 != null) {
                                sessionLog2.record("解除警报", "解除警报失败");
                            }
                            SessionLog sessionLog3 = MachineConnectionState.this.sessionLog;
                            if (sessionLog3 != null) {
                                sessionLog3.recordDiagnostic$app("解除警报异常", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$unlockAlarm$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MachineConnectionState.C21421.invokeSuspend$lambda$3(str2);
                                    }
                                });
                            }
                            if (e instanceof IOException) {
                                MachineConnectionState.this.disconnect(str2);
                            }
                            MachineConnectionState.this.setAlarmError(true);
                            MachineConnectionState.this.setAlarmMessage(str2);
                        }
                        this.$reader.setOnStatus(null);
                        if (this.$session == MachineConnectionState.this.generation) {
                            MachineConnectionState.this.setAlarmBusy(false);
                            MachineConnectionState.this.alarmJob = null;
                            if (MachineConnectionState.this.getConnected()) {
                            }
                        }
                    } else {
                        throw e;
                    }
                }
            } catch (Throwable th) {
                this.$reader.setOnStatus(null);
                if (this.$session == MachineConnectionState.this.generation) {
                    MachineConnectionState.this.setAlarmBusy(false);
                    MachineConnectionState.this.alarmJob = null;
                    if (MachineConnectionState.this.getConnected()) {
                        MachineConnectionState.this.startPolling(this.$reader, this.$session);
                    }
                }
                throw th;
            }
        }

        static final boolean invokeSuspend$lambda$0(int i, MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway) {
            return i == machineConnectionState.generation && machineConnectionState.gateway == grblReadGateway && machineConnectionState.getConnected();
        }

        static final Unit invokeSuspend$lambda$2(Function0 function0, MachineConnectionState machineConnectionState, GrblStatus grblStatus) {
            if (((Boolean) function0.invoke()).booleanValue()) {
                machineConnectionState.setStatus(grblStatus);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBoardBusy(boolean z) {
        this.boardBusy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBoardBusy() {
        return ((Boolean) this.boardBusy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBoardParameters(List<BoardParameter> list) {
        this.boardParameters.setValue(list);
    }

    public final List<BoardParameter> getBoardParameters() {
        return (List) this.boardParameters.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBoardMessage(String str) {
        this.boardMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getBoardMessage() {
        return (String) this.boardMessage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBoardError(boolean z) {
        this.boardError.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBoardError() {
        return ((Boolean) this.boardError.getValue()).booleanValue();
    }

    public final boolean getCanReadBoardParameters() {
        if (!getConnected() || getBusy()) {
            return false;
        }
        MotionController motion = getMotion();
        if (motion != null && motion.getBusy()) {
            return false;
        }
        MotionController motion2 = getMotion();
        return motion2 == null || !motion2.getConfiguring();
    }

    public final boolean getCanSaveBoardParameters() {
        MotionController motion;
        if (!getCanReadBoardParameters()) {
            return false;
        }
        MotionController motion2 = getMotion();
        return motion2 == null || !motion2.getManualMode() || ((motion = getMotion()) != null && motion.getManualPenRaised());
    }

    public final void readBoardParameters() {
        operateBoardParameters(null);
    }

    public final void saveBoardParameters(Map<Integer, String> edited) {
        Intrinsics.checkNotNullParameter(edited, "edited");
        operateBoardParameters(MapsKt.toMap(edited));
    }

    private final void operateBoardParameters(final Map<Integer, String> edited) {
        GrblReadGateway grblReadGateway;
        String str;
        if (getCanReadBoardParameters()) {
            if (edited != null && !getCanSaveBoardParameters()) {
                setBoardError(true);
                setBoardMessage("请先抬笔，再保存主板参数");
                return;
            }
            if ((edited == null || !getBoardParameters().isEmpty()) && (grblReadGateway = this.gateway) != null) {
                int i = this.generation;
                List list = CollectionsKt.toList(getBoardParameters());
                setBoardBusy(true);
                setBoardError(false);
                setBoardMessage(edited == null ? "读取中…" : "保存中…");
                if (edited == null) {
                    setBoardParameters(CollectionsKt.emptyList());
                }
                SessionLog sessionLog = this.sessionLog;
                if (sessionLog != null) {
                    if (edited == null) {
                        str = "读取参数";
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            BoardParameter boardParameter = (BoardParameter) obj;
                            BoardParameter.Companion companion = BoardParameter.INSTANCE;
                            String value = edited.get(Integer.valueOf(boardParameter.getNumber()));
                            if (value == null) {
                                value = boardParameter.getValue();
                            }
                            if (!companion.sameValue(value, boardParameter.getValue())) {
                                arrayList.add(obj);
                            }
                        }
                        str = "保存修改：" + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return MachineConnectionState.operateBoardParameters$lambda$3(edited, (BoardParameter) obj2);
                            }
                        }, 31, null);
                    }
                    sessionLog.record("主板参数", str);
                }
                this.boardJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21363(grblReadGateway, edited, list, i, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MachineConnectionState$operateBoardParameters$3 */
    /* JADX INFO: compiled from: MachineConnectionState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$operateBoardParameters$3", m455f = "MachineConnectionState.kt", m456i = {0, 1, 1, 2, 2}, m457l = {201, 206, 206}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "current", "$this$launch", "current"}, m460s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
    static final class C21363 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<Integer, String> $edited;
        final /* synthetic */ List<BoardParameter> $original;
        final /* synthetic */ GrblReadGateway $reader;
        final /* synthetic */ int $session;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21363(GrblReadGateway grblReadGateway, Map<Integer, String> map, List<BoardParameter> list, int i, Continuation<? super C21363> continuation) {
            super(2, continuation);
            this.$reader = grblReadGateway;
            this.$edited = map;
            this.$original = list;
            this.$session = i;
        }

        static final String invokeSuspend$lambda$3(String str) {
            return str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21363 c21363 = MachineConnectionState.this.new C21363(this.$reader, this.$edited, this.$original, this.$session, continuation);
            c21363.L$0 = obj;
            return c21363;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21363) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00d2 A[Catch: all -> 0x003b, Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x0021, B:45:0x00c1, B:46:0x00c3, B:48:0x00d2, B:50:0x00dd, B:52:0x00f8, B:54:0x0103, B:60:0x013b, B:61:0x0142, B:13:0x0032, B:40:0x00ab, B:14:0x0037, B:26:0x005a, B:28:0x0076, B:30:0x0086, B:32:0x008e, B:33:0x0094, B:36:0x009a, B:41:0x00ae, B:62:0x0143, B:63:0x014f, B:21:0x0044, B:23:0x004c), top: B:99:0x0015, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x00dd A[Catch: all -> 0x003b, Exception -> 0x003e, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x0021, B:45:0x00c1, B:46:0x00c3, B:48:0x00d2, B:50:0x00dd, B:52:0x00f8, B:54:0x0103, B:60:0x013b, B:61:0x0142, B:13:0x0032, B:40:0x00ab, B:14:0x0037, B:26:0x005a, B:28:0x0076, B:30:0x0086, B:32:0x008e, B:33:0x0094, B:36:0x009a, B:41:0x00ae, B:62:0x0143, B:63:0x014f, B:21:0x0044, B:23:0x004c), top: B:99:0x0015, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:54:0x0103 A[Catch: all -> 0x003b, Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x0021, B:45:0x00c1, B:46:0x00c3, B:48:0x00d2, B:50:0x00dd, B:52:0x00f8, B:54:0x0103, B:60:0x013b, B:61:0x0142, B:13:0x0032, B:40:0x00ab, B:14:0x0037, B:26:0x005a, B:28:0x0076, B:30:0x0086, B:32:0x008e, B:33:0x0094, B:36:0x009a, B:41:0x00ae, B:62:0x0143, B:63:0x014f, B:21:0x0044, B:23:0x004c), top: B:99:0x0015, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x011e  */
        /* JADX WARN: Code duplicated, block: B:59:0x0130  */
        /* JADX WARN: Code duplicated, block: B:60:0x013b A[Catch: all -> 0x003b, Exception -> 0x003e, TRY_ENTER, TryCatch #0 {Exception -> 0x003e, blocks: (B:8:0x0021, B:45:0x00c1, B:46:0x00c3, B:48:0x00d2, B:50:0x00dd, B:52:0x00f8, B:54:0x0103, B:60:0x013b, B:61:0x0142, B:13:0x0032, B:40:0x00ab, B:14:0x0037, B:26:0x005a, B:28:0x0076, B:30:0x0086, B:32:0x008e, B:33:0x0094, B:36:0x009a, B:41:0x00ae, B:62:0x0143, B:63:0x014f, B:21:0x0044, B:23:0x004c), top: B:99:0x0015, outer: #1 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Function0<Boolean> function0;
            MotionController motion;
            List list;
            String str;
            SessionLog sessionLog;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Job job = MachineConnectionState.this.poller;
                        if (job != null) {
                            this.L$0 = coroutineScope;
                            this.label = 1;
                            if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            function0 = (Function0) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            list = (List) obj;
                            CoroutineScopeKt.ensureActive(coroutineScope);
                            if (function0.invoke().booleanValue()) {
                                MachineConnectionState.this.setBoardParameters(list);
                                MachineConnectionState machineConnectionState = MachineConnectionState.this;
                                if (this.$edited == null) {
                                    str = "已读取 " + list.size() + " 项";
                                } else {
                                    str = "已保存并核对";
                                }
                                machineConnectionState.setBoardMessage(str);
                                sessionLog = MachineConnectionState.this.sessionLog;
                                if (sessionLog != null) {
                                    String boardMessage = MachineConnectionState.this.getBoardMessage();
                                    Intrinsics.checkNotNull(boardMessage);
                                    sessionLog.record("主板参数", boardMessage);
                                }
                                this.$reader.setOnStatus(null);
                                if (this.$session == MachineConnectionState.this.generation) {
                                    MachineConnectionState.this.setBoardBusy(false);
                                    MachineConnectionState.this.boardJob = null;
                                    if (MachineConnectionState.this.getConnected()) {
                                        MachineConnectionState.this.startPolling(this.$reader, this.$session);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        function0 = (Function0) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        list = (List) obj;
                        CoroutineScopeKt.ensureActive(coroutineScope);
                        if (function0.invoke().booleanValue()) {
                            MachineConnectionState.this.setBoardParameters(list);
                            MachineConnectionState machineConnectionState2 = MachineConnectionState.this;
                            if (this.$edited == null) {
                                str = "已读取 " + list.size() + " 项";
                            } else {
                                str = "已保存并核对";
                            }
                            machineConnectionState2.setBoardMessage(str);
                            sessionLog = MachineConnectionState.this.sessionLog;
                            if (sessionLog != null) {
                                String boardMessage2 = MachineConnectionState.this.getBoardMessage();
                                Intrinsics.checkNotNull(boardMessage2);
                                sessionLog.record("主板参数", boardMessage2);
                            }
                            this.$reader.setOnStatus(null);
                            if (this.$session == MachineConnectionState.this.generation) {
                                MachineConnectionState.this.setBoardBusy(false);
                                MachineConnectionState.this.boardJob = null;
                                if (MachineConnectionState.this.getConnected()) {
                                    MachineConnectionState.this.startPolling(this.$reader, this.$session);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("Check failed.");
                    }
                    ResultKt.throwOnFailure(obj);
                    MachineConnectionState.this.poller = null;
                    final int i2 = this.$session;
                    final MachineConnectionState machineConnectionState3 = MachineConnectionState.this;
                    final GrblReadGateway grblReadGateway = this.$reader;
                    final Function0<Boolean> function1 = new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$operateBoardParameters$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(MachineConnectionState.C21363.invokeSuspend$lambda$0(i2, machineConnectionState3, grblReadGateway));
                        }
                    };
                    if (!function1.invoke().booleanValue()) {
                        throw new IllegalStateException("设备连接已改变，请重新读取参数".toString());
                    }
                    GrblReadGateway grblReadGateway2 = this.$reader;
                    final MachineConnectionState machineConnectionState4 = MachineConnectionState.this;
                    grblReadGateway2.setOnStatus(new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$operateBoardParameters$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return MachineConnectionState.C21363.invokeSuspend$lambda$2(function1, machineConnectionState4, (GrblStatus) obj2);
                        }
                    });
                    if (this.$edited != null && (motion = MachineConnectionState.this.getMotion()) != null) {
                        motion.disconnected$app("主板参数更新，原手动设置失效");
                    }
                    Map<Integer, String> map = this.$edited;
                    GrblReadGateway grblReadGateway3 = this.$reader;
                    if (map == null) {
                        this.L$0 = coroutineScope;
                        this.L$1 = function1;
                        this.label = 2;
                        obj = grblReadGateway3.readBoardSettings(function1, this);
                        if (obj != coroutine_suspended) {
                            function0 = function1;
                            list = (List) obj;
                            CoroutineScopeKt.ensureActive(coroutineScope);
                            if (function0.invoke().booleanValue()) {
                                MachineConnectionState.this.setBoardParameters(list);
                                MachineConnectionState machineConnectionState5 = MachineConnectionState.this;
                                if (this.$edited == null) {
                                    str = "已读取 " + list.size() + " 项";
                                } else {
                                    str = "已保存并核对";
                                }
                                machineConnectionState5.setBoardMessage(str);
                                sessionLog = MachineConnectionState.this.sessionLog;
                                if (sessionLog != null) {
                                    String boardMessage3 = MachineConnectionState.this.getBoardMessage();
                                    Intrinsics.checkNotNull(boardMessage3);
                                    sessionLog.record("主板参数", boardMessage3);
                                }
                                this.$reader.setOnStatus(null);
                                if (this.$session == MachineConnectionState.this.generation) {
                                    MachineConnectionState.this.setBoardBusy(false);
                                    MachineConnectionState.this.boardJob = null;
                                    if (MachineConnectionState.this.getConnected()) {
                                        MachineConnectionState.this.startPolling(this.$reader, this.$session);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                    } else {
                        this.L$0 = coroutineScope;
                        this.L$1 = function1;
                        this.label = 3;
                        obj = grblReadGateway3.saveBoardSettings(this.$original, map, function1, this);
                        if (obj != coroutine_suspended) {
                            function0 = function1;
                            list = (List) obj;
                            CoroutineScopeKt.ensureActive(coroutineScope);
                            if (function0.invoke().booleanValue()) {
                                MachineConnectionState.this.setBoardParameters(list);
                                MachineConnectionState machineConnectionState6 = MachineConnectionState.this;
                                if (this.$edited == null) {
                                    str = "已读取 " + list.size() + " 项";
                                } else {
                                    str = "已保存并核对";
                                }
                                machineConnectionState6.setBoardMessage(str);
                                sessionLog = MachineConnectionState.this.sessionLog;
                                if (sessionLog != null) {
                                    String boardMessage4 = MachineConnectionState.this.getBoardMessage();
                                    Intrinsics.checkNotNull(boardMessage4);
                                    sessionLog.record("主板参数", boardMessage4);
                                }
                                this.$reader.setOnStatus(null);
                                if (this.$session == MachineConnectionState.this.generation) {
                                    MachineConnectionState.this.setBoardBusy(false);
                                    MachineConnectionState.this.boardJob = null;
                                    if (MachineConnectionState.this.getConnected()) {
                                        MachineConnectionState.this.startPolling(this.$reader, this.$session);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e) {
                    if (!(e instanceof CancellationException)) {
                        if (this.$session == MachineConnectionState.this.generation) {
                            String str2 = this.$edited == null ? "读取失败" : "保存未完成，请重新读取核对";
                            String message = e.getMessage();
                            if (message == null) {
                                message = "设备异常";
                            }
                            final String str3 = str2 + "：" + message;
                            SessionLog sessionLog2 = MachineConnectionState.this.sessionLog;
                            if (sessionLog2 != null) {
                                sessionLog2.record("主板参数", "主板参数操作失败");
                            }
                            SessionLog sessionLog3 = MachineConnectionState.this.sessionLog;
                            if (sessionLog3 != null) {
                                sessionLog3.recordDiagnostic$app("主板参数异常", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$operateBoardParameters$3$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MachineConnectionState.C21363.invokeSuspend$lambda$3(str3);
                                    }
                                });
                            }
                            MachineConnectionState.this.setBoardParameters(CollectionsKt.emptyList());
                            if (e instanceof IOException) {
                                MachineConnectionState.this.disconnect(str3);
                            }
                            MachineConnectionState.this.setBoardError(true);
                            MachineConnectionState.this.setBoardMessage(str3);
                        }
                        this.$reader.setOnStatus(null);
                        if (this.$session == MachineConnectionState.this.generation) {
                            MachineConnectionState.this.setBoardBusy(false);
                            MachineConnectionState.this.boardJob = null;
                            if (MachineConnectionState.this.getConnected()) {
                            }
                        }
                    } else {
                        throw e;
                    }
                }
            } catch (Throwable th) {
                this.$reader.setOnStatus(null);
                if (this.$session == MachineConnectionState.this.generation) {
                    MachineConnectionState.this.setBoardBusy(false);
                    MachineConnectionState.this.boardJob = null;
                    if (MachineConnectionState.this.getConnected()) {
                        MachineConnectionState.this.startPolling(this.$reader, this.$session);
                    }
                }
                throw th;
            }
        }

        static final boolean invokeSuspend$lambda$0(int i, MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway) {
            return i == machineConnectionState.generation && machineConnectionState.gateway == grblReadGateway && machineConnectionState.getConnected();
        }

        static final Unit invokeSuspend$lambda$2(Function0 function0, MachineConnectionState machineConnectionState, GrblStatus grblStatus) {
            if (((Boolean) function0.invoke()).booleanValue()) {
                machineConnectionState.setStatus(grblStatus);
            }
            return Unit.INSTANCE;
        }
    }

    static final CharSequence operateBoardParameters$lambda$3(Map map, BoardParameter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + it.getValue() + " → " + map.get(Integer.valueOf(it.getNumber()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSearchedTransports(Set<? extends DeviceTransport> set) {
        this.searchedTransports.setValue(set);
    }

    public final Set<DeviceTransport> getSearchedTransports() {
        return (Set) this.searchedTransports.getValue();
    }

    public final boolean getSearched() {
        return getSearchedTransports().contains(DeviceTransport.USB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSearchingTransports(Set<? extends DeviceTransport> set) {
        this.searchingTransports.setValue(set);
    }

    public final Set<DeviceTransport> getSearchingTransports() {
        return (Set) this.searchingTransports.getValue();
    }

    public final DeviceTransport getSearchingTransport() {
        return (DeviceTransport) CollectionsKt.singleOrNull(getSearchingTransports());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setErrorTransport(DeviceTransport deviceTransport) {
        this.errorTransport.setValue(deviceTransport);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DeviceTransport getErrorTransport() {
        return (DeviceTransport) this.errorTransport.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setError(String str) {
        this.error.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getError() {
        return (String) this.error.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMessage(String str) {
        this.message.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMessage() {
        return (String) this.message.getValue();
    }

    public final boolean getHostSupported() {
        return this.backend.getHostSupported();
    }

    public final boolean getBluetoothSupported() {
        return this.backend.getBluetoothSupported();
    }

    public final boolean getBluetoothEnabled() {
        return this.backend.getBluetoothEnabled();
    }

    public final boolean getConnected() {
        return (getSelected() == null || getStatus() == null || this.gateway == null) ? false : true;
    }

    public final String getProtocolLabel() {
        ControllerDialect dialect;
        String label;
        GrblReadGateway grblReadGateway = this.gateway;
        return (grblReadGateway == null || (dialect = grblReadGateway.getDialect()) == null || (label = dialect.getLabel()) == null) ? "GRBL" : label;
    }

    public final boolean getProtocolSupportsRealtimeControl() {
        ControllerDialect dialect;
        GrblReadGateway grblReadGateway = this.gateway;
        if (grblReadGateway == null || (dialect = grblReadGateway.getDialect()) == null) {
            return true;
        }
        return dialect.getSupportsRealtimeControl();
    }

    public final String getAuthorizationMessage() {
        return getMotion() == null ? "真实运动未开放：请先配置机器控制。USB访问许可或登录成功均不能代替任务校验。" : "正式操作需登录并校验完整任务；固定内容试写仅支持笔。激光加工需GRBL控制器，停止或断线后不自动续写。";
    }

    static final Unit _init_$lambda$4(MachineConnectionState machineConnectionState, int i) {
        BuildersKt__Builders_commonKt.launch$default(machineConnectionState.scope, null, null, new MachineConnectionState$1$1(machineConnectionState, i, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void search$default(MachineConnectionState machineConnectionState, DeviceTransport deviceTransport, int i, Object obj) {
        if ((i & 1) != 0) {
            deviceTransport = DeviceTransport.USB;
        }
        machineConnectionState.search(deviceTransport);
    }

    public final void search(DeviceTransport transport) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        startSearch(SetsKt.setOf(transport));
    }

    public static /* synthetic */ void searchAll$default(MachineConnectionState machineConnectionState, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        machineConnectionState.searchAll(z);
    }

    public final void searchAll(boolean includeBluetooth) {
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        setCreateSetBuilder.add(DeviceTransport.USB);
        if (includeBluetooth && this.backend.getBluetoothSupported()) {
            setCreateSetBuilder.add(DeviceTransport.BLUETOOTH);
        }
        Set<? extends DeviceTransport> setBuild = SetsKt.build(setCreateSetBuilder);
        if (getConnected() || getConnectionBusy()) {
            return;
        }
        setPorts(CollectionsKt.emptyList());
        setSearchedTransports(SetsKt.emptySet());
        startSearch(setBuild);
    }

    public final void continueBluetoothSearch() {
        if (getConnected() || getConnectionBusy() || !getBluetoothSupported() || getSearchingTransports().contains(DeviceTransport.BLUETOOTH)) {
            return;
        }
        launchSearches(SetsKt.setOf(DeviceTransport.BLUETOOTH), this.searchGeneration);
    }

    private final void startSearch(Set<? extends DeviceTransport> transports) {
        if (getConnected() || getConnectionBusy() || transports.isEmpty()) {
            return;
        }
        cancelSearch();
        this.searchGeneration++;
        int i = this.searchGeneration;
        setError(null);
        setErrorTransport(null);
        launchSearches(transports, i);
    }

    private final void launchSearches(Set<? extends DeviceTransport> transports, int session) {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("设备搜索", "开始搜索" + CollectionsKt.joinToString$default(transports, null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MachineConnectionState.launchSearches$lambda$6((DeviceTransport) obj);
                }
            }, 31, null));
        }
        replacePortsForSearch(transports);
        Set<? extends DeviceTransport> set = transports;
        setSearchingTransports(SetsKt.plus((Set) getSearchingTransports(), (Iterable) set));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (DeviceTransport deviceTransport : set) {
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.LAZY, new MachineConnectionState$launchSearches$jobs$1$job$1(this, deviceTransport, session, null), 1, null);
            this.searchJobs.put(deviceTransport, jobLaunch$default);
            arrayList.add(jobLaunch$default);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Job) it.next()).start();
        }
    }

    static final CharSequence launchSearches$lambda$6(DeviceTransport it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void replacePorts(DeviceTransport transport, List<UsbPortInfo> found) {
        List<UsbPortInfo> ports = getPorts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : ports) {
            if (((UsbPortInfo) obj).getTransport() != transport) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : found) {
            if (((UsbPortInfo) obj2).getTransport() == transport) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (hashSet.add(((UsbPortInfo) obj3).getId())) {
                arrayList4.add(obj3);
            }
        }
        setPorts(CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4));
    }

    private final void replacePortsForSearch(Set<? extends DeviceTransport> transports) {
        List<UsbPortInfo> ports = getPorts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : ports) {
            if (!transports.contains(((UsbPortInfo) obj).getTransport())) {
                arrayList.add(obj);
            }
        }
        setPorts(arrayList);
        setSearchedTransports(SetsKt.minus((Set) getSearchedTransports(), (Iterable) transports));
    }

    public final void reportConnectionError(DeviceTransport transport, String reason) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(reason, "reason");
        setErrorTransport(transport);
        setError(reason);
    }

    public final void onForegroundChanged(boolean isForeground) {
        MotionController motion;
        MotionController motion2;
        MotionController motion3;
        MotionController motion4;
        UsbPortInfo usbPortInfo;
        MotionController motion5;
        MotionController motion6;
        boolean zBooleanValue = this.foreground.getValue().booleanValue();
        this.foreground.setValue(Boolean.valueOf(isForeground));
        if (isForeground) {
            if (!zBooleanValue) {
                this.autoSuppressed = false;
                this.autoAttempts.clear();
            }
            if (!zBooleanValue && getConnected() && !getBusy()) {
                UsbPortInfo selected = getSelected();
                if ((selected != null ? selected.getTransport() : null) == DeviceTransport.BLUETOOTH && (((motion5 = getMotion()) == null || !motion5.getBusy()) && ((motion6 = getMotion()) == null || !motion6.getConfiguring()))) {
                    confirmRetainedConnection();
                    return;
                }
            }
            if (!zBooleanValue && !getConnected() && !getBusy() && (usbPortInfo = this.resumeBluetoothPort) != null) {
                this.resumeBluetoothPort = null;
                connectPort(usbPortInfo, true);
                return;
            } else {
                startAutomaticConnection();
                return;
            }
        }
        Job job = this.autoJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.autoJob = null;
        String str = this.backgroundJobId;
        if (str != null) {
            MotionController motion7 = getMotion();
            if (Intrinsics.areEqual(str, motion7 != null ? motion7.getActiveJobId$app() : null) && (motion4 = getMotion()) != null && motion4.getBusy()) {
                SessionLog sessionLog = this.sessionLog;
                if (sessionLog != null) {
                    sessionLog.record("后台运行", "离开前台，继续当前书写任务");
                    return;
                }
                return;
            }
        }
        if (getConnected()) {
            UsbPortInfo selected2 = getSelected();
            if ((selected2 != null ? selected2.getTransport() : null) == DeviceTransport.BLUETOOTH && ((motion2 = getMotion()) == null || !motion2.getExecuting$app() || (Intrinsics.areEqual(this.retainedBluetooth, getConnectionIdentity$app()) && (motion3 = getMotion()) != null && motion3.getCanKeepRunningInBackground$app()))) {
                this.resumeBluetoothPort = getSelected();
                SessionLog sessionLog2 = this.sessionLog;
                if (sessionLog2 != null) {
                    MotionController motion8 = getMotion();
                    sessionLog2.record("蓝牙保持", (motion8 == null || !motion8.getExecuting$app()) ? "离开前台，保留蓝牙；返回后重新确认状态" : "离开前台，保留蓝牙并继续当前任务");
                    return;
                }
                return;
            }
        }
        if (getAwaitingBluetoothPairing() && getConnectionBusy() && !getConnected() && ((motion = getMotion()) == null || !motion.getBusy())) {
            SessionLog sessionLog3 = this.sessionLog;
            if (sessionLog3 != null) {
                sessionLog3.record("蓝牙配对", "系统配对期间离开前台，保留配对请求；返回软件后继续连接");
                return;
            }
            return;
        }
        disconnect("APP已离开前台：任务中断并请求停止，需重新连接核对坐标；请确认机器实际停稳");
    }

    public final void cancelSearch() {
        if (getSearchingTransports().isEmpty()) {
            return;
        }
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("设备搜索", "取消" + CollectionsKt.joinToString$default(getSearchingTransports(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MachineConnectionState.cancelSearch$lambda$14((DeviceTransport) obj);
                }
            }, 31, null) + "搜索");
        }
        this.searchGeneration++;
        Iterator<T> it = this.searchJobs.values().iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
        }
        this.searchJobs.clear();
        setSearchingTransports(SetsKt.emptySet());
        setMessage("已取消搜索");
    }

    static final CharSequence cancelSearch$lambda$14(DeviceTransport it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }

    public final void connect(UsbPortInfo port) {
        Intrinsics.checkNotNullParameter(port, "port");
        connectPort(port, false);
    }

    private final void confirmRetainedConnection() {
        UsbPortInfo selected;
        GrblReadGateway grblReadGateway = this.gateway;
        if (grblReadGateway == null || (selected = getSelected()) == null) {
            return;
        }
        int i = this.generation;
        setConnectionBusy(true);
        setInspectionReady(false);
        this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21291(grblReadGateway, i, selected, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MachineConnectionState$confirmRetainedConnection$1 */
    /* JADX INFO: compiled from: MachineConnectionState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$confirmRetainedConnection$1", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {370, 372}, m458m = "invokeSuspend", m459n = {}, m460s = {})
    static final class C21291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UsbPortInfo $port;
        final /* synthetic */ GrblReadGateway $reader;
        final /* synthetic */ int $session;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21291(GrblReadGateway grblReadGateway, int i, UsbPortInfo usbPortInfo, Continuation<? super C21291> continuation) {
            super(2, continuation);
            this.$reader = grblReadGateway;
            this.$session = i;
            this.$port = usbPortInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MachineConnectionState.this.new C21291(this.$reader, this.$session, this.$port, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
        
            if (r7.this$0.inspectConnection(r7.$reader, r7.$session, r7) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 305
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState.C21291.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final String invokeSuspend$lambda$0(MachineConnectionState machineConnectionState) {
            GrblStatus status = machineConnectionState.getStatus();
            return "返回前台，机器状态已确认：" + (status != null ? status.getRaw() : null);
        }

        static final String invokeSuspend$lambda$1(Exception exc, GrblReadGateway grblReadGateway) {
            return "返回前台确认失败：" + exc.getMessage() + "；" + GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0258  */
    /* JADX WARN: Code duplicated, block: B:104:0x025c  */
    /* JADX WARN: Code duplicated, block: B:108:0x028d  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:132:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2 A[Catch: ControllerReplyException -> 0x0232, TRY_LEAVE, TryCatch #8 {ControllerReplyException -> 0x0232, blocks: (B:64:0x01ae, B:66:0x01c2), top: B:158:0x01ae }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fa A[Catch: ControllerReplyException -> 0x022f, TryCatch #0 {ControllerReplyException -> 0x022f, blocks: (B:76:0x01f4, B:78:0x01fa, B:80:0x0200, B:82:0x0203, B:85:0x0220, B:86:0x0225, B:87:0x022e), top: B:143:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0200 A[Catch: ControllerReplyException -> 0x022f, TryCatch #0 {ControllerReplyException -> 0x022f, blocks: (B:76:0x01f4, B:78:0x01fa, B:80:0x0200, B:82:0x0203, B:85:0x0220, B:86:0x0225, B:87:0x022e), top: B:143:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0203 A[Catch: ControllerReplyException -> 0x022f, TryCatch #0 {ControllerReplyException -> 0x022f, blocks: (B:76:0x01f4, B:78:0x01fa, B:80:0x0200, B:82:0x0203, B:85:0x0220, B:86:0x0225, B:87:0x022e), top: B:143:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x021d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0225 A[Catch: ControllerReplyException -> 0x022f, TryCatch #0 {ControllerReplyException -> 0x022f, blocks: (B:76:0x01f4, B:78:0x01fa, B:80:0x0200, B:82:0x0203, B:85:0x0220, B:86:0x0225, B:87:0x022e), top: B:143:0x01f4 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, com.example.xie.workbench.machine.GrblStatus] */
    /* JADX WARN: Type inference failed for: r0v51, types: [T, com.example.xie.workbench.machine.GrblStatus] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r3v17, types: [com.example.xie.workbench.machine.GrblReadGateway, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v21, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.example.xie.workbench.machine.GrblStatus] */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v27, types: [com.example.xie.workbench.machine.GrblReadGateway] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [com.example.xie.workbench.machine.GrblReadGateway, java.lang.Object] */
    public final Object inspectConnection(GrblReadGateway grblReadGateway, int i, Continuation<? super Unit> continuation) throws ControllerReplyException {
        C21341 c21341;
        int i2;
        int i3;
        boolean z;
        char c;
        Object objQuery$default;
        GrblReadGateway grblReadGateway2;
        String str;
        Ref.ObjectRef objectRef;
        MachineConnectionState machineConnectionState;
        GrblReadGateway grblReadGateway3;
        String str2;
        Ref.ObjectRef objectRef2;
        String str3;
        Ref.ObjectRef objectRef3;
        char c2;
        ?? r9;
        String str4;
        char c3;
        String str5;
        ?? r3;
        List list;
        ?? r8;
        GrblReadGateway.Query query;
        ?? r10;
        int i4;
        Ref.ObjectRef objectRef4;
        final ?? r4;
        SessionLog sessionLog;
        Object objQuery$default2;
        ControllerReplyException controllerReplyException;
        int i5;
        Ref.ObjectRef objectRef5;
        Ref.ObjectRef objectRef6;
        ?? status;
        String idleBlockReason;
        ?? r5;
        ?? status2;
        String idleBlockReason2;
        if (continuation instanceof C21341) {
            c21341 = (C21341) continuation;
            if ((c21341.label & Integer.MIN_VALUE) != 0) {
                c21341.label -= Integer.MIN_VALUE;
            } else {
                c21341 = new C21341(continuation);
            }
        } else {
            c21341 = new C21341(continuation);
        }
        C21341 c21342 = c21341;
        Object objQuery$default3 = c21342.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c21342.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(objQuery$default3);
            setInspectionReady(false);
            this.inspectionRejected = false;
            i2 = 2;
            GrblReadGateway.Query query2 = GrblReadGateway.Query.STATUS;
            c21342.L$0 = grblReadGateway;
            i3 = i;
            c21342.I$0 = i3;
            c21342.label = 1;
            z = true;
            c = 0;
            objQuery$default = GrblReadGateway.query$default(grblReadGateway, query2, 0L, c21342, 2, null);
            if (objQuery$default != coroutine_suspended) {
                grblReadGateway2 = grblReadGateway;
            }
            return coroutine_suspended;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                int i7 = c21342.I$0;
                machineConnectionState = (MachineConnectionState) c21342.L$3;
                Ref.ObjectRef objectRef7 = (Ref.ObjectRef) c21342.L$2;
                String str6 = (String) c21342.L$1;
                GrblReadGateway grblReadGateway4 = (GrblReadGateway) c21342.L$0;
                try {
                    ResultKt.throwOnFailure(objQuery$default3);
                    c2 = 0;
                    z = true;
                    objectRef2 = objectRef7;
                    grblReadGateway3 = grblReadGateway4;
                    i3 = i7;
                    str2 = str6;
                    try {
                        machineConnectionState.setFirmware((List) objQuery$default3);
                        GrblReadGateway.Query query3 = GrblReadGateway.Query.SETTINGS;
                        c21342.L$0 = grblReadGateway3;
                        c21342.L$1 = str2;
                        c21342.L$2 = objectRef2;
                        c21342.L$3 = null;
                        c21342.I$0 = i3;
                        c21342.label = 3;
                        str = str2;
                        objectRef = objectRef2;
                        grblReadGateway2 = grblReadGateway3;
                        objQuery$default3 = GrblReadGateway.query$default(grblReadGateway2, query3, 0L, c21342, 2, null);
                        if (objQuery$default3 != coroutine_suspended) {
                            r9 = grblReadGateway2;
                            str4 = str;
                            objectRef3 = objectRef;
                            c3 = c2;
                            list = (List) objQuery$default3;
                            r9.readLimitConfiguration(list);
                            r9.configureStatusReporting(getFirmware(), list, c3);
                            if (getMotion() != null) {
                                query = GrblReadGateway.Query.MODAL;
                                c21342.L$0 = r9;
                                c21342.L$1 = str4;
                                c21342.L$2 = objectRef3;
                                c21342.L$3 = SpillingKt.nullOutSpilledVariable(list);
                                c21342.I$0 = i3;
                                c21342.label = 4;
                                str5 = str4;
                                r3 = r9;
                                if (GrblReadGateway.query$default(r3, query, 0L, c21342, 2, null) != coroutine_suspended) {
                                    r10 = r3;
                                    i4 = i3;
                                    objectRef4 = objectRef3;
                                    str3 = str5;
                                    i3 = i4;
                                    objectRef3 = objectRef4;
                                    r8 = r10;
                                }
                            } else {
                                r8 = r9;
                                str3 = str4;
                            }
                            status = r8.parseStatus(str3);
                            if (status != 0) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            objectRef3.element = status;
                            if (i3 != this.generation) {
                                return Unit.INSTANCE;
                            }
                            setStatus((GrblStatus) objectRef3.element);
                            setInspectionReady(z);
                            setError(null);
                            setErrorTransport(null);
                            idleBlockReason = ((GrblStatus) objectRef3.element).getIdleBlockReason();
                            if (idleBlockReason == null) {
                                idleBlockReason = "机器状态已确认";
                            }
                            setMessage(idleBlockReason);
                            return Unit.INSTANCE;
                        }
                    } catch (ControllerReplyException e) {
                        e = e;
                        str = str2;
                        objectRef = objectRef2;
                        grblReadGateway2 = grblReadGateway3;
                        str3 = str;
                        objectRef3 = objectRef;
                        r4 = grblReadGateway2;
                    }
                } catch (ControllerReplyException e2) {
                    e = e2;
                    i3 = i7;
                    r4 = grblReadGateway4;
                    z = true;
                    objectRef3 = objectRef7;
                    str3 = str6;
                }
                return coroutine_suspended;
            }
            if (i6 != 3) {
                if (i6 != 4) {
                    if (i6 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i5 = c21342.I$0;
                    GrblReadGateway grblReadGateway5 = (GrblReadGateway) c21342.L$5;
                    objectRef5 = (Ref.ObjectRef) c21342.L$4;
                    controllerReplyException = (ControllerReplyException) c21342.L$3;
                    objectRef6 = (Ref.ObjectRef) c21342.L$2;
                    ResultKt.throwOnFailure(objQuery$default3);
                    r5 = grblReadGateway5;
                    status2 = r5.parseStatus((String) CollectionsKt.single((List) objQuery$default3));
                    if (status2 == 0) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    objectRef5.element = status2;
                    if (i5 != this.generation) {
                        return Unit.INSTANCE;
                    }
                    if (!Intrinsics.areEqual(((GrblStatus) objectRef6.element).getState(), "Idle") && ((GrblStatus) objectRef6.element).getRecoveryBlockReason() == null) {
                        throw new ControllerReplyException(controllerReplyException.getReply(), controllerReplyException.getCommand(), (GrblStatus) objectRef6.element);
                    }
                    setStatus((GrblStatus) objectRef6.element);
                    idleBlockReason2 = ((GrblStatus) objectRef6.element).getIdleBlockReason();
                    if (idleBlockReason2 == null && (idleBlockReason2 = controllerReplyException.getMessage()) == null) {
                        idleBlockReason2 = "";
                    }
                    setMessage(idleBlockReason2);
                    return Unit.INSTANCE;
                }
                i4 = c21342.I$0;
                objectRef4 = (Ref.ObjectRef) c21342.L$2;
                str3 = (String) c21342.L$1;
                r8 = (GrblReadGateway) c21342.L$0;
                try {
                    ResultKt.throwOnFailure(objQuery$default3);
                    z = true;
                    r10 = r8;
                    i3 = i4;
                    objectRef3 = objectRef4;
                    r8 = r10;
                    try {
                        status = r8.parseStatus(str3);
                        if (status != 0) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        objectRef3.element = status;
                        if (i3 != this.generation) {
                            return Unit.INSTANCE;
                        }
                        setStatus((GrblStatus) objectRef3.element);
                        setInspectionReady(z);
                        setError(null);
                        setErrorTransport(null);
                        idleBlockReason = ((GrblStatus) objectRef3.element).getIdleBlockReason();
                        if (idleBlockReason == null) {
                            idleBlockReason = "机器状态已确认";
                        }
                        setMessage(idleBlockReason);
                        return Unit.INSTANCE;
                    } catch (ControllerReplyException e3) {
                        e = e3;
                        r4 = r8;
                        if (StringsKt.equals(e.getReply(), "error:9", z)) {
                            throw e;
                        }
                        sessionLog = this.sessionLog;
                        if (sessionLog != null) {
                            sessionLog.recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MachineConnectionState.inspectConnection$lambda$18(e, r4);
                                }
                            });
                        }
                        GrblReadGateway.Query query4 = GrblReadGateway.Query.STATUS;
                        c21342.L$0 = SpillingKt.nullOutSpilledVariable(r4);
                        c21342.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        c21342.L$2 = objectRef3;
                        c21342.L$3 = e;
                        c21342.L$4 = objectRef3;
                        c21342.L$5 = r4;
                        c21342.I$0 = i3;
                        c21342.label = 5;
                        objQuery$default2 = GrblReadGateway.query$default(r4, query4, 0L, c21342, 2, null);
                        if (objQuery$default2 != coroutine_suspended) {
                            controllerReplyException = e;
                            objQuery$default3 = objQuery$default2;
                            i5 = i3;
                            objectRef5 = objectRef3;
                            objectRef6 = objectRef5;
                            r5 = r4;
                            status2 = r5.parseStatus((String) CollectionsKt.single((List) objQuery$default3));
                            if (status2 == 0) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            objectRef5.element = status2;
                            if (i5 != this.generation) {
                                return Unit.INSTANCE;
                            }
                            if (!Intrinsics.areEqual(((GrblStatus) objectRef6.element).getState(), "Idle")) {
                            }
                            setStatus((GrblStatus) objectRef6.element);
                            idleBlockReason2 = ((GrblStatus) objectRef6.element).getIdleBlockReason();
                            if (idleBlockReason2 == null) {
                                idleBlockReason2 = "";
                            }
                            setMessage(idleBlockReason2);
                        }
                        return coroutine_suspended;
                    }
                } catch (ControllerReplyException e4) {
                    e = e4;
                    i3 = i4;
                    objectRef3 = objectRef4;
                    z = true;
                    r4 = r8;
                    if (StringsKt.equals(e.getReply(), "error:9", z)) {
                        throw e;
                    }
                    sessionLog = this.sessionLog;
                    if (sessionLog != null) {
                        sessionLog.recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MachineConnectionState.inspectConnection$lambda$18(e, r4);
                            }
                        });
                    }
                    GrblReadGateway.Query query5 = GrblReadGateway.Query.STATUS;
                    c21342.L$0 = SpillingKt.nullOutSpilledVariable(r4);
                    c21342.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    c21342.L$2 = objectRef3;
                    c21342.L$3 = e;
                    c21342.L$4 = objectRef3;
                    c21342.L$5 = r4;
                    c21342.I$0 = i3;
                    c21342.label = 5;
                    objQuery$default2 = GrblReadGateway.query$default(r4, query5, 0L, c21342, 2, null);
                    if (objQuery$default2 != coroutine_suspended) {
                        controllerReplyException = e;
                        objQuery$default3 = objQuery$default2;
                        i5 = i3;
                        objectRef5 = objectRef3;
                        objectRef6 = objectRef5;
                        r5 = r4;
                        status2 = r5.parseStatus((String) CollectionsKt.single((List) objQuery$default3));
                        if (status2 == 0) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        objectRef5.element = status2;
                        if (i5 != this.generation) {
                            return Unit.INSTANCE;
                        }
                        if (!Intrinsics.areEqual(((GrblStatus) objectRef6.element).getState(), "Idle")) {
                        }
                        setStatus((GrblStatus) objectRef6.element);
                        idleBlockReason2 = ((GrblStatus) objectRef6.element).getIdleBlockReason();
                        if (idleBlockReason2 == null) {
                            idleBlockReason2 = "";
                        }
                        setMessage(idleBlockReason2);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
            }
            int i8 = c21342.I$0;
            Ref.ObjectRef objectRef8 = (Ref.ObjectRef) c21342.L$2;
            String str7 = (String) c21342.L$1;
            GrblReadGateway grblReadGateway6 = (GrblReadGateway) c21342.L$0;
            try {
                ResultKt.throwOnFailure(objQuery$default3);
                i3 = i8;
                objectRef3 = objectRef8;
                c3 = 0;
                z = true;
                str4 = str7;
                r9 = grblReadGateway6;
                try {
                    list = (List) objQuery$default3;
                    r9.readLimitConfiguration(list);
                    r9.configureStatusReporting(getFirmware(), list, c3);
                    if (getMotion() != null) {
                        query = GrblReadGateway.Query.MODAL;
                        c21342.L$0 = r9;
                        c21342.L$1 = str4;
                        c21342.L$2 = objectRef3;
                        c21342.L$3 = SpillingKt.nullOutSpilledVariable(list);
                        c21342.I$0 = i3;
                        c21342.label = 4;
                        str5 = str4;
                        r3 = r9;
                        try {
                            if (GrblReadGateway.query$default(r3, query, 0L, c21342, 2, null) != coroutine_suspended) {
                                r10 = r3;
                                i4 = i3;
                                objectRef4 = objectRef3;
                                str3 = str5;
                                i3 = i4;
                                objectRef3 = objectRef4;
                                r8 = r10;
                            }
                        } catch (ControllerReplyException e5) {
                            e = e5;
                            str3 = str5;
                            r4 = r3;
                            if (StringsKt.equals(e.getReply(), "error:9", z)) {
                                throw e;
                            }
                            sessionLog = this.sessionLog;
                            if (sessionLog != null) {
                                sessionLog.recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MachineConnectionState.inspectConnection$lambda$18(e, r4);
                                    }
                                });
                            }
                            GrblReadGateway.Query query6 = GrblReadGateway.Query.STATUS;
                            c21342.L$0 = SpillingKt.nullOutSpilledVariable(r4);
                            c21342.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            c21342.L$2 = objectRef3;
                            c21342.L$3 = e;
                            c21342.L$4 = objectRef3;
                            c21342.L$5 = r4;
                            c21342.I$0 = i3;
                            c21342.label = 5;
                            objQuery$default2 = GrblReadGateway.query$default(r4, query6, 0L, c21342, 2, null);
                            if (objQuery$default2 != coroutine_suspended) {
                                controllerReplyException = e;
                                objQuery$default3 = objQuery$default2;
                                i5 = i3;
                                objectRef5 = objectRef3;
                                objectRef6 = objectRef5;
                                r5 = r4;
                                status2 = r5.parseStatus((String) CollectionsKt.single((List) objQuery$default3));
                                if (status2 == 0) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                objectRef5.element = status2;
                                if (i5 != this.generation) {
                                    return Unit.INSTANCE;
                                }
                                if (!Intrinsics.areEqual(((GrblStatus) objectRef6.element).getState(), "Idle")) {
                                }
                                setStatus((GrblStatus) objectRef6.element);
                                idleBlockReason2 = ((GrblStatus) objectRef6.element).getIdleBlockReason();
                                if (idleBlockReason2 == null) {
                                    idleBlockReason2 = "";
                                }
                                setMessage(idleBlockReason2);
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    }
                    r8 = r9;
                    str3 = str4;
                    status = r8.parseStatus(str3);
                    if (status != 0) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    objectRef3.element = status;
                    if (i3 != this.generation) {
                        return Unit.INSTANCE;
                    }
                    setStatus((GrblStatus) objectRef3.element);
                    setInspectionReady(z);
                    setError(null);
                    setErrorTransport(null);
                    idleBlockReason = ((GrblStatus) objectRef3.element).getIdleBlockReason();
                    if (idleBlockReason == null) {
                        idleBlockReason = "机器状态已确认";
                    }
                    setMessage(idleBlockReason);
                    return Unit.INSTANCE;
                } catch (ControllerReplyException e6) {
                    e = e6;
                    str5 = str4;
                    r3 = r9;
                }
            } catch (ControllerReplyException e7) {
                e = e7;
                i3 = i8;
                objectRef3 = objectRef8;
                z = true;
                str3 = str7;
                r4 = grblReadGateway6;
            }
            if (StringsKt.equals(e.getReply(), "error:9", z)) {
                throw e;
            }
            sessionLog = this.sessionLog;
            if (sessionLog != null) {
                sessionLog.recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineConnectionState.inspectConnection$lambda$18(e, r4);
                    }
                });
            }
            GrblReadGateway.Query query7 = GrblReadGateway.Query.STATUS;
            c21342.L$0 = SpillingKt.nullOutSpilledVariable(r4);
            c21342.L$1 = SpillingKt.nullOutSpilledVariable(str3);
            c21342.L$2 = objectRef3;
            c21342.L$3 = e;
            c21342.L$4 = objectRef3;
            c21342.L$5 = r4;
            c21342.I$0 = i3;
            c21342.label = 5;
            objQuery$default2 = GrblReadGateway.query$default(r4, query7, 0L, c21342, 2, null);
            if (objQuery$default2 != coroutine_suspended) {
                controllerReplyException = e;
                objQuery$default3 = objQuery$default2;
                i5 = i3;
                objectRef5 = objectRef3;
                objectRef6 = objectRef5;
                r5 = r4;
                status2 = r5.parseStatus((String) CollectionsKt.single((List) objQuery$default3));
                if (status2 == 0) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                objectRef5.element = status2;
                if (i5 != this.generation) {
                    return Unit.INSTANCE;
                }
                if (!Intrinsics.areEqual(((GrblStatus) objectRef6.element).getState(), "Idle")) {
                }
                setStatus((GrblStatus) objectRef6.element);
                idleBlockReason2 = ((GrblStatus) objectRef6.element).getIdleBlockReason();
                if (idleBlockReason2 == null) {
                    idleBlockReason2 = "";
                }
                setMessage(idleBlockReason2);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        int i9 = c21342.I$0;
        GrblReadGateway grblReadGateway7 = (GrblReadGateway) c21342.L$0;
        ResultKt.throwOnFailure(objQuery$default3);
        objQuery$default = objQuery$default3;
        i2 = 2;
        i3 = i9;
        c = 0;
        z = true;
        grblReadGateway2 = grblReadGateway7;
        String str8 = (String) CollectionsKt.single((List) objQuery$default);
        final Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
        ?? status3 = grblReadGateway2.parseStatus(str8);
        if (status3 == 0) {
            throw new IllegalArgumentException("无法识别机器状态".toString());
        }
        objectRef9.element = status3;
        if (i3 != this.generation) {
            return Unit.INSTANCE;
        }
        if (!Intrinsics.areEqual(((GrblStatus) objectRef9.element).getState(), "Sleep") && ((GrblStatus) objectRef9.element).getRecoveryBlockReason() == null) {
            String[] strArr = new String[i2];
            strArr[c] = "Idle";
            strArr[z ? 1 : 0] = "Alarm";
            if (CollectionsKt.listOf((Object[]) strArr).contains(((GrblStatus) objectRef9.element).getState())) {
                try {
                    GrblReadGateway.Query query8 = GrblReadGateway.Query.INFORMATION;
                    c21342.L$0 = grblReadGateway2;
                    c21342.L$1 = str8;
                    c21342.L$2 = objectRef9;
                    c21342.L$3 = this;
                    c21342.I$0 = i3;
                    c21342.label = i2;
                    str = str8;
                    objectRef = objectRef9;
                    try {
                        objQuery$default3 = GrblReadGateway.query$default(grblReadGateway2, query8, 0L, c21342, 2, null);
                        if (objQuery$default3 != coroutine_suspended) {
                            machineConnectionState = this;
                            grblReadGateway3 = grblReadGateway2;
                            str2 = str;
                            objectRef2 = objectRef;
                            c2 = c;
                            machineConnectionState.setFirmware((List) objQuery$default3);
                            GrblReadGateway.Query query9 = GrblReadGateway.Query.SETTINGS;
                            c21342.L$0 = grblReadGateway3;
                            c21342.L$1 = str2;
                            c21342.L$2 = objectRef2;
                            c21342.L$3 = null;
                            c21342.I$0 = i3;
                            c21342.label = 3;
                            str = str2;
                            objectRef = objectRef2;
                            grblReadGateway2 = grblReadGateway3;
                            objQuery$default3 = GrblReadGateway.query$default(grblReadGateway2, query9, 0L, c21342, 2, null);
                            if (objQuery$default3 != coroutine_suspended) {
                                r9 = grblReadGateway2;
                                str4 = str;
                                objectRef3 = objectRef;
                                c3 = c2;
                                list = (List) objQuery$default3;
                                r9.readLimitConfiguration(list);
                                r9.configureStatusReporting(getFirmware(), list, c3);
                                if (getMotion() != null) {
                                    query = GrblReadGateway.Query.MODAL;
                                    c21342.L$0 = r9;
                                    c21342.L$1 = str4;
                                    c21342.L$2 = objectRef3;
                                    c21342.L$3 = SpillingKt.nullOutSpilledVariable(list);
                                    c21342.I$0 = i3;
                                    c21342.label = 4;
                                    str5 = str4;
                                    r3 = r9;
                                    if (GrblReadGateway.query$default(r3, query, 0L, c21342, 2, null) != coroutine_suspended) {
                                        r10 = r3;
                                        i4 = i3;
                                        objectRef4 = objectRef3;
                                        str3 = str5;
                                        i3 = i4;
                                        objectRef3 = objectRef4;
                                        r8 = r10;
                                    }
                                } else {
                                    r8 = r9;
                                    str3 = str4;
                                }
                                status = r8.parseStatus(str3);
                                if (status != 0) {
                                    throw new IllegalArgumentException("Required value was null.".toString());
                                }
                                objectRef3.element = status;
                                if (i3 != this.generation) {
                                    return Unit.INSTANCE;
                                }
                                setStatus((GrblStatus) objectRef3.element);
                                setInspectionReady(z);
                                setError(null);
                                setErrorTransport(null);
                                idleBlockReason = ((GrblStatus) objectRef3.element).getIdleBlockReason();
                                if (idleBlockReason == null) {
                                    idleBlockReason = "机器状态已确认";
                                }
                                setMessage(idleBlockReason);
                                return Unit.INSTANCE;
                            }
                        }
                    } catch (ControllerReplyException e8) {
                        e = e8;
                        str3 = str;
                        objectRef3 = objectRef;
                        r4 = grblReadGateway2;
                        if (StringsKt.equals(e.getReply(), "error:9", z)) {
                            throw e;
                        }
                        sessionLog = this.sessionLog;
                        if (sessionLog != null) {
                            sessionLog.recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return MachineConnectionState.inspectConnection$lambda$18(e, r4);
                                }
                            });
                        }
                        GrblReadGateway.Query query10 = GrblReadGateway.Query.STATUS;
                        c21342.L$0 = SpillingKt.nullOutSpilledVariable(r4);
                        c21342.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        c21342.L$2 = objectRef3;
                        c21342.L$3 = e;
                        c21342.L$4 = objectRef3;
                        c21342.L$5 = r4;
                        c21342.I$0 = i3;
                        c21342.label = 5;
                        objQuery$default2 = GrblReadGateway.query$default(r4, query10, 0L, c21342, 2, null);
                        if (objQuery$default2 != coroutine_suspended) {
                            controllerReplyException = e;
                            objQuery$default3 = objQuery$default2;
                            i5 = i3;
                            objectRef5 = objectRef3;
                            objectRef6 = objectRef5;
                            r5 = r4;
                            status2 = r5.parseStatus((String) CollectionsKt.single((List) objQuery$default3));
                            if (status2 == 0) {
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            objectRef5.element = status2;
                            if (i5 != this.generation) {
                                return Unit.INSTANCE;
                            }
                            if (!Intrinsics.areEqual(((GrblStatus) objectRef6.element).getState(), "Idle")) {
                            }
                            setStatus((GrblStatus) objectRef6.element);
                            idleBlockReason2 = ((GrblStatus) objectRef6.element).getIdleBlockReason();
                            if (idleBlockReason2 == null) {
                                idleBlockReason2 = "";
                            }
                            setMessage(idleBlockReason2);
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    }
                } catch (ControllerReplyException e9) {
                    e = e9;
                    str = str8;
                    objectRef = objectRef9;
                    str3 = str;
                    objectRef3 = objectRef;
                    r4 = grblReadGateway2;
                    if (StringsKt.equals(e.getReply(), "error:9", z)) {
                        throw e;
                    }
                    sessionLog = this.sessionLog;
                    if (sessionLog != null) {
                        sessionLog.recordDiagnostic$app("设备异常", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MachineConnectionState.inspectConnection$lambda$18(e, r4);
                            }
                        });
                    }
                    GrblReadGateway.Query query11 = GrblReadGateway.Query.STATUS;
                    c21342.L$0 = SpillingKt.nullOutSpilledVariable(r4);
                    c21342.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    c21342.L$2 = objectRef3;
                    c21342.L$3 = e;
                    c21342.L$4 = objectRef3;
                    c21342.L$5 = r4;
                    c21342.I$0 = i3;
                    c21342.label = 5;
                    objQuery$default2 = GrblReadGateway.query$default(r4, query11, 0L, c21342, 2, null);
                    if (objQuery$default2 != coroutine_suspended) {
                        controllerReplyException = e;
                        objQuery$default3 = objQuery$default2;
                        i5 = i3;
                        objectRef5 = objectRef3;
                        objectRef6 = objectRef5;
                        r5 = r4;
                        status2 = r5.parseStatus((String) CollectionsKt.single((List) objQuery$default3));
                        if (status2 == 0) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        objectRef5.element = status2;
                        if (i5 != this.generation) {
                            return Unit.INSTANCE;
                        }
                        if (!Intrinsics.areEqual(((GrblStatus) objectRef6.element).getState(), "Idle")) {
                        }
                        setStatus((GrblStatus) objectRef6.element);
                        idleBlockReason2 = ((GrblStatus) objectRef6.element).getIdleBlockReason();
                        if (idleBlockReason2 == null) {
                            idleBlockReason2 = "";
                        }
                        setMessage(idleBlockReason2);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                return coroutine_suspended;
            }
        }
        setStatus((GrblStatus) objectRef9.element);
        String idleBlockReason3 = ((GrblStatus) objectRef9.element).getIdleBlockReason();
        if (idleBlockReason3 == null) {
            idleBlockReason3 = "已连接，仅查看机器状态";
        }
        setMessage(idleBlockReason3);
        SessionLog sessionLog2 = this.sessionLog;
        if (sessionLog2 != null) {
            sessionLog2.recordDiagnostic$app("设备状态", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MachineConnectionState.inspectConnection$lambda$17(this.f$0, objectRef9);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final String inspectConnection$lambda$17(MachineConnectionState machineConnectionState, Ref.ObjectRef objectRef) {
        return machineConnectionState.getMessage() + "；原始状态=" + ((GrblStatus) objectRef.element).getRaw();
    }

    static final String inspectConnection$lambda$18(ControllerReplyException controllerReplyException, GrblReadGateway grblReadGateway) {
        return controllerReplyException.getMessage() + "；" + GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connectPort(UsbPortInfo port, boolean automatic) {
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("设备连接", "点击连接" + port.getTransport().getLabel() + "设备");
        }
        if (getConnected() || !port.getSupported()) {
            return;
        }
        if (!getSearchingTransports().isEmpty()) {
            cancelSearch();
        }
        if (getBusy()) {
            return;
        }
        this.generation++;
        int i = this.generation;
        setAlarmMessage(null);
        setAlarmError(false);
        this.automaticAttempt = automatic;
        setConnectionBusy(true);
        setError(null);
        setErrorTransport(null);
        setSelected(port);
        setStatus(null);
        setFirmware(CollectionsKt.emptyList());
        setMessage("连接中…");
        this.operation = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21321(port, i, null), 3, null);
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MachineConnectionState$connectPort$1 */
    /* JADX INFO: compiled from: MachineConnectionState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$connectPort$1", m455f = "MachineConnectionState.kt", m456i = {0, 1, 2, 3, 4, 4, 4, 5, 5}, m457l = {Videoio.CAP_PROP_XI_DECIMATION_PATTERN, Videoio.CAP_PROP_XI_IMAGE_DATA_FORMAT, 446, 453, Videoio.CAP_PROP_XI_LIMIT_BANDWIDTH, Videoio.CAP_PROP_XI_CHIP_TEMP}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "$this$launch", "$this$launch", "$this$launch", "serial", "reader", "$this$launch", "e"}, m460s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C21321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UsbPortInfo $port;
        final /* synthetic */ int $session;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21321(UsbPortInfo usbPortInfo, int i, Continuation<? super C21321> continuation) {
            super(2, continuation);
            this.$port = usbPortInfo;
            this.$session = i;
        }

        static final String invokeSuspend$lambda$4$lambda$3(String str) {
            return str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21321 c21321 = MachineConnectionState.this.new C21321(this.$port, this.$session, continuation);
            c21321.L$0 = obj;
            return c21321;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:107:0x0329 A[PHI: r11
          0x0329: PHI (r11v4 com.example.xie.workbench.machine.MotionController) = (r11v6 com.example.xie.workbench.machine.MotionController), (r11v8 com.example.xie.workbench.machine.MotionController) binds: [B:106:0x0327, B:78:0x0246] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x006b A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0077  */
        /* JADX WARN: Code duplicated, block: B:29:0x007a  */
        /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x009e  */
        /* JADX WARN: Code duplicated, block: B:35:0x00a0 A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00a8 A[Catch: all -> 0x0043, Exception -> 0x0046, TRY_LEAVE, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00b3 A[Catch: all -> 0x0043, Exception -> 0x0046, TRY_ENTER, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00cb A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:45:0x00e0 A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0106  */
        /* JADX WARN: Code duplicated, block: B:50:0x0112 A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x013e  */
        /* JADX WARN: Code duplicated, block: B:53:0x0140 A[Catch: all -> 0x0043, Exception -> 0x0046, PHI: r12
          0x0140: PHI (r12v44 java.lang.Object) = (r12v41 java.lang.Object), (r12v0 java.lang.Object) binds: [B:51:0x013c, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x018d  */
        /* JADX WARN: Code duplicated, block: B:58:0x0199 A[Catch: all -> 0x0043, Exception -> 0x0046, TRY_LEAVE, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x01a5  */
        /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:65:0x01c5 A[Catch: all -> 0x0043, Exception -> 0x0046, TRY_ENTER, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x01d8 A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:70:0x01e5 A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x020e A[Catch: all -> 0x0043, Exception -> 0x0046, TryCatch #1 {Exception -> 0x0046, blocks: (B:10:0x002c, B:56:0x018f, B:58:0x0199, B:65:0x01c5, B:67:0x01d8, B:68:0x01dd, B:70:0x01e5, B:71:0x0206, B:73:0x020e, B:74:0x021b, B:11:0x0031, B:53:0x0140, B:12:0x0036, B:49:0x0108, B:50:0x0112, B:13:0x003b, B:35:0x00a0, B:37:0x00a8, B:40:0x00b3, B:41:0x00b9, B:43:0x00cb, B:45:0x00e0, B:46:0x00e9, B:14:0x003f, B:24:0x0063, B:26:0x006b, B:30:0x007d, B:31:0x0080, B:32:0x0081, B:21:0x004c), top: B:116:0x0010, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x022c  */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x0300, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.example.xie.workbench.machine.MachineConnectionState.C21321.AnonymousClass6(r11.this$0, null), r11) == r1) goto L102;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 876
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState.C21321.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final Unit invokeSuspend$lambda$0(MachineConnectionState machineConnectionState) {
            machineConnectionState.setAwaitingBluetoothPairing(true);
            machineConnectionState.setMessage("请在系统提示中完成蓝牙配对");
            SessionLog sessionLog = machineConnectionState.sessionLog;
            if (sessionLog != null) {
                sessionLog.record("蓝牙配对", "等待用户确认系统配对");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: MachineConnectionState.kt */
        @Metadata(m443d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m444d2 = {"<anonymous>", "", "it"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$2", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass2) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z);
            }
        }

        static final Long invokeSuspend$lambda$1(MachineConnectionState machineConnectionState) {
            SessionLog sessionLog = machineConnectionState.sessionLog;
            if (sessionLog != null) {
                return sessionLog.activeDiagnosticSession$app();
            }
            return null;
        }

        static final Unit invokeSuspend$lambda$2(MachineConnectionState machineConnectionState, UsbPortInfo usbPortInfo, boolean z, String str) {
            SessionLog sessionLog = machineConnectionState.sessionLog;
            if (sessionLog != null) {
                sessionLog.recordWire(z, str, usbPortInfo.getTransport().getLabel());
            }
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$4(MachineConnectionState machineConnectionState, final String str) {
            SessionLog sessionLog = machineConnectionState.sessionLog;
            if (sessionLog != null) {
                sessionLog.recordDiagnostic$app("暂停核对", new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MachineConnectionState.C21321.invokeSuspend$lambda$4$lambda$3(str);
                    }
                });
            }
            return Unit.INSTANCE;
        }

        static final String invokeSuspend$lambda$5(GrblReadGateway grblReadGateway, MachineConnectionState machineConnectionState) {
            String label = grblReadGateway.getDialect().getLabel();
            GrblStatus status = machineConnectionState.getStatus();
            return "协议=" + label + "，状态=" + (status != null ? status.getState() : null) + "，固件=" + CollectionsKt.joinToString$default(machineConnectionState.getFirmware(), null, null, null, 0, null, null, 63, null) + "，" + grblReadGateway.getStatusUnitDescription();
        }

        /* JADX INFO: renamed from: com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: MachineConnectionState.kt */
        @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
        @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$connectPort$1$6", m455f = "MachineConnectionState.kt", m456i = {}, m457l = {}, m458m = "invokeSuspend", m459n = {}, m460s = {})
        static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ MachineConnectionState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass6(MachineConnectionState machineConnectionState, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.this$0 = machineConnectionState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass6(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.backend.closePort();
                return Unit.INSTANCE;
            }
        }

        static final String invokeSuspend$lambda$6(Exception exc, MachineConnectionState machineConnectionState) {
            String message = exc.getMessage();
            GrblReadGateway grblReadGateway = machineConnectionState.gateway;
            return "连接失败：" + message + "；" + (grblReadGateway != null ? GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null) : null);
        }
    }

    /* JADX INFO: renamed from: com.example.xie.workbench.machine.MachineConnectionState$startPolling$1 */
    /* JADX INFO: compiled from: MachineConnectionState.kt */
    @Metadata(m443d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m444d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    @DebugMetadata(m454c = "com.example.xie.workbench.machine.MachineConnectionState$startPolling$1", m455f = "MachineConnectionState.kt", m456i = {0, 1, 2, 2}, m457l = {Videoio.CAP_PROP_XI_IMAGE_IS_COLOR, Videoio.CAP_PROP_XI_CC_MATRIX_00, Videoio.CAP_PROP_XI_CC_MATRIX_10}, m458m = "invokeSuspend", m459n = {"$this$launch", "$this$launch", "$this$launch", "fresh"}, m460s = {"L$0", "L$0", "L$0", "L$1"})
    static final class C21411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ GrblReadGateway $reader;
        final /* synthetic */ int $session;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ MachineConnectionState this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21411(int i, MachineConnectionState machineConnectionState, GrblReadGateway grblReadGateway, Continuation<? super C21411> continuation) {
            super(2, continuation);
            this.$session = i;
            this.this$0 = machineConnectionState;
            this.$reader = grblReadGateway;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C21411 c21411 = new C21411(this.$session, this.this$0, this.$reader, continuation);
            c21411.L$0 = obj;
            return c21411;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0038  */
        /* JADX WARN: Code duplicated, block: B:20:0x003e  */
        /* JADX WARN: Code duplicated, block: B:26:0x0058  */
        /* JADX WARN: Code duplicated, block: B:28:0x0060  */
        /* JADX WARN: Code duplicated, block: B:29:0x0065  */
        /* JADX WARN: Code duplicated, block: B:32:0x006a  */
        /* JADX WARN: Code duplicated, block: B:33:0x006d  */
        /* JADX WARN: Code duplicated, block: B:37:0x0080  */
        /* JADX WARN: Code duplicated, block: B:39:0x0088  */
        /* JADX WARN: Code duplicated, block: B:41:0x009a  */
        /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:53:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:54:0x00d1 A[Catch: Exception -> 0x002d, PHI: r15
          0x00d1: PHI (r15v7 java.lang.Object) = (r15v20 java.lang.Object), (r15v0 java.lang.Object) binds: [B:52:0x00cd, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x002d, blocks: (B:8:0x001b, B:76:0x0150, B:51:0x00ba, B:54:0x00d1, B:56:0x00e3, B:58:0x00f6, B:60:0x00fe, B:62:0x0110, B:64:0x0118, B:66:0x011e, B:68:0x0126, B:70:0x012e, B:73:0x0136, B:78:0x0158, B:12:0x0028), top: B:99:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:56:0x00e3 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:8:0x001b, B:76:0x0150, B:51:0x00ba, B:54:0x00d1, B:56:0x00e3, B:58:0x00f6, B:60:0x00fe, B:62:0x0110, B:64:0x0118, B:66:0x011e, B:68:0x0126, B:70:0x012e, B:73:0x0136, B:78:0x0158, B:12:0x0028), top: B:99:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:58:0x00f6 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:8:0x001b, B:76:0x0150, B:51:0x00ba, B:54:0x00d1, B:56:0x00e3, B:58:0x00f6, B:60:0x00fe, B:62:0x0110, B:64:0x0118, B:66:0x011e, B:68:0x0126, B:70:0x012e, B:73:0x0136, B:78:0x0158, B:12:0x0028), top: B:99:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:64:0x0118 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:8:0x001b, B:76:0x0150, B:51:0x00ba, B:54:0x00d1, B:56:0x00e3, B:58:0x00f6, B:60:0x00fe, B:62:0x0110, B:64:0x0118, B:66:0x011e, B:68:0x0126, B:70:0x012e, B:73:0x0136, B:78:0x0158, B:12:0x0028), top: B:99:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:65:0x011d  */
        /* JADX WARN: Code duplicated, block: B:68:0x0126 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:8:0x001b, B:76:0x0150, B:51:0x00ba, B:54:0x00d1, B:56:0x00e3, B:58:0x00f6, B:60:0x00fe, B:62:0x0110, B:64:0x0118, B:66:0x011e, B:68:0x0126, B:70:0x012e, B:73:0x0136, B:78:0x0158, B:12:0x0028), top: B:99:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:70:0x012e A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:8:0x001b, B:76:0x0150, B:51:0x00ba, B:54:0x00d1, B:56:0x00e3, B:58:0x00f6, B:60:0x00fe, B:62:0x0110, B:64:0x0118, B:66:0x011e, B:68:0x0126, B:70:0x012e, B:73:0x0136, B:78:0x0158, B:12:0x0028), top: B:99:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0133  */
        /* JADX WARN: Code duplicated, block: B:73:0x0136 A[Catch: Exception -> 0x002d, TryCatch #0 {Exception -> 0x002d, blocks: (B:8:0x001b, B:76:0x0150, B:51:0x00ba, B:54:0x00d1, B:56:0x00e3, B:58:0x00f6, B:60:0x00fe, B:62:0x0110, B:64:0x0118, B:66:0x011e, B:68:0x0126, B:70:0x012e, B:73:0x0136, B:78:0x0158, B:12:0x0028), top: B:99:0x000f }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00b2 -> B:18:0x0038). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00b8 -> B:18:0x0038). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00e1 -> B:18:0x0038). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00f4 -> B:76:0x0150). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x00fc -> B:76:0x0150). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x010e -> B:76:0x0150). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0124 -> B:76:0x0150). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x014d -> B:76:0x0150). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 470
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState.C21411.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        static final String invokeSuspend$lambda$0(Exception exc) {
            return "控制器拒绝查询，保留蓝牙连接：" + exc.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPolling(GrblReadGateway reader, int session) {
        Job job = this.poller;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.poller = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C21411(session, this, reader, null), 3, null);
    }

    public static /* synthetic */ void disconnect$default(MachineConnectionState machineConnectionState, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "已断开连接；旧状态和许可不可复用";
        }
        machineConnectionState.disconnect(str);
    }

    public final void disconnect(String reason) {
        SessionLog sessionLog;
        DeviceTransport transport;
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.autoSuppressed = true;
        if ((getSelected() != null || getConnected() || getBusy()) && (sessionLog = this.sessionLog) != null) {
            UsbPortInfo selected = getSelected();
            String label = (selected == null || (transport = selected.getTransport()) == null) ? null : transport.getLabel();
            if (label == null) {
                label = "";
            }
            sessionLog.record("设备连接", "断开" + label + "设备");
        }
        MotionController motion = getMotion();
        if (motion != null && motion.getExecuting$app()) {
            MotionController motion2 = getMotion();
            Intrinsics.checkNotNull(motion2);
            motion2.disconnected$app(reason);
            return;
        }
        MotionController motion3 = getMotion();
        if (motion3 != null) {
            motion3.disconnected$app(reason);
        }
        cancelSearch();
        this.generation++;
        Job job = this.operation;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.poller;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.gateway = null;
        this.backgroundJobId = null;
        this.retainedBluetooth = null;
        this.resumeBluetoothPort = null;
        setInspectionReady(false);
        this.inspectionRejected = false;
        Job job3 = this.alarmJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.alarmJob = null;
        setAlarmMessage(getAlarmBusy() ? "解除未完成：" + reason : null);
        setAlarmError(getAlarmBusy());
        setAlarmBusy(false);
        Job job4 = this.boardJob;
        if (job4 != null) {
            Job.DefaultImpls.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        this.boardJob = null;
        setBoardBusy(false);
        setBoardParameters(CollectionsKt.emptyList());
        setBoardMessage(null);
        setBoardError(false);
        Job job5 = this.modeJob;
        if (job5 != null) {
            Job.DefaultImpls.cancel$default(job5, (CancellationException) null, 1, (Object) null);
        }
        this.modeJob = null;
        setModeBusy(false);
        setSelected(null);
        setStatus(null);
        setFirmware(CollectionsKt.emptyList());
        setConnectionBusy(false);
        this.automaticAttempt = false;
        setAwaitingBluetoothPairing(false);
        setWaitingForForeground(false);
        setMessage(reason);
        setError(null);
        setErrorTransport(null);
        boolean z = this.closeRequested;
        UsbBackend usbBackend = this.backend;
        if (z) {
            usbBackend.close();
        } else {
            usbBackend.closePort();
        }
    }

    public final void close() {
        this.closeRequested = true;
        Job job = this.autoJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        disconnect$default(this, null, 1, null);
    }
}
