package eu.darken.sdmse.common.theming

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import eu.darken.sdmse.common.ui.R

val SdmSeTypography = Typography()

private val VazirmatnFdFontFamily = FontFamily(
    Font(R.font.vazirmatn_fd_regular, FontWeight.Normal),
    Font(R.font.vazirmatn_fd_medium, FontWeight.Medium),
    Font(R.font.vazirmatn_fd_semibold, FontWeight.SemiBold),
    Font(R.font.vazirmatn_fd_bold, FontWeight.Bold),
)

private fun TextStyle.withVazirmatnFd(): TextStyle = copy(fontFamily = VazirmatnFdFontFamily)

val SdmSePersianTypography = SdmSeTypography.copy(
    displayLarge = SdmSeTypography.displayLarge.withVazirmatnFd(),
    displayMedium = SdmSeTypography.displayMedium.withVazirmatnFd(),
    displaySmall = SdmSeTypography.displaySmall.withVazirmatnFd(),
    headlineLarge = SdmSeTypography.headlineLarge.withVazirmatnFd(),
    headlineMedium = SdmSeTypography.headlineMedium.withVazirmatnFd(),
    headlineSmall = SdmSeTypography.headlineSmall.withVazirmatnFd(),
    titleLarge = SdmSeTypography.titleLarge.withVazirmatnFd(),
    titleMedium = SdmSeTypography.titleMedium.withVazirmatnFd(),
    titleSmall = SdmSeTypography.titleSmall.withVazirmatnFd(),
    bodyLarge = SdmSeTypography.bodyLarge.withVazirmatnFd(),
    bodyMedium = SdmSeTypography.bodyMedium.withVazirmatnFd(),
    bodySmall = SdmSeTypography.bodySmall.withVazirmatnFd(),
    labelLarge = SdmSeTypography.labelLarge.withVazirmatnFd(),
    labelMedium = SdmSeTypography.labelMedium.withVazirmatnFd(),
    labelSmall = SdmSeTypography.labelSmall.withVazirmatnFd(),
    displayLargeEmphasized = SdmSeTypography.displayLargeEmphasized.withVazirmatnFd(),
    displayMediumEmphasized = SdmSeTypography.displayMediumEmphasized.withVazirmatnFd(),
    displaySmallEmphasized = SdmSeTypography.displaySmallEmphasized.withVazirmatnFd(),
    headlineLargeEmphasized = SdmSeTypography.headlineLargeEmphasized.withVazirmatnFd(),
    headlineMediumEmphasized = SdmSeTypography.headlineMediumEmphasized.withVazirmatnFd(),
    headlineSmallEmphasized = SdmSeTypography.headlineSmallEmphasized.withVazirmatnFd(),
    titleLargeEmphasized = SdmSeTypography.titleLargeEmphasized.withVazirmatnFd(),
    titleMediumEmphasized = SdmSeTypography.titleMediumEmphasized.withVazirmatnFd(),
    titleSmallEmphasized = SdmSeTypography.titleSmallEmphasized.withVazirmatnFd(),
    bodyLargeEmphasized = SdmSeTypography.bodyLargeEmphasized.withVazirmatnFd(),
    bodyMediumEmphasized = SdmSeTypography.bodyMediumEmphasized.withVazirmatnFd(),
    bodySmallEmphasized = SdmSeTypography.bodySmallEmphasized.withVazirmatnFd(),
    labelLargeEmphasized = SdmSeTypography.labelLargeEmphasized.withVazirmatnFd(),
    labelMediumEmphasized = SdmSeTypography.labelMediumEmphasized.withVazirmatnFd(),
    labelSmallEmphasized = SdmSeTypography.labelSmallEmphasized.withVazirmatnFd(),
)
