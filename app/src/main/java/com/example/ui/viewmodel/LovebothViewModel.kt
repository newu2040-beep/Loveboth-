package com.example.ui.viewmodel

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FavoriteFrameEntity
import com.example.data.LovebothRepository
import com.example.data.ProjectEntity
import com.example.model.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class LovebothViewModel(application: Application) : AndroidViewModel(application) {
    val repository = LovebothRepository(application)

    // UI state flows
    val isDarkMode: StateFlow<Boolean> = repository.isDarkMode
    val selectedThemeId: StateFlow<String> = repository.selectedThemeId

    val allProjects: StateFlow<List<ProjectEntity>> = repository.allProjects
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteProjects: StateFlow<List<ProjectEntity>> = repository.favoriteProjects
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteFrames: StateFlow<List<FavoriteFrameEntity>> = repository.favoriteFrames
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Active Editor State
    private val _selectedFrame = MutableStateFlow(DefaultData.SAMPLE_FRAMES[0])
    val selectedFrame: StateFlow<FrameItem> = _selectedFrame.asStateFlow()

    private val _selectedFrameColorHex = MutableStateFlow(_selectedFrame.value.defaultColorHex)
    val selectedFrameColorHex: StateFlow<String> = _selectedFrameColorHex.asStateFlow()

    private val _selectedAspectRatio = MutableStateFlow(DefaultData.ASPECT_RATIOS[1]) // 3:4 default
    val selectedAspectRatio: StateFlow<AspectRatioOption> = _selectedAspectRatio.asStateFlow()

    private val _photos = MutableStateFlow<List<String>>(emptyList())
    val photos: StateFlow<List<String>> = _photos.asStateFlow()

    private val _selectedFilter = MutableStateFlow(DefaultData.FILTERS[0])
    val selectedFilter: StateFlow<FilterItem> = _selectedFilter.asStateFlow()

    private val _adjustments = MutableStateFlow(AdjustmentState())
    val adjustments: StateFlow<AdjustmentState> = _adjustments.asStateFlow()

    private val _stickers = MutableStateFlow<List<StickerItem>>(emptyList())
    val stickers: StateFlow<List<StickerItem>> = _stickers.asStateFlow()

    private val _textOverlays = MutableStateFlow<List<TextOverlayItem>>(emptyList())
    val textOverlays: StateFlow<List<TextOverlayItem>> = _textOverlays.asStateFlow()

    // Search state
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All Frames")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    val filteredFrames: StateFlow<List<FrameItem>> = combine(
        _searchQuery,
        _selectedCategory
    ) { query, category ->
        DefaultData.SAMPLE_FRAMES.filter { frame ->
            val matchesQuery = query.isEmpty() ||
                    frame.title.contains(query, ignoreCase = true) ||
                    frame.category.contains(query, ignoreCase = true) ||
                    frame.description.contains(query, ignoreCase = true)

            val matchesCategory = category == "All Frames" || frame.category.equals(category, ignoreCase = true)

            matchesQuery && matchesCategory
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DefaultData.SAMPLE_FRAMES)

    // Permissions state tracking
    private val _isCameraPermissionGranted = MutableStateFlow(false)
    val isCameraPermissionGranted: StateFlow<Boolean> = _isCameraPermissionGranted.asStateFlow()

    private val _isGalleryPermissionGranted = MutableStateFlow(false)
    val isGalleryPermissionGranted: StateFlow<Boolean> = _isGalleryPermissionGranted.asStateFlow()

    private val _isNotificationPermissionGranted = MutableStateFlow(false)
    val isNotificationPermissionGranted: StateFlow<Boolean> = _isNotificationPermissionGranted.asStateFlow()

    fun updatePermissionStatus(camera: Boolean, gallery: Boolean, notifications: Boolean) {
        _isCameraPermissionGranted.value = camera
        _isGalleryPermissionGranted.value = gallery
        _isNotificationPermissionGranted.value = notifications
    }

    // Photobooth state
    private val _photoboothShotsCount = MutableStateFlow(4)
    val photoboothShotsCount: StateFlow<Int> = _photoboothShotsCount.asStateFlow()

    private val _photoboothCapturedPhotos = MutableStateFlow<List<String>>(emptyList())
    val photoboothCapturedPhotos: StateFlow<List<String>> = _photoboothCapturedPhotos.asStateFlow()

    fun setTheme(themeId: String) {
        repository.setTheme(themeId)
    }

    fun toggleDarkMode() {
        repository.setDarkMode(!isDarkMode.value)
    }

    fun selectFrame(frame: FrameItem) {
        _selectedFrame.value = frame
        _selectedFrameColorHex.value = frame.defaultColorHex
    }

    fun selectFrameColor(hex: String) {
        _selectedFrameColorHex.value = hex
    }

    fun selectAspectRatio(option: AspectRatioOption) {
        _selectedAspectRatio.value = option
    }

    fun setPhotos(list: List<String>) {
        _photos.value = list
    }

    fun addPhoto(uri: String) {
        _photos.value = _photos.value + uri
    }

    fun replacePhoto(index: Int, uri: String) {
        val current = _photos.value.toMutableList()
        if (index < current.size) {
            current[index] = uri
        } else {
            current.add(uri)
        }
        _photos.value = current
    }

    fun selectFilter(filter: FilterItem) {
        _selectedFilter.value = filter
    }

    fun updateAdjustments(newAdjustments: AdjustmentState) {
        _adjustments.value = newAdjustments
    }

    fun addSticker(sticker: StickerItem) {
        val newSticker = sticker.copy(id = "st_${System.currentTimeMillis()}")
        _stickers.value = _stickers.value + newSticker
    }

    fun removeSticker(stickerId: String) {
        _stickers.value = _stickers.value.filterNot { it.id == stickerId }
    }

    fun addTextOverlay(text: String, colorHex: String = "#4A0E2E") {
        if (text.isBlank()) return
        val item = TextOverlayItem(
            id = "txt_${System.currentTimeMillis()}",
            text = text,
            colorHex = colorHex
        )
        _textOverlays.value = _textOverlays.value + item
    }

    fun removeTextOverlay(id: String) {
        _textOverlays.value = _textOverlays.value.filterNot { it.id == id }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setCategory(category: String) {
        _selectedCategory.value = category
    }

    fun setPhotoboothShots(count: Int) {
        _photoboothShotsCount.value = count
    }

    fun addPhotoboothShot(photoUri: String) {
        _photoboothCapturedPhotos.value = _photoboothCapturedPhotos.value + photoUri
    }

    fun resetPhotobooth() {
        _photoboothCapturedPhotos.value = emptyList()
    }

    fun toggleFavoriteFrame(frame: FrameItem, isFav: Boolean) {
        viewModelScope.launch {
            repository.toggleFavoriteFrame(frame, isFav)
        }
    }

    fun saveCurrentProject(title: String = "My Creation"): Flow<Long> = flow {
        val entity = ProjectEntity(
            title = title,
            frameId = _selectedFrame.value.id,
            frameColorHex = _selectedFrameColorHex.value,
            aspectRatio = _selectedAspectRatio.value.name,
            filterName = _selectedFilter.value.name,
            photosJson = _photos.value.joinToString(","),
            creationTimestamp = System.currentTimeMillis()
        )
        val id = repository.saveProject(entity)
        emit(id)
    }

    fun toggleFavoriteProject(projectId: Long, isFav: Boolean) {
        viewModelScope.launch {
            repository.toggleFavoriteProject(projectId, isFav)
        }
    }

    fun deleteProject(id: Long) {
        viewModelScope.launch {
            repository.deleteProject(id)
        }
    }
}
