package com.example.data

import android.content.Context
import com.example.model.DefaultData
import com.example.model.FrameItem
import com.example.model.ThemePreset
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LovebothRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val projectDao = db.projectDao()
    private val favoriteFrameDao = db.favoriteFrameDao()

    val allProjects: Flow<List<ProjectEntity>> = projectDao.getAllProjects()
    val favoriteProjects: Flow<List<ProjectEntity>> = projectDao.getFavoriteProjects()
    val favoriteFrames: Flow<List<FavoriteFrameEntity>> = favoriteFrameDao.getAllFavoriteFrames()

    private val prefs = context.getSharedPreferences("loveboth_prefs", Context.MODE_PRIVATE)

    private val _selectedThemeId = MutableStateFlow(prefs.getString("theme_id", "pastel_love") ?: "pastel_love")
    val selectedThemeId: StateFlow<String> = _selectedThemeId.asStateFlow()

    private val _isDarkMode = MutableStateFlow(prefs.getBoolean("is_dark_mode", false))
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    fun setTheme(themeId: String) {
        _selectedThemeId.value = themeId
        prefs.edit().putString("theme_id", themeId).apply()

        // Check if theme specifies dark mode
        val theme = DefaultData.THEMES.find { it.id == themeId }
        if (theme != null) {
            setDarkMode(theme.isDark)
        }
    }

    fun setDarkMode(isDark: Boolean) {
        _isDarkMode.value = isDark
        prefs.edit().putBoolean("is_dark_mode", isDark).apply()
    }

    fun isFrameFavorite(frameId: String): Flow<Boolean> {
        return favoriteFrameDao.isFavorite(frameId)
    }

    suspend fun toggleFavoriteFrame(frame: FrameItem, isCurrentlyFavorite: Boolean) {
        if (isCurrentlyFavorite) {
            favoriteFrameDao.removeFavorite(frame.id)
        } else {
            favoriteFrameDao.addFavorite(
                FavoriteFrameEntity(
                    frameId = frame.id,
                    frameTitle = frame.title,
                    category = frame.category,
                    isPro = frame.isPro
                )
            )
        }
    }

    suspend fun saveProject(project: ProjectEntity): Long {
        return projectDao.insertProject(project)
    }

    suspend fun toggleFavoriteProject(projectId: Long, isFavorite: Boolean) {
        projectDao.setFavorite(projectId, !isFavorite)
    }

    suspend fun deleteProject(id: Long) {
        projectDao.deleteProjectById(id)
    }

    suspend fun getProjectById(id: Long): ProjectEntity? {
        return projectDao.getProjectById(id)
    }
}
