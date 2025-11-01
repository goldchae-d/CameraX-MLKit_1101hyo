package com.example.camerax_mlkit

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * 결제 플로우 단일 진입점.
 * - 알림 탭/QR 스캔 성공 모두 이 액티비티로 진입
 * - 후보 매장이 1개여도 항상 선택 리스트를 먼저 띄움
 */
class StoreSelectRouterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val cands = TriggerGate.getUiCandidatesForStoreSelection()
        if (cands.isEmpty()) {
            Toast.makeText(this, "주변 매장을 찾지 못했습니다.", Toast.LENGTH_SHORT).show()
            finish(); return
        }

        // 후보가 1개든 2개든 항상 매장 선택 다이얼로그로
        startActivity(Intent(this, BeaconSelectionActivity::class.java).apply {
            putExtra(
                BeaconSelectionActivity.EXTRA_BEACON_NAMES,
                cands.map { it.storeName }.toTypedArray()
            )
            putExtra(
                BeaconSelectionActivity.EXTRA_LOCATION_IDS,
                cands.map { it.locationId }.toTypedArray()
            )
        })
        finish()
    }
}
