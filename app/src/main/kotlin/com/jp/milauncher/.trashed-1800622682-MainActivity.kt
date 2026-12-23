package com.jp.milauncher

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var dockAdapter: AppAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val dockRecycler = findViewById<RecyclerView>(R.id.dockRecycler)
        dockRecycler.layoutManager = GridLayoutManager(this, 4)

        val dockApps = AppRepository.getLaunchableApps(this).take(8)
        dockAdapter = AppAdapter(dockApps) { app -> launchApp(app.packageName) }
        dockRecycler.adapter = dockAdapter

        findViewById<View>(R.id.openDrawerButton).setOnClickListener {
            startActivity(Intent(this, AppDrawerActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresca el dock por si se instaló o desinstaló algo
        dockAdapter.updateApps(AppRepository.getLaunchableApps(this).take(8))
    }

    private fun launchApp(packageName: String) {
        packageManager.getLaunchIntentForPackage(packageName)?.let { startActivity(it) }
    }
}
