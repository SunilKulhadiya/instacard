package com.example.instacard.Screens.CardsActivities

import Models.AccessFeatureResponse
import Models.AccessFeatures
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AddCircleOutline
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import kotlin.math.abs
import com.example.instacard.R
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.core.view.WindowCompat
import com.example.instacard.Models.CardModel
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.google.zxing.integration.android.IntentIntegrator
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.zIndex
import kotlinx.coroutines.launch
import kotlin.math.log
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.ui.draw.blur
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import kotlinx.coroutines.delay
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Switch
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.CompositionLocalProvider
//import androidx.compose.ui.draw.EmptyBuildDrawCacheParams.layoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import com.example.instacard.ui.theme.InstacardTheme
import com.example.instacard.ui.theme.PurplePrimary
import java.util.Locale


@Composable
fun InstacardScreen() {

    val context = LocalContext.current
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    //var darkMode by remember { mutableStateOf(isSystemInDarkTheme()) }

    //var darkMode = isSystemInDarkTheme()
    //var darkMode by remember { mutableStateOf(false) }
    var darkMode by remember {
        mutableStateOf(
            ThemeManager.getThemeMode(context) == ThemeManager.DARK
        )
    }
    val allCards = remember {
        loadCardsFromJson(context)
    }

    val accessFeatures = remember {
        loadAccessFeaturesFromJson(context)
    }

    var selectedFilters by remember {
        mutableStateOf(
            listOf("Debit Card", "Credit Card", "Pre-Paid Card", "Gift Card")
        )
    }

    var selectedLanguage by remember { mutableStateOf("English") }
    var CardTypeProp by remember { mutableStateOf(true) }
    var sortAscending by remember { mutableStateOf(false) }

    // 🔥 Combine Filter + Sort
    val filteredAndSortedCards = remember(selectedFilters, sortAscending, CardTypeProp) {

        allCards
            // 1️⃣ Filter by type
            .filter { selectedFilters.isEmpty() || it.type in selectedFilters }

            // 2️⃣ Filter by cardProperty
            .filter {
                if (CardTypeProp) {
                    it.cardProperty == "Virtual"
                } else {
                    it.cardProperty == "Universal"
                }
            }

            // 3️⃣ Sort
            .let { list ->
                if (sortAscending) {
                    list.sortedBy { it.previousUsedCount }
                } else {
                    list.sortedByDescending { it.previousUsedCount }
                }
            }
    }
    Log.d("Tag", "filtered : "+filteredAndSortedCards.size+", selectedFilters : "+selectedFilters)

    val view = LocalView.current
    val locale = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        context.resources.configuration.locales[0]
    } else {
        TODO("VERSION.SDK_INT < N")
    }
    val isArabic = locale.language == "ar"

    SideEffect {
        val window = (view.context as Activity).window
        window.statusBarColor = android.graphics.Color.parseColor("#5A1186")

        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
    }

    val layoutDirection = if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr

    InstacardTheme(darkTheme = darkMode) {

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {

        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {

                    ModalDrawerSheet {
                        SettingsDrawer(
                            isDarkMode = darkMode,
                            onDarkModeChange = {

                                darkMode = it

                                if (it) {
                                    ThemeManager.setThemeMode(context, ThemeManager.DARK)
                                } else {
                                    ThemeManager.setThemeMode(context, ThemeManager.LIGHT)
                                }

                                (context as Activity).recreate()   // ⭐ IMPORTANT
                            },
                            onCloseDrawer = {
                                scope.launch { drawerState.close() }
                            },
                            directionality = layoutDirection,
                            accessFeatueData = accessFeatures
                        )
                    }

                }
            }
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                Box(
                    modifier = Modifier.fillMaxSize()
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                        //.statusBarsPadding()

                    ) {
                        TopHeader(
                            screenWidth = screenWidth,
                            selectedFilters = selectedFilters,  //
                            sortAscendingB = sortAscending,     //
                            onFilterChange = { selectedFilters = it },
                            onSortClick = { sortAscending = !sortAscending },
                            onTabVirtual = { CardTypeProp = true },
                            onTabUniversal = { CardTypeProp = false },
                            //HapticEffect = haptic
                            onOpenDrawer = {
                                scope.launch { drawerState.open() }
                            },
                            language = isArabic
                        )

                        Spacer(modifier = Modifier.height(120.dp))

                        CardStack(
                            allCards = filteredAndSortedCards,  //allCards,
                            selectedFilters = selectedFilters,
                            onChangeTab = CardTypeProp,
                            language = isArabic
                        )

                    }

                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                    ) {
                        FloatingBottomBar()
                    }
                }
            }
        }
    }
    }
}

fun loadCardsFromJson(context: Context): List<CardModel> {
    val jsonString = context.assets
        .open("cards.json")
        .bufferedReader()
        .use { it.readText() }

    val type = object : TypeToken<List<CardModel>>() {}.type
    return Gson().fromJson(jsonString, type)
}

