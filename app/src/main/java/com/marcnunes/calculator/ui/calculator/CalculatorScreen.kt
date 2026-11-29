package com.marcnunes.calculator.ui.calculator


import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import com.marcnunes.calculator.AppLanguage
import com.marcnunes.calculator.R
import com.marcnunes.calculator.ui.theme.keyShape
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import kotlin.math.*

data class HistoryEntry(val expression: String, val result: String)


fun formatNumber(d: Double): String {
    if (d.isNaN() || d.isInfinite()) return "Error"
    if (d == d.toLong().toDouble()) return d.toLong().toString()
    return String.format("%.10g", d)
}


/** Parseur récursif descendant (les méthodes d'une classe peuvent se référencer librement). */
private class ExprParser(private val t: String) {
    private var pos = 0
    private fun peek(): Char = if (pos < t.length) t[pos] else ' '
    private fun next() { pos++ }
    private fun skip() { while (pos < t.length && t[pos] == ' ') pos++ }
    private fun atom(): Double {
        skip()
        if (peek() == '(') { next(); val v = add(); skip(); if (peek() == ')') next(); return v }
        if (peek() == '√') { next(); return sqrt(unary()) }
        val funcs = listOf(
            "sin(" to { x: Double -> sin(Math.toRadians(x)) },
            "cos(" to { x: Double -> cos(Math.toRadians(x)) },
            "tan(" to { x: Double -> tan(Math.toRadians(x)) },
            "ln(" to { x: Double -> ln(x) },
            "log(" to { x: Double -> log10(x) }
        )
        for ((name, fn) in funcs) {
            if (t.startsWith(name, pos)) { pos += name.length; val v = add(); skip(); if (peek() == ')') next(); return fn(v) }
        }
        val start = pos
        while (pos < t.length && (t[pos].isDigit() || t[pos] == '.')) pos++
        if (start == pos) { if (pos < t.length) pos++; return 0.0 }
        return t.substring(start, pos).toDouble()
    }
    private fun powTerm(): Double {
        val v = atom()
        skip()
        if (peek() == '^') { next(); return v.pow(unary()) }
        return v
    }
    private fun unary(): Double {
        skip()
        if (peek() == '-') { next(); return -unary() }
        if (peek() == '+') { next(); return unary() }
        return powTerm()
    }
    private fun mul(): Double {
        var v = unary()
        while (true) {
            skip()
            when (peek()) {
                '*' -> { next(); v *= unary() }
                '/' -> { next(); v /= unary() }
                '%' -> { next(); v = v.mod(unary()) }
                else -> return v
            }
        }
    }
    fun add(): Double {
        var v = mul()
        while (true) {
            skip()
            when (peek()) {
                '+' -> { next(); v += mul() }
                '-' -> { next(); v -= mul() }
                else -> return v
            }
        }
    }
}

