import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test
import kotlin.test.assertEquals
import com.example.otusdz28_1.data.TaskDao
import com.example.otusdz28_1.data.TaskRepository
import com.example.otusdz28_1.data.Task


class TaskRepositoryTest {
    private val dao = mockk<TaskDao>()
    private val repository = TaskRepository(dao)


    @Test
    fun test_addTask() {
        every { dao.insert(any()) } returns 1L
        val result = repository.addTask(Task(title = "Test Task"))
        assertEquals(1L, result)
        verify { dao.insert(any()) }
    }

    @Test
    fun test_getTasks() {
        every { dao.getAll() } returns listOf(Task(title = "Task 1"))
        val tasks = repository.getTasks()
        assertEquals(1, tasks.size)
        assertEquals("Task 1", tasks[0].title)
        verify { dao.getAll() }
    }

    @Test
    fun test_removeTask() {
        every { dao.delete(any()) } returns true
        val result = repository.removeTask(123L)
        assertEquals(true, result)
        verify { dao.delete(123L) }
    }
}