package com.yuangunn.nursetodo.lock

import com.yuangunn.nursetodo.R
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Refresh
import android.app.KeyguardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalAccessibilityManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yuangunn.nursetodo.data.Alarm
import com.yuangunn.nursetodo.data.Day
import com.yuangunn.nursetodo.data.DutyHead
import com.yuangunn.nursetodo.data.Fmt
import com.yuangunn.nursetodo.data.Pocket
import com.yuangunn.nursetodo.data.PocketKind
import com.yuangunn.nursetodo.data.PocketNode
import com.yuangunn.nursetodo.data.Settings
import com.yuangunn.nursetodo.data.Shortcut
import com.yuangunn.nursetodo.data.swapCells
import com.yuangunn.nursetodo.data.shortcutCells
import com.yuangunn.nursetodo.data.Task
import com.yuangunn.nursetodo.data.TaskStore
import com.yuangunn.nursetodo.data.doneCount
import com.yuangunn.nursetodo.data.due
import com.yuangunn.nursetodo.data.dutyHead
import com.yuangunn.nursetodo.data.itemCount
import com.yuangunn.nursetodo.data.itemMinute
import com.yuangunn.nursetodo.data.itemText
import com.yuangunn.nursetodo.data.shortcutSlots
import com.yuangunn.nursetodo.ui.MainActivity
import com.yuangunn.nursetodo.ui.NurseTodoTheme
import com.yuangunn.nursetodo.ui.lockAccent
import java.time.LocalDateTime
import androidx.compose.foundation.ScrollState
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.key
import kotlin.math.abs
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.Stroke
import android.widget.Toast
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.ui.layout.onSizeChanged

/**
 * 잠금화면 위에 바로 뜨는 할 일 화면 (showWhenLocked). 배경화면 위 어두운 그라데이션에 위에서 아래로
 * 시계 · 키워드 알림 카드 · 알람 줄 · 페이지 줄(할 일 · 근무 · 포켓북, 알림, 설정) · 카드 · 할 일 추가 · 바로가기 · 잠금 해제 안내를 쌓고,
 * 카드만 남은 높이를 차지합니다. 잠금화면 카드, 상단바 타일, 위젯 `+`, '화면 켜면 할 일 먼저'(LockPageService)에서 열립니다.
 * 동그라미를 누르면 체크. 위로 밀면 잠금 해제를 요청합니다: 밀어서 잠금이면 바로 홈, PIN 이면 PIN 화면으로
 * (잠금화면을 두 번 넘기지 않게). 얼굴·지문으로 이미 풀렸으면 그냥 닫힙니다. 뒤로 가기는 원래 잠금화면으로 돌아갑니다.
 */
class QuickAddActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // 배경화면 위라 상태바 글씨는 늘 흰색
        enableEdgeToEdge(
            SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
        )
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT < 27) {
            // 8.0 은 매니페스트의 showWhenLocked 를 무시하므로 창 플래그로 대신합니다.
            // 화면을 켜는 플래그는 넣지 않습니다: 늘 화면이 켜진 뒤에 열리고, 늦게 열려도 꺼진 화면을 다시 켜지 않게.
            @Suppress("DEPRECATION")
            window.addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED)
        }
        TaskStore.init(this)
        if (intent.getBooleanExtra(Practice.EXTRA, false)) Practice.begin(this)
        TaskStore.refreshPreset()
        // 화면을 켜거나 카드를 눌러 열면 보고 체크가 먼저라 입력칸을 접어 둡니다. 타일·위젯 `+` 로 열면 바로 입력.
        val adding = !intent.getBooleanExtra(EXTRA_LOOK_FIRST, false) && !intent.getBooleanExtra(EXTRA_DUTY, false)
        handleDuty(intent)
        val opened = SystemClock.uptimeMillis()
        setContent {
            val settings by TaskStore.settings.collectAsStateWithLifecycle()
            NurseTodoTheme(settings) {
                val accent = lockAccent(settings)
                CompositionLocalProvider(
                    LocalLockAccent provides accent,
                    LocalScreenStart provides opened,
                    LocalTextSelectionColors provides TextSelectionColors(handleColor = accent, backgroundColor = accent.copy(alpha = 0.4f)),
                ) {
                    LockPage(
                        adding,
                        dutyRequest = dutyRequest.intValue,
                        unlockBack = focusBack.intValue,
                        onUnlock = { unlockThen {} },
                        onOpen = ::openApp,
                        onOpenNoti = ::openNoti,
                        onOpenHit = ::openHit,
                        onAllowAlarm = { unlockThen { Setup.openExactAlarmSettings(this) } },
                    )
                }
            }
        }
    }

    /** 근무 루틴 알림으로 열면 근무 페이지로 넘기고, 꺼진 화면이면 잠깐 켭니다(꺼짐 시간이 지나면 다시 꺼짐). */
    private val dutyRequest = mutableIntStateOf(0)

    // 창 초점이 돌아오거나 잠금 해제가 취소될 때마다 늘어남: 위로 올려 보낸 화면을 제자리로(PIN 창에서 뒤로)
    private val focusBack = mutableIntStateOf(0)

    private fun handleDuty(intent: Intent) {
        if (!intent.getBooleanExtra(EXTRA_DUTY, false)) return
        dutyRequest.intValue++
        if (intent.getBooleanExtra(EXTRA_WAKE, false) && Build.VERSION.SDK_INT >= 27) setTurnScreenOn(true)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.getBooleanExtra(Practice.EXTRA, false)) Practice.begin(this)
        handleDuty(intent)
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            hideNavigationBar()
            focusBack.intValue++
        }
    }

    /**
     * 잠금화면 위에서는 아래 내비게이션 바(제스처 막대·버튼)를 숨겨, 위로 밀어 잠금 해제하려다 홈 제스처를 건드리지 않게 합니다.
     * 가장자리에서 밀면 잠깐 다시 나타납니다.
     */
    private fun hideNavigationBar() = WindowCompat.getInsetsController(window, window.decorView).run {
        systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        hide(WindowInsetsCompat.Type.navigationBars())
    }

    override fun onResume() {
        super.onResume()
        // 이번에 할 일 화면을 봤으니 잠금을 풀 때 다시 띄우지 않음(LockPageService)
        LockPageService.shownThisWake = true
    }

    override fun onStop() {
        super.onStop()
        // 다음에 늦게 열릴 때 꺼진 화면을 다시 켜지 않게 되돌립니다.
        if (Build.VERSION.SDK_INT >= 27) setTurnScreenOn(false)
        // 체험은 화면이 가려지면(밀어서 끝냄·화면 꺼짐·홈) 끝내고 원래 데이터로. 예시가 실제 잠금화면에 남지 않게 닫습니다.
        if (Practice.active.value) {
            Practice.end(this)
            Toast.makeText(this, "체험을 마쳤어요. 원래 할 일은 그대로예요.", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    /** 체험에서는 다른 화면을 열지 않고 알려만 줍니다. */
    private fun practiceBlocks(): Boolean {
        if (!Practice.active.value) return false
        Toast.makeText(this, "체험에서는 열지 않아요. 실제로는 잠금을 풀고 열려요.", Toast.LENGTH_SHORT).show()
        return true
    }

    /** 잠금을 풀고 앱(의 [target] 화면)으로. 밀어서 잠금이면 바로, PIN 이 걸려 있으면 PIN 을 넣은 뒤 열립니다. */
    private fun openApp(target: Intent) {
        if (!practiceBlocks()) unlockThen { startActivity(target) }
    }

    /** 다른 앱 알림을 누르면 잠금을 풀고 그 알림의 화면으로. */
    private fun openNoti(n: Noti) {
        if (!practiceBlocks()) unlockThen { NotiListener.open(this, n) }
    }

    /** 키워드 카드의 '열기': 잠금을 풀고 원래 알림(문자·팀즈)의 화면으로. 연 것은 확인한 것으로 봅니다. */
    private fun openHit(h: KeywordAlert.Hit) = if (practiceBlocks()) Unit else unlockThen {
        KeywordAlert.dismiss(this, h.key)
        NotiListener.open(this, Noti(h.key, h.pkg, h.title, h.text, 0, h.open, autoCancel = false))
    }

    private fun unlockThen(action: () -> Unit) {
        val go = {
            action()
            finish()
        }
        val km = getSystemService(KeyguardManager::class.java)
        if (!km.isKeyguardLocked) return go()
        km.requestDismissKeyguard(
            this,
            object : KeyguardManager.KeyguardDismissCallback() {
                override fun onDismissSucceeded() = go()

                override fun onDismissCancelled() {
                    focusBack.intValue++
                }

                override fun onDismissError() {
                    focusBack.intValue++
                }
            },
        )
    }

    companion object {
        const val EXTRA_LOOK_FIRST = "lookFirst"
        private const val EXTRA_DUTY = "duty"
        private const val EXTRA_WAKE = "wake"

        /** 근무 페이지로 여는 인텐트. [wake] 면 꺼진 화면을 잠깐 켭니다(근무 루틴 알림). */
        fun dutyIntent(context: Context, wake: Boolean = true): Intent =
            Intent(context, QuickAddActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                .putExtra(EXTRA_DUTY, true)
                .putExtra(EXTRA_WAKE, wake)
    }
}

private const val PAGE_TODO = 0
private const val PAGE_DUTY = 1
private const val PAGE_POCKET = 2

/** 근무 항목은 시각이 지나고 이만큼 지나도록 안 하면 미체크(빨강). 그 전에는 '다음'처럼 진하게. ponytail: 임시값, 기관 투약 지침으로 확인할 것 */
internal const val GRACE_MS = 30 * 60_000L

/** 이만큼 위로 밀고 떼면 잠금 해제(떼는 빠르기로 더 갈 거리 [project] 포함) */
private val UNLOCK_DRAG = 120.dp

/** 위로 밀다 뗀 화면이 제자리로 오거나 마저 올라가는 스프링: 손을 뗀 빠르기가 있어 조금만 튕김(0.8). */
private val LIFT = spring<Float>(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)

/**
 * 떼는 빠르기(px/s)로 손가락이 더 갔을 거리: 스크롤이 멈추는 것과 같은 감속(0.998).
 * 애플 Designing Fluid Interfaces 예제의 식. 이 거리를 더한 자리가 기준을 넘으면 풉니다.
 */
internal fun project(velocity: Float, deceleration: Float = 0.998f) = velocity / 1000f * deceleration / (1f - deceleration)

private enum class Panel { NONE, NOTIS, ALARMS, HANDOFF, SHORTCUTS, ADD_SHORTCUT, DONE }

@Composable
private fun LockPage(
    startAdding: Boolean,
    dutyRequest: Int,
    unlockBack: Int,
    onUnlock: () -> Unit,
    onOpen: (Intent) -> Unit,
    onOpenNoti: (Noti) -> Unit,
    onOpenHit: (KeywordAlert.Hit) -> Unit,
    onAllowAlarm: () -> Unit,
) {
    val context = LocalContext.current
    val onOpenApp = { onOpen(Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    val all by TaskStore.tasks.collectAsStateWithLifecycle()
    val alarms by TaskStore.alarms.collectAsStateWithLifecycle()
    val settings by TaskStore.settings.collectAsStateWithLifecycle()
    val allNotis by NotiListener.notis.collectAsStateWithLifecycle()
    // 잠금화면 체험이면 예시 알림만
    val practicing by Practice.active.collectAsStateWithLifecycle()
    val practiceNotis by NotiListener.practice.collectAsStateWithLifecycle()
    val notis = (practiceNotis ?: allNotis).filter { settings.notiApps.isEmpty() || it.pkg in settings.notiApps }
    val hitsVersion by KeywordAlert.version.collectAsStateWithLifecycle()
    val hits = remember(hitsVersion) { KeywordAlert.active(context) }
    val pockets by TaskStore.pockets.collectAsStateWithLifecycle()
    val today = Day.today()
    val preset = settings.presetMode
    // 방금 체크한 할 일은 되돌리기 토스트가 떠 있는 동안 취소선으로 남깁니다.
    var recent by remember { mutableStateOf(setOf<Long>()) }
    val todo = remember(all, today, recent, preset) {
        TaskStore.tasksFor(today, today)
            .filter { (!preset || it.shift == null) && (!it.isDone(today) || it.id in recent) }
            .sortedBy { it.order }
    }
    // 오늘 끝낸 할 일: 카드 맨 아래 접힌 '완료' 묶음에 끝낸 순서대로
    val done = remember(all, today, recent, preset) { doneToday(TaskStore.tasksFor(today, today), today, recent, preset) }
    // 근무: 지금 불러온 교대의 항목 전부(끝낸 것도 체크 시각과 함께).
    val duty = remember(all, settings.presetApplied, preset) {
        if (!preset) emptyList() else dutyOrder(all.filter { it.shift != null && it.shift == settings.presetApplied })
    }
    val listState = rememberLazyListState()
    val dutyTop = rememberScrollState()
    val dutyBottom = rememberScrollState()
    val scope = rememberCoroutineScope()
    var adding by remember { mutableStateOf(startAdding) }
    var editingId by remember { mutableStateOf<Long?>(null) }
    var askingAlarm by remember { mutableStateOf(false) }
    // 할 일 줄 팝업이 열린 줄과, 팝업의 '타이머 맞추기'가 알람 칸에 채울 이름
    var menuId by remember { mutableStateOf<Long?>(null) }
    var timerLabel by remember { mutableStateOf("") }
    var panel by remember { mutableStateOf(Panel.NONE) }
    var kwOpen by remember { mutableStateOf<String?>(null) }
    // 목록을 닫는 애니메이션과 그 뒤 300ms 는 아래 항목을 못 누르게 (이어서 누른 것이 체크되지 않게)
    var blocking by remember { mutableStateOf(false) }
    LaunchedEffect(blocking) {
        if (blocking) {
            delay(500)
            blocking = false
        }
    }
    val closePanel = {
        panel = Panel.NONE
        blocking = true
    }
    BackHandler(enabled = editingId != null) { editingId = null }
    BackHandler(enabled = askingAlarm) { askingAlarm = false }
    BackHandler(enabled = panel != Panel.NONE) { closePanel() }
    // 목록이 비면(알림을 다 지움, 완료를 다 되돌림) 패널을 닫습니다.
    LaunchedEffect(notis.isEmpty(), done.isEmpty()) {
        if ((panel == Panel.NOTIS && notis.isEmpty()) || (panel == Panel.DONE && done.isEmpty())) closePanel()
    }
    // 키보드를 쓰는 동안엔 키워드 카드·알람 줄·바로가기·안내를 접어 자리를 만듭니다.
    val typing = adding || editingId != null
    // 칸마다 바로가기(위 줄 왼쪽부터). 지워진 앱·플래시 없는 손전등은 빈 칸으로
    val shortcuts = remember(settings.shortcuts, settings.shortcutStyle) {
        settings.shortcutCells().map { it?.takeIf { sc -> Shortcuts.defaultName(context, sc) != null } }
    }
    // '+'로 넣을 칸
    var addAt by remember { mutableIntStateOf(-1) }
    // 추가 버튼은 한 군데만: 바로가기에 '할 일 추가'가 있으면 아래 버튼은 숨기고, 적는 동안엔 카드 안 버튼도 숨깁니다.
    val addInShortcuts = shortcuts.any { it?.id == Shortcut.ADD }
    // 할 일이 없으면 '할 일' 페이지의 카드를 그리지 않음(설정, 끝낸 일만 있어도). 카드 안 추가 버튼·알림 세로 줄은 둘 자리가 없어
    // 카드 아래 추가 버튼·위 줄 알림 버튼으로 옮김.
    val hideTodo = settings.hideEmptyTodo && todo.isEmpty()
    val addBar = !addInShortcuts && (settings.addButton == 0 || hideTodo)
    val addInCard = !addInShortcuts && settings.addButton == 1 && !typing && !hideTodo
    val onShortcut: (Shortcut) -> Unit = { sc ->
        when (sc.id) {
            Shortcut.CALC -> onOpen(MainActivity.calcIntent(context))
            Shortcut.ALARM -> {
                panel = Panel.NONE
                timerLabel = ""
                askingAlarm = true
            }
            Shortcut.ADD -> adding = true
            Shortcut.CALENDAR -> onOpen(MainActivity.calendarIntent(context))
            Shortcut.RECORD -> when {
                practicing && Recorder.since.value == null ->
                    Toast.makeText(context, "체험에서는 녹음하지 않아요. 실제로는 누르면 바로 녹음돼요.", Toast.LENGTH_SHORT).show()
                Recorder.since.value != null -> Recorder.stop(context)
                Recorder.allowed(context) -> Recorder.start(context)
                // 권한 창은 잠금 위에 못 띄워 잠금을 풀고 앱에서 묻고, 허용하면 바로 녹음
                else -> onOpen(MainActivity.micIntent(context))
            }
            Shortcut.TORCH -> if (!Torch.toggle(context)) {
                Toast.makeText(context, "손전등을 켤 수 없어요. 다른 앱이 카메라를 쓰는 중일 수 있어요.", Toast.LENGTH_SHORT).show()
            }
            else -> Shortcuts.launchIntent(sc)?.let(onOpen)
        }
    }
    // 위로 미는 만큼 화면이 손가락과 같이 올라가며 흐려집니다. 떼는 순간의 빠르기로 멈출 자리를 셈해(짧게 튕겨 올려도 풀림)
    // 넘으면 그 빠르기 그대로 마저 올라가고, 못 미치면 그 빠르기를 이어받아 제자리로 내려옵니다.
    // 움직이는 중에 다시 잡으면 그 자리에서 이어 끕니다. PIN 창에서 돌아오면(창 초점이 돌아옴) 제자리로.
    // 끄는 동안은 값(dragY)을 바로 바꾸고, 뗀 뒤에만 스프링(lift)으로 — 뗄 때 마지막 움직임이 빠지지 않게.
    val lift = remember { Animatable(0f) }
    var dragY by remember { mutableFloatStateOf(0f) }
    var dragging by remember { mutableStateOf(false) }
    LaunchedEffect(unlockBack) { if (!dragging) lift.animateTo(0f, LIFT) }
    var height by remember { mutableIntStateOf(0) }
    val density = LocalDensity.current
    // 화면 잠금이 '없음'이거나 얼굴·지문으로 이미 풀렸으면 풀 잠금이 없습니다.
    val locked = remember { context.getSystemService(KeyguardManager::class.java).isKeyguardLocked }
    // '할 일'(직접 적은 일), 교대 프리셋이면 '근무'(프리셋에서 온 일), 포켓북이 있으면 '포켓북'을 좌우로 넘겨 봅니다.
    // 설정에서 하나만 고를 수 있습니다.
    val available = buildList {
        add(PAGE_TODO)
        if (preset) add(PAGE_DUTY)
        if (pockets.isNotEmpty()) add(PAGE_POCKET)
    }
    // 설정에서 고른 페이지만(하나도 없으면 할 일)
    val pages = available.filter { settings.pageMask and (1 shl it) != 0 }.ifEmpty { listOf(available.first()) }
    val pager = rememberPagerState(initialPage = pages.indexOf(PAGE_DUTY).coerceAtLeast(0)) { pages.size }
    LaunchedEffect(dutyRequest) {
        if (dutyRequest > 0) pages.indexOf(PAGE_DUTY).takeIf { it >= 0 }?.let { pager.scrollToPage(it) }
    }
    val page = pages.getOrElse(pager.currentPage) { PAGE_TODO }
    // 근무 줄의 미체크·다음을 맞추려고 분이 바뀔 때마다
    val now by produceState(System.currentTimeMillis()) {
        while (true) {
            value = System.currentTimeMillis()
            delay(60_000 - value % 60_000 + 50)
        }
    }

    // 되돌리기 토스트. 새 토스트가 오면 앞의 동작은 확정. 화면 낭독기를 쓰면 읽을 시간만큼 더 둡니다.
    var toast by remember { mutableStateOf<Undo?>(null) }
    val a11y = LocalAccessibilityManager.current
    LaunchedEffect(toast) {
        val u = toast ?: return@LaunchedEffect
        delay(a11y?.calculateRecommendedTimeoutMillis(u.ms, containsIcons = false, containsText = true, containsControls = true) ?: u.ms)
        if (toast === u) {
            toast = null
            u.onEnd()
        }
    }
    val show: (Undo) -> Unit = { u ->
        toast?.onEnd?.invoke()
        toast = u
    }
    val toggleTodo: (Task) -> Unit = { t ->
        val wasDone = t.isDone(today)
        TaskStore.toggle(t.id, today)
        if (wasDone) {
            recent = recent - t.id
            if (toast?.tag == t.id) toast = null
        } else {
            recent = recent + t.id
            show(
                Undo(
                    "‘${t.title}’ 완료", PAGE_TODO, tag = t.id,
                    onUndo = {
                        TaskStore.toggle(t.id, today)
                        recent = recent - t.id
                    },
                    onEnd = { recent = recent - t.id },
                ),
            )
        }
    }
    // 할 일 줄 팝업: 타이머 맞추기 · (할 일 페이지) 이번 근무로 옮기기 · 이름 고치기 · 지우기 · 앱에서 자세히 고치기
    val dutyName = settings.presets.firstOrNull { it.id == settings.presetLoaded }?.name?.takeIf { it.isNotBlank() }
    val rowMenu: (Task, Boolean) -> List<RowMenuItem> = { t, inDuty ->
        val tint = @Composable { v: ImageVector -> Icon(v, contentDescription = null, tint = Lk.Body, modifier = Modifier.size(20.dp)) }
        buildList {
            add(
                RowMenuItem("타이머 맞추기", icon = { Icon(painterResource(R.drawable.ic_alarm), contentDescription = null, tint = Lk.Body, modifier = Modifier.size(20.dp)) }) {
                    menuId = null
                    panel = Panel.NONE
                    timerLabel = itemText(t.title)
                    askingAlarm = true
                },
            )
            // 근무로 옮기기: 받은 근무가 있고 근무 페이지를 쓸 때, 반복(루틴)이 아닌 할 일만. 할 일에서 빼서 그 근무 목록 맨 아래(시각 없는 줄)로.
            val shift = settings.presetApplied
            if (!inDuty && preset && shift != null && dutyName != null && !t.isRoutine && PAGE_DUTY in pages) {
                add(
                    RowMenuItem("${withRo("$dutyName 근무")} 옮기기", icon = { tint(Icons.Outlined.Refresh) }) {
                        menuId = null
                        TaskStore.update(t.copy(shift = shift, date = null, carried = null))
                        show(Undo("‘${t.title}’ ${withRo("$dutyName 근무")} 옮김", PAGE_TODO, onUndo = { TaskStore.update(t) }))
                    },
                )
            }
            add(
                RowMenuItem("이름 고치기", icon = { tint(Icons.Outlined.Edit) }) {
                    menuId = null
                    editingId = t.id
                },
            )
            add(
                RowMenuItem("지우기", danger = true, icon = { Icon(Icons.Outlined.Delete, contentDescription = null, tint = Lk.Missed, modifier = Modifier.size(20.dp)) }) {
                    menuId = null
                    TaskStore.delete(t.id)
                    show(Undo("‘${t.title}’ 지움", if (inDuty) PAGE_DUTY else PAGE_TODO, onUndo = { TaskStore.restore(t) }))
                },
            )
            add(
                RowMenuItem("앱에서 자세히 고치기", icon = { tint(Icons.AutoMirrored.Outlined.ExitToApp) }) {
                    menuId = null
                    onOpenApp()
                },
            )
        }
    }
    // 페이지를 넘기거나 목록 패널을 열면 팝업을 닫습니다.
    LaunchedEffect(page, panel) { menuId = null }
    // 교대 받기: 앞 근무에 못 끝낸 항목이 있으면 카드 자리에서 가져올지 고르고, 받으면 10초 되돌리기
    val head = remember(settings, now) { settings.dutyHead(LocalDateTime.now()) }
    var handoff by remember { mutableStateOf<DutyHead?>(null) }
    val pendingDuty = duty.filter { it.doneOn == null }
    val take: (DutyHead, Boolean) -> Unit = { h, carry ->
        val switching = h.shift != settings.presetApplied
        val n = if (switching) pendingDuty.size else 0
        val snap = TaskStore.snapshot()
        val (cleared, unmuted) = TaskStore.receive(h.target, h.shift, carry)
        panel = Panel.NONE
        handoff = null
        val verb = if (h.stale != null) "시작했어요" else "받았어요"
        show(
            Undo(
                when {
                    !switching -> "${h.target.name} 근무를 $verb"
                    n == 0 -> "${h.target.name} 할 일로 바뀌었어요"
                    carry -> "미체크 ${n}개를 가져왔어요"
                    else -> "미체크 ${n}개를 지웠어요"
                },
                PAGE_DUTY,
                sub = listOfNotNull(if (cleared > 0) "포켓북 체크 ${cleared}개 지움" else null, if (unmuted) "루틴 알림 켬" else null).joinToString(" · "),
                ms = 10_000,
                onUndo = { TaskStore.restore(snap) },
            ),
        )
        scope.launch {
            dutyTop.scrollTo(0)
            dutyBottom.scrollTo(0)
        }
    }
    // 며칠 안 써서 근무를 건너뛴 뒤(stale)엔 지난 근무 미체크를 가져올지 묻지 않고 지움(10초 되돌리기 토스트)
    val receive: (DutyHead) -> Unit = { h ->
        if (h.stale == null && h.shift != settings.presetApplied && pendingDuty.isNotEmpty()) {
            handoff = h
            panel = Panel.HANDOFF
        } else {
            take(h, false)
        }
    }
    val offAlarm: (Alarm) -> Unit = { a ->
        Alarms.cancel(context, a.id)
        if (alarms.size <= 1 && panel == Panel.ALARMS) panel = Panel.NONE
        show(Undo(if (a.label.isNotEmpty()) "‘${a.label}’ 알람 끔" else "${hhmm(a.at)} 알람 끔", page, onUndo = { Alarms.restore(context, a) }))
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(Lk.Scrim)
            .onSizeChanged { height = it.height }
            // 위로 밀면 잠금 해제
            .draggable(
                // 첫 움직임이 onDragStarted 보다 먼저 와서, 시작은 여기서(움직이던 중이면 그 자리부터)
                rememberDraggableState { dy ->
                    if (!dragging) {
                        dragY = lift.value
                        dragging = true
                    }
                    dragY = (dragY + dy).coerceAtMost(0f)
                },
                Orientation.Vertical,
                onDragStopped = { v ->
                    lift.snapTo(dragY)
                    dragging = false
                    val open = dragY + project(v) < -with(density) { UNLOCK_DRAG.toPx() }
                    if (open) onUnlock()
                    lift.animateTo(if (open) -height.toFloat() else 0f, LIFT, v)
                },
            )
            .systemBarsPadding()
            .imePadding(),
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .graphicsLayer {
                    val y = if (dragging) dragY else lift.value
                    translationY = y
                    alpha = 1f - (-y / (UNLOCK_DRAG.toPx() * 2)).coerceIn(0f, 1f)
                }
                .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            if (!askingAlarm && !practicing) ClockRow()
            // 체험: 시계 자리에 단계 안내. 적는 동안에도 단계를 이어 가도록 늘 두고 보이기만 끔
            if (practicing) {
                PracticeCoach(
                    PracticeSignals(
                        page = page,
                        dutyShift = settings.dutyShift,
                        dutyDone = duty.count { it.doneOn != null },
                        todoDone = all.count { it.shift == null && it.doneOn == today },
                        todoCount = all.count { it.shift == null },
                        menuOpen = menuId != null,
                        donePanel = panel == Panel.DONE,
                        notis = notis.size,
                        hits = hits.size,
                        alarms = alarms.size,
                        shortcutPanel = panel == Panel.SHORTCUTS,
                    ),
                    pocketPage = PAGE_POCKET,
                    noti = NotiListener.available(context),
                    hasAlarm = shortcuts.any { it?.id == Shortcut.ALARM },
                    show = !typing && !askingAlarm,
                    onEnd = onUnlock,
                )
            }
            if (!typing && !askingAlarm && hits.isNotEmpty()) {
                KeywordCards(
                    hits, kwOpen,
                    onExpand = { kwOpen = it.key },
                    onOk = { h ->
                        KeywordAlert.dismiss(context, h.key)
                        show(Undo("키워드 알림을 확인했어요", page, onUndo = { KeywordAlert.restore(context, h) }))
                    },
                    onOpen = onOpenHit,
                    onTodo = { h ->
                        val t = TaskStore.add(KeywordAlert.todoText(h), top = true)
                        KeywordAlert.dismiss(context, h.key)
                        show(
                            Undo("할 일에 추가했어요", page, onUndo = {
                                t?.let { TaskStore.delete(it.id) }
                                KeywordAlert.restore(context, h)
                            }),
                        )
                    },
                )
            }
            if (!typing && !askingAlarm && alarms.isNotEmpty()) {
                AlarmRow(alarms, panel == Panel.ALARMS, onToggleList = { if (panel == Panel.ALARMS) closePanel() else panel = Panel.ALARMS }, onOff = offAlarm)
            }
            // 페이지가 하나면 탭 없이(고를 것이 없는 탭 하나는 빈 알약처럼 보임)
            PageRow(
                tabs = if (pages.size < 2) null else {
                    {
                        PageTabs(
                            pages.map {
                                when (it) {
                                    PAGE_DUTY -> "근무"
                                    PAGE_POCKET -> "포켓북"
                                    else -> "할 일"
                                }
                            },
                            pager.currentPage + pager.currentPageOffsetFraction,
                            pager.currentPage,
                        ) { i -> scope.launch { pager.animateScrollToPage(i) } }
                    }
                },
                bell = if ((page != PAGE_TODO || hideTodo) && NotiListener.available(context)) {
                    { BellButton(notis, panel == Panel.NOTIS) { if (panel == Panel.NOTIS) closePanel() else panel = Panel.NOTIS } }
                } else null,
            ) { SettingsButton { onOpen(MainActivity.settingsIntent(context)) } }

            // 카드: 세 페이지의 목록, 그 자리를 채우는 알림·알람 목록, 아래 되돌리기 토스트
            val cardShape = RoundedCornerShape(24.dp)
            // 카드 바탕: 빈 '할 일' 페이지에선 넘기는 만큼 사라짐(패널이 열리면 늘 보임)
            val todoIndex = pages.indexOf(PAGE_TODO)
            val coverAlpha = {
                if (!hideTodo || todoIndex < 0 || panel != Panel.NONE) 1f
                else abs(pager.currentPage + pager.currentPageOffsetFraction - todoIndex).coerceIn(0f, 1f)
            }
            Box(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .drawBehind {
                        val a = coverAlpha()
                        if (a > 0f) {
                            val outline = cardShape.createOutline(size, layoutDirection, this)
                            drawOutline(outline, Lk.Cover, alpha = a)
                            drawOutline(outline, Lk.Edge.brush, alpha = a, style = Stroke(Lk.Edge.width.toPx()))
                        }
                    }
                    .clip(cardShape),
            ) {
                val listAlpha by animateFloatAsState(if (panel != Panel.NONE) 0f else 1f, tween(200), label = "list")
                HorizontalPager(
                    pager,
                    Modifier
                        .fillMaxSize()
                        .graphicsLayer { alpha = listAlpha },
                    userScrollEnabled = panel == Panel.NONE && !typing,
                    verticalAlignment = Alignment.Top,
                ) { i ->
                    when (pages[i]) {
                        PAGE_DUTY -> DutyPage(duty, head, settings, now, dutyTop, dutyBottom, editingId, { editingId = it }, menuId, { menuId = it }, { rowMenu(it, true) }, receive)
                        PAGE_POCKET -> PocketPage(pockets) { p ->
                            val old = p.checks
                            TaskStore.clearPocketChecks(p.id)
                            show(Undo("체크 ${old.size}개 지움", PAGE_POCKET, onUndo = { TaskStore.setPocketChecks(p.id, old) }))
                        }
                        else -> if (hideTodo) Box(Modifier.fillMaxSize()) else TodoPage(
                            todo, done, today, listState, editingId, { editingId = it }, menuId, { menuId = it }, { rowMenu(it, false) }, toggleTodo,
                            onOpenDone = { panel = Panel.DONE },
                            notis = notis,
                            rail = NotiListener.available(context),
                            onRail = { panel = Panel.NOTIS },
                            addInCard = addInCard,
                            onAdd = { adding = true },
                            dutyPage = PAGE_DUTY in pages,
                        )
                    }
                }
                val enter = expandVertically(tween(280, easing = Lk.Decel), expandFrom = Alignment.Top) + fadeIn(tween(280), initialAlpha = 0.4f)
                val exit = shrinkVertically(tween(200), shrinkTowards = Alignment.Top) + fadeOut(tween(200), targetAlpha = 0.4f)
                Reveal(panel == Panel.NOTIS, enter = enter, exit = exit) {
                    NotiPanel(
                        notis,
                        onTap = { n -> closePanel(); onOpenNoti(n) },
                        onDismiss = { n -> NotiListener.dismiss(listOf(n.key)) },
                        onClearAll = {
                            NotiListener.dismiss(notis.map { it.key })
                            closePanel()
                        },
                        onClose = closePanel,
                    )
                }
                // 완료 목록은 카드 바닥의 완료 줄에서 열리니 아래에서 위로 펼칩니다.
                Reveal(
                    panel == Panel.DONE && done.isNotEmpty() && page == PAGE_TODO,
                    Modifier.align(Alignment.BottomCenter),
                    enter = expandVertically(tween(280, easing = Lk.Decel), expandFrom = Alignment.Bottom) + fadeIn(tween(280), initialAlpha = 0.4f),
                    exit = shrinkVertically(tween(200), shrinkTowards = Alignment.Bottom) + fadeOut(tween(200), targetAlpha = 0.4f),
                ) {
                    DonePanel(
                        done, today, onToggle = toggleTodo,
                        onClear = {
                            val gone = TaskStore.deleteDone(today)
                            if (gone.isNotEmpty()) show(Undo("완료한 할 일 ${gone.size}개 지움", PAGE_TODO, onUndo = { TaskStore.restoreAll(gone) }))
                        },
                        onClose = closePanel,
                    )
                }
                Reveal(panel == Panel.ALARMS && alarms.isNotEmpty(), enter = enter, exit = exit) {
                    AlarmPanel(alarms, onOff = offAlarm, onClose = closePanel)
                }
                Reveal(panel == Panel.SHORTCUTS, enter = enter, exit = exit) {
                    ShortcutPanel(settings, onClose = closePanel)
                }
                Reveal(panel == Panel.ADD_SHORTCUT, enter = enter, exit = exit) {
                    AddShortcutPanel(settings, addAt, onClose = closePanel)
                }
                Reveal(panel == Panel.HANDOFF && handoff != null && page == PAGE_DUTY, enter = enter, exit = exit) {
                    handoff?.let { h ->
                        HandoffPanel(h, pendingDuty, onCarry = { take(h, true) }, onDrop = { take(h, false) }, onCancel = {
                            closePanel()
                            handoff = null
                        })
                    }
                }
                // 토스트는 그 페이지에서만 보입니다.
                val visible = toast?.takeIf { it.page == null || it.page == page }
                var last by remember { mutableStateOf<Undo?>(null) }
                if (visible != null) last = visible
                Reveal(
                    visible != null,
                    Modifier
                        .align(Alignment.BottomCenter)
                        .padding(8.dp),
                    enter = slideInVertically(spring(stiffness = 500f)) { it / 3 } + scaleIn(initialScale = 0.96f) + fadeIn(),
                    exit = slideOutVertically(tween(160)) { it / 3 } + fadeOut(tween(160)),
                ) {
                    last?.let { u ->
                        ToastBar(
                            u,
                            onUndo = {
                                toast = null
                                u.onUndo()
                            },
                            onClose = {
                                if (toast === u) {
                                    toast = null
                                    u.onEnd()
                                }
                            },
                        )
                    }
                }
                if (blocking) {
                    Box(
                        Modifier
                            .matchParentSize()
                            .pointerInput(Unit) {
                                awaitPointerEventScope {
                                    while (true) awaitPointerEvent().changes.forEach { it.consume() }
                                }
                            },
                    )
                }
            }

            if (askingAlarm) {
                AlarmSheet(
                    onStart = { at, label ->
                        Alarms.add(context, at, label)
                        askingAlarm = false
                    },
                    onCancel = { askingAlarm = false },
                    onAllow = onAllowAlarm,
                    initialLabel = timerLabel,
                )
            } else {
                if ((addBar && editingId == null) || adding) {
                    AddBar(
                        adding = adding,
                        onAdding = { adding = it },
                        empty = todo.isEmpty(),
                        onAdd = { text ->
                            val t = TaskStore.add(text, top = true)
                            adding = false
                            if (t != null) {
                                scope.launch {
                                    pages.indexOf(PAGE_TODO).takeIf { it >= 0 && it != pager.currentPage }?.let { pager.animateScrollToPage(it) }
                                    listState.animateScrollToItem(0)
                                }
                                show(Undo("‘${t.title}’ 추가", PAGE_TODO, onUndo = { TaskStore.delete(t.id) }))
                            }
                        },
                    )
                }
                if (!typing) {
                    ShortcutGrid(
                        shortcuts, settings.shortcutStyle,
                        onTap = { _, sc -> onShortcut(sc) },
                        onEdit = { panel = Panel.SHORTCUTS },
                        onAdd = { i ->
                            addAt = i
                            panel = if (panel == Panel.ADD_SHORTCUT) Panel.NONE else Panel.ADD_SHORTCUT
                        },
                        // 길게 눌러 끌어 놓은 칸과 자리 바꾸기(빈 칸이면 옮김)
                        onMove = { from, to -> TaskStore.updateSettings { it.copy(shortcuts = it.shortcuts.swapCells(from, to)) } },
                    )
                    UnlockHint(locked || practicing, onUnlock)
                }
            }
        }
    }
}

/**
 * 할 일 페이지: 위는 할 일 목록(동그라미 · 글자 · 오른쪽 만든 시각), 끝낸 일이 있으면 카드 바닥에 '완료' 줄을 고정합니다.
 * 완료 줄은 목록 길이와 상관없이 늘 같은 자리(바닥)라 찾기 쉽고, 누르면 카드 자리에 완료 목록이 열립니다([onOpenDone]).
 * 알림이 있으면 목록 칸의 오른쪽 아래에 알림 세로 줄(알림판) — 그 폭만큼 줄을 비우고, 빈 안내는 목록 칸 전체의 가운데.
 */
@Composable
private fun TodoPage(
    list: List<Task>,
    done: List<Task>,
    today: Long,
    state: LazyListState,
    editingId: Long?,
    onEditing: (Long?) -> Unit,
    menuId: Long?,
    onMenu: (Long?) -> Unit,
    menuFor: (Task) -> List<RowMenuItem>,
    onToggle: (Task) -> Unit,
    onOpenDone: () -> Unit,
    notis: List<Noti>,
    rail: Boolean,
    onRail: () -> Unit,
    addInCard: Boolean,
    onAdd: () -> Unit,
    dutyPage: Boolean,
) {
    val showRail = rail && notis.isNotEmpty()
    // 알림 줄 44 + 사이 12
    val side = if (showRail) 56.dp else 0.dp
    Column(Modifier.fillMaxSize()) {
        Box(
            Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            LazyColumn(
                Modifier
                    .fillMaxSize()
                    .fadeEdges(scrolled = { state.scrolledPx() }),
                state = state,
                // 카드 안 추가 버튼(바닥에서 16 + 36)에 마지막 줄이 가리지 않게
                contentPadding = PaddingValues(top = 8.dp, bottom = if (addInCard) 64.dp else 24.dp),
            ) {
                if (list.isEmpty()) {
                    item(key = "empty") {
                        EmptyState(
                            Icons.Default.CheckCircle,
                            if (done.isEmpty()) "할 일이 없어요" else "오늘 할 일을 다 끝냈어요",
                            when {
                                done.isNotEmpty() -> "끝낸 일은 아래 완료에서 볼 수 있어요."
                                dutyPage -> "아래 할 일 추가로 적거나, 근무로 넘겨 교대 할 일을 보세요."
                                else -> "아래 할 일 추가로 적어요."
                            },
                            Modifier
                                .fillParentMaxHeight(1f)
                                .fillMaxWidth()
                                .padding(horizontal = side),
                        )
                    }
                }
                items(list, key = { it.id }) { t ->
                    Box(Modifier.animateItem().padding(end = side)) {
                        TodoRow(
                            t, on = t.isDone(today), today = today,
                            editing = t.id == editingId,
                            onEditing = { on -> onEditing(if (on) t.id else null) },
                            menuOpen = t.id == menuId,
                            onMenu = { o -> onMenu(if (o) t.id else null) },
                            menu = { menuFor(t) },
                            onToggle = { onToggle(t) },
                        )
                    }
                }
            }
            // 카드 안 추가 버튼: 동그라미 36 을 오른쪽·아래 16 씩(누르는 칸 44 는 12). 알림 세로 줄(오른쪽 12, 폭 44)과
            // 가운데 세로선이 같아 알림이 있든 없든 같은 자리이고, 알림 줄은 그 위 8 에 쌓는다.
            // 동그라미는 모서리 24 와 같은 중심이 되려면 간격 6(= 24 − 18)이라 모서리에 붙어 보여서 간격을 같게만 맞춤.
            if (addInCard) {
                Box(Modifier.align(Alignment.BottomEnd).padding(end = 12.dp, bottom = 12.dp)) { MemoButton(onAdd) }
            }
            // 되돌리기 토스트(카드 바닥에서 8 + 높이 56)에 가리지 않게: 완료 줄이 있으면 그 위 24, 없으면 52. 추가 버튼이 있으면 그 위.
            if (showRail) {
                val railBottom = if (addInCard) 60.dp else if (done.isEmpty()) 52.dp else 24.dp
                NotiRail(notis, onRail, Modifier.align(Alignment.BottomEnd).padding(end = 12.dp, bottom = railBottom))
            }
        }
        if (done.isNotEmpty()) DoneBar(done, today, onOpenDone)
    }
}

/** 오늘 끝낸 할 일(교대 프리셋이면 직접 적은 것만), 끝낸 순서대로. 방금 체크해 되돌리기 토스트가 떠 있는 것은 아직 제자리에 둡니다. */
internal fun doneToday(tasks: List<Task>, today: Long, recent: Set<Long> = emptySet(), preset: Boolean = false): List<Task> =
    tasks.filter { (!preset || it.shift == null) && it.isDone(today) && it.id !in recent }
        .sortedBy { it.doneAtOn(today) ?: 0L }

/**
 * 카드 바닥에 고정한 완료 줄(높이 48, 위 가는 선, 바탕 흰 6%): 강조색 체크 · '완료 3' · '마지막 21:54' · 위 화살표.
 * 누르면 카드 자리에 완료 목록이 열립니다.
 */
@Composable
private fun DoneBar(done: List<Task>, today: Long, onOpen: () -> Unit) {
    val accent = LocalLockAccent.current
    val last = done.lastOrNull()?.doneAtOn(today)
    Column {
        Box(
            Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Lk.Divider),
        )
        Press(
            onOpen,
            Modifier
                .fillMaxWidth()
                .height(48.dp)
                .semantics { contentDescription = "완료 ${done.size}개 보기" + (last?.let { ", 마지막 " + Fmt.clock(it, today) } ?: "") },
            shape = RoundedCornerShape(0.dp),
            color = Color.White.copy(alpha = 0.06f),
            contentAlignment = Alignment.CenterStart,
        ) {
            Row(Modifier.padding(start = 16.dp, end = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = accent, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("완료 ${done.size}", style = Lk.Body15, fontWeight = Lk.Strong, color = Lk.Text, modifier = Modifier.weight(1f))
                last?.let { Text("마지막 " + Fmt.clock(it, today), style = Lk.Caption.merge(Tnum), color = Lk.Muted) }
                Spacer(Modifier.width(4.dp))
                Icon(Icons.Default.KeyboardArrowUp, contentDescription = null, tint = Lk.Muted, modifier = Modifier.size(20.dp))
            }
        }
    }
}

/**
 * 완료 목록(카드 자리를 채우는 패널): 끝낸 순서대로, 줄마다 끝낸 시각. 동그라미를 누르면 다시 할 일로.
 * 지울 수 있는 것([Task.clearableOn])이 있으면 닫기 왼쪽에 '모두 지우기'(되돌리기 토스트).
 */
@Composable
private fun DonePanel(done: List<Task>, today: Long, onToggle: (Task) -> Unit, onClear: () -> Unit, onClose: () -> Unit) {
    val routines = done.any { !it.clearableOn(today) }
    PanelFrame(
        "완료 ${done.size}",
        "끝낸 순서예요. 동그라미를 누르면 다시 할 일로 돌아가요." + if (routines) " 루틴은 지우지 않고 내일 다시 나와요." else "",
        onClose,
        action = ("모두 지우기" to onClear).takeIf { done.any { it.clearableOn(today) } },
    ) {
        Box(Modifier.height(4.dp))
        done.forEach { t -> DoneRow(t, today) { onToggle(t) } }
    }
}

/** 완료 목록의 한 줄: 채운 동그라미(누르면 다시 할 일로) · 흐린 취소선 글자 · 오른쪽 끝낸 시각. */
@Composable
private fun DoneRow(task: Task, today: Long, onToggle: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 40.dp)
            .padding(start = 6.dp, end = 12.dp),
        verticalAlignment = Alignment.Top,
    ) {
        CheckCircle(true, Lk.Body, "체크 풀기: " + task.title, onClick = onToggle)
        Text(
            task.title,
            style = Lk.Body15,
            color = Lk.Muted,
            textDecoration = TextDecoration.LineThrough,
            modifier = Modifier
                .weight(1f)
                .padding(start = 2.dp, top = 10.dp, bottom = 10.dp),
        )
        task.doneAtOn(today)?.let { RowTime(Fmt.clock(it, today)) }
    }
}

/** 줄 오른쪽 작은 시각(13/18, 흐리게), 첫 줄 글자에 맞춰. */
@Composable
private fun RowTime(text: String) {
    Text(text, style = Lk.Caption.merge(Tnum), color = Lk.Muted, modifier = Modifier.padding(start = 8.dp, top = 11.dp))
}

/** 카드 안 '할 일 추가' 버튼(설정에서 '카드 안'): 강조색 동그라미. */
@Composable
private fun MemoButton(onClick: () -> Unit) {
    val accent = LocalLockAccent.current
    Press(onClick, Modifier.size(44.dp).semantics { contentDescription = "할 일 추가" }) {
        Box(Modifier.size(36.dp).background(accent, CircleShape), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Add, contentDescription = null, tint = Lk.OnAccent, modifier = Modifier.size(20.dp))
        }
    }
}

/**
 * 할 일 한 줄: 동그라미 · 글자(15/20, 어절 단위 줄바꿈, 말줄임 없음). 동그라미를 눌러야만 체크되고,
 * 글씨를 누르거나 길게 누르면 그 줄 아래에 팝업([RowMenu]: 타이머 · 근무로 옮기기 · 이름 고치기 · 지우기 · 앱에서 자세히).
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun TodoRow(
    task: Task,
    on: Boolean,
    today: Long,
    editing: Boolean,
    onEditing: (Boolean) -> Unit,
    menuOpen: Boolean,
    onMenu: (Boolean) -> Unit,
    menu: () -> List<RowMenuItem>,
    onToggle: () -> Unit,
) {
    val haptics = LocalHapticFeedback.current
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 40.dp)
            .padding(start = 6.dp, end = 8.dp),
        verticalAlignment = Alignment.Top,
    ) {
        CheckCircle(on, Lk.Body, (if (on) "체크 풀기: " else "완료: ") + task.title, onClick = {
            onToggle()
        }, enabled = !editing)
        if (editing) {
            RenameField(task, onDone = { onEditing(false) }, modifier = Modifier.weight(1f))
        } else {
            Box(Modifier.weight(1f)) {
                Text(
                    task.title,
                    style = Lk.Body15,
                    color = if (on) Lk.Muted else Lk.Text,
                    textDecoration = if (on) TextDecoration.LineThrough else null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 2.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .combinedClickable(
                            enabled = !on,
                            onClickLabel = "메뉴 열기",
                            onClick = { onMenu(true) },
                            onLongClick = {
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                onMenu(true)
                            },
                            onLongClickLabel = "메뉴 열기",
                        )
                        .padding(top = 10.dp, bottom = 10.dp),
                )
                RowMenu(menuOpen, menu, onDismiss = { onMenu(false) })
            }
            // 만든 시각(오늘이면 시:분, 어제, 그 전은 월/일)
            RowTime(Fmt.clock(task.createdAt, today))
        }
    }
}

/** 길게 눌러 여는 이름 고치기 칸(강조 테두리 2, 모서리 12)과 오른쪽 저장. 키보드 완료도 저장, 비우거나 그대로면 저장하지 않고 닫힘. */
@Composable
private fun RenameField(task: Task, onDone: () -> Unit, modifier: Modifier) {
    val accent = LocalLockAccent.current
    var text by remember { mutableStateOf(TextFieldValue(task.title, TextRange(task.title.length))) }
    val focus = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    val windowFocused = LocalWindowInfo.current.isWindowFocused
    LaunchedEffect(windowFocused) { if (windowFocused) focus.requestFocus() }
    // 키보드를 내리면 고치기를 취소합니다.
    CloseWhenImeHides(onClose = onDone)
    val save = {
        val title = text.text.trim()
        if (title.isNotEmpty() && title != task.title) TaskStore.update(task.copy(title = title))
        // 포커스를 비워 둬야 남은 키 입력이 옆 줄 동그라미로 넘어가 체크되지 않습니다.
        focusManager.clearFocus()
        onDone()
    }
    Row(modifier.padding(start = 2.dp), verticalAlignment = Alignment.CenterVertically) {
        BasicTextField(
            value = text,
            onValueChange = { text = it },
            textStyle = Lk.Body15.copy(color = Lk.Text),
            cursorBrush = SolidColor(accent),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { save() }),
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 4.dp)
                .background(Lk.Control, RoundedCornerShape(12.dp))
                .border(2.dp, accent, RoundedCornerShape(12.dp))
                .padding(horizontal = 10.dp, vertical = 6.dp)
                .focusRequester(focus)
                .semantics { contentDescription = "${task.title} 이름 고치기" },
        )
        Spacer(Modifier.width(4.dp))
        SmallButton("저장", save, filled = true)
    }
}