fun evaluate(expr: String): Double = ExprParser(
    expr.replace("×", "*").replace("÷", "/").replace("−", "-").replace("π", Math.PI.toString())
).add()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(context: Context, cornerPct: Int) {
    var expression by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("0") }
    var scientific by remember { mutableStateOf(false) }
    var showHistory by remember { mutableStateOf(false) }
    var selecting by remember { mutableStateOf(false) }
    var copiedIdx by remember { mutableStateOf(-1) }
    var showLanguage by remember { mutableStateOf(false) }
    val selected = remember { mutableStateListOf<Int>() }
    val history = remember { mutableStateListOf<HistoryEntry>() }
    var toast by remember { mutableStateOf(false) }
    val copiedMsg = stringResource(R.string.copied_clipboard)
    val keyDescriptions = mapOf(
        "sin(" to stringResource(R.string.tooltip_sin),
        "cos(" to stringResource(R.string.tooltip_cos),
        "tan(" to stringResource(R.string.tooltip_tan),
        "π" to stringResource(R.string.tooltip_pi),
        "ln(" to stringResource(R.string.tooltip_ln),
        "log(" to stringResource(R.string.tooltip_log),
        "√" to stringResource(R.string.tooltip_sqrt),
        "^" to stringResource(R.string.tooltip_power),
        "EXP" to stringResource(R.string.tooltip_exp),
        "x!" to stringResource(R.string.tooltip_factorial),
        "(" to stringResource(R.string.tooltip_open_paren),
        ")" to stringResource(R.string.tooltip_close_paren),
        "AC" to stringResource(R.string.tooltip_clear_all),
        "X" to stringResource(R.string.tooltip_delete),
        "%" to stringResource(R.string.tooltip_percent),
        "÷" to stringResource(R.string.tooltip_divide),
        "×" to stringResource(R.string.tooltip_multiply),
        "−" to stringResource(R.string.tooltip_subtract),
        "+" to stringResource(R.string.tooltip_add),
        "±" to stringResource(R.string.tooltip_negate),
        "," to stringResource(R.string.tooltip_decimal),
        "=" to stringResource(R.string.tooltip_equals)
    )

    fun equals() {
        if (expression.isBlank()) return
        val r = formatNumber(evaluate(expression))
        result = r
        history.add(0, HistoryEntry(expression, r))
        expression = r
    }

    if (showHistory) {
        ModalBottomSheet(onDismissRequest = { showHistory = false }) {
            Column(Modifier.padding(16.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.history_title), fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    if (selecting) {
                        TextButton(onClick = {
                            if (history.isNotEmpty() && selected.size == history.size) selected.clear() else { selected.clear(); selected.addAll(history.indices) }
                        }) {
                            Text(stringResource(if (history.isNotEmpty() && selected.size == history.size) R.string.deselect_all else R.string.select_all))
                        }
                        TextButton(
                            onClick = {
                                selected.sortedDescending().forEach { history.removeAt(it) }
                                selected.clear()
                                selecting = false
                            },
                            enabled = selected.isNotEmpty()
                        ) { Text(stringResource(R.string.delete_selected), color = MaterialTheme.colorScheme.error) }
                        TextButton(onClick = { selecting = false; selected.clear() }) { Text(stringResource(R.string.cancel)) }
                    } else {
                        TextButton(onClick = { selecting = true; selected.clear() }) { Text(stringResource(R.string.select_items)) }
                    }
                }
                Spacer(Modifier.height(8.dp))
                if (history.isEmpty()) Text(stringResource(R.string.no_calculations))
                LazyColumn {
                    itemsIndexed(history) { i, h ->
                        if (selecting) {
                            Row(
                                Modifier.fillMaxWidth().clickable { if (i in selected) selected.remove(i) else selected.add(i) }.padding(vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(checked = i in selected, onCheckedChange = { if (it) selected.add(i) else selected.remove(i) })
                                Text(h.expression + " =")
                                Spacer(Modifier.weight(1f))
                                Text(h.result, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Row(
                                Modifier.fillMaxWidth().clickable {
                                    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                    cm.setPrimaryClip(ClipData.newPlainText("result", h.result))
                                    copiedIdx = i
                                }.padding(6.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(h.expression + " =")
                                Text(h.result, fontWeight = FontWeight.Bold)
                            }
                            if (copiedIdx == i) {
                                Text(stringResource(R.string.copied), color = MaterialTheme.colorScheme.primary, fontSize = 12.sp)
                                LaunchedEffect(copiedIdx) { kotlinx.coroutines.delay(1500); copiedIdx = -1 }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showLanguage) {
        val currentLang = AppLanguage.current(context)
        AlertDialog(
            onDismissRequest = { showLanguage = false },
            title = { Text(stringResource(R.string.app_language)) },
            confirmButton = {
                TextButton(onClick = { showLanguage = false }) { Text(stringResource(R.string.ok)) }
            },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    LanguageOption(
                        selected = currentLang == null,
                        label = stringResource(R.string.system_default)
                    ) { AppLanguage.apply(context, null) }
                    AppLanguage.LANGUAGES.forEach { (tag, name) ->
                        LanguageOption(selected = currentLang == tag, label = name) { AppLanguage.apply(context, tag) }
                    }
                }
            }
        )
    }


    Column(Modifier.fillMaxSize().padding(8.dp)) {
        Column(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp).weight(1f),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Center
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                IconButton(onClick = { showLanguage = true }) {
                    Icon(
                        painterResource(R.drawable.ic_language),
                        contentDescription = stringResource(R.string.app_language),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = { showHistory = true }) {
                    Icon(
                        painterResource(R.drawable.ic_history),
                        contentDescription = stringResource(R.string.history_title),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.weight(1f))
            Text(expression.ifBlank { "0" }, fontSize = 26.sp, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
            Text(
                result, fontSize = 40.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth().clickable {
                    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    cm.setPrimaryClip(ClipData.newPlainText("result", result))
                    toast = true
                }
            )
            if (toast) {
                Text(copiedMsg, color = MaterialTheme.colorScheme.primary, fontSize = 13.sp)
                LaunchedEffect(toast) { kotlinx.coroutines.delay(2000); toast = false }
            }
        }

        if (scientific) {
            val sci = listOf("sin(", "cos(", "tan(", "π", "ln(", "log(", "√", "^", "EXP", "x!", "(", ")")
            sci.chunked(6).forEach { rowKeys ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    rowKeys.forEach { k ->
                        val keyModifier = Modifier.weight(1f).let { m ->
                            keyDescriptions[k]?.let { d -> m.semantics { contentDescription = d } } ?: m
                        }
                        Key(k, keyShape(cornerPct), keyModifier, role = KeyRole.OPERATOR, tooltip = keyDescriptions[k]) { expression += k }
                    }
                }
                Spacer(Modifier.height(6.dp))
            }
        }


        val rows = listOf(
            listOf("AC", "X", "%", "÷"),
            listOf("7", "8", "9", "×"),
            listOf("4", "5", "6", "−"),
            listOf("1", "2", "3", "+"),
            listOf("±", "0", ",", "=")
        )
        rows.forEach { rowKeys ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                rowKeys.forEach { k ->
                    val onClick: () -> Unit = when (k) {
                        "AC" -> { { expression = ""; result = "0" } }
                        "X" -> { { if (expression.isNotEmpty()) expression = expression.dropLast(1) } }
                        "±" -> { { expression = if (expression.startsWith("-")) expression.drop(1) else "-" + expression } }
                        "=" -> { { equals() } }
                        else -> { { expression += if (k == ",") "." else k } }
                    }
                    val keyModifier = Modifier.weight(1f).let { m ->
                        keyDescriptions[k]?.let { d -> m.semantics { contentDescription = d } } ?: m
                    }
                    val isIcon = (k == "X")
                    if (isIcon) {
                        IconKey(R.drawable.ic_backspace, keyShape(cornerPct), keyModifier, role = keyRole(k), onClick = onClick)
                    } else {
                        Key(k, keyShape(cornerPct), keyModifier, role = keyRole(k), tooltip = keyDescriptions[k], onClick = onClick)
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
        }
        TextButton(onClick = { scientific = !scientific }) {
            Text(stringResource(if (scientific) R.string.mode_classic else R.string.mode_scientific))
        }
    }
}

private enum class KeyRole { STANDARD, OPERATOR, NEUTRAL, ACCENT }

private val SCIENTIFIC_KEYS = setOf("sin(", "cos(", "tan(", "π", "ln(", "log(", "√", "^", "EXP", "x!", "(", ")")

private fun keyRole(k: String): KeyRole = when (k) {
    "=" -> KeyRole.ACCENT
    "%", "÷", "×", "−", "+", "±" -> KeyRole.OPERATOR
    "AC", "X" -> KeyRole.NEUTRAL
    else -> if (k in SCIENTIFIC_KEYS) KeyRole.OPERATOR else KeyRole.STANDARD
}

@Composable
private fun keyContainerColor(role: KeyRole): Color = when (role) {
    KeyRole.ACCENT -> MaterialTheme.colorScheme.primary
    KeyRole.OPERATOR -> MaterialTheme.colorScheme.secondaryContainer
    KeyRole.NEUTRAL -> MaterialTheme.colorScheme.surfaceContainerHighest
    KeyRole.STANDARD -> MaterialTheme.colorScheme.surfaceContainerHigh
}

@Composable
private fun keyContentColor(role: KeyRole): Color = when (role) {
    KeyRole.ACCENT -> MaterialTheme.colorScheme.onPrimary
    KeyRole.OPERATOR -> MaterialTheme.colorScheme.onSecondaryContainer
    KeyRole.NEUTRAL -> MaterialTheme.colorScheme.onSurfaceVariant
    KeyRole.STANDARD -> MaterialTheme.colorScheme.onSurface
}

@Composable
private fun LanguageOption(selected: Boolean, label: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable { onClick() }.padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = null)
        Spacer(Modifier.width(4.dp))
        Text(label)
    }
}

@Composable
private fun IconKey(iconRes: Int, shape: RoundedCornerShape, modifier: Modifier = Modifier, role: KeyRole = KeyRole.STANDARD, onClick: () -> Unit) {
    Box(
        modifier
            .height(64.dp)
            .background(keyContainerColor(role), shape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(painterResource(iconRes), contentDescription = null, tint = keyContentColor(role))
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun Key(label: String, shape: RoundedCornerShape, modifier: Modifier = Modifier, role: KeyRole = KeyRole.STANDARD, tooltip: String? = null, onClick: () -> Unit) {
    var showTooltip by remember { mutableStateOf(false) }
    val tooltipOffset = with(LocalDensity.current) { IntOffset(0, -72.dp.roundToPx()) }
    Box(
        modifier
            .height(64.dp)
            .background(keyContainerColor(role), shape)
            .combinedClickable(
                onClick = onClick,
                onLongClick = tooltip?.let { { showTooltip = true } }
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(label, fontSize = 20.sp, color = keyContentColor(role))
        if (showTooltip && tooltip != null) {
            Popup(alignment = Alignment.TopCenter, offset = tooltipOffset) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.inverseSurface,
                    contentColor = MaterialTheme.colorScheme.inverseOnSurface
                ) {
                    Text(tooltip, fontSize = 13.sp, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                }
            }
            LaunchedEffect(Unit) { kotlinx.coroutines.delay(1800); showTooltip = false }
        }
    }
}
