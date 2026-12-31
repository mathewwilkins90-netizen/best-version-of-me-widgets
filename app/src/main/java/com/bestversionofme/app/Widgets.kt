
package com.bestversionofme.app

import android.content.Context
import androidx.compose.ui.graphics.Color
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.clickable
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import 

private val Gold = Color(0xFFE5C77C)
private val Dark = Color(0xFF171717)

open class SimpleWidget(
    private val heading: String,
    private val detail: String
) : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            Column(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(Dark)
                    .clickable(actionStartActivity<MainActivity>())
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    heading,
                    style = TextStyle(
                        color = ColorProvider(Gold),
                        fontSize = 16.sp
                    )
                )

                Text(
                    detail,
                    style = TextStyle(
                        color = ColorProvider(Color.White),
                        fontSize = 12.sp
                    )
                )

                Text(
                    "THE BEST VERSION OF ME",
                    style = TextStyle(
                        color = ColorProvider(Gold),
                        fontSize = 10.sp
                    )
                )
            }
        }
    }
}

class DailyWidget : SimpleWidget("Today's dashboard", "Open your routines and daily check-in")
class ProgressWidget : SimpleWidget("Your progress", "Review your goals and achievements")
class CalendarWidget : SimpleWidget("Your calendar", "Open events and important dates")
class InspirationWidget : SimpleWidget("A fresh start", "Small steps. Big progress.")

class DailyWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget = DailyWidget()
}

class ProgressWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget = ProgressWidget()
}

class CalendarWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget = CalendarWidget()
}

class InspirationWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget = InspirationWidget()
}
