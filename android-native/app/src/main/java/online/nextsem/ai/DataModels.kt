package online.nextsem.ai

import android.content.Context
import org.json.JSONArray

data class QuizItem(
    val prompt: String,
    val options: List<String>,
    val answerIndex: Int
)

data class LessonItem(
    val id: String,
    val title: String,
    val phase: String,
    val explain: String,
    val starterCode: String,
    val inputLabel: String,
    val defaultInput: String,
    val expectedOut: String,
    val video: String,
    val quiz: QuizItem
)

data class ChapterItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val lessons: List<LessonItem>
)

data class OnboardingDraft(
    val gh: String = "",
    val ghOk: Boolean = false,
    val li: String = "",
    val liOk: Boolean = false,
    val nk: String = "",
    val nkOk: Boolean = false,
    val cvOk: Boolean = false,
    val cvLiOk: Boolean = false,
    val cvNkOk: Boolean = false
)

data class LearnerPublic(
    val uid: String = "",
    val name: String = "Learner",
    val photoURL: String = "",
    val xp: Int = 0,
    val streak: Int = 1,
    val doneCount: Int = 0,
    val rank: String = "Novice",
    val day1Ready: Boolean = false
)

object LessonRepository {
    fun loadChapters(context: Context): List<ChapterItem> {
        return try {
            val text = context.assets.open("lessons.json").bufferedReader().use { it.readText() }
            val arr = JSONArray(text)
            val chapters = mutableListOf<ChapterItem>()
            for (i in 0 until arr.length()) {
                val cObj = arr.getJSONObject(i)
                val lArr = cObj.optJSONArray("lessons") ?: JSONArray()
                val lessons = mutableListOf<LessonItem>()
                for (j in 0 until lArr.length()) {
                    val lObj = lArr.getJSONObject(j)
                    val qObj = lObj.optJSONObject("quiz")
                    val optArr = qObj?.optJSONArray("opts") ?: qObj?.optJSONArray("options") ?: JSONArray()
                    val opts = (0 until optArr.length()).map { optArr.optString(it, "") }
                    lessons.add(
                        LessonItem(
                            id = lObj.optString("id", "${j + 1}"),
                            title = lObj.optString("title", "Lesson"),
                            phase = lObj.optString("phase", ""),
                            explain = lObj.optString("explain", ""),
                            starterCode = lObj.optString("starterCode", ""),
                            inputLabel = lObj.optString("inputLabel", "Input"),
                            defaultInput = lObj.optString("defaultInput", ""),
                            expectedOut = lObj.optString("expectedOut", ""),
                            video = lObj.optString("video", ""),
                            quiz = QuizItem(
                                prompt = qObj?.optString("q", "")?.ifEmpty { qObj.optString("prompt", "Quick Quiz") } ?: "Quick Quiz",
                                options = if (opts.isEmpty()) listOf("Continue") else opts,
                                answerIndex = qObj?.optInt("ans", qObj.optInt("answer", 0)) ?: 0
                            )
                        )
                    )
                }
                chapters.add(
                    ChapterItem(
                        id = cObj.optString("id", "ch${i + 1}"),
                        title = cObj.optString("title", "Chapter ${i + 1}"),
                        subtitle = cObj.optString("subtitle", ""),
                        lessons = lessons
                    )
                )
            }
            chapters
        } catch (_: Exception) {
            emptyList()
        }
    }
}