/** 근무 줄 상태. 앱이 아는 것은 체크되지 않았다는 사실뿐이라 '놓침'이 아니라 '미체크'라고 씁니다. */
internal enum class Duty { MISSED, NEXT, REST, DONE }

/**
 * 시각순 근무 목록의 줄마다 상태: 끝냄, 앞 근무에서 가져왔거나 시각이 지나고 [GRACE_MS] 넘게 안 함 = 미체크,
 * 그 밖의 첫 안 한 시각 항목 = 다음(유예 안의 항목이 여럿이면 가장 빠른 것만), 나머지. 시각 없는 줄은 늘 나머지.
 */
internal fun dutyStates(list: List<Task>, now: Long): Map<Long, Duty> {
    var next: Long? = null
    return list.associate { t ->
        val due = t.due
        t.id to when {
            t.doneOn != null -> Duty.DONE
            t.carried != null -> Duty.MISSED
            due == null -> Duty.REST
            due + GRACE_MS < now -> Duty.MISSED
            next == null -> {
                next = t.id
                Duty.NEXT
            }
            else -> Duty.REST
        }
    }
}

/**
 * 근무 목록 순서: 앞 근무에서 가져온 것이 맨 위(가져올 때 정한 순서, 새 근무 시각표로 다시 재지 않음),
 * 그다음 시각순(자정을 넘는 Night 도), 시각 없는 항목은 맨 아래.
 */
