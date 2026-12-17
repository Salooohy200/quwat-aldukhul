package com.example.quwatuldukhul

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quwatuldukhul.ui.theme.BuyGreenContainerDark
import com.example.quwatuldukhul.ui.theme.BuyGreenContainerLight
import com.example.quwatuldukhul.ui.theme.BuyGreenDarkPrimary
import com.example.quwatuldukhul.ui.theme.BuyGreenPrimary
import com.example.quwatuldukhul.ui.theme.OnBuyGreenContainerDark
import com.example.quwatuldukhul.ui.theme.OnBuyGreenContainerLight
import com.example.quwatuldukhul.ui.theme.OnSellRedContainerDark
import com.example.quwatuldukhul.ui.theme.OnSellRedContainerLight
import com.example.quwatuldukhul.ui.theme.QuwatAlDukhulTheme
import com.example.quwatuldukhul.ui.theme.SellRedContainerDark
import com.example.quwatuldukhul.ui.theme.SellRedContainerLight
import com.example.quwatuldukhul.ui.theme.SellRedDarkPrimary
import com.example.quwatuldukhul.ui.theme.SellRedPrimary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuwatAlDukhulTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    QuwatAlDukhulScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuwatAlDukhulScreen() {
    var selectedSide by rememberSaveable { mutableStateOf(TradeSide.SELL) }
    var highInput by rememberSaveable { mutableStateOf("") }
    var lowInput by rememberSaveable { mutableStateOf("") }

    val calculationState = remember(selectedSide, highInput, lowInput) {
        EntryCalculator.calculate(
            side = selectedSide,
            highInput = highInput,
            lowInput = lowInput
        )
    }

    val isDark = isSystemInDarkTheme()
    val sellColor = if (isDark) SellRedDarkPrimary else SellRedPrimary
    val buyColor = if (isDark) BuyGreenDarkPrimary else BuyGreenPrimary
    val activeAccent = if (selectedSide == TradeSide.SELL) sellColor else buyColor

    val focusManager = LocalFocusManager.current

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding(),
            contentAlignment = Alignment.TopCenter
        ) {
            val isWideScreen = maxWidth >= 600.dp
            val horizontalPadding = if (isWideScreen) 32.dp else 16.dp

            Column(
                modifier = Modifier
                    .widthIn(max = 640.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = horizontalPadding, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // خيارا البيع والشراء في أعلى الواجهة
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SideOptionCard(
                        title = stringResource(R.string.sell),
                        selected = selectedSide == TradeSide.SELL,
                        accentColor = sellColor,
                        containerColor = if (isDark) SellRedContainerDark else SellRedContainerLight,
                        onContainerColor = if (isDark) OnSellRedContainerDark else OnSellRedContainerLight,
                        onClick = { selectedSide = TradeSide.SELL },
                        modifier = Modifier.weight(1f)
                    )

                    SideOptionCard(
                        title = stringResource(R.string.buy),
                        selected = selectedSide == TradeSide.BUY,
                        accentColor = buyColor,
                        containerColor = if (isDark) BuyGreenContainerDark else BuyGreenContainerLight,
                        onContainerColor = if (isDark) OnBuyGreenContainerDark else OnBuyGreenContainerLight,
                        onClick = { selectedSide = TradeSide.BUY },
                        modifier = Modifier.weight(1f)
                    )
                }

                // تنبيه الشرط الخاص بالعملية المختارة
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (selectedSide == TradeSide.SELL) {
                            stringResource(R.string.sell_condition_hint)
                        } else {
                            stringResource(R.string.buy_condition_hint)
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                    )
                }

                // خانة القمة وخانة القاع
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        OutlinedTextField(
                            value = highInput,
                            onValueChange = { highInput = it },
                            label = {
                                Text(
                                    text = stringResource(R.string.high_label),
                                    fontWeight = FontWeight.SemiBold
                                )
                            },
                            placeholder = {
                                Text(text = stringResource(R.string.high_hint))
                            },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Start
                            ),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal,
                                imeAction = ImeAction.Next
                            ),
                            keyboardActions = KeyboardActions(
                                onNext = { focusManager.moveFocus(FocusDirection.Down) }
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = activeAccent,
                                focusedLabelColor = activeAccent,
                                cursorColor = activeAccent
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedTextField(
                            value = lowInput,
                            onValueChange = { lowInput = it },
                            label = {
                                Text(
                                    text = stringResource(R.string.low_label),
                                    fontWeight = FontWeight.SemiBold
                                )
                            },
                            placeholder = {
                                Text(text = stringResource(R.string.low_hint))
                            },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Start
                            ),
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Decimal,
                                imeAction = ImeAction.Done
                            ),
                            keyboardActions = KeyboardActions(
                                onDone = { focusManager.clearFocus() }
                            ),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = activeAccent,
                                focusedLabelColor = activeAccent,
                                cursorColor = activeAccent
                            ),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        OutlinedButton(
                            onClick = {
                                highInput = ""
                                lowInput = ""
                                focusManager.clearFocus()
                            },
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Clear,
                                contentDescription = stringResource(R.string.clear_button),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Text(
                                text = stringResource(R.string.clear_button),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                // منطقة عرض النتيجة أو التنبيه
                when (calculationState) {
                    is CalculationState.Idle -> Unit

                    is CalculationState.HighLessOrEqualLow -> {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isDark) SellRedContainerDark else SellRedContainerLight,
                            border = BorderStroke(1.dp, sellColor.copy(alpha = 0.6f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = stringResource(R.string.error_high_le_low),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) OnSellRedContainerDark else OnSellRedContainerLight,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    is CalculationState.InvalidNumber -> {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isDark) SellRedContainerDark else SellRedContainerLight,
                            border = BorderStroke(1.dp, sellColor.copy(alpha = 0.6f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = stringResource(R.string.error_invalid_number),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) OnSellRedContainerDark else OnSellRedContainerLight,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    is CalculationState.Success -> {
                        val isSell = calculationState.side == TradeSide.SELL
                        val resultAccent = if (isSell) sellColor else buyColor
                        val resultBg = if (isSell) {
                            if (isDark) SellRedContainerDark else SellRedContainerLight
                        } else {
                            if (isDark) BuyGreenContainerDark else BuyGreenContainerLight
                        }
                        val resultActionText = if (isSell) {
                            stringResource(R.string.sell_here)
                        } else {
                            stringResource(R.string.buy_here)
                        }

                        Card(
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = resultBg),
                            border = BorderStroke(2.dp, resultAccent),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 24.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = resultAccent
                                ) {
                                    Text(
                                        text = resultActionText,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp)
                                    )
                                }

                                Text(
                                    text = calculationState.formattedPrice,
                                    fontSize = if (isWideScreen) 48.sp else 40.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = resultAccent,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun SideOptionCard(
    title: String,
    selected: Boolean,
    accentColor: Color,
    containerColor: Color,
    onContainerColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = if (selected) containerColor else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) accentColor else MaterialTheme.colorScheme.outline
        ),
        modifier = modifier.height(58.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp)
        ) {
            Icon(
                imageVector = if (selected) {
                    Icons.Rounded.CheckCircle
                } else {
                    Icons.Rounded.RadioButtonUnchecked
                },
                contentDescription = null,
                tint = if (selected) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.size(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (selected) onContainerColor else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
