/*
 * Smart Island (2026)
 * © Animesh Gupta — github.com/agupta07505
 * Licensed under the GNU GPL v3 License
 * Do not remove or alter this notice. - Per GPL-3.0 Section 4 & Section 5
 */

package com.agupta07505.smartisland.model

import com.agupta07505.smartisland.R
import com.agupta07505.smartisland.util.uiText

/**
 * What a progress card (IslandMode.DownloadUpload) is doing. Each kind has its own Home switch and wording on the
 * card; `pointsUp` picks the arrow direction of the transfer glyph.
 */
enum class TransferKind(val pointsUp: Boolean, private val badgeEn: String, private val fallbackEn: String, private val badgeRes: Int, private val fallbackRes: Int) {
    DOWNLOAD(false, "Downloading", "Downloading file", R.string.ui_system_f_111, R.string.ui_system_f_112),
    UPLOAD(true, "Uploading", "Uploading file", R.string.ui_system_f_113, R.string.ui_system_f_114),
    BACKUP(true, "Backing up", "Backing up", R.string.ui_system_f_115, R.string.ui_system_f_116),
    COPY_MOVE(false, "Copying", "Copying files", R.string.ui_system_f_117, R.string.ui_system_f_118),
    DELETE(false, "Deleting", "Deleting files", R.string.ui_system_f_119, R.string.ui_system_f_120),
    INSTALL(false, "Installing", "Installing app", R.string.ui_system_f_121, R.string.ui_system_f_122);

    val badge: String get() = uiText(badgeRes, badgeEn)
    val fallbackTitle: String get() = uiText(fallbackRes, fallbackEn)
}