internal fun dutyOrder(list: List<Task>): List<Task> =
    list.sortedWith(compareBy({ it.carried == null }, { if (it.carried != null) it.order else it.due ?: Long.MAX_VALUE }, { it.order }))

/** '{이름}로/으로'. 받침(한글)이나 n·m·ng 로 끝나는 영어 이름이면 '으로'. ㄹ 받침은 '로'. */
internal fun withRo(name: String): String {
    val c = name.trimEnd().lastOrNull() ?: return name
    val eu = when (c) {
        in '가'..'힣' -> ((c - '가') % 28).let { it != 0 && it != 8 }
        else -> c.lowercaseChar() in "mn" || name.endsWith("ng", ignoreCase = true)
    }
    return name + if (eu) "으로" else "로"
}

/**
 * 근무 위 칸 나누기: [now] 늘 보이는 것(미체크 · 시각이 된 것 · 다음 시각의 것, 같은 시각이면 모두),
 * [later] 그 뒤 안 한 것, [done] 끝낸 것. 모두 [timed] 순서 그대로. [keep] 은 방금 체크해 잠깐 제자리에 둘 것.
 */
internal class TimedSplit(val now: List<Task>, val later: List<Task>, val done: List<Task>)

internal fun splitTimed(timed: List<Task>, states: Map<Long, Duty>, now: Long, keep: Set<Long> = emptySet()): TimedSplit {
    val nextDue = timed.firstOrNull { states[it.id] == Duty.NEXT }?.due
    val (done, open) = timed.partition { it.doneOn != null && it.id !in keep }
    val (cur, later) = open.partition { t ->
        val due = t.due
        t.id in keep || states[t.id] == Duty.MISSED || due == null || due <= now || (nextDue != null && due <= nextDue)
    }
    return TimedSplit(cur, later, done)
}

