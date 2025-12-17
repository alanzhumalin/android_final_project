package com.example.acoustics.presentation.request.my_requests.components
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.acoustics.core.util.formatIsoDate
import com.example.acoustics.domain.model.Request
import com.example.acoustics.presentation.request.my_requests.components.utils.money
import com.example.acoustics.presentation.request.my_requests.components.utils.statusBg

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun RequestCard(req: Request) {
    val total = money(req.total)

    Card(
        shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        ) {
        Column(Modifier.padding(14.dp)) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = "Request number #${req.id}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = formatIsoDate(req.createdAt),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                AssistChip(
                    onClick = {},
                    label = { Text(req.status) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = statusBg(req.status),
                        labelColor = Color.Black
                    ),
                    border = null
                )

            }

            Spacer(Modifier.height(10.dp))
            HorizontalDivider(
                Modifier,
                DividerDefaults.Thickness,
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
            )
            Spacer(Modifier.height(10.dp))

            InfoLine(label = "Address", value = req.address)

            if (req.comments.isNotBlank()) {
                Spacer(Modifier.height(6.dp))
                InfoLine(label = "Comment", value = req.comments)
            }

            Spacer(Modifier.height(10.dp))

            Text(
                text = "Items (${req.items.size})",

                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )
            Spacer(Modifier.height(8.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                req.items.forEach { item ->
                    RequestItemRow(item)
                }
            }

            Spacer(Modifier.height(12.dp))
            HorizontalDivider(
                Modifier,
                DividerDefaults.Thickness,
                color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
            )
            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,

            ) {
                Text(
                    text = "Total",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "$total ₸",
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Blue,
                    fontSize = 16.sp


                )
            }
        }
    }
}

