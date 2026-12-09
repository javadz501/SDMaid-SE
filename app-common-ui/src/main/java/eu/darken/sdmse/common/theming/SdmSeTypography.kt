package eu.darken.sdmse.common.theming

import androidx.compose.material3.Typography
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

val SdmSePersianTypography = Typography(defaultFontFamily = VazirmatnFdFontFamily)