fun loadAccessFeaturesFromJson(context: Context): List<AccessFeatures> {

    val jsonString = context.assets
        .open("accessFeatures.json")
        .bufferedReader()
        .use { it.readText() }

    val response = Gson().fromJson(jsonString, AccessFeatureResponse::class.java)

    return response.access_features
}
//---------------------------
@Composable
fun TopHeader(
    screenWidth: Dp,
    selectedFilters: List<String>,
    sortAscendingB: Boolean,
    onFilterChange: (List<String>) -> Unit,
    onSearchClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onSortClick: () -> Unit = {},
    onTabVirtual: () -> Unit = {},
    onTabUniversal: () -> Unit = {},
    onOpenDrawer: () -> Unit,
    language: Boolean
) {

    val HapticEffect = LocalHapticFeedback.current
    val activity = LocalContext.current as? Activity
    var showFilter by remember { mutableStateOf(false) }

    var sortAscending by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
//                brush = Brush.verticalGradient(
//                    colors = listOf(
//                        Color(0xFF8E2DE2),
//                        Color(0xFF6A1B9A),
                MaterialTheme.colorScheme.primary
//                    )
//                )
            )
    ) {

        Column {

            // 🔹 Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    //.statusBarsPadding()
                    .padding(top = 25.dp, start = 15.dp, end = 15.dp, bottom = 15.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = { activity?.finish() },
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = if (language) Icons.Default.KeyboardArrowRight else Icons.Default.KeyboardArrowLeft,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(28.dp)
                    )
                }
                Spacer(
                    modifier = Modifier.width(screenWidth * 0.18f)
                )

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    //contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.title_instacard),
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }

            // 🔹 White Container
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        //color = Color(0xFFF4F1F8),
                        color = MaterialTheme.colorScheme.secondary,
                                shape = RoundedCornerShape(
                            topStart = 25.dp,
                            topEnd = 25.dp
                        )
                    )
                    .padding(10.dp)
            ) {

                Spacer(modifier = Modifier.height(10.dp))

                // Greeting Row
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(top = 0.dp, start = 15.dp, end = 15.dp, bottom = 0.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = stringResource(R.string.hello_user)+", Nirdesh Malik",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.weight(1f),
                        color = MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.4f)
                    )

                    Icon(
                        Icons.Default.Search,
                        contentDescription = null,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { onSearchClick() },
                        tint = MaterialTheme.colorScheme.onSecondary
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Icon(
                        Icons.Default.HelpOutline,
                        contentDescription = null,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { onHelpClick() },
                        tint = MaterialTheme.colorScheme.onSecondary
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Box(
                        modifier = Modifier
                            .clickable {
                                onOpenDrawer()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.userprofile),
                            contentDescription = null,
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Toggle + Filter Row
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(top = 0.dp, start = 8.dp, end = 8.dp, bottom = 0.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    ToggleSection(
                        onClickTabVirtual = onTabVirtual,
                        onClickTabUniversal = onTabUniversal
                    )

                    Spacer(modifier = Modifier.width(45.dp))

                    Text(stringResource(R.string.filters),
                        color = MaterialTheme.colorScheme.onSecondary
                    )

                    Spacer(modifier = Modifier.width(18.dp))

                    Box(
                        modifier = Modifier
                            .width(50.dp)
                            .height(35.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.background)
                            .clickable {
                                //HapticEffect.performHapticFeedback(HapticFeedbackType.LongPress)
                                HapticEffect.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                showFilter = true
                                //onSortClick()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.tune),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                            //tint = Color.Black
                            tint = MaterialTheme.colorScheme.onSecondary

                        )
                        //                        Icon(
//                            imageVector = Icons.Default.Tune,
//                            contentDescription = null,
//                            modifier = Modifier.size(20.dp),
//                            tint = Color.Black
//                        )
                    }
                    // 🔹 Filter Dialog
                    FilterDialog(
                        showDialog = showFilter,
                        selectedFilters = selectedFilters,
                        onApplyFilters = { newFilters ->
                            onFilterChange(newFilters)   // ✅ update parent
                        },
                        onClose = {
                            showFilter = false
                        }
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Box(
                        modifier = Modifier
                            .width(50.dp)
                            .height(35.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                if (sortAscendingB) MaterialTheme.colorScheme.secondary
                                    else MaterialTheme.colorScheme.background
                            )
                            .border(
                                width = 2.dp,
                                color = if (sortAscendingB) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.background,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable {
                                //sortAscending = !sortAscending
                                onSortClick()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.swapvert),
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                            tint = if (sortAscendingB) MaterialTheme.colorScheme.surface
                                else MaterialTheme.colorScheme.onSecondary
                        )
                        //                        Icon(
//                            imageVector = Icons.Default.SwapVert,
//                            contentDescription = null,
//                            modifier = Modifier.size(20.dp),
//                            tint = if (sortAscendingB) Color.White else Color.Black
//                        )
                    }
                }
            }
        }
    }
}
//----------------
@Composable
fun FilterDialog(
    showDialog: Boolean,
    selectedFilters: List<String>,
    onApplyFilters: (List<String>) -> Unit,
    onClose: () -> Unit
) {

    if (!showDialog) return

    var debit by remember(selectedFilters) { mutableStateOf("Debit Card" in selectedFilters) }
    var credit by remember(selectedFilters) { mutableStateOf("Credit Card" in selectedFilters) }
    var prepaid by remember(selectedFilters) { mutableStateOf("Pre-Paid Card" in selectedFilters) }
    var gift by remember(selectedFilters) { mutableStateOf("Gift Card" in selectedFilters) }

    fun updateFilters() {
        val newFilters = buildList {
            if (debit) add("Debit Card")
            if (credit) add("Credit Card")
            if (prepaid) add("Pre-Paid Card")
            if (gift) add("Gift Card")
        }
        onApplyFilters(newFilters)
    }

    val allCardsChecked = debit && credit && prepaid && gift

    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {

        val dialogWindow = (LocalView.current.parent as? DialogWindowProvider)?.window

        LaunchedEffect(Unit) {
            dialogWindow?.setDimAmount(0f) // 🚀 REMOVE BLACK DIM
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = onClose)
        ) {

            Card(
                modifier = Modifier
                    .width(270.dp)
                    .height(250.dp)
                    .align(Alignment.TopStart)
                    .offset(x = 105.dp, y = 230.dp),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    // 1. BLURRED BACKGROUND LAYER (No children here)
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.95f))
                            .blur(4.dp) // This blurs ONLY the background
                    )

                    Column(modifier = Modifier.padding(16.dp)) {

                        // 🔹 Header
                        Row(
                            modifier = Modifier.fillMaxWidth()
                                .width(260.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.tune),
                                    contentDescription = null,
                                    modifier = Modifier.size(20.dp),
                                    tint = Color.Black
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = stringResource(R.string.filters),
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.Black
                                )
                            }

                            IconButton(onClick = onClose) {
                                Icon(Icons.Default.Close, null,
                                    tint = Color.Black)
                            }
                        }

                        Spacer(Modifier.height(10.dp))

                        // 🔹 All Cards
                        FilterItem(
                            title = stringResource(R.string.all_cards),
                            checked = allCardsChecked
                        ) {
                            debit = it
                            credit = it
                            prepaid = it
                            gift = it
                            updateFilters()
                        }
                        //Spacer(Modifier.height(12.dp))

                        FilterItem(
                            title = stringResource(R.string.debit_card),
                            checked = debit
                        ) {
                            debit = it
                            updateFilters()
                        }

                        FilterItem(stringResource(R.string.credit_card), credit) {
                            credit = it
                            updateFilters()
                        }

                        FilterItem(stringResource(R.string.prepaid_card), prepaid) {
                            prepaid = it
                            updateFilters()
                        }

                        FilterItem(stringResource(R.string.gift_card), gift) {
                            gift = it
                            updateFilters()
                        }
                    }

                }
            }
        }
    }
}
//-------------------
@Composable
fun FilterItem(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(30.dp)
            .clickable { onCheckedChange(!checked) },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = title,
            fontSize = 14.sp,
            textAlign = TextAlign.Start
        )

        RoundedCheckbox(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}
//-----------------
@Composable
fun RoundedCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Box(
        modifier = Modifier
            .size(20.dp)
            .clip(RoundedCornerShape(6.dp)) // 👈 control corner radius here
            .background(
                if (checked) Color(0xFFFF8303) else Color.Transparent
            )
            .border(
                width = 1.5.dp,
                color = if (checked) Color(0xFFFF8303) else Color.Gray,
                shape = RoundedCornerShape(6.dp)
            )
            .clickable { onCheckedChange(!checked) },
        contentAlignment = Alignment.Center
    ) {

        if (checked) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}
