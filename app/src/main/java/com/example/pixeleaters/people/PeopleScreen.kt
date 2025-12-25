package com.example.pixeleaters.people

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pixeleaters.R
import com.example.pixeleaters.core.Async
import com.example.pixeleaters.people.model.Person
import com.example.pixeleaters.ui.kit.Pill
import com.example.pixeleaters.ui.kit.Toolbar
import com.example.pixeleaters.ui.theme.ContactCardBackground
import com.example.pixeleaters.ui.theme.ContactCardStripe
import com.example.pixeleaters.ui.theme.ContactsListBackground
import com.example.pixeleaters.ui.theme.IconDark
import com.example.pixeleaters.ui.theme.PrimaryBlue
import com.example.pixeleaters.ui.theme.TagChipText
import com.example.pixeleaters.ui.theme.TagGreenBackground
import com.example.pixeleaters.ui.theme.TagRedBackground
import com.example.pixeleaters.ui.theme.TextPrimary
import com.valentinilk.shimmer.shimmer

@Composable
fun PeopleScreen(
    onBellClick: () -> Unit = {},
    vm: PeopleListViewModel = viewModel()
) {
    val ui by vm.ui.collectAsState()

    Scaffold(
        containerColor = ContactsListBackground,
        floatingActionButton = { AddButton() }
    ) { insets ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(insets)
                .background(ContactsListBackground)
        ) {
            HeaderBar(onBellClick = onBellClick)

            when (val s = ui) {
                Async.Pending -> LoadingList()
                is Async.Ready -> PeopleList(items = s.value)
                is Async.Failed -> Failure(message = s.reason, onRetry = vm::reload)
                Async.Empty -> Empty(message = stringResource(R.string.empty_contacts))
            }
        }
    }
}

@Composable
private fun AddButton() {
    FloatingActionButton(
        onClick = { },
        containerColor = PrimaryBlue.copy(alpha = 0.9f),
        contentColor = Color.White,
        shape = RoundedCornerShape(10.dp),
        elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 6.dp),
        modifier = Modifier
            .size(79.dp)
            .border(1.dp, Color.Black, RoundedCornerShape(10.dp))
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = stringResource(R.string.fab_add_description),
            modifier = Modifier.size(42.dp)
        )
    }
}

@Composable
private fun HeaderBar(onBellClick: () -> Unit) {
    Toolbar(background = Color.White, divider = true) {
        IconButton(onClick = { }) {
            Icon(
                painter = painterResource(R.drawable.log_out),
                contentDescription = stringResource(R.string.back_button_description),
                tint = IconDark,
                modifier = Modifier.size(41.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            IconButton(onClick = { }) {
                Icon(
                    painter = painterResource(R.drawable.button_search),
                    contentDescription = stringResource(R.string.search_button_description),
                    tint = IconDark
                )
            }
            IconButton(onClick = onBellClick) {
                Icon(
                    painter = painterResource(R.drawable.button_todo),
                    contentDescription = stringResource(R.string.notifications_button_description),
                    tint = IconDark
                )
            }
            IconButton(onClick = { }) {
                Icon(
                    painter = painterResource(R.drawable.button_user),
                    contentDescription = stringResource(R.string.profile_button_description),
                    tint = IconDark
                )
            }
        }
    }
}

@Composable
private fun PeopleList(items: List<Person>) {
    val listState = rememberLazyListState()

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
            .background(ContactsListBackground),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item { Spacer(modifier = Modifier.height(8.dp)) }
        itemsIndexed(items = items, key = { _, p -> p.uid }) { idx, person ->
            AnimatedVisibility(
                visible = true,
                enter = fadeIn(animationSpec = tween(300, delayMillis = idx * 50)) +
                        slideInVertically(
                            animationSpec = tween(300, delayMillis = idx * 50),
                            initialOffsetY = { it / 2 }
                        )
            ) {
                PersonCard(model = person)
            }
        }
        item { Spacer(modifier = Modifier.height(80.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PersonCard(model: Person) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = ContactCardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(15.dp)
                    .clip(RoundedCornerShape(topStart = 18.dp, bottomStart = 18.dp))
                    .background(ContactCardStripe)
                    .align(Alignment.CenterStart)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 11.dp, top = 7.15.dp, bottom = 7.15.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = model.displayName,
                        fontSize = 18.sp,
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(6.05.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        model.labels.forEach { label -> Label(label) }
                    }
                }

                Spacer(modifier = Modifier.width(10.dp))

                Image(
                    painter = painterResource(R.drawable.generic_avatar),
                    contentDescription = stringResource(R.string.contact_avatar_description),
                    modifier = Modifier.size(60.dp)
                )
            }
        }
    }
}

@Composable
private fun Label(raw: String) {
    val normalized = raw.trim().lowercase()
    val bg = when (normalized) {
        "коллега" -> TagRedBackground
        else -> TagGreenBackground
    }
    Pill(
        text = stringResource(R.string.tag_format, raw),
        background = bg,
        foreground = TagChipText
    )
}

@Composable
private fun LoadingList() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .shimmer()
    ) {
        repeat(8) { SkeletonRow() }
    }
}

@Composable
private fun SkeletonRow() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = ContactCardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(13.2.dp)
                    .clip(RoundedCornerShape(topStart = 18.dp, bottomStart = 18.dp))
                    .background(ContactCardStripe.copy(alpha = 0.35f))
                    .align(Alignment.CenterStart)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 19.2.dp, end = 11.dp, top = 13.2.dp, bottom = 13.2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(120.dp)
                        .height(16.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color.LightGray.copy(alpha = 0.5f))
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    repeat(3) {
                        Box(
                            modifier = Modifier
                                .width(44.dp)
                                .height(14.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color.LightGray.copy(alpha = 0.3f))
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Failure(message: String, onRetry: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(R.string.error_occurred),
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = message, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = onRetry) { Text(text = stringResource(R.string.retry)) }
        }
    }
}

@Composable
private fun Empty(message: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = message, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.empty_state_description),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }
    }
}


