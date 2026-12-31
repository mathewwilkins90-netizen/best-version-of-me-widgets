
package com.bestversionofme.app

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.unit.dp

open class SimpleWidget(
    private val heading: String,
    private val detail: String
) : GlanceAppWidget() {

    override suspend fun provideGlance(
        context: Context,
        id: GlanceId
    ) {
        provideContent {
            Column(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .clickable(actionStartActivity<MainActivity>())
                    .padding(16.dp)
            ) {
                Text(text = heading)
                Text(text = detail)
                Text(text = "THE BEST VERSION OF ME")
            }
        }
    }
}

class DailyWidget :
    SimpleWidget("Today's dashboard", "Open your daily dashboard")

class ProgressWidget :
    SimpleWidget("Your progress", "Review your achievements")

class CalendarWidget :
    SimpleWidget("Your calendar", "View your important dates")

class InspirationWidget :
    SimpleWidget("A fresh start", "Small steps. Big progress.")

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