//------------------
@SuppressLint("UnusedTransitionTargetStateParameter")
@Composable
fun ToggleSection(
    onClickTabVirtual: () -> Unit = {},
    onClickTabUniversal: () -> Unit = {}
) {

    var selected by remember { mutableStateOf(0) }

    BoxWithConstraints(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.background)   //white/black
            .height(45.dp)
            .fillMaxWidth(0.40f)   // 👈 reduce overall size here
    ) {

        val itemWidth = maxWidth / 2   // 👈 exact half

        val indicatorOffset by animateDpAsState(
            targetValue = if (selected == 0) 0.dp else itemWidth,
            label = ""
        )

        // 🔥 Sliding Indicator
        Box(
            modifier = Modifier
                .offset(x = indicatorOffset)
                .padding(3.dp)
                .width(itemWidth - 6.dp)
                .fillMaxHeight()
                .clip(RoundedCornerShape(50))
                .background(MaterialTheme.colorScheme.surface)  // light/dark purple
        )

        Row(Modifier.fillMaxSize()) {

            ToggleItem(
                stringResource(R.string.virtual),
                selected == 0,
                itemWidth,
            ) {
                selected = 0
                onClickTabVirtual()
            }

            ToggleItem(
                stringResource(R.string.universal),
                selected == 1,
                itemWidth
            ) {
                selected = 1
                onClickTabUniversal()
            }
        }
    }
}
//----------------------
@Composable
fun RowScope.ToggleItem(
    text: String,
    selected: Boolean,
    width: Dp,
    onClick: () -> Unit
) {

    val textColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.onSurface // off white or white
            else MaterialTheme.colorScheme.onBackground,    // dark grey or black
        animationSpec = tween(250),
        label = "textColor"
    )

    Box(
        modifier = Modifier
            .width(width)        // 👈 controlled from parent
            .fillMaxHeight()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp
        )
    }
}
//------------------------------
@Composable
fun ToggleButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .clickable { onClick() }   // ✅ THIS MAKES IT CLICKABLE
            .background(
                if (selected) Color(0xFF6A1B9A)
                else Color.Transparent,
                RoundedCornerShape(50)
            )
            .padding(horizontal = 20.dp, vertical = 10.dp,)
    ) {

        Text(
            text = text,
            color = if (selected) Color.White else Color.Black
        )
    }
}
//-----------------------------
//@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
//@Composable

//fun CardStack(
//    allCards: List<CardModel>,
//    selectedFilters: List<String>,
//    onCardChange: ((Int) -> Unit)? = null
//) {
//
//    var currentIndex by remember { mutableStateOf(0) }
//    var isRestoring by remember { mutableStateOf(false) }
//
//    val dragX = remember { Animatable(0f) }
//    val stackProgress = remember { Animatable(0f) }
//    val restoreOffset = remember { Animatable(0f) }
//
//    val scope = rememberCoroutineScope()
//
//    val cards = remember { mutableStateListOf<CardModel>() }
//
//    val swipeThreshold = 120f
//    val visualRange = 300f
//    val verticalOffset = -80f
//    val scaleFactor = 0.05f
//    val visibleCards = 6
//
//    LaunchedEffect(allCards, selectedFilters) {
//        cards.clear()
//        cards.addAll(allCards.filter { it.type in selectedFilters })
//        currentIndex = 0
//    }
//
//    Box(
//        modifier = Modifier.fillMaxWidth(),
//        contentAlignment = Alignment.TopCenter
//    ) {
//
//        cards.forEachIndexed { index, card ->
//
//            val rawPosition = index - currentIndex
//            if (rawPosition < 0 || rawPosition >= visibleCards) return@forEachIndexed
//
//            val isFrontCard = rawPosition == 0
//
//            val normalizedDrag =
//                (dragX.value / visualRange)
//                    .coerceIn(-1f, 1f)
//
//            val dragInfluence = when (rawPosition) {
//                1 -> normalizedDrag * 0.25f
//                2 -> normalizedDrag * 0.12f
//                3 -> normalizedDrag * 0.06f
//                else -> 0f
//            }
//
//            val animatedPosition =
//                rawPosition - dragInfluence - stackProgress.value
//
//            val scale = 1f - (animatedPosition * scaleFactor)
//            val offsetY = animatedPosition * verticalOffset
//
//            val modifier = when {
//
//                // ✅ RESTORED CARD (previous one coming back)
//                isRestoring && rawPosition == -1 -> {
//
//                    Modifier
//                        .zIndex(200f)
//                        .graphicsLayer {
//                            translationX = restoreOffset.value
//                            rotationZ = restoreOffset.value / 25f
//                        }
//                }
//
//                // ✅ CURRENT FRONT CARD
//                isFrontCard -> {
//
//                    Modifier
//                        .zIndex(100f)
//                        .graphicsLayer {
//
//                            // 🔥 Only allow LEFT movement
//                            translationX =
//                                if (dragX.value < 0f) dragX.value else 0f
//
//                            rotationZ =
//                                if (dragX.value < 0f) dragX.value / 25f else 0f
//                        }
//                        .pointerInput(currentIndex) {
//
//                            detectDragGestures(
//
//                                onDrag = { change, dragAmount ->
//                                    change.consume()
//
//                                    scope.launch {
//                                        dragX.snapTo(dragX.value + dragAmount.x)
//                                    }
//                                },
//
//                                onDragEnd = {
//
//                                    val swipingLeft =
//                                        dragX.value < -swipeThreshold
//
//                                    val swipingRight =
//                                        dragX.value > swipeThreshold
//
//                                    // ✅ SWIPE LEFT
//                                    if (swipingLeft &&
//                                        currentIndex < cards.lastIndex
//                                    ) {
//
//                                        scope.launch {
//
//                                            stackProgress.animateTo(
//                                                1f,
//                                                tween(250)
//                                            )
//
//                                            dragX.animateTo(
//                                                -1000f,
//                                                tween(250)
//                                            )
//
//                                            currentIndex++
//                                            onCardChange?.invoke(currentIndex)
//
//                                            dragX.snapTo(0f)
//                                            stackProgress.snapTo(0f)
//                                        }
//                                    }
//
//                                    // ✅ SWIPE RIGHT (RESTORE)
//                                    else if (swipingRight &&
//                                        currentIndex > 0
//                                    ) {
//
//                                        scope.launch {
//
//                                            isRestoring = true
//                                            currentIndex--
//
//                                            restoreOffset.snapTo(-1000f)
//
//                                            restoreOffset.animateTo(
//                                                0f,
//                                                tween(300)
//                                            )
//
//                                            isRestoring = false
//                                        }
//                                    }
//
//                                    // ❌ CANCEL
//                                    else {
//
//                                        scope.launch {
//                                            dragX.animateTo(
//                                                0f,
//                                                spring()
//                                            )
//                                        }
//                                    }
//                                }
//                            )
//                        }
//                }
//
//                // ✅ STACK CARDS
//                else -> {
//
//                    Modifier
//                        .zIndex((100 - rawPosition).toFloat())
//                        .graphicsLayer {
//                            scaleX = scale
//                            scaleY = scale
//                            translationY = offsetY
//                        }
//                }
//            }
//
//            CardItemStack(
//                card = card,
//                modifier = modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 16.dp)
//            )
//        }
//    }
//}


