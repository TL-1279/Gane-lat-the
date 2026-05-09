package com.infix.gamelatthe.ui.view.home_screen;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.infix.gamelatthe.R;
import com.infix.gamelatthe.databinding.FragmentHomeBinding;
import com.infix.gamelatthe.ui.viewmodel.BoardGameViewModel;
import com.infix.gamelatthe.ui.viewmodel.HomeViewModel;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private BoardGameViewModel boardGameViewModel;
    private HomeViewModel viewModel;

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {

        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        viewModel.setContext(requireContext());

        // OBSERVE LEVELS
        viewModel.levelList.observe(getViewLifecycleOwner(), levels -> {
            showLevelDialog(levels);
        });

        // OBSERVE GAME
        viewModel.boardGameState.observe(getViewLifecycleOwner(), game -> {
            Toast.makeText(getContext(), "Game Created Successfully", Toast.LENGTH_SHORT).show();
            navigateToBoardScreen(game);
        });

        // OBSERVE ERROR
        viewModel.errorState.observe(getViewLifecycleOwner(), error -> {
            Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
        });

        // START BUTTON
        view.findViewById(R.id.btnStart).setOnClickListener(v -> {
            viewModel.onStartGameClicked();
        });
    }

    private void showLevelDialog(List<String> levels) {
        // pseudo dialog
        String name = "PlayerInput";
        String selectedLevel = levels.get(0);

        viewModel.onConfigConfirmed(name, selectedLevel);
    }

    private void navigateToBoardScreen(BoardGame game) {
        Intent i = new Intent(getContext(), BoardGameFragment.class);
        startActivity(i);
    }
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

}