/**
 * 근무 페이지: 맨 위 상태(교대 받기 · 근무 중)는 고정, 그 아래 두 칸이 따로 스크롤.
 * - 위 '지금 할 일': 시각 있는 항목 중 미체크 · 시각이 된 것 · 다음 것만. 끝낸 것과 나중 것은 '이후 N개 · HH:MM부터' 한 줄로 접어 두고
 *   누르면 전체 시간표. 방금 체크한 것은 4초 동안 제자리에 남았다가 접힘(눌린 게 보이고 바로 되돌릴 수 있게).
 * - 아래 '이번 근무 할 일': 시각 없는 항목(앞 근무에서 넘어온 것이 맨 위). 끝낸 것도 제자리에 체크 시각과 함께, 끝낸 수/전체와 진행 막대.
 * 두 칸은 내용만큼 차지하고 둘 다 넘치면 반반([DutySplitLayout]). 시간별만 있는 프리셋은 접지 않고 전체 시간표 하나.
 */
@Composable
private fun DutyPage(
    list: List<Task>,
    head: DutyHead?,
    s: Settings,
    now: Long,
    topScroll: ScrollState,
    bottomScroll: ScrollState,
    editingId: Long?,
    onEditing: (Long?) -> Unit,
    menuId: Long?,
    onMenu: (Long?) -> Unit,
    menuFor: (Task) -> List<RowMenuItem>,
    onReceive: (DutyHead) -> Unit,
) {
    val today = Day.today()
    val states = dutyStates(list, now)
    val missed = states.count { it.value == Duty.MISSED }
    val nextAt = list.firstOrNull { states[it.id] == Duty.NEXT }?.due
    val pending = list.count { it.doneOn == null }
    var open by remember { mutableStateOf(setOf<Long>()) }
    // 방금 체크한 줄: 위 칸에서 4초 동안 접지 않음(마지막 체크부터)
    var recent by remember { mutableStateOf(setOf<Long>()) }
    LaunchedEffect(recent) {
        if (recent.isNotEmpty()) {
            delay(4_000)
            recent = emptySet()
        }
    }
    var showAll by remember(s.presetApplied) { mutableStateOf(false) }
    Column(Modifier.fillMaxSize()) {
        DutyHeader(head, s, now, missed, nextAt, pending, onReceive)
        if (list.isEmpty()) {
            EmptyState(Icons.Outlined.DateRange, "이번 근무 할 일이 없어요", "앱 › 설정 › 교대 프리셋에서 적어요.", Modifier.weight(1f).fillMaxWidth())
            return@Column
        }
        // 위: 시각 있는 것(넘어온 것 먼저, dutyOrder 그대로) · 아래: 시각 없는 것(넘어온 것 먼저)
        val timed = list.filter { itemMinute(it.title) != null }
        val untimed = list - timed.toSet()
        val row: @Composable (Task, Boolean) -> Unit = { t, checklist ->
            DutyRow(
                t, states[t.id] ?: Duty.REST, today,
                editing = t.id == editingId,
                onEditing = { on -> onEditing(if (on) t.id else null) },
                menuOpen = t.id == menuId,
                onMenu = { o -> onMenu(if (o) t.id else null) },
                menu = { menuFor(t) },
                subsOpen = t.id in open,
                onSubs = { open = if (t.id in open) open - t.id else open + t.id },
                checklist = checklist,
                onToggled = { if (t.doneOn == null) recent = recent + t.id },
            )
        }
        val carriedLabel = @Composable { rows: List<Task> ->
            rows.firstOrNull { it.carried != null }?.let { t ->
                Text("${t.carried}에서 넘어옴", style = Lk.Caption, color = Lk.Muted, modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 4.dp))
            }
        }
        // 넘어온 줄 묶음 끝 선
        val rows = @Composable { items: List<Task>, checklist: Boolean ->
            carriedLabel(items)
            val lastCarried = items.lastOrNull { it.carried != null }?.id
            items.forEach { t ->
                key(t.id) {
                    row(t, checklist)
                    if (t.id == lastCarried && t.id != items.last().id) {
                        Box(Modifier.padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 4.dp).fillMaxWidth().height(1.dp).background(Lk.Divider))
                    }
                }
            }
        }
        val topSection = @Composable {
            if (untimed.isEmpty()) {
                // 시간별만: 접으면 거의 비므로 전체 시간표(예전처럼 묶음 이름 없이)
                ScrollArea(topScroll, Modifier.fillMaxSize()) { rows(timed, false) }
            } else {
                val split = splitTimed(timed, states, now, recent)
                val doneN = timed.count { it.doneOn != null }
                val foldable = split.later.isNotEmpty() || split.done.isNotEmpty()
                Column {
                    SectionHead(
                        if (showAll) "시간별 전체" else "지금 할 일",
                        "끝낸 $doneN/${timed.size}",
                        expanded = if (foldable || showAll) showAll else null,
                    ) { showAll = !showAll }
                    ScrollArea(topScroll, Modifier.weight(1f, fill = false)) {
                        if (showAll) {
                            rows(timed, false)
                        } else {
                            rows(split.now, false)
                            if (split.now.isEmpty()) {
                                Text(
                                    if (split.later.isEmpty()) "시간별 할 일을 다 했어요" else "지금 할 시간별 일은 없어요",
                                    style = Lk.Caption,
                                    color = Lk.Muted,
                                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
                                )
                            }
                        }
                        if (foldable) FoldLine(showAll, split) { showAll = !showAll }
                    }
                }
            }
        }
        val bottomSection = @Composable {
            val doneN = untimed.count { it.doneOn != null }
            Column {
                if (timed.isNotEmpty()) Box(Modifier.fillMaxWidth().height(1.dp).background(Lk.Divider))
                SectionHead("이번 근무 할 일", "$doneN/${untimed.size}")
                ProgressLine(if (untimed.isEmpty()) 0f else doneN.toFloat() / untimed.size)
                ScrollArea(bottomScroll, Modifier.weight(1f, fill = false)) { rows(untimed, true) }
            }
        }
        when {
            untimed.isEmpty() -> Box(Modifier.weight(1f)) { topSection() }
            timed.isEmpty() -> Box(Modifier.weight(1f)) { bottomSection() }
            else -> DutySplitLayout(Modifier.weight(1f), topSection, bottomSection)
        }
    }
}