//----------------it work perfectly
//fun CardStack(
//    allCards: List<CardModel>,
//    selectedFilters: List<String>,
//    onCardChange: ((Int) -> Unit)? = null
//) {
//
//    var currentIndex by remember { mutableStateOf(0) }
//    var isAnimatingBack by remember { mutableStateOf(false) }
//
//    val stackProgress = remember { Animatable(0f) }
//    val dragX = remember { Animatable(0f) }
//    val slideBackX = remember { Animatable(0f) }
//
//    val scope = rememberCoroutineScope()
//
//    val cards = remember { mutableStateListOf<CardModel>() }
//    val removedCards = remember { mutableStateListOf<CardModel>() }
//
//    val visibleCards = 15
//    val swipeThreshold = 120f
//    var verticalOffset = -90f
//    val scaleFactor = 0.05f
//
//    LaunchedEffect(allCards, selectedFilters) {
//        cards.clear()
//        removedCards.clear()
//        cards.addAll(allCards.filter { it.type in selectedFilters })
//    }
//
//    Column(
//        modifier = Modifier.fillMaxWidth(),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//
//        Box(
//            contentAlignment = Alignment.TopCenter
//        ) {
//
//            cards.forEachIndexed { index, card ->
//
//                val stackPosition = index - currentIndex
//
//                if (stackPosition < 0 || stackPosition >= visibleCards) return@forEachIndexed
//
//                val isFrontCard = stackPosition == 0
//
//                val animatedScale by animateFloatAsState(
//                    targetValue = 1f - stackPosition * scaleFactor,
//                    label = ""
//                )
//                if(stackPosition == 1)
//                    verticalOffset = -85f
//                if(stackPosition == 2)
//                    verticalOffset = -80f
//                if(stackPosition == 3)
//                    verticalOffset = -75f
//                if(stackPosition == 4)
//                    verticalOffset = -65f
//                if(stackPosition >= 5)
//                    verticalOffset = -60f
//
//                Log.d("Tag", "771 , stackPosition : "+stackPosition)
//                Log.d("Tag", "772 , verticalOffset : "+verticalOffset)
//
//                val animatedOffsetY by animateFloatAsState(
//                    targetValue = stackPosition * verticalOffset,
//                    label = ""
//                )
//                val dragInfluence = 0.15f   // 👈 control speed here (0.05f–0.2f best)
//                val baseOffset = stackPosition * verticalOffset
//
//                val normalized =
//                    (dragX.value / swipeThreshold)
//                        .coerceIn(-1f, 1f)
//
//                val smooth =
//                    normalized * 0.15f
//
//                val dynamicOffsetY =
//                    baseOffset + (verticalOffset * smooth / (stackPosition + 1))
//
//                Log.d("Tag886", "785 , isFrontCard : "+isFrontCard)
//
//                val animatedModifier = if (isFrontCard) {
//
//                    Modifier
//                        .zIndex(allCards.size.toFloat())
//                        .graphicsLayer {
//
//                            val animatedX = if (isAnimatingBack) {
//                                slideBackX.value
//                            } else {
//                                if (dragX.value < 0f) dragX.value else 0f
//                            }
//
//                            translationX = animatedX
//                            rotationZ = animatedX / 25f   // 👈 SAME formula for both
//                        }
//                        .pointerInput(currentIndex) {
//
//                            detectDragGestures(
//                                onDrag = { change, dragAmount ->
//                                    change.consume()
//
//                                    scope.launch {
//                                        dragX.snapTo(dragX.value + dragAmount.x)
//                                    }
//                                },
//                                onDragEnd = {
//
//                                    val swipingLeft =
//                                        dragX.value < -swipeThreshold
//
//                                    val swipingRight =
//                                        dragX.value > swipeThreshold
//                                    if (swipingLeft && currentIndex < (cards.size - 1) &&
//                                        currentIndex < allCards.lastIndex
//                                    ) {
//
//                                        // ✅ Swipe Left
//                                        scope.launch {
//                                            stackProgress.animateTo(
//                                                targetValue = 1f,
//                                                animationSpec = tween(300)
//                                            )
//
//                                            dragX.animateTo(-1000f,
//                                                tween(400)
//                                            )
//
//                                            currentIndex++
//                                            onCardChange?.invoke(currentIndex)
//
//                                            dragX.snapTo(0f)
//                                            stackProgress.snapTo(0f)
//
//                                        }
//
//                                    } else if (swipingRight &&
//                                        currentIndex > 0
//                                    ) {
//
//                                        // ✅ Swipe Right Restore
//                                        isAnimatingBack = true
//                                        currentIndex--
//
//                                        scope.launch {
//                                            slideBackX.snapTo(-800f)
//                                            slideBackX.animateTo(
//                                                0f,
//                                                animationSpec = tween(400)
//                                            )
//
//                                            isAnimatingBack = false
//                                        }
//
//                                    } else {
//                                        // Snap back
//                                        scope.launch {
//                                            dragX.animateTo(
//                                                0f,
//                                                animationSpec = spring()
//                                            )
//
////                                            dragX.animateTo(0f, spring())
////
////                                            stackProgress.animateTo(
////                                                targetValue = 0f,
////                                                animationSpec = spring()
////                                            )
//                                        }
//                                    }
//                                }
//                            )
//                        }
//
//                } else {
//
//                    Modifier
//                        .zIndex((allCards.size - stackPosition).toFloat())
//                        .graphicsLayer {
//                            scaleX = animatedScale
//                            scaleY = animatedScale
//                            translationY = dynamicOffsetY   //animatedOffsetY
//                        }
//                }
//
//                Log.d("Tag886", "870 , card : "+card.cardImage)
//
//                CardItemStack(
//                    card = card,
//                    modifier = animatedModifier
//                        .fillMaxWidth()
//                        .padding(horizontal = 16.dp)
//                )
//
//            }
//        }
//
//        // 🔥 INFO SECTION (only once, outside loop)
//        Spacer(modifier = Modifier.height(15.dp))
//
//        Text(
//            "Tap to view details & Swipe left to see next cards",
//            textAlign = TextAlign.Center
//        )
//
//        Spacer(modifier = Modifier.height(6.dp))
//
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.Center
//        ) {
//
//            IconButton(
//                onClick = {
//                    if (currentIndex > 0) {
//
//                        isAnimatingBack = true
//                        currentIndex--
//
//                        scope.launch {
//                            slideBackX.snapTo(-800f)
//                            slideBackX.animateTo(
//                                0f,
//                                animationSpec = tween(400)
//                            )
//                            isAnimatingBack = false
//                        }
//                    }
//                },
//                enabled = currentIndex > 0   // 👈 optional (disables click)
//            ) {
//                Icon(
//                    imageVector = Icons.Default.KeyboardArrowLeft,
//                    contentDescription = null,
//                    tint = if (currentIndex > 0) Color.Black else Color.Gray
//                )
//            }
//
//            Text(
//                text = "${currentIndex + 1}/${allCards.size}",
//                fontWeight = FontWeight.Medium
//            )
//
//            IconButton(
//                onClick = {
//                    //if (currentIndex < allCards.size - 1) currentIndex++
//                    if (currentIndex < cards.size - 1) {
//
//                        scope.launch {
//                            dragX.animateTo(
//                                -1000f,
//                                animationSpec = tween(400)
//                            )
//
//                            currentIndex++
//                            onCardChange?.invoke(currentIndex)
//
//                            dragX.snapTo(0f)
//                        }
//                    }
//                },
//                enabled = (currentIndex < cards.size - 1)   // 👈 optional (disables click)
//            ) {
//                Icon(
//                    Icons.Default.KeyboardArrowRight,
//                    contentDescription = null,
//                    tint = if (currentIndex < cards.size - 1) Color.Black else Color.Gray
//                )
//            }
//        }
//    }
//}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardStack(
    allCards: List<CardModel>,
    selectedFilters: List<String>,
    onCardChange: ((Int) -> Unit)? = null,
    onChangeTab: Boolean,
    language: Boolean
) {

    var currentIndex by remember { mutableStateOf(0) }
    var isAnimatingBack by remember { mutableStateOf(false) }

    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()

    var selectedCard by remember { mutableStateOf<CardModel?>(null) }
    var showBottomSheet by remember { mutableStateOf(false) }
    var isExpanded by remember { mutableStateOf(false) }

    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val density = LocalDensity.current
    val maxDragDistance = with(density) { screenWidth.toPx() }

    val dragX = remember { Animatable(0f) }
    val slideBackX = remember { Animatable(0f) }

    val cards = remember { mutableStateListOf<CardModel>() }

    val visibleCards = 15
    val swipeThreshold = 120f
    val scaleFactor = 0.05f

    val visibleCount = minOf(visibleCards, cards.size - currentIndex)
    val lastStackPosition = (visibleCount - 1).coerceAtLeast(0)

// This is the "Card N" position (the top-most edge of the fanned stack)
    val topCardOffset = lastStackPosition * -60f

    LaunchedEffect(sheetState.isVisible) {
        if (!sheetState.isVisible && showBottomSheet) {
            showBottomSheet = false
            isExpanded = false
        }
    }

    LaunchedEffect(allCards, selectedFilters, onChangeTab) {
        cards.clear()
        // Filter first, then take only the first 5 results
        val filteredLimit = allCards
            .filter { it.type in selectedFilters }
            .take(8)

        cards.addAll(filteredLimit)
        currentIndex = 0
    }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(contentAlignment = Alignment.TopCenter) {

                cards.forEachIndexed { index, card ->

                    val stackPosition = index - currentIndex

                    if (stackPosition < 0 || stackPosition >= visibleCards) return@forEachIndexed

                    val isFrontCard = stackPosition == 0

//                val dragProgress = (dragX.value / swipeThreshold)
//                    .coerceIn(-1f, 1f)
                    val dragProgress = (dragX.value / maxDragDistance)
                        .coerceIn(-1f, 1f)
                    // ---------- STACK VALUES ----------
                    var verticalOffset = 0f

                    if (isExpanded) {
                        if (stackPosition < 6) {
                            verticalOffset = -30f
                        } else {
                            verticalOffset = 20f
                        }
                        Log.d("Tag", "1291 , 1 - showBottomSheet : " + isExpanded)
                    } else {
                        verticalOffset = when (stackPosition) {
                            0 -> 0f
                            1 -> -85f
                            2 -> -80f
                            3 -> -75f
                            4 -> -65f
                            else -> -60f
                        }
                        Log.d("Tag", "1300 , 2 - showBottomSheet : " + showBottomSheet)
                    }
                    Log.d(
                        "Tag",
                        "1302 , stackPosition : " + stackPosition + " , verticalOffset : " + verticalOffset
                    )

                    val baseOffset = stackPosition * verticalOffset

                    if (currentIndex > cards.size) {
                        currentIndex = 0
                    }

                    // how many cards are visible in stack
                    val visibleCount = minOf(visibleCards, cards.size - currentIndex)

                    // last visible card position
                    val lastStackPosition = visibleCount - 1

                    // final upward collapse position
                    val collapseTargetOffset = lastStackPosition * verticalOffset

                    val targetScale =
                        if (isExpanded) 1f else (1f - stackPosition * scaleFactor)

//                val targetOffsetY =
//                    if (isExpanded) {
//                        //collapseTargetOffset
//                        0f
//                    } else {
//                        baseOffset
//                    }

                    val animatedScale by animateFloatAsState(
                        targetValue = targetScale,
                        animationSpec = tween(250),
//                    animationSpec = spring(
//                        dampingRatio = 0.8f,
//                        stiffness = Spring.StiffnessMedium
//                    ),
                        label = ""
                    )

//                val targetOffsetY = if (isExpanded) {
//                    //topCardOffset // All cards (including Card 1) move UP to this point
//                    -300f
//                } else {
//                    stackPosition * verticalOffset
//                }

                    val targetOffsetY = if (isExpanded) {
                        -300f
                    } else {

                        val base = stackPosition * verticalOffset

                        // Move stack gradually while dragging
                        val dragInfluence = when {

                            dragProgress < 0 && stackPosition > 0 -> {
                                // Swiping left → next card comes forward
                                dragProgress * verticalOffset
                            }

                            dragProgress > 20 -> {
                                // Swiping right → previous card comes back
                                dragProgress * verticalOffset
                            }

                            else -> 0f
                        }

                        base + dragInfluence
                    }

//                val animatedOffsetY by animateFloatAsState(
//                    targetValue = targetOffsetY,
//                    animationSpec = tween(400),
//                    label = "moveToTop"
//                )
                    val animatedOffsetY by animateFloatAsState(
                        targetValue = targetOffsetY,
                        animationSpec = tween(250),
//                    animationSpec = spring(
//                        dampingRatio = 0.4f,
//                        stiffness = Spring.StiffnessMedium
//                    ),
                        label = "moveWithDrag"
                    )
                    // ---------- FRONT CARD ----------
                    val modifier = if (isFrontCard) {

                        Modifier
                            .zIndex(1000f)
                            .clickable(
                                enabled = !isExpanded && !showBottomSheet,
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) {

                                selectedCard = card
                                isExpanded = true

                                scope.launch {
                                    delay(100)
                                    showBottomSheet = true
                                }
                                Log.d("Tag", "1362 , animatedOffsetY : " + animatedOffsetY)
                            }
                            .graphicsLayer {

                                val animatedX = if (isAnimatingBack) {
                                    slideBackX.value
                                } else {
                                    if (dragX.value < 0f) dragX.value else 0f
                                }

                                translationX = animatedX
                                rotationZ = animatedX / 25f
                                scaleX = animatedScale
                                scaleY = animatedScale
                                translationY = animatedOffsetY
                            }
                            .pointerInput(currentIndex, isExpanded) {

                                if (!isExpanded) {

                                    detectDragGestures(
                                        onDrag = { change, dragAmount ->
                                            change.consume()
                                            scope.launch {
                                                dragX.snapTo(dragX.value + dragAmount.x)
                                            }
                                        },
                                        onDragEnd = {

                                            val swipingLeft =
                                                dragX.value < -swipeThreshold

                                            val swipingRight =
                                                dragX.value > swipeThreshold

                                            if (swipingLeft &&
                                                currentIndex < cards.size - 1
                                            ) {

                                                scope.launch {
                                                    dragX.animateTo(
                                                        -1000f,
                                                        tween(400)
                                                    )

                                                    currentIndex++
                                                    onCardChange?.invoke(currentIndex)

                                                    dragX.snapTo(0f)
                                                }

                                            } else if (swipingRight &&
                                                currentIndex > 0
                                            ) {

                                                isAnimatingBack = true
                                                currentIndex--

                                                scope.launch {
                                                    slideBackX.snapTo(-800f)
                                                    slideBackX.animateTo(
                                                        0f,
                                                        tween(400)
                                                    )
                                                    isAnimatingBack = false
                                                }

                                            } else {

                                                scope.launch {
                                                    dragX.animateTo(
                                                        0f,
                                                        spring()
                                                    )
                                                }
                                            }
                                        }
                                    )
                                }
                            }

                    } else {

                        Modifier
                            .zIndex(
                                if (isExpanded)
                                    (100f - stackPosition)
                                else
                                    (cards.size - stackPosition).toFloat()
                            )
                            .graphicsLayer {
                                scaleX = animatedScale
                                scaleY = animatedScale
                                translationY = animatedOffsetY
                            }
                    }

                    Log.d(
                        "Tag",
                        "1494 , stackPosition : " + stackPosition + " , card image : " + card.cardImage + " , animatedOffsetY : " + animatedOffsetY
                    )
                    Log.d("Tag", "1495 , used count : " + card.previousUsedCount)

                    CardItemStack(
                        card = card,
                        modifier = modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        isExpnd = isExpanded
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                Text(
                    if ((currentIndex + 1) < cards.size) stringResource(R.string.tap_view_details)
                    else stringResource(R.string.swipe_right),
                    textAlign = TextAlign.Center,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Icon(
                    imageVector = if ((currentIndex + 1) < cards.size) Icons.Default.ArrowBack
                    else Icons.Default.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    if ((currentIndex + 1) < cards.size) stringResource(R.string.swipe_left_next_cards)
                    else stringResource(R.string.see_previous_cards),
                    textAlign = TextAlign.Center,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                IconButton(
                    onClick = {
                        if (currentIndex > 0 && !isExpanded) {

                            isAnimatingBack = true
                            currentIndex--

                            scope.launch {
                                slideBackX.snapTo(-800f)
                                slideBackX.animateTo(0f, tween(400))
                                isAnimatingBack = false
                            }
                        }
                    },
                    enabled = currentIndex > 0 && !isExpanded
                ) {
                    Icon(
                        imageVector = if(language) Icons.Default.KeyboardArrowRight else Icons.Default.KeyboardArrowLeft,
                        contentDescription = null,
                        tint = if (currentIndex > 0)
                            MaterialTheme.colorScheme.onSurfaceVariant
                        else
                            MaterialTheme.colorScheme.outline
                    )
                }

                Text(
                    text = "${currentIndex + 1}/${cards.size}",
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                IconButton(
                    onClick = {
                        if (currentIndex < cards.size - 1 && !isExpanded) {

                            scope.launch {
                                dragX.animateTo(-1000f, tween(400))
                                currentIndex++
                                onCardChange?.invoke(currentIndex)
                                dragX.snapTo(0f)
                            }
                        }
                    },
                    enabled = currentIndex < cards.size - 1 && !isExpanded
                ) {
                    Icon(
                        imageVector = if(language) Icons.Default.KeyboardArrowLeft else Icons.Default.KeyboardArrowRight,
                        contentDescription = null,
                        tint = if (currentIndex < cards.size - 1)
                            MaterialTheme.colorScheme.onSurfaceVariant
                        else
                            MaterialTheme.colorScheme.outline

                    )
                }
            }

            // ---------- BOTTOM SHEET ----------

            if (showBottomSheet && selectedCard != null) {

                ModalBottomSheet(
                    onDismissRequest = {
                        showBottomSheet = false
                        isExpanded = false
                    },
                    //containerColor = Color.White.copy(alpha = 0.95f),   // 🔥 glass base
                    containerColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.95f),
                    //scrimColor = Color.Black.copy(alpha = 0.45f),       // background dim
                    scrimColor = Color.Transparent,
                    shape = RoundedCornerShape(
                        topStart = 28.dp,
                        topEnd = 28.dp
                    ),
                    tonalElevation = 0.dp
                ) {

                    // 🔹 Glass Container (this is the sheet surface)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {

                        CardDetailScreen(
                            cards = allCards,
                            CCImage = selectedCard!!.cardImage,
                            SelCardType = selectedCard!!.type2,
                            onCardSelected = { clickedCard ->

                                val index = cards.indexOfFirst {
                                    it.cardImage == clickedCard.cardImage
                                }

                                if (index != -1 && index != currentIndex) {

                                    scope.launch {
                                        dragX.animateTo(-1000f, tween(300))
                                        currentIndex = index
                                        onCardChange?.invoke(currentIndex)
                                        dragX.snapTo(0f)
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
}
//------------------
@Composable
fun loadImageFromAssets(fileName: String): ImageBitmap? {

    val context = LocalContext.current

    return remember(fileName) {
        try {
            context.assets.open(fileName).use { inputStream ->
                BitmapFactory.decodeStream(inputStream).asImageBitmap()
            }
        } catch (e: Exception) {
            Log.e("AssetError", "Error loading image: ${e.message}")
            null
        }
    }
}
//-----------------------
@Composable
fun CardItemStack(
    card: CardModel,
    modifier: Modifier = Modifier,
    isExpnd: Boolean
) {
    val context = LocalContext.current
    val cardImage = loadImageFromAssets(card.cardImage)
    // card.cardLogo = "fcmb_card.png"

    Box(
        modifier = modifier
            .fillMaxWidth(0.9f)
            .height(220.dp)
            .clip(RoundedCornerShape(28.dp))
//            .clickable(
//                indication = null,
//                interactionSource = remember { MutableInteractionSource() }
//            ) {}
    ) {

        cardImage?.let {
            Image(
                bitmap = it,
                contentDescription = "Card Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
                    .height(if (isExpnd) 100.dp else 140.dp)
            )
        }
    }
}
//--------------------------
//@Composable
//fun DraggableCard(
//    card: CardModel,
//    onOpenDetails: () -> Unit
//) {
//    val scope = rememberCoroutineScope()
//    val dragY = remember { Animatable(0f) }
//
//    val openThreshold = -220f // upward drag
//
//    Box(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(420.dp)
//            .graphicsLayer {
//                translationY = dragY.value
//                scaleX = 1f + (-dragY.value / 3000f)
//                scaleY = 1f + (-dragY.value / 3000f)
//            }
//            .pointerInput(Unit) {
//
//                detectVerticalDragGestures(
//
//                    onVerticalDrag = { change, dragAmount ->
//
//                        change.consume()
//
//                        scope.launch {
//                            val newValue = dragY.value + dragAmount
//
//                            // allow only upward drag
//                            if (newValue <= 0f) {
//                                dragY.snapTo(newValue)
//                            }
//                        }
//                    },
//
//                    onDragEnd = {
//                        scope.launch {
//
//                            if (dragY.value < -220f) {
//
//                                dragY.animateTo(
//                                    -1000f,
//                                    animationSpec = tween(350)
//                                )
//
//                                onOpenDetails()
//
//                            } else {
//
//                                dragY.animateTo(
//                                    0f,
//                                    animationSpec = spring()
//                                )
//                            }
//                        }
//                    }
//                )
//            }
//    ) {
//        CardItemStack(
//            card = card,
//            modifier = Modifier.fillMaxSize()
//        )
//    }
//}
//----------------------------
//@Composable
//fun CardItemStack1(
//    card: CardModel,
//    modifier: Modifier = Modifier
//) {
//    val context = LocalContext.current
//
//    val masterLogo = loadImageFromAssets("mastercard_logo.png")
//    val instaIcon = loadImageFromAssets("instaLogo.png")
//    val fcmbIcon = loadImageFromAssets("fcmb_stripe.png")
//
//    Box(
//        modifier = modifier
//            .fillMaxWidth(0.9f)
//            .height(220.dp)
//            .clip(RoundedCornerShape(28.dp))
//            .background(Color(0xFF2C2C2C)) // Dark grey like image
//            .clickable {
//                val intent = Intent(context, CardDetailActivity::class.java)
//                context.startActivity(intent)
//            }
//            .padding(22.dp)
//    ) {
//
//        Column(
//            modifier = Modifier.fillMaxSize(),
//            verticalArrangement = Arrangement.SpaceBetween
//        ) {
//
//            // 🔹 Top Row
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween,
//                verticalAlignment = Alignment.Top
//            ) {
//
//                Text(
//                    text = card.cardName, // FCMB Club
//                    color = Color.White,
//                    fontSize = 20.sp,
//                    fontWeight = FontWeight.Medium
//                )
//
//                Column(horizontalAlignment = Alignment.End) {
//
//                    Text(
//                        text = "FCMB",
//                        color = Color.White,
//                        fontSize = 16.sp,
//                        fontWeight = FontWeight.Bold,
//                        letterSpacing = 2.sp
//                    )
//
//                    Spacer(modifier = Modifier.height(4.dp))
//
//                    fcmbIcon?.let {
//                        Image(
//                            bitmap = it,
//                            contentDescription = null,
//                            modifier = Modifier
//                                .height(12.dp)
//                        )
//                    }
//                }
//            }
//
//            // 🔹 Card Number
//            Text(
//                text = "****   ****   ****   ${card.cardNumber.takeLast(4)}",
//                color = Color.White,
//                fontSize = 22.sp,
//                letterSpacing = 4.sp
//            )
//
//            // 🔹 Bottom Row
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween,
//                verticalAlignment = Alignment.Bottom
//            ) {
//
//                Column {
//
//                    Row(verticalAlignment = Alignment.CenterVertically) {
//
//                        instaIcon?.let {
//                            Image(
//                                bitmap = it,
//                                contentDescription = null,
//                                modifier = Modifier.size(28.dp)
//                            )
//                        }
//
//                        Spacer(modifier = Modifier.width(10.dp))
//
//                        Text(
//                            text = "Instacard",
//                            color = Color.White,
//                            fontSize = 20.sp,
//                            fontWeight = FontWeight.SemiBold
//                        )
//                    }
//
//                    Spacer(modifier = Modifier.height(4.dp))
//
//                    Text(
//                        text = card.type, // Prepaid
//                        color = Color.White.copy(alpha = 0.8f),
//                        fontSize = 14.sp
//                    )
//                }
//
//                // Mastercard logo bottom right
//                masterLogo?.let {
//                    Image(
//                        bitmap = it,
//                        contentDescription = null,
//                        modifier = Modifier
//                            .height(36.dp)
//                    )
//                }
//            }
//        }
//    }
//}
//---------------
@Composable
fun CardItem(color: Color, page: Int) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .shadow(10.dp, RoundedCornerShape(20.dp))
            .background(color, RoundedCornerShape(20.dp))
            .padding(16.dp)
    ) {

        Text(
            text = "Instacard",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "**** **** **** ${1234 + page}",
            color = Color.White,
            modifier = Modifier.align(Alignment.Center)
        )

        Text(
            text = "CARD ${page + 1}",
            color = Color.White,
            modifier = Modifier.align(Alignment.BottomStart)
        )
    }
}
//---------------
@Composable
fun FloatingBottomBar1(modifier: Modifier = Modifier) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        contentAlignment = Alignment.BottomCenter
    ) {

        // Bottom bar
        Box(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxWidth()
                .height(64.dp)
                .shadow(15.dp, RoundedCornerShape(50))
                .background(
                    Color(0xFF6A1B9A),
                    RoundedCornerShape(50)
                )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                BottomItem(
                    icon = Icons.Outlined.Home,
                    text = "Home",
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.weight(1f))

                BottomItem(
                    icon = Icons.Outlined.AddCircleOutline,
                    text = "Add Instacard",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Floating center FAB (OVERLAY)
        FloatingActionButton(
            onClick = {},
            containerColor = Color.White,
            shape = CircleShape,
            modifier = Modifier
                .size(64.dp)
                .align(Alignment.TopCenter)
                .offset(y = (-28).dp) // important for floating effect
        ) {
            Icon(
                Icons.Outlined.QrCodeScanner,
                contentDescription = "",
                tint = Color(0xFF6A1B9A),
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
fun BottomItem(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            icon,
            contentDescription = "",
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )

        Text(
            text = text,
            color = Color.White,
            fontSize = 12.sp
        )
    }
}
//---------------------------
@Composable
fun FloatingBottomBar() {

    val context = LocalContext.current

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->

        val intentResult = IntentIntegrator.parseActivityResult(
            result.resultCode,
            result.data
        )


        if (intentResult?.contents != null) {
            Log.d("692 , QR_RESULT", intentResult.contents)
            Log.d("693 , QR_RESULT", result.data.toString())
        }
    }

    Box(
        modifier = Modifier
            //.fillMaxWidth()
            .padding(bottom = 10.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Purple pill bar
            Row(
                modifier = Modifier
                    .wrapContentWidth()
                    .padding(horizontal = 14.dp)
                    .height(78.dp)
                    .shadow(12.dp, RoundedCornerShape(50))
                    .background(
                        MaterialTheme.colorScheme.surface,
                        RoundedCornerShape(50)
                    )
                    .padding(horizontal = 15.dp, vertical = 0.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Box(
                    modifier = Modifier
                        .clickable {
                            val intent = Intent(context, WebViewActivity::class.java)
                            intent.putExtra("url", "https://instacard-pwa.vercel.app/")
                            context.startActivity(intent)


                            //                        if (isDarkTheme) {
                            //                            Log.d("Theme", "Dark Mode Active")
                            //                        } else {
                            //                            Log.d("Theme", "Light Mode Active")
                            //                        }
                        },
                ) {
                    BottomBarItem(
                        icon = Icons.Outlined.Add,
                        text = stringResource(R.string.add_instacard),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.width(20.dp))

                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clickable {
                            val integrator = IntentIntegrator(context as Activity)
                            integrator.setOrientationLocked(true)
                            integrator.setCaptureActivity(QRScanActivity::class.java)
                            integrator.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE)

                            val intent = integrator.createScanIntent()
                            launcher.launch(intent)

                        },
                    contentAlignment = Alignment.Center
                ) {

                    // White ring
                    Box(
                        modifier = Modifier
                            .size(67.dp)
                            .background(Color.White, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(63.dp)
                                .background(MaterialTheme.colorScheme.surface, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.scaner),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                            )
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .clickable {
                        val intent = Intent(context, WebViewActivity::class.java)
                        intent.putExtra("url", "https://instacard-pwa.vercel.app/manage-card/gift")
                        context.startActivity(intent)
                    }
                    .padding(bottom = 20.dp),
                contentAlignment = Alignment.BottomCenter

            ) {
                BottomBarItem(
                    icon = Icons.Outlined.CardGiftcard,
                    text = stringResource(R.string.add_gift_card),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun BottomBarItem(
    icon: ImageVector,
    text: String,
    color: Color
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Icon(
            icon,
            contentDescription = text,
            tint = color,
            modifier = Modifier.size(26.dp)
        )

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            text = text,
            color = color,
            fontSize = 13.sp
        )
    }
}
//----------------
@Composable
fun SettingsDrawer(
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onCloseDrawer: () -> Unit,
    directionality: LayoutDirection,
    accessFeatueData: List<AccessFeatures>
) {

    val context = LocalContext.current
    var selectedLanguage by remember { mutableStateOf("en") }

    CompositionLocalProvider(LocalLayoutDirection provides directionality) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .width(320.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 20.dp)
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = stringResource(R.string.settings),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Box(
                    modifier = Modifier
                        .clickable {
                            onCloseDrawer()
                        }
                ) {

                    Icon(
                        imageVector = Icons.Default.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Profile Avatar
                    Box(
                        modifier = Modifier
                            .size(140.dp)
                            .clip(RoundedCornerShape(30.dp))
                            .background(Color.Black),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "NM",
                            color = Color.White,
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = stringResource(R.string.user_name),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Text(
                        text = stringResource(R.string.user_email),
                        color = Color.Gray
                    )
                }
            }
            //Spacer(modifier = Modifier.height(20.dp))

            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant
            )

            DrawerItem(
                icon = Icons.Default.Person,
                title = stringResource(R.string.profile_settings)
            )

            DrawerLanguageItem(
                icon = Icons.Default.Language,
                title = stringResource(R.string.languages),
                selectedLanguage = selectedLanguage,
                onLanguageSelected = { code ->

                    selectedLanguage = code
                    changeLanguage(context, code)
                }
            )

            AccessFeatureDropdown(accessFeatueData)

            DrawerSwitchItem(
                icon = Icons.Default.DarkMode,
                title = stringResource(R.string.dark_mode),
                checked = isDarkMode,
                onCheckedChange = onDarkModeChange
            )


//            DrawerItem(
//                icon = Icons.Default.Help,
//                title = stringResource(R.string.help_support)
//            )

            Spacer(modifier = Modifier.height(10.dp))

            DrawerItem(
                icon = Icons.Default.Logout,
                title = stringResource(R.string.sign_out),
                textColor = Color.Red
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = stringResource(R.string.version),
                modifier = Modifier.align(Alignment.CenterHorizontally),
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
//-----------
@Composable
fun DrawerItem(
    icon: ImageVector,
    title: String,
    trailingText: String? = null,
    textColor: Color = Color.Black
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
            )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = title,
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        trailingText?.let {
            Text(it, color = Color.Gray)
        }

        Icon(
            Icons.Default.ChevronRight,
            null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
//----------------
@Composable
fun DrawerSwitchItem(
    icon: ImageVector,
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    val context = LocalContext.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            Icon(
                icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant)

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                title,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        PushSwitch(
            checked = checked,
            onCheckedChange = {

                onCheckedChange(it)

                if (it) {
                    ThemeManager.setThemeMode(context, ThemeManager.DARK)
                } else {
                    ThemeManager.setThemeMode(context, ThemeManager.LIGHT)
                }
            }
        )
    }
}
//----------
@Composable
fun PushSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    val offset by animateDpAsState(
        targetValue = if (checked) 22.dp else 0.dp,
        label = ""
    )

    Box(
        modifier = Modifier
            .width(50.dp)
            .height(28.dp)
            .clip(RoundedCornerShape(50))
            .background(if (checked) MaterialTheme.colorScheme.surface else Color.LightGray)
            .clickable { onCheckedChange(!checked) }
            .padding(3.dp)
    ) {

        Box(
            modifier = Modifier
                .offset(x = offset)
                .size(22.dp)
                .clip(CircleShape)
                .background(Color.White)
        )
    }
}
//------------
@Composable
fun DrawerLanguageItem(
    icon: ImageVector,
    title: String,
    selectedLanguage: String,
    onLanguageSelected: (String) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    val languages = listOf(
        "en",
        "ar",
        "fr"
    )
    val languageNames = listOf(
        "English",
        "Arabic",
        "French"
    )
    val subLanguages = listOf("English", "العربية", "Français")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f))
    )            {

        // Main Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded }
                .padding(vertical = 16.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = title,
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = languageNames[languages.indexOf(selectedLanguage)],
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Icon(
                imageVector = if (expanded)
                    Icons.Default.KeyboardArrowUp
                else
                    Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Expanded Card
        AnimatedVisibility(expanded) {

            Card(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 4.dp
                ),
            ) {

                Column(
                    modifier = Modifier.padding(12.dp)
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.9f))
                ) {

                    languages.forEachIndexed { index, language ->

                        val isSelected = languages[index] == selectedLanguage

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isSelected)
                                        MaterialTheme.colorScheme.outline
                                    else
                                        Color.Transparent
                                )
                                .clickable {
                                    onLanguageSelected(language)
                                    expanded = false
                                }
                                .padding(horizontal = 14.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = languageNames[index],
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Text(
                                    text = subLanguages[index],
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            if (isSelected) {

                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.surface),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                    //}
                }
            }
        }
    }
}
//-----------------------
fun changeLanguage(context: Context, language: String) {

    val locale = Locale(language)
    Locale.setDefault(locale)

    val config = Configuration()
    config.setLocale(locale)

    context.resources.updateConfiguration(
        config,
        context.resources.displayMetrics
    )

    (context as Activity).recreate()
}
//--------------
@Composable
fun AccessFeatureDropdown(
    features: List<AccessFeatures>
) {

    var expanded by remember { mutableStateOf(false) }
    val cardImage = loadImageFromAssets("images/png/access_features/access_features.png")

    Column {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded }
                .padding(vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            //horizontalArrangement = Arrangement.SpaceBetween
        ) {
            cardImage?.let {
                Image(
                    bitmap = it,
                    contentDescription = null,
                    modifier = Modifier
                        .size(24.dp)   // ✅ proper icon size
                )
            }
            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Access Features",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Icon(
                imageVector = if (expanded) Icons.Default.KeyboardArrowUp
                else Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant

            )
        }

        AnimatedVisibility(expanded) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 250.dp)
                    .verticalScroll(rememberScrollState())
            ) {

                features.forEach { item ->

                    DrawerMenuItem(
                        iconUrl = item.icon,
                        title = item.title
                    )
                }
            }
        }
    }
}
//-----------------
@Composable
fun DrawerMenuItem(
    iconUrl: String,
    title: String
) {

    val cardImage = loadImageFromAssets(iconUrl)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        cardImage?.let {
            Image(
                bitmap = it,
                contentDescription = null,
                modifier = Modifier
                    .size(24.dp)   // ✅ proper icon size
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = title,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}