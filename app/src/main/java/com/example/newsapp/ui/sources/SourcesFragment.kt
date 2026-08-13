package com.example.newsapp.ui.sources

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.newsapp.R
import com.example.newsapp.databinding.FragmentSourcesBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SourcesFragment : Fragment(R.layout.fragment_sources) {

    private var _binding: FragmentSourcesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SourcesViewModel by viewModels()
    private val args: SourcesFragmentArgs by navArgs()
    private lateinit var sourcesAdapter: SourcesAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSourcesBinding.bind(view)

        requireActivity().title = "News: ${args.category.replaceFirstChar { it.uppercase() }}"

        setupRecyclerView()
        setupSearch()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        sourcesAdapter = SourcesAdapter { source ->
            source.id?.let { id ->
                val action = SourcesFragmentDirections.actionSourcesFragmentToArticlesFragment(
                    sourceId = id,
                    sourceName = source.name
                )
                findNavController().navigate(action)
            } ?: Toast.makeText(requireContext(), "ID Sumber Tidak Valid", Toast.LENGTH_SHORT).show()
        }
        binding.rvSources.adapter = sourcesAdapter
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false

            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.onSearchQueryChanged(newText.orEmpty())
                return true
            }
        })
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collectLatest { result ->
                    binding.progressBar.isVisible = result == null

                    result?.onSuccess { sources ->
                        sourcesAdapter.submitList(sources)
                    }?.onFailure { error ->
                        Toast.makeText(requireContext(), "Error: ${error.localizedMessage}", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}