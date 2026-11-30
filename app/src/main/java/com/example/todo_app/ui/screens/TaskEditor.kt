package com.example.todo_app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo_app.data.RoomDatabase.TaskItem
import com.example.todo_app.ui.theme.darkgray
import com.example.todo_app.ui.theme.gray

@OptIn(ExperimentalMaterial3Api::class)
@Composable
 fun TaskEditorDialog(
    task: TaskItem?,
    onsave: (String) -> Unit,
    onCancel:()-> Unit
) {

    var taskname by remember { mutableStateOf(task?.taskname?:"") }

    ModalBottomSheet(
        onDismissRequest = onCancel,
        containerColor = Color.White
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .navigationBarsPadding()
        ) {
            Text(
                text = if (task==null) "Create New Task" else "Update task",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = taskname,
                onValueChange = { taskname = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(text = "What's needs to be done?") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = darkgray,
                    unfocusedBorderColor = gray
                ),
                shape = RoundedCornerShape(16.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {onsave(taskname.trim()) }, enabled = taskname.isNotBlank(),
                modifier = Modifier
                    .fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = darkgray
                )
            ) {
                Text(
                    text = "Save Task",
                    fontSize = 16.sp
                )
            }
        }
    }

}