/** 칸 안 스크롤: 위는 스크롤한 만큼, 아래는 더 있을 때만 흐리게. 마지막 줄 아래 8. */
@Composable
private fun ScrollArea(scroll: ScrollState, modifier: Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier
            .fillMaxWidth()
            .fadeEdges(scrolled = { scroll.value.toFloat() }, moreBelow = { scroll.canScrollForward })
            .verticalScroll(scroll)
            .padding(bottom = 8.dp),
        content = content,
    )
}

/**
 * 위·아래 두 칸 높이: 둘 다 들어가면 위는 내용만큼·아래는 나머지, 넘치면 짧은 쪽은 내용만큼·긴 쪽이 나머지,
 * 둘 다 반을 넘으면 반반. 칸 안은 각자 스크롤.
 */
@Composable
private fun DutySplitLayout(modifier: Modifier, top: @Composable () -> Unit, bottom: @Composable () -> Unit) {
    Layout(contents = listOf(top, bottom), modifier = modifier) { (tm, bm), c ->
        val h = c.maxHeight
        val w = c.maxWidth
        val topNeed = tm.sumOf { it.maxIntrinsicHeight(w) }
        val bottomNeed = bm.sumOf { it.maxIntrinsicHeight(w) }
        val half = h / 2
        val topH = when {
            topNeed + bottomNeed <= h || topNeed <= half -> topNeed
            bottomNeed <= half -> h - bottomNeed
            else -> half
        }.coerceIn(0, h)
        val t = tm.map { it.measure(Constraints.fixed(w, topH)) }
        val b = bm.map { it.measure(Constraints.fixed(w, h - topH)) }
        layout(w, h) {
            t.forEach { it.place(0, 0) }
            b.forEach { it.place(0, topH) }
        }
    }
}

/** 위 칸 맨 아래 접기 줄(높이 40, 누르면 접고 폄): '이후 4개 · 04:00부터 · 끝낸 2' / '지금 할 것만 보기'. */
@Composable
private fun FoldLine(all: Boolean, split: TimedSplit, onClick: () -> Unit) {
    val text = if (all) {
        "지금 할 것만 보기"
    } else {
        listOfNotNull(
            split.later.takeIf { it.isNotEmpty() }?.let { l -> "이후 ${l.size}개" + (l.first().due?.let { " · ${hhmm(it)}부터" } ?: "") },
            split.done.takeIf { it.isNotEmpty() }?.let { "끝낸 ${it.size}" },
        ).joinToString(" · ")
    }
    Row(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 40.dp)
            .clickable(role = Role.Button, onClickLabel = if (all) "접기" else "시간별 전체 보기", onClick = onClick)
            .padding(start = 16.dp, end = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // 접고 펴는 표시(⌄/⌃)는 묶음 이름 줄에만 — 같은 버튼 표시가 두 번 보이지 않게
        Text(text, style = Lk.Caption.merge(Tnum), color = Lk.Muted, modifier = Modifier.weight(1f))
    }
}

/** 이번 근무 할 일 진행 막대(높이 3, 옆 16): 바탕 흰 10% 위 강조색. */
@Composable
private fun ProgressLine(fraction: Float) {
    val accent = LocalLockAccent.current
    Box(
        Modifier
            .padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 4.dp)
            .fillMaxWidth()
            .height(3.dp)
            .background(Lk.Divider, CircleShape),
    ) {
        Box(Modifier.fillMaxWidth(fraction.coerceIn(0f, 1f)).fillMaxHeight().background(accent, CircleShape))
    }
}

