package pl.gov.coi.mobytel.preview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Red900 = Color(0xFF9E0B1D)
private val Neutral900 = Color(0xFF1A1A1A)
private val Neutral200 = Color(0xFF6D6D6D)
private val Neutral30 = Color(0xFFE6E6E6)
private val Background = Color(0xFFF7F7F7)

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      MobywatelPreview()
    }
  }
}

@Composable
fun MobywatelPreview() {
  Surface(
    modifier = Modifier.fillMaxSize(),
    color = Background,
  ) {
    Column(
      modifier = Modifier
        .verticalScroll(rememberScrollState())
        .padding(20.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      Text(
        text = "Design System",
        color = Neutral900,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
      )
      Text(
        text = "Podglad publicznych komponentow Android",
        color = Neutral200,
        fontSize = 15.sp,
      )

      PreviewCard(title = "Przyciski") {
        Button(
          onClick = {},
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(24.dp),
          colors = ButtonDefaults.buttonColors(containerColor = Red900),
        ) {
          Text("Przycisk podstawowy")
        }
        OutlinedButton(
          onClick = {},
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(24.dp),
          border = BorderStroke(1.dp, Red900),
        ) {
          Text("Przycisk dodatkowy", color = Red900)
        }
      }

      PreviewCard(title = "Odznaka") {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Surface(
            modifier = Modifier.size(12.dp),
            shape = CircleShape,
            color = Red900,
          ) {}
          Text("Nowa informacja", color = Neutral900)
        }
      }

      PreviewCard(title = "Karta") {
        Text(
          text = "Dowod osobisty",
          color = Neutral900,
          fontSize = 18.sp,
          fontWeight = FontWeight.SemiBold,
        )
        Text(
          text = "Przykladowa karta komponentu",
          color = Neutral200,
          fontSize = 14.sp,
        )
      }

      PreviewCard(title = "Kolory") {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          ColorSample(Red900, "Primary")
          ColorSample(Neutral900, "Neutral")
          ColorSample(Neutral30, "Disabled")
        }
      }
    }
  }
}

@Composable
private fun PreviewCard(
  title: String,
  content: @Composable () -> Unit,
) {
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .background(Color.White, RoundedCornerShape(16.dp))
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    Text(
      text = title,
      color = Neutral900,
      fontSize = 17.sp,
      fontWeight = FontWeight.SemiBold,
    )
    content()
  }
}

@Composable
private fun ColorSample(color: Color, label: String) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(6.dp),
  ) {
    Surface(
      modifier = Modifier.size(56.dp),
      shape = RoundedCornerShape(12.dp),
      color = color,
    ) {}
    Text(label, color = Neutral200, fontSize = 12.sp)
  }
}

@Preview(showBackground = true)
@Composable
private fun MobywatelPreviewPreview() {
  MobywatelPreview()
}
