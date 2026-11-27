package com.example.maharti

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.maharti.ui.theme.MahartiTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MahartiTheme {
                var status by remember {
                    mutableStateOf(ExchangeStatus.IDLE)
                }

                var request by remember {
                    mutableStateOf<ExchangeRequest?>(null)
                }

                Column(modifier = Modifier.fillMaxSize()) {
                    MahartiExchangeFlow(
                        status = status,
                        request = request,
                        wantedSkills = listOf("Logo Design"),
                        offeredSkills = listOf("PowerPoint"),
                        availableDates = listOf(
                            "October 4, 2026",
                            "October 5, 2026",
                            "October 6, 2026"
                        ),
                        availableTimes = listOf(
                            "4:00 PM",
                            "5:30 PM",
                            "7:00 PM"
                        ),
                        onSend = { wanted, offered ->
                            request = ExchangeRequest(
                                id = "demo-request",
                                wanted = wanted,
                                offered = offered
                            )
                            status = ExchangeStatus.PENDING
                        },
                        onConfirm = { _, _, onResult ->
                            onResult(true)
                        },
                        onReset = {
                            request = null
                            status = ExchangeStatus.IDLE
                        },
                        onBack = {
                            finish()
                        },
                        modifier = Modifier.weight(1f)
                    )

                    if (status == ExchangeStatus.PENDING) {
                        Button(
                            onClick = {
                                status = ExchangeStatus.ACCEPTED
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("تجربة: ليان قبلت الطلب")
                        }
                    }
                }
            }
        }
    }
}