/**
 * 근무 페이지 묶음 이름(13/18 600 흐리게, 위 12): '지금 할 일 · 끝낸 1/6', '이번 근무 할 일 1/3'.
 * [expanded] 가 있으면 줄 전체가 접고 펴는 버튼(오른쪽 ⌄/⌃) — 펼친 시간표가 길어 아래 접기 줄까지 내리지 않아도 되게.
 */
@Composable
private fun SectionHead(title: String, right: String = "", expanded: Boolean? = null, onClick: () -> Unit = {}) {
    Row(
        Modifier
            .fillMaxWidth()
            .then(if (expanded != null) Modifier.clickable(role = Role.Button, onClickLabel = if (expanded) "지금 할 것만 보기" else "시간별 전체 보기", onClick = onClick) else Modifier)
            .padding(start = 16.dp, end = if (expanded != null) 12.dp else 16.dp, top = 12.dp, bottom = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(title, style = Lk.Caption, fontWeight = Lk.Strong, color = Lk.Muted, modifier = Modifier.weight(1f))
        if (right.isNotEmpty()) Text(right, style = Lk.Caption.merge(Tnum), color = Lk.Muted)
        if (expanded != null) {
            Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Lk.Muted, modifier = Modifier.padding(start = 4.dp).size(18.dp))
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun DutyRow(
    task: Task,
    st: Duty,
    today: Long,
    editing: Boolean,
    onEditing: (Boolean) -> Unit,
    menuOpen: Boolean,
    onMenu: (Boolean) -> Unit,
    menu: () -> List<RowMenuItem>,
    subsOpen: Boolean,
    onSubs: () -> Unit,
    checklist: Boolean = false,
    onToggled: () -> Unit = {},
) {
    val haptics = LocalHapticFeedback.current
    val time = itemMinute(task.title)?.let { "%02d:%02d".format(it / 60, it % 60) } ?: ""
    val strong = st == Duty.MISSED || st == Duty.NEXT
    val on = st == Duty.DONE
    val doneAt = task.doneAtOn(task.doneOn ?: today)?.let(::hhmm)
    val text = itemText(task.title)
    val subs = task.subs
    Column {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(start = 6.dp, end = 16.dp),
            verticalAlignment = Alignment.Top,
        ) {
            CheckCircle(
                on,
                if (st == Duty.MISSED) Lk.Missed else Lk.Body,
                (if (on) "체크 풀기: " else "완료: ") + listOf(time, text).filter { it.isNotEmpty() }.joinToString(" ") +
                    (if (subs.isNotEmpty()) ", 하위 항목 ${subs.size}개 모두" else "") +
                    when (st) {
                        Duty.MISSED -> ", 미체크"
                        Duty.NEXT -> ", 다음"
                        else -> ""
                    } + (doneAt?.let { ", $it 체크" } ?: ""),
                onClick = {
                    onToggled()
                    TaskStore.toggle(task.id, task.doneOn ?: today)
                },
                enabled = !editing,
            )
            // 시각 칸: 시각이 있거나 미체크·다음 표시가 있을 때만(이번 근무 할 일은 글자를 동그라미 바로 옆에).
            // 폭은 글꼴 배율만큼 넓혀 '00:00'·'미체크'가 큰 글씨에서도 한 줄에 들어가게.
            if (time.isNotEmpty() || strong) Column(
                Modifier
                    .padding(start = 2.dp, top = 10.dp)
                    .width(dutyTimeWidth()),
            ) {
                if (time.isNotEmpty()) {
                    Text(
                        time,
                        style = Lk.Body15.merge(TextStyle(fontFeatureSettings = "tnum")),
                        fontWeight = if (strong) Lk.Strong else FontWeight.Normal,
                        color = when (st) {
                            Duty.MISSED -> Lk.Missed
                            Duty.NEXT -> Lk.Text
                            else -> Lk.Muted
                        },
                        maxLines = 1,
                    )
                }
                if (strong) {
                    // 시각 없는 줄(넘어온 이번 근무 할 일)은 표시를 첫 줄 자리에, 글자 첫 줄과 같은 높이 가운데로
                    val firstLine = with(LocalDensity.current) { Lk.Body15.lineHeight.toDp() }
                    Box(Modifier.then(if (time.isEmpty()) Modifier.height(firstLine) else Modifier), contentAlignment = Alignment.CenterStart) {
                        Text(
                            if (st == Duty.MISSED) "미체크" else "다음",
                            style = Lk.Caption,
                            fontWeight = Lk.Strong,
                            color = if (st == Duty.MISSED) Lk.Missed else Lk.Text,
                            maxLines = 1,
                        )
                    }
                }
            }
            if (editing) {
                RenameField(task, onDone = { onEditing(false) }, modifier = Modifier.weight(1f).padding(start = 10.dp))
            } else {
                Box(Modifier.weight(1f).padding(start = 12.dp)) {
                RowMenu(menuOpen, menu, onDismiss = { onMenu(false) })
                Column(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .combinedClickable(
                            onClickLabel = "메뉴 열기",
                            onClick = { onMenu(true) },
                            onLongClick = {
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                onMenu(true)
                            },
                            onLongClickLabel = "메뉴 열기",
                        )
                        .padding(vertical = 10.dp),
                ) {
                    Text(
                        text,
                        style = Lk.Body15,
                        fontWeight = if (strong) Lk.Strong else FontWeight.Normal,
                        color = when (st) {
                            Duty.MISSED -> Lk.Missed
                            Duty.NEXT -> Lk.Text
                            Duty.DONE -> Lk.Muted
                            Duty.REST -> Lk.Body
                        },
                        // 체크리스트(이번 근무 할 일)는 끝낸 것도 읽기 쉽게 취소선 없이, 체크 시각은 오른쪽에
                        textDecoration = if (on && !checklist) TextDecoration.LineThrough else null,
                    )
                    if (doneAt != null && !checklist) Text("$doneAt 체크", style = Lk.Caption.merge(TextStyle(fontFeatureSettings = "tnum")), color = Lk.Muted)
                }
                }
            }
            if (doneAt != null && checklist && !editing) {
                Text(doneAt, style = Lk.Caption.merge(TextStyle(fontFeatureSettings = "tnum")), color = Lk.Muted, modifier = Modifier.padding(start = 8.dp, top = 12.dp))
            }
            if (subs.isNotEmpty() && !editing) {
                Box(Modifier.padding(start = 8.dp)) {
                    ChevronChip(
                        "${task.subsDone.size}/${subs.size}", subsOpen,
                        "$text 하위 항목 ${subs.size}개 중 ${task.subsDone.size}개 완료, ${if (subsOpen) "접기" else "펼치기"}",
                        onSubs,
                    )
                }
            }
        }
        if (subsOpen) {
            subs.forEachIndexed { i, sub ->
                val sOn = i in task.subsDone
                // 하위 줄은 근무 내용 칸에 맞춰(동그라미 104), 시각·체크 시각은 따로 두지 않습니다.
                Row(Modifier.fillMaxWidth().padding(start = 94.dp, end = 16.dp), verticalAlignment = Alignment.Top) {
                    CheckCircle(sOn, Lk.Body, (if (sOn) "체크 풀기: " else "완료: ") + "$sub ($time $text)".replace("( ", "("), onClick = {
                        onToggled()
                        TaskStore.toggleSub(task.id, i, task.doneOn ?: today)
                    })
                    Text(
                        sub,
                        style = Lk.Body15,
                        color = if (sOn) Lk.Muted else Lk.Body,
                        textDecoration = if (sOn) TextDecoration.LineThrough else null,
                        modifier = Modifier.weight(1f).padding(start = 2.dp, top = 10.dp, bottom = 10.dp),
                    )
                }
            }
        }
    }
}

/**
 * 근무 페이지 맨 위. 교대는 '근무 교대 받았습니다'를 눌러야 바뀝니다(그때 이 폰에서 루틴·키워드 알림이 켜짐).
 * 교대 1시간 전부터 다음 근무를 받을 수 있고, 시작 시각이 지나도 안 받으면 지난 시간을 진하게, 다음 근무도 끝나도록 안 받으면
 * 지금 시각에 맞는 근무를 시작할지 묻습니다. 받은 뒤엔 '근무 중 · 다음 시각'과 루틴 알림 끄기·켜기.
 */
@Composable
private fun DutyHeader(head: DutyHead?, s: Settings, now: Long, missed: Int, nextAt: Long?, pending: Int, onReceive: (DutyHead) -> Unit) {
    val bold = androidx.compose.ui.text.SpanStyle(color = Lk.Text, fontWeight = FontWeight.SemiBold)
    val divider = @Composable { Box(Modifier.fillMaxWidth().padding(bottom = 8.dp).background(Lk.Divider).heightIn(min = 1.dp, max = 1.dp)) }
    head ?: return
    val loaded = head.loaded?.name ?: ""
    val name = head.target.name
    if (!head.received) {
        val switching = head.loaded != null && head.shift != s.presetApplied
        Column {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    buildAnnotatedString {
                        when {
                            head.stale != null -> {
                                append("아직 ")
                                withStyle(bold) { append(loaded) }
                                append(" 할 일 · ")
                                withStyle(bold) { append("${head.stale.first}도 ${hhmm(head.stale.second)}에 끝남") }
                            }
                            head.late -> withStyle(bold) { append("$name ${hhmm(head.shift)} 시작, ${fmtLeft(now - head.shift)} 지남") }
                            switching -> {
                                append("지금 ")
                                withStyle(bold) { append(loaded) }
                                append(" 근무 · $name ${hhmm(head.shift)} 시작")
                            }
                            else -> {
                                append("지금 ")
                                withStyle(bold) { append(name) }
                                append(" 근무")
                            }
                        }
                    },
                    style = Lk.Caption,
                    color = Lk.Muted,
                )
                if (head.stale != null) {
                    // 다음 근무가 곧 시작하면 그 근무(시작 전)를 바로 시작
                    Text(
                        if (head.shift > now) "곧 시작하는 $name 근무(${hhmm(head.shift)})를 시작할까요?" else "지금 시각에 맞는 $name 근무를 시작할까요?",
                        style = Lk.Body15,
                        fontWeight = Lk.Strong,
                        color = Lk.Text,
                    )
                }
                PillButton(if (head.stale != null) "$name 근무 시작" else "$name 근무 교대 받았습니다", { onReceive(head) }, Modifier.fillMaxWidth(), filled = true)
                Column {
                    Text(
                        when {
                            !switching -> "받으면 이 폰에서 루틴 알림과 키워드 알림이 울려요."
                            head.stale != null -> "시작하면 $name 할 일로 바뀌어요."
                            else -> "받으면 $name 할 일로 바뀌어요."
                        },
                        style = Lk.Caption,
                        color = Lk.Muted,
                    )
                    if (switching && pending > 0) {
                        Text(
                            if (head.stale != null) "지난 근무 미체크 ${pending}개는 지워져요. 시작한 뒤 되돌릴 수 있어요." else "미체크 ${pending}개는 가져올지 고를 수 있어요.",
                            style = Lk.Caption,
                            color = Lk.Muted,
                        )
                    }
                }
            }
            divider()
        }
        return
    }
    // 받은 근무 중: 상태 줄
    val routineOff = s.routineMuted
    Column(Modifier.fillMaxWidth().padding(top = 8.dp)) {
        Row(
            Modifier
                .fillMaxWidth()
                .heightIn(min = 40.dp)
                .padding(start = 16.dp, end = 16.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    buildAnnotatedString {
                        withStyle(bold) { append(name) }
                        append(" 근무 중 · ")
                        if (routineOff && s.routineAlarm) withStyle(bold) { append("루틴 알림 꺼짐") } else append(nextAt?.let { "다음 ${hhmm(it)}" } ?: "남은 알림 없음")
                    },
                    style = Lk.Caption,
                    color = Lk.Muted,
                )
                if (missed > 0) Text("미체크 $missed", style = Lk.Caption, fontWeight = Lk.Strong, color = Lk.Missed)
            }
            if (s.routineAlarm) SmallButton(if (routineOff) "켜기" else "루틴 알림 끄기", { TaskStore.muteRoutine(!routineOff) })
        }
        divider()
    }
}

