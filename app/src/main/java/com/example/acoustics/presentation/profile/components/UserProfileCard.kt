package com.example.acoustics.presentation.profile.components
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.acoustics.domain.model.User
import com.example.acoustics.presentation.profile.utils.mapUserRole

@Composable
fun UserProfileCard(
    user: User,
    onLogout: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Icon(

                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,

                tint = Color.Blue,
                modifier = Modifier.size(96.dp),

            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "${user.name} ${user.surname}",
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = mapUserRole(user.role),
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))
            HorizontalDivider()

            ProfileItem(
                label = "Phone number",
                value = user.phone,
                icon = Icons.Default.Phone
            )

            ProfileItem(
                label = "City",
                value = user.city.name,
                icon = Icons.Default.LocationOn
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = onLogout,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Logout",
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
