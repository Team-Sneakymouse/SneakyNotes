package com.sneakynotes

import com.sneakyutils.util.TextUtility
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.TextReplacementConfig

/**
 * Formats a message template and fills in its placeholders.
 * Only the template is parsed for formatting; the values are inserted as plain text.
 */
internal fun formatMessage(
    template: String,
    placeholders: Map<String, String>,
): Component {
    val message = TextUtility.convertToComponent(template)
    if (placeholders.isEmpty()) return message

    // One pass over all keys, so a value that contains a placeholder is left alone.
    val keys = placeholders.keys.joinToString("|") { Regex.escape(it) }
    return message.replaceText(
        TextReplacementConfig.builder()
            .match(keys)
            .replacement { match, _ -> Component.text(placeholders.getValue(match.group())) }
            .build(),
    )
}
