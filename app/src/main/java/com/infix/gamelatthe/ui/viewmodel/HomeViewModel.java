package com.infix.gamelatthe.ui.viewmodel;

import androidx.lifecycle.ViewModel;

import com.infix.gamelatthe.data.repository.GameRepository;
public class HomeViewModel extends ViewModel {

    private GameRepository repository = new GameRepository();

    public MutableLiveData<List<String>> levelList = new MutableLiveData<>();
    public MutableLiveData<String> errorState = new MutableLiveData<>();
    public MutableLiveData<BoardGame> boardGameState = new MutableLiveData<>();

    private Context context;

    public void setContext(Context context) {
        this.context = context;
    }

    // =========================
    // 1. START GAME CLICK
    // =========================
    public void onStartGameClicked() {

        // CHECK NETWORK
        if (!NetworkUtils.isConnected(context)) {
            errorState.setValue("No Internet Connection");
            return;
        }

        // LOAD LEVELS
        repository.getLevels(new RemoteDataSource.OnLevelsCallback() {
            @Override
            public void onSuccess(List<String> levels) {
                if (levels == null || levels.isEmpty()) {
                    errorState.setValue("No levels available");
                } else {
                    levelList.setValue(levels);
                }
            }

            @Override
            public void onError(String error) {
                errorState.setValue(error);
            }
        });
    }

    // =========================
    // 2. CONFIRM CONFIG FROM DIALOG
    // =========================
    public void onConfigConfirmed(String name, String level) {

        // VALIDATE NAME
        if (name == null || name.trim().isEmpty()) {
            name = "User1";
        }

        PlayerConfig config = new PlayerConfig(name, level);

        // LOAD CARDS BY LEVEL
        repository.getCards(level, new RemoteDataSource.OnCardsCallback() {
            @Override
            public void onSuccess(List<Card> cards) {

                if (cards == null || cards.isEmpty()) {
                    errorState.setValue("No cards found");
                    return;
                }

                // SHUFFLE
                List<Card> shuffled = GameRuleEngine.shuffle(cards);

                // CREATE BOARD GAME
                BoardGame game = new BoardGame(
                        shuffled,
                        config,
                        System.currentTimeMillis()
                );

                // EMIT LIVE DATA
                boardGameState.setValue(game);
            }

            @Override
            public void onError(String error) {
                errorState.setValue(error);
            }
        });
    }
}