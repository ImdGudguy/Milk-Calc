package com.milk.calculator

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(ctx: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            // Re-arm the daily reminder after a reboot.
            val p = ctx.getSharedPreferences("milk", Context.MODE_PRIVATE)
            if (p.getBoolean("rem_on", false)) {
                ReminderScheduler.schedule(ctx, p.getString("rem_time", "08:00") ?: "08:00")
            }
        } else {
            ReminderScheduler.notifyNow(ctx)
            // re-arm for the next day
            val p = ctx.getSharedPreferences("milk", Context.MODE_PRIVATE)
            if (p.getBoolean("rem_on", false)) {
                ReminderScheduler.schedule(ctx, p.getString("rem_time", "08:00") ?: "08:00")
            }
        }
    }
}
