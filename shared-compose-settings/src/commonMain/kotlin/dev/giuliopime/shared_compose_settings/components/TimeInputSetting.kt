package dev.giuliopime.shared_compose_settings.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * A setting that lets the user pick a time span using up / down arrows.
 *
 * By default the value is changed in steps of 10 seconds below one minute and of 1 minute above it.
 * When [allowSeconds] is true, the value can instead be typed in seconds and the arrows change it
 * by 1 second, so any whole number of seconds between [minTime] and [maxTime] can be picked.
 *
 * @param time the current value in ms
 * @param onTimeChange called with the new value in ms
 * @param name the name of the setting
 * @param allowSeconds whether the value can be set with a precision of one second
 * @param minTime the minimum value in ms, only used when [allowSeconds] is true
 * @param maxTime the maximum value in ms, only used when [allowSeconds] is true
 */
@Composable
fun TimeInputSetting(
    time: Long,
    onTimeChange: (Long) -> Unit,
    name: String,
    allowSeconds: Boolean = false,
    minTime: Long = 1000,
    maxTime: Long = 3600000
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            Text(name)

            if (allowSeconds) {
                Text(formatTime(time), style = MaterialTheme.typography.labelMedium)
            } else if (time < 60000) {
                Text("${time / 1000} sec", style = MaterialTheme.typography.labelMedium)
            } else {
                Text("${time / 60000} min", style = MaterialTheme.typography.labelMedium)
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(
                space = 8.dp
            )
        ) {
            if (allowSeconds) {
                SecondsInputField(
                    seconds = time / 1000,
                    onSecondsChange = { seconds ->
                        onTimeChange((seconds * 1000).coerceIn(minTime, maxTime))
                    },
                    name = name
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(
                    space = 2.dp
                )
            ) {
                FilledIconButton(
                    onClick = {
                        if (allowSeconds) {
                            onTimeChange((time + 1000).coerceIn(minTime, maxTime))
                        } else if (time < 60000) {
                            onTimeChange(time + 10000)
                        } else {
                            onTimeChange(time + 60000)
                        }
                    },
                    shape = RoundedCornerShape(
                        topStart = 6.dp,
                        topEnd = 6.dp
                    ),
                    modifier = Modifier.size(width = 36.dp, height = 24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowUp,
                        contentDescription = "Increment $name"
                    )
                }

                FilledIconButton(
                    onClick = {
                        if (allowSeconds) {
                            onTimeChange((time - 1000).coerceIn(minTime, maxTime))
                        } else {
                            val newTime = if (time > 60000) {
                                time - 60000
                            } else {
                                time - 10000
                            }

                            if (newTime > 0) {
                                onTimeChange(newTime)
                            }
                        }
                    },
                    shape = RoundedCornerShape(
                        bottomStart = 6.dp,
                        bottomEnd = 6.dp
                    ),
                    modifier = Modifier.size(width = 36.dp, height = 24.dp)
                ) {
                    Icon(Icons.Default.KeyboardArrowDown, "Decrement $name")
                }
            }
        }
    }

    /*
    val customTextSelectionColors = TextSelectionColors(
        handleColor = MaterialTheme.colorScheme.onPrimary,
        backgroundColor = MaterialTheme.colorScheme.onPrimaryContainer
    )

    CompositionLocalProvider(LocalTextSelectionColors provides customTextSelectionColors) {
        Column(
            verticalArrangement = Arrangement.spacedBy(
                space = 8.dp
            )
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = 8.dp
                ),
                verticalAlignment = Alignment.Bottom
            ) {
                Text(name)
                Text(
                    text = "(hh:mm:ss)",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Light,
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .border(
                        border = BorderStroke(
                            width = 2.dp,
                            color = MaterialTheme.colorScheme.outline
                        ),
                        shape = MaterialTheme.shapes.medium
                    )
                    .clip(MaterialTheme.shapes.medium)
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(4.dp)
            ) {
                TimeInputField(
                    value = hours.toString(),
                    onValueChange = {
                        /*
                        ZbTimeData.getHours(it)?.let { hours ->
                            onTimeChange(time.copy(hours = hours))
                        }

                         */

                    }
                )
                TimeInputSeparator()
                TimeInputField(
                    value = minutes.toString(),
                    onValueChange = {

                    }
                )
                TimeInputSeparator()
                TimeInputField(
                    value = seconds.toString(),
                    onValueChange = {

                    }
                )
            }
            }
            }
     */
}
/*
@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun TimeInputField(
    value: String,
    onValueChange: (String) -> Unit
) {
    var textFieldValue by remember(value) {
        mutableStateOf(
            TextFieldValue(text = value, selection = TextRange(value.length))
        )
    }
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    LaunchedEffect(isFocused) {
        textFieldValue = textFieldValue.copy(
            selection = if (isFocused) {
                TextRange(
                    start = 0,
                    end = textFieldValue.text.length
                )
            } else {
                TextRange.Zero
            }
        )

    }

    BasicTextField(
        value = textFieldValue,
        onValueChange = {
            if (it.text != textFieldValue.text)
                onValueChange(it.text)
        },
        textStyle = MaterialTheme.typography.bodyMedium.copy(
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onPrimary
        ),
        modifier = Modifier.width(40.dp),
        interactionSource = interactionSource,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Next
        ),
    )
}

@Composable
fun TimeInputSeparator() {
    Text(text = ":", color = MaterialTheme.colorScheme.onPrimary, textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold)
}
 */

/**
 * Formats a time span in ms as minutes and seconds, e.g. "1 min 30 sec", "45 sec" or "3 min".
 */
internal fun formatTime(time: Long): String {
    val totalSeconds = time / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60

    return when {
        minutes == 0L -> "$seconds sec"
        seconds == 0L -> "$minutes min"
        else -> "$minutes min $seconds sec"
    }
}

/**
 * A small text field to type a number of seconds.
 * Only digits are accepted, and the value is reported once it is a valid number.
 */
@Composable
private fun SecondsInputField(
    seconds: Long,
    onSecondsChange: (Long) -> Unit,
    name: String
) {
    var text by remember(seconds) { mutableStateOf(seconds.toString()) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            space = 4.dp
        )
    ) {
        BasicTextField(
            value = text,
            onValueChange = { newText ->
                val digits = newText.filter { it.isDigit() }.take(5)
                text = digits
                digits.toLongOrNull()?.let(onSecondsChange)
            },
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyMedium.copy(
                textAlign = TextAlign.End,
                color = MaterialTheme.colorScheme.onSurface
            ),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .width(64.dp)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline,
                    shape = RoundedCornerShape(6.dp)
                )
                .padding(horizontal = 8.dp, vertical = 4.dp)
                .semantics { contentDescription = "$name in seconds" }
        )

        Text("sec", style = MaterialTheme.typography.labelMedium)
    }
}
