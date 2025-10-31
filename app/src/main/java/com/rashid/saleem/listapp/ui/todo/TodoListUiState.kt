package com.rashid.saleem.listapp.ui.todo

data class TodoListUiState(
    val isSelectionModeEnabled: Boolean = false,
    val showPullToRefreshLoader: Boolean = false,
    val searchQuery: String = "",
    val showLoader: Boolean = false,
)