/** 근무 줄 시각 칸 폭: 기본 44, 글꼴 배율만큼 넓힘('00:00'·'미체크'가 한 줄). */
@Composable
private fun dutyTimeWidth(): Dp = 44.dp * LocalDensity.current.fontScale.coerceAtLeast(1f)

/** 교대 받을 때 앞 근무의 미체크 항목: 카드 자리에 항목, 아래에 가져오기 · 취소 · 지우고 받기(목록만 스크롤). */
@Composable
private fun HandoffPanel(head: DutyHead, items: List<Task>, onCarry: () -> Unit, onDrop: () -> Unit, onCancel: () -> Unit) {
    val name = head.target.name
    val scroll = rememberScrollState()
    Column(Modifier.fillMaxSize().semantics { contentDescription = "미체크 항목 처리" }) {
        Column(
            Modifier
                .weight(1f)
                .fadeEdges(scrolled = { scroll.value.toFloat() })
                .verticalScroll(scroll)
                .padding(vertical = 8.dp),
        ) {
            Column(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 8.dp)) {
                Text("미체크 ${items.size}개가 있어요", style = Lk.Body15, fontWeight = Lk.Strong, color = Lk.Text)
                Text("가져오면 $name 목록 맨 위에 남아요.", style = Lk.Caption, color = Lk.Muted, modifier = Modifier.padding(top = 4.dp))
            }
            Box(Modifier.fillMaxWidth().heightIn(min = 1.dp, max = 1.dp).background(Lk.Divider))
            items.forEach { t ->
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        itemMinute(t.title)?.let { "%02d:%02d".format(it / 60, it % 60) } ?: "",
                        style = Lk.Body15.merge(TextStyle(fontFeatureSettings = "tnum")),
                        fontWeight = Lk.Strong,
                        color = Lk.Missed,
                        maxLines = 1,
                        modifier = Modifier.width(dutyTimeWidth()),
                    )
                    Text(
                        itemText(t.title) + if (t.subs.isNotEmpty()) " (${t.subsDone.size}/${t.subs.size})" else "",
                        style = Lk.Body15,
                        fontWeight = Lk.Strong,
                        color = Lk.Missed,
                        modifier = Modifier.weight(1f),
                    )
                }
                Box(Modifier.fillMaxWidth().heightIn(min = 1.dp, max = 1.dp).background(Lk.DividerSoft))
            }
        }
        // 카드 모서리까지 옆·아래 간격을 같게(16), 완료·알림 패널과 같은 자리
        Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            PillButton("${withRo(name)} 가져오기", onCarry, Modifier.fillMaxWidth(), filled = true)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PillButton("취소", onCancel, Modifier.weight(1f))
                PillButton(if (head.stale != null) "지우고 시작" else "지우고 받기", onDrop, Modifier.weight(1f))
            }
        }
    }
}

/** 포켓북 한 줄(펼친 모양 그대로 줄 세운 것). [left] 는 카드 안쪽에서 동그라미(항목)·글자(설명)가 시작하는 자리(dp). */
private class PocketLine(
    val key: String,
    val kind: PocketKind?, // null = 포켓북 이름 줄
    val text: String,
    val pocket: Pocket,
    val left: Int = 16,
    val path: String = "",
    val done: Boolean = false,
    val progress: String? = null,
    val open: Boolean = false,
    val first: Boolean = false,
    val clear: Boolean = false, // 펼친 포켓북 맨 아래 '체크 지우기'
)

/** 들여쓰기 단계 16 · 48 · 80 · 112: 이름 16, 묶음 48, 항목 동그라미 48(하위 80), 설명 80(바로 아래면 48). */
private fun pocketLines(pockets: List<Pocket>, open: Set<String>): List<PocketLine> = buildList {
    pockets.forEachIndexed { pi, p ->
        val doc = p.doc
        val total = doc.nodes.sumOf { it.itemCount() }
        val pk = "p${p.id}"
        add(PocketLine(pk, null, doc.title, p, progress = if (total > 0) "${doc.nodes.sumOf { it.doneCount(p.checks) }}/$total" else null, open = pk in open, first = pi == 0))
        if (pk !in open) return@forEachIndexed
        fun addNode(n: PocketNode, inSection: Boolean, nest: Int) {
            val key = "$pk/${n.path}"
            when (n.kind) {
                PocketKind.SECTION -> {
                    val count = n.itemCount()
                    add(PocketLine(key, n.kind, n.text, p, 48, n.path, progress = if (count > 0) "${n.doneCount(p.checks)}/$count" else null, open = key in open))
                    if (key in open) n.children.forEach { addNode(it, true, 0) }
                }
                PocketKind.ITEM -> {
                    add(PocketLine(key, n.kind, n.text, p, 48 + 32 * nest, n.path, done = n.path in p.checks))
                    n.children.forEach { addNode(it, inSection, nest + 1) }
                }
                PocketKind.NOTE -> add(PocketLine(key, n.kind, n.text, p, if (!inSection && nest == 0) 48 else 80 + 32 * (nest - 1).coerceAtLeast(0), n.path))
            }
        }
        doc.nodes.forEach { addNode(it, false, 0) }
        if (p.checks.isNotEmpty()) add(PocketLine("$pk/clear", null, "체크 지우기", p, clear = true))
    }
}

/**
 * 포켓북 페이지: 이름을 누르면 펼치고, 묶음(##)도 눌러 펼칩니다. 체크 항목은 동그라미, 설명은 흐린 글씨.
 * 읽을 거리가 많아 작은 글씨·좁은 줄로 한 화면에 많이 보이게 합니다.
 */
@Composable
private fun PocketPage(pockets: List<Pocket>, onClear: (Pocket) -> Unit) {
    var open by remember { mutableStateOf(setOf<String>()) }
    val lines = remember(pockets, open) { pocketLines(pockets, open) }
    val toggle = { key: String -> open = if (key in open) open - key else open + key }
    val state = rememberLazyListState()
    LazyColumn(Modifier.fillMaxSize().fadeEdges(scrolled = { state.scrolledPx() }), state = state, contentPadding = PaddingValues(top = 8.dp, bottom = 24.dp)) {
        items(lines, key = { it.key }) { line ->
            when {
                line.clear -> Box(Modifier.padding(start = 48.dp, end = 16.dp, top = 12.dp, bottom = 8.dp)) {
                    SmallButton(line.text, { onClear(line.pocket) })
                }
                line.kind == null || line.kind == PocketKind.SECTION -> {
                    val book = line.kind == null
                    val turn by animateFloatAsState(if (line.open) 90f else 0f, tween(200, easing = Lk.Decel), label = "chev")
                    Column {
                        if (book && !line.first) {
                            Box(Modifier.padding(top = 4.dp).fillMaxWidth().heightIn(min = 1.dp, max = 1.dp).background(Lk.Divider))
                        }
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .heightIn(min = 40.dp)
                                .clickable(role = Role.Button) { toggle(line.key) }
                                .semantics {
                                    contentDescription = line.text + (line.progress?.let { " $it" } ?: "")
                                    stateDescription = if (line.open) "펼침" else "접힘"
                                }
                                .padding(start = if (book) 16.dp else 48.dp, end = 16.dp, top = if (book) 4.dp else 0.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Lk.Text, modifier = Modifier.size(20.dp).rotate(turn))
                            Text(
                                line.text,
                                style = if (book) Lk.Body15 else Lk.Caption,
                                fontWeight = Lk.Strong,
                                color = Lk.Text,
                                modifier = Modifier.weight(1f).padding(vertical = 8.dp),
                            )
                            line.progress?.let { Text(it, style = Lk.Caption.merge(TextStyle(fontFeatureSettings = "tnum")), color = Lk.Muted) }
                        }
                    }
                }
                line.kind == PocketKind.ITEM -> Row(Modifier.fillMaxWidth().padding(start = (line.left - 10).dp, end = 16.dp), verticalAlignment = Alignment.Top) {
                    CheckCircle(line.done, Lk.Body, (if (line.done) "체크 풀기: " else "완료: ") + line.text, onClick = {
                        TaskStore.togglePocketCheck(line.pocket.id, line.path)
                    })
                    Text(
                        line.text,
                        style = Lk.Body15,
                        color = if (line.done) Lk.Muted else Lk.Text,
                        modifier = Modifier.weight(1f).padding(start = 2.dp, top = 10.dp, bottom = 10.dp),
                    )
                }
                else -> Text(
                    line.text,
                    style = Lk.Caption,
                    color = Lk.Muted,
                    modifier = Modifier.padding(start = line.left.dp, end = 16.dp, top = 4.dp, bottom = 4.dp),
                )
            }
        }
        if (open.none { it.matches(Regex("p\\d+")) }) {
            item(key = "hint") {
                Column(Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp)) {
                    Box(Modifier.fillMaxWidth().heightIn(min = 1.dp, max = 1.dp).background(Lk.Divider))
                    Text("이름을 누르면 펼쳐져요. 포켓북은 앱의 포켓북 탭에서 붙여 넣어 만들어요.", style = Lk.Caption, color = Lk.Muted, modifier = Modifier.padding(top = 8.dp))
                }
            }
        }
    }
}
